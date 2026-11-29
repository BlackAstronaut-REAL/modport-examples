package danger.orespawn;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class GenericDungeon {
   private final WeightedRandomChestContent[] RainbowContentsList;
   private final WeightedRandomChestContent[] WhiteHouseContentsList;
   private final WeightedRandomChestContent[] RubberDuckyContentsList;
   private final WeightedRandomChestContent[] StinkyHouseContentsList;
   private final WeightedRandomChestContent[] NightmareRookeryContentsList;
   private final WeightedRandomChestContent[] MonsterIslandContentsList;
   private final WeightedRandomChestContent[] GreenhouseContentsList;
   private final WeightedRandomChestContent[] CrystalBattleTowerRatContentsList;
   private final WeightedRandomChestContent[] CrystalBattleTowerDungeonBeastContentsList;
   private final WeightedRandomChestContent[] CrystalBattleTowerUrchinContentsList;
   private final WeightedRandomChestContent[] CrystalBattleTowerRotatorContentsList;
   private final WeightedRandomChestContent[] CrystalBattleTowerVortexContentsList;
   private final WeightedRandomChestContent[] RobotContentsList;
   private final WeightedRandomChestContent[] IncaPyramidContentsList;
   private final WeightedRandomChestContent[] DamselContentsList;
   private final WeightedRandomChestContent[] EnderCastleContentsList;
   private final WeightedRandomChestContent[] BouncyContentsList;
   private final WeightedRandomChestContent[] SpitBugContentsList;
   private final WeightedRandomChestContent[] GraveContentsList;
   private final WeightedRandomChestContent[] HospitalContentsList;
   private final WeightedRandomChestContent[] MiniContentsList;
   private final WeightedRandomChestContent[] LeafMonsterContentsList;
   private final WeightedRandomChestContent[] CloudSharkContentsList;
   private final WeightedRandomChestContent[] WaterDragonContentsList;
   private final WeightedRandomChestContent[] SquidContentsList;
   private final WeightedRandomChestContent[] KnightContentsList;
   private final WeightedRandomChestContent[] AlienWTFContentsList;
   private final WeightedRandomChestContent[] shadowContentsList;
   private final WeightedRandomChestContent[] kyuubiContentsList;
   private final WeightedRandomChestContent[] blazeContentsList;
   private final WeightedRandomChestContent[] beeContentsList;
   private final WeightedRandomChestContent[] mantisContentsList;
   private final WeightedRandomChestContent[] level1ContentsList;
   private final WeightedRandomChestContent[] level2ContentsList;
   private final WeightedRandomChestContent[] level3ContentsList;
   private final WeightedRandomChestContent[] level4ContentsList;
   private final WeightedRandomChestContent[] level5ContentsList;
   private final WeightedRandomChestContent[] chestContentsList;
   private int[] king;
   private int[] queen;
   private int[] blkcolors;

   public GenericDungeon() {
      this.RainbowContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MagicApple, 0, 1, 1, 25), new WeightedRandomChestContent(OreSpawnMain.CloudSharkEgg, 0, 4, 10, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 2, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 2, 16, 25), new WeightedRandomChestContent(Items.field_151078_bh, 0, 3, 10, 25), new WeightedRandomChestContent(Items.field_151062_by, 0, 4, 10, 25)};
      this.WhiteHouseContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyCornDog, 0, 6, 12, 35), new WeightedRandomChestContent(OreSpawnMain.UraniumNugget, 0, 2, 6, 10), new WeightedRandomChestContent(OreSpawnMain.TitaniumNugget, 0, 2, 6, 10), new WeightedRandomChestContent(OreSpawnMain.MyAmethyst, 0, 2, 6, 35), new WeightedRandomChestContent(OreSpawnMain.MyRuby, 0, 2, 6, 25), new WeightedRandomChestContent(OreSpawnMain.CriminalEgg, 0, 4, 10, 35), new WeightedRandomChestContent(Items.field_151166_bC, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151147_al, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151157_am, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151045_i, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151043_k, 0, 6, 16, 35)};
      this.RubberDuckyContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyDeadStinkBug, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyFireFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MySunFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MySparkFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyGreenFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyBlueFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyPinkFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyRockFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyWoodFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyGreyFish, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.RubberDuckyEgg, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyPeacockFeather, 0, 4, 10, 35), new WeightedRandomChestContent(Items.field_151008_G, 0, 6, 16, 35)};
      this.StinkyHouseContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyDeadStinkBug, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.StinkyEgg, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.StinkBugEgg, 0, 4, 10, 35), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151044_h, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151078_bh, 0, 3, 10, 35)};
      this.NightmareRookeryContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyDeadStinkBug, 0, 4, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyFlowerBlackBlock), 0, 4, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyFlowerScaryBlock), 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.PitchBlackEgg, 0, 4, 10, 25), new WeightedRandomChestContent(OreSpawnMain.AntRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.SpiderRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151078_bh, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151062_by, 0, 4, 10, 35)};
      this.MonsterIslandContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CreeperRepellent), 0, 4, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.KrakenRepellent), 0, 4, 10, 35), new WeightedRandomChestContent(Items.field_151100_aR, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151147_al, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151082_bd, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151076_bf, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151115_aP, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151078_bh, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151062_by, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyRawBacon, 0, 6, 16, 35), new WeightedRandomChestContent(OreSpawnMain.MyRawPeacock, 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150364_r), 0, 6, 16, 25)};
      this.GreenhouseContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.GreenGoo, 0, 4, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CreeperRepellent), 0, 4, 10, 35), new WeightedRandomChestContent(Items.field_151162_bE, 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150345_g), 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150362_t), 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150346_d), 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150364_r), 0, 6, 16, 25)};
      this.CrystalBattleTowerRatContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151157_am, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151082_bd, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151077_bg, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151101_aQ, 0, 3, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyBLT, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MySalad, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyCornDog, 0, 4, 10, 35)};
      this.CrystalBattleTowerDungeonBeastContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151100_aR, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MySquidZooka, 0, 1, 1, 25), new WeightedRandomChestContent(Items.field_151074_bl, 0, 5, 15, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.CrystalBattleTowerUrchinContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.CrystalPinkHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyFairySword, 0, 1, 1, 15)};
      this.CrystalBattleTowerRotatorContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.TigersEyeHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyRatSword, 0, 1, 1, 15)};
      this.CrystalBattleTowerVortexContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalCoal), 0, 6, 10, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CrystalCoal), 0, 6, 10, 10), new WeightedRandomChestContent(OreSpawnMain.MyTigersEyeSword, 0, 1, 1, 10), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyTigersEyeBlock), 0, 4, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyPoisonSword, 0, 1, 1, 15)};
      this.RobotContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151137_ax, 0, 1, 10, 35), new WeightedRandomChestContent(Items.field_151107_aW, 0, 1, 10, 35), new WeightedRandomChestContent(Items.field_151143_au, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151059_bz, 0, 1, 10, 35), new WeightedRandomChestContent(Items.field_151140_bW, 0, 1, 1, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150451_bX), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150448_aq), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150319_E), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150320_F), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150331_J), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150429_aA), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150335_W), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150448_aq), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150442_at), 0, 1, 10, 35), new WeightedRandomChestContent(OreSpawnMain.AntRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.SpiderRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(Items.field_151139_aw, 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150429_aA), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150471_bO), 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150411_aY), 0, 1, 10, 35), new WeightedRandomChestContent(Items.field_151132_bS, 0, 1, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150408_cc), 0, 1, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyRayGun, 0, 1, 1, 35)};
      this.IncaPyramidContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151010_B, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151151_aj, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151149_ai, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151169_ag, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151171_ah, 0, 1, 1, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150327_N), 0, 3, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150328_O), 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151074_bl, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151043_k, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151062_by, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyCornCob, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 4, 10, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150340_R), 0, 4, 10, 35)};
      this.DamselContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151035_b, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151040_l, 0, 1, 1, 35), new WeightedRandomChestContent(Items.field_151157_am, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151082_bd, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151077_bg, 0, 3, 10, 35), new WeightedRandomChestContent(Items.field_151101_aQ, 0, 3, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyBLT, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MySalad, 0, 4, 10, 35), new WeightedRandomChestContent(OreSpawnMain.MyCornDog, 0, 4, 10, 35)};
      this.EnderCastleContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150477_bB), 0, 2, 4, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150484_ah), 0, 2, 4, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150380_bt), 0, 1, 1, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyEnderPearlBlock), 0, 3, 6, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyEyeOfEnderBlock), 0, 3, 6, 35), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 25), new WeightedRandomChestContent(Items.field_151079_bi, 0, 2, 4, 35), new WeightedRandomChestContent(Items.field_151061_bv, 0, 2, 4, 35)};
      this.BouncyContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151115_aP, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150328_O), 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150327_N), 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151079_bi, 0, 2, 4, 20)};
      this.SpitBugContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151115_aP, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MyAmethystPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystBoots, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.InstantGarden, 0, 2, 4, 25), new WeightedRandomChestContent(OreSpawnMain.InstantShelter, 0, 2, 4, 25)};
      this.GraveContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151061_bv, 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150328_O), 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150327_N), 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151079_bi, 0, 6, 16, 35)};
      this.HospitalContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150477_bB), 0, 2, 4, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150484_ah), 0, 2, 4, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150380_bt), 0, 1, 1, 35), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.MyEnderPearlBlock), 0, 3, 6, 35), new WeightedRandomChestContent(Items.field_151079_bi, 0, 2, 4, 35), new WeightedRandomChestContent(Items.field_151061_bv, 0, 2, 4, 35)};
      this.MiniContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151153_ao, 0, 6, 16, 35), new WeightedRandomChestContent(OreSpawnMain.MyCrystalApple, 0, 6, 16, 35), new WeightedRandomChestContent(OreSpawnMain.MyBacon, 0, 6, 16, 35), new WeightedRandomChestContent(OreSpawnMain.MyFireFish, 0, 6, 16, 35), new WeightedRandomChestContent(OreSpawnMain.InstantGarden, 0, 2, 4, 25), new WeightedRandomChestContent(OreSpawnMain.InstantShelter, 0, 2, 4, 25)};
      this.LeafMonsterContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151162_bE, 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150345_g), 0, 6, 16, 35), new WeightedRandomChestContent(Items.field_151162_bE, 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150345_g), 0, 6, 16, 35), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150362_t), 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150346_d), 0, 6, 16, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150364_r), 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MyPoisonSword, 0, 1, 1, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.CloudSharkContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151115_aP, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151103_aS, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151007_F, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151121_aF, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MyExperienceTreeSeed, 0, 1, 2, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.WaterDragonContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151115_aP, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MyUltimateAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyUltimatePickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyUltimateShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 25), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150339_S), 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.SquidContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151100_aR, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MySquidZooka, 0, 1, 1, 15), new WeightedRandomChestContent(Items.field_151074_bl, 0, 5, 15, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.KnightContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151121_aF, 0, 2, 8, 20), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150344_f), 0, 4, 8, 20), new WeightedRandomChestContent(Items.field_151061_bv, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151079_bi, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25)};
      this.AlienWTFContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150484_ah), 0, 1, 2, 15), new WeightedRandomChestContent(OreSpawnMain.MyRuby, 0, 1, 1, 20), new WeightedRandomChestContent(OreSpawnMain.MyAmethyst, 0, 1, 1, 20), new WeightedRandomChestContent(OreSpawnMain.MyIngotUranium, 0, 1, 2, 5), new WeightedRandomChestContent(OreSpawnMain.MyIngotTitanium, 0, 1, 2, 5), new WeightedRandomChestContent(OreSpawnMain.UltimateHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.UltimateBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.UltimateLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.UltimateBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyUltimateBow, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyNightmareSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 15), new WeightedRandomChestContent(OreSpawnMain.MyRayGun, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CageEmpty, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.MyCornDog, 0, 1, 10, 20), new WeightedRandomChestContent(OreSpawnMain.MyBacon, 0, 1, 5, 20), new WeightedRandomChestContent(OreSpawnMain.MyPopcornBag, 0, 2, 8, 20), new WeightedRandomChestContent(OreSpawnMain.MyFireFish, 0, 2, 8, 15)};
      this.shadowContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151114_aO, 0, 2, 8, 20), new WeightedRandomChestContent(Items.field_151075_bm, 0, 4, 8, 20), new WeightedRandomChestContent(Items.field_151072_bj, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151065_br, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151059_bz, 0, 4, 8, 15), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151100_aR, 0, 6, 16, 25), new WeightedRandomChestContent(OreSpawnMain.MyRuby, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceTreeSeed, 0, 2, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MyElevator, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyNightmareSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyPoisonSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRatSword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyRubySword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyBigHammer, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MySquidZooka, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyIngotTitanium, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyIngotUranium, 0, 1, 1, 5), new WeightedRandomChestContent(OreSpawnMain.MyUltimateSword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyUltimateBow, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.EnderReaperEgg, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.PitchBlackEgg, 0, 2, 8, 15)};
      this.kyuubiContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151137_ax, 0, 2, 8, 10), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150451_bX), 0, 4, 8, 15), new WeightedRandomChestContent(Items.field_151128_bU, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151044_h, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyNightmareSword, 0, 1, 1, 20), new WeightedRandomChestContent(OreSpawnMain.MyPoisonSword, 0, 1, 1, 20), new WeightedRandomChestContent(OreSpawnMain.KyuubiEgg, 0, 2, 8, 15)};
      this.blazeContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151072_bj, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151065_br, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151059_bz, 0, 4, 8, 15), new WeightedRandomChestContent(Items.field_151033_d, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.LavaEelHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelBoots, 0, 1, 1, 15), new WeightedRandomChestContent(Items.field_151063_bx, 61, 2, 8, 15)};
      this.beeContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151102_aT, 0, 2, 8, 15), new WeightedRandomChestContent(Item.func_150898_a(Blocks.field_150327_N), 0, 4, 8, 15), new WeightedRandomChestContent(Items.field_151074_bl, 0, 5, 15, 15), new WeightedRandomChestContent(Items.field_151121_aF, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyFairySword, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyButterCandy, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 10), new WeightedRandomChestContent(OreSpawnMain.BeeEgg, 0, 2, 8, 15)};
      this.mantisContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyMantisClaw, 0, 1, 1, 10), new WeightedRandomChestContent(Items.field_151074_bl, 0, 4, 8, 15), new WeightedRandomChestContent(OreSpawnMain.UraniumNugget, 0, 1, 3, 5), new WeightedRandomChestContent(OreSpawnMain.TitaniumNugget, 0, 1, 3, 5), new WeightedRandomChestContent(OreSpawnMain.MantisEgg, 0, 2, 4, 20), new WeightedRandomChestContent(OreSpawnMain.TigersEyeHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBoots, 0, 1, 1, 10), new WeightedRandomChestContent(Items.field_151078_bh, 0, 6, 16, 25), new WeightedRandomChestContent(Items.field_151045_i, 0, 1, 3, 15)};
      this.level1ContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151166_bC, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MinersDream, 0, 4, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldBoots, 0, 1, 1, 15)};
      this.level2ContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.field_151062_by, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151062_by, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.CreeperLauncher, 0, 2, 10, 15), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.CrystalPinkBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyFairySword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceBoots, 0, 1, 1, 15)};
      this.level3ContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MySquidZooka, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRatSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethyst, 0, 2, 8, 15), new WeightedRandomChestContent(Items.field_151100_aR, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.TigersEyeHelmet, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBody, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeLegs, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.TigersEyeBoots, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.MyAmethystPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyAmethystSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.AmethystBoots, 0, 1, 1, 15)};
      this.level4ContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyRuby, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MagicApple, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRayGun, 0, 1, 1, 15), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.CreeperRepellent), 0, 4, 10, 15), new WeightedRandomChestContent(Item.func_150898_a(OreSpawnMain.KrakenRepellent), 0, 4, 10, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceCatcher, 0, 4, 10, 15), new WeightedRandomChestContent(OreSpawnMain.ZooKeeper, 0, 10, 16, 15), new WeightedRandomChestContent(OreSpawnMain.MyRubyPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRubyShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRubyHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRubyAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyRubySword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyThunderStaff, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.RubyBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.RubyLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.RubyHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.RubyBoots, 0, 1, 1, 15)};
      this.level5ContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyNightmareSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyPoisonSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.WitherSkeletonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EnderDragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SnowGolemEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.IronGolemEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.WitherBossEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.RedCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GoldCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EnchantedCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MOTHRAEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AloEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CryoEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CamaEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.VeloEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.HydroEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BasilEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.DragonflyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EmperorScorpionEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.ScorpionEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CaveFisherEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpyroEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BaryonyxEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CockateilEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GammaMetroidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.KyuubiEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AlienEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AttackSquidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.WaterDragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CephadromeEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.KrakenEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LizardEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.DragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BeeEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TrooperBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpitBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.StinkBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.OstrichEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GazelleEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.ChipmunkEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CreepingHorrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TerribleTerrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CliffRacerEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TriffidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.PitchBlackEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LurkingTerrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SmallWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MediumWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LargeWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TRexEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GodzillaEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MantisEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.HerculesEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.VortexEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.RatEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.DungeonBeastEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.FairyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.WhaleEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SkateEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.IrukandjiEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.Robot1Egg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.Robot2Egg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.Robot3Egg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.Robot4Egg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.Robot5Egg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CriminalEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CoinEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BoyfriendEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EasterBunnyEgg, 0, 1, 4, 5), new WeightedRandomChestContent(OreSpawnMain.MolenoidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SeaMonsterEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SeaViperEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CaterKillerEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LeonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.HammerheadEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.RubberDuckyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.NastysaurusEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.PointysaurusEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BrutalflyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CricketEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.FrogEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AntRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.SpiderRobotKit, 0, 1, 1, 10), new WeightedRandomChestContent(OreSpawnMain.JefferyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpiderDriverEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CrabEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CassowaryEgg, 0, 1, 4, 15)};
      this.chestContentsList = new WeightedRandomChestContent[]{new WeightedRandomChestContent(OreSpawnMain.MyBacon, 0, 6, 12, 20), new WeightedRandomChestContent(OreSpawnMain.MyButterCandy, 0, 6, 12, 20), new WeightedRandomChestContent(Items.field_151166_bC, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldPickaxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldShovel, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldHoe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldAxe, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyEmeraldSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.EmeraldBoots, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyMothScale, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.MothScaleBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MothScaleLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MothScaleHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MothScaleBoots, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyLavaEel, 0, 2, 8, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.LavaEelBoots, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceBody, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceLegs, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceHelmet, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.ExperienceBoots, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.MyExperienceSword, 0, 1, 1, 15), new WeightedRandomChestContent(OreSpawnMain.WitherSkeletonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EnderDragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SnowGolemEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.IronGolemEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.WitherBossEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.RedCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GoldCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EnchantedCowEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MOTHRAEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AloEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CryoEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CamaEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.VeloEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.HydroEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BasilEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.DragonflyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.EmperorScorpionEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.ScorpionEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CaveFisherEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpyroEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BaryonyxEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CockateilEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GammaMetroidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.KyuubiEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AlienEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.AttackSquidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.WaterDragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CephadromeEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.KrakenEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LizardEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.DragonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BeeEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TrooperBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpitBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.StinkBugEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.OstrichEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.GazelleEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.ChipmunkEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CreepingHorrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TerribleTerrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CliffRacerEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.TriffidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.PitchBlackEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LurkingTerrorEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SmallWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MediumWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LargeWormEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CassowaryEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.MolenoidEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SeaMonsterEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SeaViperEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CaterKillerEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.LeonEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.HammerheadEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.RubberDuckyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.NastysaurusEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.PointysaurusEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.BrutalflyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CricketEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.FrogEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.JefferyEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.SpiderDriverEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CrabEgg, 0, 1, 4, 15), new WeightedRandomChestContent(OreSpawnMain.CageEmpty, 0, 3, 10, 20)};
      this.king = new int[]{-1, -1, 24, 3, -1, 24, 5, -1, 17, 12, -1, 16, 15, -1, 15, 14, -1, 15, 6, 3, 5, -1, 14, 6, 4, 3, -1, 14, 5, -1, 14, 5, -1, 12, 9, -1, 11, 11, -1, 8, 17, -1, 5, 23, -1, 3, 27, -1, 2, 29, -1, 1, 31, -1, 0, 33, -1, 13, 6, -1, 12, 9, -1, 11, 3, 1, 2, 1, 4, -1, 10, 3, 2, 2, 3, 2, -1, 10, 2, 4, 2, 3, 2, -1, 9, 2, 5, 2, 4, 6, -1, 9, 2, 5, 2, 6, 4, -1, 8, 2, 6, 1, -1, 8, 2, 5, 2, -1, 8, 2, 5, 2, -1, 8, 2, 5, 2, -1, 15, 2, -1, -1, -1};
      this.queen = new int[]{-1, -1, 24, 3, -1, 24, 5, -1, 17, 12, -1, 16, 15, -1, 15, 14, -1, 15, 6, 3, 5, -1, 14, 6, 4, 3, -1, 14, 5, -1, 14, 5, -1, 12, 9, -1, 11, 11, -1, 8, 17, -1, 5, 23, -1, 3, 27, -1, 2, 29, -1, 1, 31, -1, 0, 33, -1, 13, 6, -1, 12, 9, -1, 11, 3, 1, 2, 1, 4, -1, 10, 3, 2, 2, 3, 2, -1, 10, 2, 4, 2, 3, 2, -1, 9, 2, 5, 2, 4, 6, -1, 9, 2, 5, 2, 6, 4, -1, 8, 2, 6, 1, -1, 8, 2, 5, 2, -1, 8, 2, 5, 2, -1, 8, 2, 5, 2, -1, 15, 2, -1, -1, -1};
      this.blkcolors = new int[]{14, 1, 4, 5, 3, 11, 10, 6};
   }

   private void setThisBlock(World world, int cposx, int cposy, int cposz) {
      if (world.field_73012_v.nextInt(2) == 1) {
         this.FastSetBlock(world, cposx, cposy, cposz, Blocks.field_150341_Y);
      } else {
         this.FastSetBlock(world, cposx, cposy, cposz, Blocks.field_150347_e);
      }

   }

   private TileEntityChest getChestTileEntity(World world, int cposx, int cposy, int cposz) {
      TileEntityChest chest = null;
      TileEntity t = null;
      t = world.func_147438_o(cposx, cposy, cposz);
      if (t != null && t instanceof TileEntityChest) {
         chest = (TileEntityChest)t;
         return chest;
      } else {
         return null;
      }
   }

   private TileEntityMobSpawner getSpawnerTileEntity(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner chest = null;
      TileEntity t = null;
      t = world.func_147438_o(cposx, cposy, cposz);
      if (t != null && t instanceof TileEntityMobSpawner) {
         chest = (TileEntityMobSpawner)t;
         return chest;
      } else {
         return null;
      }
   }

   public void makeDungeon(World world, int cposx, int cposy, int cposz) {
      int width = 12;
      int height = 6;

      for(int i = 0; i < width; ++i) {
         for(int j = 0; j < height; ++j) {
            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }
      }

      for(int var12 = 0; var12 < width; ++var12) {
         int j = 0;

         for(int k = 0; k < width; ++k) {
            this.FastSetBlock(world, cposx + var12, cposy + j, cposz + k, Blocks.field_150341_Y);
         }
      }

      for(int var13 = 0; var13 < width; ++var13) {
         int j = height - 1;

         for(int k = 0; k < width; ++k) {
            this.setThisBlock(world, cposx + var13, cposy + j, cposz + k);
         }
      }

      for(int var14 = 0; var14 < width; ++var14) {
         for(int j = 0; j < height; ++j) {
            int k = 0;
            this.setThisBlock(world, cposx + var14, cposy + j, cposz + k);
            k = width - 1;
            this.setThisBlock(world, cposx + var14, cposy + j, cposz + k);
         }
      }

      for(int k = 0; k < width; ++k) {
         for(int j = 0; j < height; ++j) {
            int var15 = 0;
            this.setThisBlock(world, cposx + var15, cposy + j, cposz + k);
            var15 = width - 1;
            this.setThisBlock(world, cposx + var15, cposy + j, cposz + k);
         }
      }

      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
      TileEntityMobSpawner tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 1, cposz + width / 2);
      if (tileentitymobspawner != null) {
         int t = world.field_73012_v.nextInt(12);
         if (t == 0) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         if (t == 1) {
            tileentitymobspawner.func_145881_a().func_98272_a("Alien");
         }

         if (t == 2) {
            tileentitymobspawner.func_145881_a().func_98272_a("Cryolophosaurus");
         }

         if (t == 3) {
            tileentitymobspawner.func_145881_a().func_98272_a("WTF?");
         }

         if (t == 4) {
            tileentitymobspawner.func_145881_a().func_98272_a("Kyuubi");
         }

         if (t == 5) {
            tileentitymobspawner.func_145881_a().func_98272_a("Bee");
         }

         if (t == 6) {
            tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
         }

         if (t == 7) {
            tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
         }

         if (t == 8) {
            tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
         }

         if (t == 9) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
         }

         if (t == 10) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         if (t == 11) {
            tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
         }
      }

      TileEntityChest chest = null;
      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + 1, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, this.chestContentsList, chest, 5 + world.field_73012_v.nextInt(7));
      }

   }

   public void FastSetBlock(World world, int ix, int iy, int iz, Block id) {
      OreSpawnMain.setBlockFast(world, ix, iy, iz, id, 0, 2);
   }

   public void makeEnormousCastle(World world, int cposx, int cposy, int cposz) {
      int width = 28;
      int height = 16;
      int platformwidth = 11;
      int level = 0;
      if (!world.field_72995_K) {
         level = 1 + world.field_73012_v.nextInt(6);
         if (level <= 3 && world.field_73012_v.nextInt(3) != 1) {
            level += 3;
         }

         for(int i = -20; i < width + 4; ++i) {
            for(int j = 1; j < height + 10; ++j) {
               for(int k = -4; k < width + 4; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         for(int var15 = 0; var15 < width; ++var15) {
            int j = 0;

            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var15, cposy + j, cposz + k, Blocks.field_150348_b);
            }
         }

         for(int var16 = 0; var16 < width; ++var16) {
            int j = height;

            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var16, cposy + j, cposz + k, Blocks.field_150357_h);
            }
         }

         for(int var17 = 0; var17 < width; ++var17) {
            for(int j = 1; j < height; ++j) {
               int k = 0;
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150411_aY);
               k = width - 1;
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150411_aY);
            }
         }

         for(int k = 0; k < width; ++k) {
            for(int j = 1; j < height; ++j) {
               int var18 = 0;
               this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150411_aY);
               var18 = width - 1;
               this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150411_aY);
            }
         }

         world.func_147449_b(cposx + 1, cposy + 1, cposz + 1, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + 1, cposy + 1, cposz + width - 2, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + width - 2, cposy + 1, cposz + 1, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + width - 2, cposy + 1, cposz + width - 2, OreSpawnMain.ExtremeTorch);

         for(int var20 = -4; var20 < width + 4; ++var20) {
            for(int var46 = -4; var46 < width + 4; ++var46) {
               if (var20 < 0 || var46 < 0 || var20 >= width || var46 >= width) {
                  this.FastSetBlock(world, cposx + var20, cposy, cposz + var46, Blocks.field_150348_b);
               }

               if (var20 == -4 || var46 == -4 || var20 == width + 3 || var46 == width + 3) {
                  this.FastSetBlock(world, cposx + var20, cposy + 1, cposz + var46, Blocks.field_150386_bk);
               }
            }
         }

         TileEntityMobSpawner tileentitymobspawner = null;

         for(int j = 0; j < 4; ++j) {
            world.func_147465_d(cposx - 3, cposy + 1 + j, cposz - 3, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + 1 + j, cposz - 3);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
            }

            world.func_147465_d(cposx - 3, cposy + 1 + j, cposz + width + 2, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + 1 + j, cposz + width + 2);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
            }

            world.func_147465_d(cposx + width + 2, cposy + 1 + j, cposz - 3, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + 2, cposy + 1 + j, cposz - 3);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
            }

            world.func_147465_d(cposx + width + 2, cposy + 1 + j, cposz + width + 2, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + 2, cposy + 1 + j, cposz + width + 2);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
            }
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         world.func_147465_d(cposx + width / 2, cposy + 4, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 4, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         this.buildLevel(world, cposx + 1, cposy + height, cposz + 1, width - 2, 10, 4, "Cloud Shark", 1, -1, 5, 1, level);
         int var31 = height + 10;
         if (level >= 2) {
            this.buildLevel(world, cposx + 1, cposy + var31, cposz + 1, width - 2, 10, 4, "Lurking Terror", 0, 0, 4, 2, level);
         }

         var31 += 10;
         if (level >= 3) {
            this.buildLevel(world, cposx + 2, cposy + var31, cposz + 2, width - 4, 9, 4, "Rotator", 1, 1, 4, 3, level);
         }

         var31 += 9;
         if (level >= 4) {
            this.buildLevel(world, cposx + 2, cposy + var31, cposz + 2, width - 4, 9, 3, "Bee", 0, 0, 4, 4, level);
         }

         var31 += 9;
         if (level >= 5) {
            this.buildLevel(world, cposx + 3, cposy + var31, cposz + 3, width - 6, 8, 3, "Mantis", 1, 1, 4, 5, level);
         }

         var31 += 8;
         if (level >= 6) {
            this.buildLevel(world, cposx + 3, cposy + var31, cposz + 3, width - 6, 16, 3, "Mothra", 0, 0, 3, 6, level);
         }

         var31 += 16;

         for(int var21 = 0; var21 < platformwidth; ++var21) {
            var31 = height;

            for(int var47 = -(platformwidth / 2); var47 <= platformwidth / 2; ++var47) {
               this.FastSetBlock(world, cposx + var21 - 20, cposy + var31, cposz + var47 + width / 2, Blocks.field_150371_ca);
               if ((var21 == 0 || var21 == platformwidth - 1 || var47 == -(platformwidth / 2) || var47 == platformwidth / 2) && (var21 != 0 || var47 < -1 || var47 > 1)) {
                  this.FastSetBlock(world, cposx + var21 - 20, cposy + var31 + 1, cposz + var47 + width / 2, Blocks.field_150386_bk);
               }
            }
         }

         for(int var22 = -10; var22 <= -3; ++var22) {
            var31 = height;

            for(int var48 = -2; var48 < 3; ++var48) {
               if (var22 != -3 && var22 != -10) {
                  this.FastSetBlock(world, cposx + var22, cposy + var31, cposz + var48 + width / 2, Blocks.field_150371_ca);
                  if (var48 == -2 || var48 == 2) {
                     this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150386_bk);
                  }
               } else if (var48 != -2 && var48 != 2) {
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150350_a);
               } else {
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150424_aL);
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 2, cposz + var48 + width / 2, Blocks.field_150424_aL);
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 3, cposz + var48 + width / 2, Blocks.field_150480_ab);
               }
            }
         }

         int var23 = -21;

         for(int var39 = height; var39 >= 0; --var39) {
            for(int var49 = -2; var49 < 3; ++var49) {
               for(int t = 0; t < 6; ++t) {
                  this.FastSetBlock(world, cposx + var23, cposy + var39 + t + 1, cposz + var49 + width / 2, Blocks.field_150350_a);
               }

               if (var39 == 0) {
                  if (var49 != -2 && var49 != 2) {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150424_aL);
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 2, cposz + var49 + width / 2, Blocks.field_150424_aL);
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 3, cposz + var49 + width / 2, Blocks.field_150480_ab);
                  }
               } else {
                  this.FastSetBlock(world, cposx + var23, cposy + var39, cposz + var49 + width / 2, Blocks.field_150371_ca);
                  if (var49 == -2 || var49 == 2) {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150386_bk);
                  }
               }
            }

            --var23;
         }

         if (level >= 6) {
            int span = width * 3;

            for(int tries = 0; tries < 100; ++tries) {
               var31 = -1;
               var23 = world.field_73012_v.nextInt(span);
               int var50 = world.field_73012_v.nextInt(span);
               if (var23 < span / 4 || var23 > span * 3 / 4 || var50 < span / 4 || var50 > span * 3 / 4) {
                  var23 -= span / 2;
                  var50 -= span / 2;
                  world.func_147465_d(cposx + var23 + width / 2, cposy + var31, cposz + var50 + width / 2, Blocks.field_150474_ac, 0, 2);
                  tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var23 + width / 2, cposy + var31, cposz + var50 + width / 2);
                  if (tileentitymobspawner != null) {
                     tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
                  }
               }
            }
         }

      }
   }

   public void buildLevel(World world, int cposx, int cposy, int cposz, int width, int height, int pw, String critter, int stepside, int stepoff, int holelen, int decor, int level) {
      for(int i = -pw; i < width + pw; ++i) {
         for(int j = 1; j < height; ++j) {
            for(int k = -pw; k < width + pw; ++k) {
               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }
      }

      for(int var19 = 0; var19 < width; ++var19) {
         int j = 0;

         for(int k = 0; k < width; ++k) {
            this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int var20 = 0; var20 < width; ++var20) {
         int j = height;

         for(int k = 0; k < width; ++k) {
            this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int var21 = 0; var21 < width; ++var21) {
         for(int j = 1; j < height; ++j) {
            int k = 0;
            this.FastSetBlock(world, cposx + var21, cposy + j, cposz + k, Blocks.field_150357_h);
            k = width - 1;
            this.FastSetBlock(world, cposx + var21, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int k = 0; k < width; ++k) {
         for(int j = 1; j < height; ++j) {
            Block blk = Blocks.field_150357_h;
            if (k == 0 || k == width - 1) {
               blk = Blocks.field_150340_R;
            }

            int var22 = 0;
            this.FastSetBlock(world, cposx + var22, cposy + j, cposz + k, blk);
            var22 = width - 1;
            this.FastSetBlock(world, cposx + var22, cposy + j, cposz + k, blk);
         }
      }

      for(int var24 = -pw; var24 < width + pw; ++var24) {
         for(int var40 = -pw; var40 < width + pw; ++var40) {
            if (var24 < 0 || var40 < 0 || var24 >= width || var40 >= width) {
               this.FastSetBlock(world, cposx + var24, cposy, cposz + var40, Blocks.field_150348_b);
            }

            if (var24 == -pw || var40 == -pw || var24 == width + (pw - 1) || var40 == width + (pw - 1)) {
               this.FastSetBlock(world, cposx + var24, cposy + 1, cposz + var40, Blocks.field_150386_bk);
            }
         }
      }

      int var25 = -(height / 2);
      var25 += width / 2;

      for(int j = 1; j < height; ++j) {
         if (stepside != 0) {
            int var41 = -1;
            this.FastSetBlock(world, cposx + var25, cposy + j, cposz + var41, Blocks.field_150348_b);
         } else {
            this.FastSetBlock(world, cposx + var25, cposy + j, cposz + width, Blocks.field_150348_b);
         }

         ++var25;
      }

      if (stepoff >= 0) {
         int var43;
         if (stepside == 0) {
            var43 = -1;
            var43 -= stepoff;
         } else {
            var43 = width + stepoff;
         }

         var25 = width / 2;
         int var33 = 0;

         for(int l = 0; l < holelen; ++l) {
            this.FastSetBlock(world, cposx + var25 + l, cposy + var33, cposz + var43, Blocks.field_150350_a);
         }
      }

      TileEntityMobSpawner tileentitymobspawner = null;

      for(int var34 = 0; var34 < 4; ++var34) {
         world.func_147465_d(cposx - (pw - 1), cposy + var34 + 1, cposz - (pw - 1), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - (pw - 1), cposy + var34 + 1, cposz - (pw - 1));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx - (pw - 1), cposy + var34 + 1, cposz + width + (pw - 2), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - (pw - 1), cposy + var34 + 1, cposz + width + (pw - 2));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width + (pw - 2), cposy + var34 + 1, cposz - (pw - 1), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + (pw - 2), cposy + var34 + 1, cposz - (pw - 1));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width + (pw - 2), cposy + var34 + 1, cposz + width + (pw - 2), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + (pw - 2), cposy + var34 + 1, cposz + width + (pw - 2));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }
      }

      this.addLevelDecorations(world, cposx, cposy, cposz, width, height, decor, level);
   }

   public void addLevelDecorations(World world, int cposx, int cposy, int cposz, int width, int height, int decor, int difficulty) {
      TileEntityMobSpawner tileentitymobspawner = null;
      int reward = 1;
      String critter = "Alosaurus";
      if (decor == 6) {
         this.FastSetBlock(world, cposx, cposy + height, cposz, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx, cposy + height + 1, cposz, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx, cposy + height, cposz + width - 1, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx, cposy + height + 1, cposz + width - 1, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width - 1, cposy + height, cposz, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx + width - 1, cposy + height + 1, cposz, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width - 1, cposy + height, cposz + width - 1, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx + width - 1, cposy + height + 1, cposz + width - 1, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width / 2, cposy + height, cposz + width / 2, Blocks.field_150350_a);
         world.func_147465_d(cposx + width / 2 - 1, cposy + height + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 1, cposy + height + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2 + 1, cposy + height + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 1, cposy + height + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2, cposy + height + 2, cposz + width / 2 - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + height + 2, cposz + width / 2 - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2, cposy + height + 2, cposz + width / 2 + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + height + 2, cposz + width / 2 + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         for(int i = 1; i < width - 1; ++i) {
            for(int j = 1; j < 5; ++j) {
               for(int k = 1; k < width - 1; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150346_d);
               }
            }
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         world.func_147465_d(cposx + width / 2, cposy + 4, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 4, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         for(int j = 0; j < 10; ++j) {
            this.FastSetBlock(world, cposx + 1, cposy + j, cposz + 1, Blocks.field_150350_a);
         }

         this.fill_chests(world, cposx, cposy + 4, cposz, width, height, decor, reward);
      }

      if (decor == 5) {
         if (difficulty == 5) {
            critter = "Alosaurus";
            reward = 1;
         }

         if (difficulty == 6) {
            critter = "T. Rex";
            reward = 2;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width - 2, cposy, cposz + width - 2, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 4) {
         if (difficulty == 4) {
            critter = "Alosaurus";
            reward = 1;
         }

         if (difficulty == 5) {
            critter = "T. Rex";
            reward = 2;
         }

         if (difficulty == 6) {
            critter = "Basilisk";
            reward = 3;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + 1, cposy, cposz + 1, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + width - 2, cposy + height, cposz + width - 2, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 3) {
         if (difficulty == 3) {
            critter = "Alosaurus";
            reward = 1;
         }

         if (difficulty == 4) {
            critter = "T. Rex";
            reward = 2;
         }

         if (difficulty == 5) {
            critter = "Basilisk";
            reward = 3;
         }

         if (difficulty == 6) {
            critter = "Hercules Beetle";
            reward = 4;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width - 2, cposy, cposz + width - 2, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 2) {
         if (difficulty == 2) {
            critter = "Alosaurus";
            reward = 1;
         }

         if (difficulty == 3) {
            critter = "T. Rex";
            reward = 2;
         }

         if (difficulty == 4) {
            critter = "Basilisk";
            reward = 3;
         }

         if (difficulty == 5) {
            critter = "Hercules Beetle";
            reward = 4;
         }

         if (difficulty == 6) {
            critter = "Jumpy Bug";
            reward = 5;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + 1, cposy, cposz + 1, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + width - 2, cposy + height, cposz + width - 2, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 1) {
         if (difficulty == 1) {
            critter = "Alosaurus";
         }

         if (difficulty == 2) {
            critter = "T. Rex";
         }

         if (difficulty == 3) {
            critter = "Basilisk";
         }

         if (difficulty == 4) {
            critter = "Hercules Beetle";
         }

         if (difficulty == 5) {
            critter = "Jumpy Bug";
         }

         if (difficulty == 6) {
            critter = "Hammerhead";
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width / 2 - 1, cposy + 1, cposz + width / 2 - 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 + 1, cposy + 1, cposz + width / 2 + 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 + 1, cposy + 1, cposz + width / 2 - 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 - 1, cposy + 1, cposz + width / 2 + 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, difficulty);
      }

   }

   private void fill_chests(World world, int cposx, int cposy, int cposz, int width, int height, int decor, int reward) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.level1ContentsList;
      if (reward == 2) {
         chestContents = this.level2ContentsList;
      }

      if (reward == 3) {
         chestContents = this.level3ContentsList;
      }

      if (reward == 4) {
         chestContents = this.level4ContentsList;
      }

      if (reward == 5) {
         chestContents = this.level5ContentsList;
      }

      world.func_147465_d(cposx + 1, cposy + 1, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + 1, cposy + 1, cposz + width / 2, 5, 3);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + 1, cposz + width / 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.ThePrinceEgg, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width - 2, cposy + 1, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width - 2, cposy + 1, cposz + width / 2, 4, 3);
      chest = this.getChestTileEntity(world, cposx + width - 2, cposy + 1, cposz + width / 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.RoyalHelmet, 1, 0));
            chest.func_70299_a(2, new ItemStack(OreSpawnMain.RoyalBody, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + 1, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + 1, cposz + 1, 3, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + 1, cposz + 1);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.RoyalLegs, 1, 0));
            chest.func_70299_a(2, new ItemStack(OreSpawnMain.RoyalBoots, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + width - 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + 1, cposz + width - 2, 2, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + 1, cposz + width - 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.MyRoyal, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

   }

   public void makeRotatorStation(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      world.func_147465_d(cposx, cposy + 4, cposz, OreSpawnMain.CrystalStone, 0, 2);
      world.func_147465_d(cposx, cposy + 5, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 5, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx, cposy + 6, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 6, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx, cposy + 7, cposz, OreSpawnMain.CrystalStone, 0, 2);
      world.func_147465_d(cposx, cposy + 8, cposz, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx, cposy + 8, cposz, 2, 3);
      chest = this.getChestTileEntity(world, cposx, cposy + 8, cposz);
      if (chest != null) {
         chest.func_70299_a(1, new ItemStack(OreSpawnMain.RotatorEgg, 1 + world.field_73012_v.nextInt(5), 0));
         chest.func_70299_a(2, new ItemStack(OreSpawnMain.CrystalCoal, 4 + world.field_73012_v.nextInt(16), 0));
         chest.func_70299_a(3, new ItemStack(OreSpawnMain.CrystalCoal, 4 + world.field_73012_v.nextInt(16), 0));
      }

   }

   public void makeBeeHive(World world, int cposx, int cposy, int cposz) {
      int width = 10;
      int height = 30;
      if (!world.field_72995_K) {
         for(int i = 0; i < width; ++i) {
            for(int j = 0; j < 5; ++j) {
               for(int k = 0; k < width; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy - j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         for(int var12 = 0; var12 < width; ++var12) {
            int j = height;

            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var12, cposy - j, cposz + k, Blocks.field_150365_q);
            }
         }

         Block blk = Blocks.field_150365_q;

         for(int var13 = 0; var13 < width; ++var13) {
            for(int k = 0; k < width; ++k) {
               for(int j = 1; j < height; ++j) {
                  if (k != 0 && var13 != 0 && k != width - 1 && var13 != width - 1) {
                     this.FastSetBlock(world, cposx + var13, cposy - j, cposz + k, Blocks.field_150350_a);
                  } else {
                     blk = Blocks.field_150365_q;
                     if ((j & 1) == 1) {
                        blk = Blocks.field_150352_o;
                     }

                     this.FastSetBlock(world, cposx + var13, cposy - j, cposz + k, blk);
                  }
               }
            }
         }

         TileEntityMobSpawner tileentitymobspawner = null;

         for(int j = 0; j < 4; ++j) {
            world.func_147465_d(cposx + width / 2, cposy - 2 - j * (height / 4), cposz + width / 2, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy - 2 - j * (height / 4), cposz + width / 2);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Bee");
            }
         }

         this.fill_beehive_chests(world, cposx, cposy, cposz, width, height);
      }
   }

   private void fill_beehive_chests(World world, int cposx, int cposy, int cposz, int width, int height) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.beeContentsList;

      for(int j = 2; j < height - 1; j += 2) {
         world.func_147465_d(cposx + 1, cposy - j, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
         world.func_72921_c(cposx + 1, cposy - j, cposz + width / 2, 5, 3);
         chest = this.getChestTileEntity(world, cposx + 1, cposy - j, cposz + width / 2);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 1 + world.field_73012_v.nextInt(5));
         }

         world.func_147465_d(cposx + width - 2, cposy - j, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
         world.func_72921_c(cposx + width - 2, cposy - j, cposz + width / 2, 4, 3);
         chest = this.getChestTileEntity(world, cposx + width - 2, cposy - j, cposz + width / 2);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 1 + world.field_73012_v.nextInt(5));
         }

         world.func_147465_d(cposx + width / 2, cposy - j, cposz + 1, Blocks.field_150486_ae, 0, 2);
         world.func_72921_c(cposx + width / 2, cposy - j, cposz + 1, 3, 3);
         chest = this.getChestTileEntity(world, cposx + width / 2, cposy - j, cposz + 1);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 1 + world.field_73012_v.nextInt(5));
         }

         world.func_147465_d(cposx + width / 2, cposy - j, cposz + width - 2, Blocks.field_150486_ae, 0, 2);
         world.func_72921_c(cposx + width / 2, cposy - j, cposz + width - 2, 2, 3);
         chest = this.getChestTileEntity(world, cposx + width / 2, cposy - j, cposz + width - 2);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 1 + world.field_73012_v.nextInt(5));
         }
      }

   }

   public void makeHauntedHouse(World world, int cposx, int cposy, int cposz) {
      int deltax = 0;
      int deltaz = 0;
      int bid = 0;
      int dirx = 0;
      int dirz = 0;
      int stuffdir = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      int length = 3;
      int width = 3;
      int height = 3;
      deltax = 1;
      stuffdir = 2;
      int x = cposx;
      int z = cposz;
      int y = cposy;
      if (!world.field_72995_K) {
         for(int i = -width; i <= width; ++i) {
            for(int j = -length; j <= length; ++j) {
               for(int k = 0; k <= height + 1; ++k) {
                  if (k == height + 1) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150344_f);
                  } else if (k == 0) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150347_e);
                  } else if (i != width && j != length && i != -width && j != -length) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                  } else if (k == height) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150359_w);
                  } else if ((k == 1 || k == 2) && i == deltax * width && j == deltaz * length) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                  } else {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150344_f);
                  }
               }
            }
         }

         int var23 = 2;
         int k = 1;
         int j = length - 1;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, Blocks.field_150460_al);
         world.func_72921_c(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, stuffdir, 3);
         var23 = 1;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, Blocks.field_150462_ai);
         var23 = 0;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, Blocks.field_150486_ae);
         world.func_72921_c(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, stuffdir, 3);
         TileEntityChest chest = this.getChestTileEntity(world, x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax);
         if (chest != null) {
            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(0, new ItemStack(Items.field_151111_aL));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(1, new ItemStack(Items.field_151148_bJ));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(2, new ItemStack(Items.field_151157_am, 8));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(3, new ItemStack(Item.func_150898_a(Blocks.field_150478_aa), 32));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(4, new ItemStack(Items.field_151044_h, 16));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(5, new ItemStack(Items.field_151104_aV));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(6, new ItemStack(Items.field_151104_aV));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(7, new ItemStack(Items.field_151135_aq));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(8, new ItemStack(Items.field_151035_b));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(9, new ItemStack(Items.field_151040_l));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(10, new ItemStack(Items.field_151036_c));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(11, new ItemStack(Items.field_151133_ar));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(12, new ItemStack(OreSpawnMain.MyOreSaltBlock, 4));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(13, new ItemStack(Blocks.field_150486_ae));
            }
         }

         world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 1, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Ghost");
         }

         world.func_147465_d(cposx, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Ghost Pumpkin Skelly");
         }

      }
   }

   public void makeMantisHive(World world, int cposx, int cposy, int cposz) {
      int width = 13;
      TileEntityMobSpawner tileentitymobspawner = null;
      if (!world.field_72995_K) {
         for(int i = 0; i < width; ++i) {
            for(int j = 0; j < 20; ++j) {
               for(int k = 0; k < width; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         int yoff = 0;
         int zoff = 0;

         int xoff;
         for(xoff = 0; width > 0; width -= 2) {
            for(int var14 = 0; var14 < width; ++var14) {
               for(int k = 0; k < width; ++k) {
                  if (k != 0 && k != width - 1 && var14 != 0 && var14 != width - 1) {
                     this.FastSetBlock(world, cposx + var14 + xoff, cposy - yoff, cposz + k + zoff, Blocks.field_150350_a);
                  } else {
                     Block blk = Blocks.field_150352_o;
                     if ((yoff & 1) != 0) {
                        blk = Blocks.field_150412_bA;
                     }

                     this.FastSetBlock(world, cposx + var14 + xoff, cposy - yoff, cposz + k + zoff, blk);
                  }
               }
            }

            if (width <= 11 && width >= 7) {
               this.fill_mantishive_chests(world, cposx + xoff, cposy - yoff, cposz + zoff, width, 0);
            }

            ++xoff;
            ++zoff;
            ++yoff;
         }

         --xoff;
         --zoff;
         --yoff;

         for(int j = 4; j < 7; ++j) {
            world.func_147465_d(cposx + xoff, cposy + j - yoff, cposz + yoff, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff, cposy + j - yoff, cposz + yoff);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Mantis");
            }
         }

      }
   }

   private void fill_mantishive_chests(World world, int cposx, int cposy, int cposz, int width, int height) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.mantisContentsList;
      world.func_147465_d(cposx + 1, cposy + height, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + 1, cposy + height, cposz + width / 2, 5, 3);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + height, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width - 2, cposy + height, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width - 2, cposy + height, cposz + width / 2, 4, 3);
      chest = this.getChestTileEntity(world, cposx + width - 2, cposy + height, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width / 2, cposy + height, cposz + 1, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + height, cposz + 1, 3, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + height, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width / 2, cposy + height, cposz + width - 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + height, cposz + width - 2, 2, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + height, cposz + width - 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

   }

   public void makeKyuubiDungeon(World world, int cposx, int cposy, int cposz) {
      int width = 5;
      int height = 5;
      int depth = 20;
      int length = 12;
      int rwidth = 30;
      int rheight = 18;
      int rlength = 20;
      if (!world.field_72995_K) {
         for(int i = 0; i < width; ++i) {
            for(int j = 0; j < 5; ++j) {
               for(int k = 0; k < width; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy - j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         int j = height;

         for(int var19 = 0; var19 < width; ++var19) {
            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, Blocks.field_150322_A);
            }
         }

         this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2, Blocks.field_150350_a);
         Block blk = Blocks.field_150322_A;

         for(int var20 = 0; var20 < width; ++var20) {
            for(int k = 0; k < width; ++k) {
               for(int var27 = 0; var27 < height; ++var27) {
                  if (k != 0 && k != width - 1 && var20 != 0 && var20 != width - 1) {
                     this.FastSetBlock(world, cposx + var20, cposy + var27, cposz + k, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var20, cposy + var27, cposz + k, blk);
                  }
               }
            }
         }

         blk = Blocks.field_150348_b;

         for(int var21 = 0; var21 < width; ++var21) {
            for(int k = 0; k < width; ++k) {
               for(int var28 = -1; var28 > -depth; --var28) {
                  if (k != 0 && k != width - 1 && var21 != 0 && var21 != width - 1) {
                     this.FastSetBlock(world, cposx + var21, cposy + var28, cposz + k, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var21, cposy + var28, cposz + k, blk);
                  }
               }
            }
         }

         for(int var22 = 1; var22 < width - 1; ++var22) {
            for(int k = 1; k < width - 1; ++k) {
               for(int var29 = -depth; var29 > -(depth + 2); --var29) {
                  this.FastSetBlock(world, cposx + var22, cposy + var29, cposz + k, Blocks.field_150355_j);
               }
            }
         }

         for(int var23 = 1; var23 < width - 1; ++var23) {
            for(int k = 1; k < width - 1; ++k) {
               j = -(depth + 2);
               this.FastSetBlock(world, cposx + var23, cposy + j, cposz + k, Blocks.field_150348_b);
            }
         }

         int x = cposx + width + length - 2;
         int z = cposz - rwidth / 2;
         int y = cposy - depth;
         blk = Blocks.field_150424_aL;

         for(int var24 = 0; var24 < rlength; ++var24) {
            for(int k = 0; k < rwidth; ++k) {
               for(int var31 = 0; var31 < rheight; ++var31) {
                  if (k != 0 && k != rwidth - 1 && var31 != 0 && var31 != rheight - 1 && var24 != 0 && var24 != rlength - 1) {
                     this.FastSetBlock(world, x + var24, y + var31, z + k, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, x + var24, y + var31, z + k, blk);
                  }
               }
            }
         }

         x = cposx + width - 1;
         z = cposz;
         y = cposy - depth;

         for(int var25 = 0; var25 < length; ++var25) {
            for(int k = 0; k < width; ++k) {
               for(int var32 = 0; var32 < width; ++var32) {
                  if (k != 0 && k != width - 1 && var32 != 0 && var32 != width - 1) {
                     this.FastSetBlock(world, x + var25, y + var32, z + k, Blocks.field_150350_a);
                  } else {
                     blk = Blocks.field_150348_b;
                     if (var32 > 0 && var32 < width - 1) {
                        blk = Blocks.field_150353_l;
                     }

                     this.FastSetBlock(world, x + var25, y + var32, z + k, blk);
                  }
               }
            }
         }

         x = cposx + width + length - 2;
         z = cposz - rwidth / 2;
         y = cposy - depth;
         ++y;
         this.addlavasquare(world, x + 2, y, z + 2);
         this.addlavasquare(world, x + 4, y, z + 6);
         this.addlavasquare(world, x + 12, y, z + 10);
         this.addlavasquare(world, x + 6, y, z + 15);
         this.addlavasquare(world, x + 3, y, z + 22);
         this.addkyuubi(world, x + rlength / 4, y, z + rwidth * 3 / 4 - 3);
         this.addblaze(world, x + rlength * 2 / 3 - 3, y, z + rwidth / 4 - 2);
         this.FastSetBlock(world, x + 7, y, z + 1, Blocks.field_150480_ab);
         this.FastSetBlock(world, x + 5, y, z + 9, Blocks.field_150480_ab);
         this.FastSetBlock(world, x + 2, y, z + 12, Blocks.field_150480_ab);
         this.FastSetBlock(world, x + 16, y, z + 18, Blocks.field_150480_ab);
         this.FastSetBlock(world, x + 2, y, z + 27, Blocks.field_150480_ab);
         this.FastSetBlock(world, x + 18, y, z + 28, Blocks.field_150480_ab);
      }
   }

   private void addlavasquare(World world, int x, int y, int z) {
      this.FastSetBlock(world, x - 1, y, z, Blocks.field_150424_aL);
      this.FastSetBlock(world, x + 1, y, z, Blocks.field_150424_aL);
      this.FastSetBlock(world, x, y, z + 1, Blocks.field_150424_aL);
      this.FastSetBlock(world, x, y, z - 1, Blocks.field_150424_aL);
      this.FastSetBlock(world, x, y, z, Blocks.field_150353_l);
   }

   private void addkyuubi(World world, int x, int y, int z) {
      int width = 9;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      TileEntityMobSpawner tileentitymobspawner = null;
      chestContents = this.kyuubiContentsList;

      for(int i = 0; i < width; ++i) {
         for(int k = 0; k < width; ++k) {
            if (k != 0 && k != width - 1 && i != 0 && i != width - 1) {
               this.FastSetBlock(world, x + i, y, z + k, Blocks.field_150353_l);
            } else {
               this.FastSetBlock(world, x + i, y, z + k, Blocks.field_150385_bj);
            }
         }
      }

      width = 7;

      for(int var13 = 0; var13 < width; ++var13) {
         for(int k = 0; k < width; ++k) {
            if (k != 0 && k != width - 1 && var13 != 0 && var13 != width - 1) {
               this.FastSetBlock(world, x + var13 + 1, y + 1, z + k + 1, Blocks.field_150353_l);
            } else {
               this.FastSetBlock(world, x + var13 + 1, y + 1, z + k + 1, Blocks.field_150385_bj);
            }
         }
      }

      for(int j = 0; j < 3; ++j) {
         world.func_147465_d(x + 4, y + j + 2, z + 4, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, x + 4, y + j + 2, z + 4);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Kyuubi");
         }
      }

      world.func_147465_d(x + 4, y + 5, z + 4, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(x + 4, y + 5, z + 4, 2, 3);
      chest = this.getChestTileEntity(world, x + 4, y + 5, z + 4);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 7 + world.field_73012_v.nextInt(7));
      }

   }

   private void addblaze(World world, int x, int y, int z) {
      int width = 7;
      int height = 4;
      int xx = x;
      int yy = y;
      int zz = z;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      TileEntityMobSpawner tileentitymobspawner = null;
      chestContents = this.blazeContentsList;

      for(int i = 0; i < width; ++i) {
         for(int k = 0; k < width; ++k) {
            for(int j = 0; j < height; ++j) {
               this.FastSetBlock(world, xx + i, yy + j, zz + k, Blocks.field_150343_Z);
            }
         }
      }

      ++xx;
      yy += height;
      ++zz;
      width = 5;
      height = 1;

      for(int var22 = 0; var22 < width; ++var22) {
         for(int k = 0; k < width; ++k) {
            for(int j = 0; j < height; ++j) {
               this.FastSetBlock(world, xx + var22, yy + j, zz + k, Blocks.field_150343_Z);
            }
         }
      }

      ++xx;
      yy += height;
      ++zz;
      width = 3;
      height = 6;

      for(int var23 = 0; var23 < width; ++var23) {
         for(int k = 0; k < width; ++k) {
            for(int j = 0; j < height; ++j) {
               this.FastSetBlock(world, xx + var23, yy + j, zz + k, Blocks.field_150343_Z);
            }
         }
      }

      ++xx;
      yy += height;
      ++zz;
      width = 1;
      height = 5;

      for(int var24 = 0; var24 < width; ++var24) {
         for(int k = 0; k < width; ++k) {
            for(int j = 0; j < height; ++j) {
               this.FastSetBlock(world, xx + var24, yy + j, zz + k, Blocks.field_150343_Z);
            }
         }
      }

      for(int j = 0; j < 2; ++j) {
         world.func_147465_d(xx - 1, yy + height + j - 3, zz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, xx - 1, yy + height + j - 3, zz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Blaze");
         }

         world.func_147465_d(xx + 1, yy + height + j - 3, zz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, xx + 1, yy + height + j - 3, zz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Blaze");
         }

         world.func_147465_d(xx, yy + height + j - 3, zz - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, xx, yy + height + j - 3, zz - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Blaze");
         }

         world.func_147465_d(xx, yy + height + j - 3, zz + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, xx, yy + height + j - 3, zz + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Blaze");
         }
      }

      world.func_147465_d(x, y + 4, z + 3, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(x, y + 4, z + 3, 4, 3);
      chest = this.getChestTileEntity(world, x, y + 4, z + 3);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(x + 3, y + 4, z, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(x + 3, y + 4, z, 2, 3);
      chest = this.getChestTileEntity(world, x + 3, y + 4, z);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(x + 3, y + 4, z + 6, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(x + 3, y + 4, z + 6, 3, 3);
      chest = this.getChestTileEntity(world, x + 3, y + 4, z + 6);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(x + 6, y + 4, z + 3, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(x + 6, y + 4, z + 3, 5, 3);
      chest = this.getChestTileEntity(world, x + 6, y + 4, z + 3);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeSmallBeeHive(World world, int cposx, int cposy, int cposz) {
      int width = 7;
      int height = 21;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      if (!world.field_72995_K) {
         for(int i = -3; i < width + 3; ++i) {
            for(int j = height * 2 / 3; j < height; ++j) {
               for(int k = -3; k < width + 3; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         for(int var14 = 0; var14 < width; ++var14) {
            for(int k = 0; k < width; ++k) {
               int j = height * 2 / 3;
               this.FastSetBlock(world, cposx + var14, cposy + j, cposz + k, Blocks.field_150360_v);
               int blk = world.field_73012_v.nextInt(height / 3);
               blk *= 2;
               blk -= Math.abs(var14 - width / 2);
               blk -= Math.abs(k - width / 2);
               if (blk < 1) {
                  blk = 1;
               }

               if (var14 == width / 2 && k == width / 2) {
                  blk = height * 2 / 3;
               }

               for(int var20 = 0; var20 < blk; ++var20) {
                  this.FastSetBlock(world, cposx + var14, cposy + height * 2 / 3 - var20, cposz + k, Blocks.field_150341_Y);
               }
            }
         }

         int j = height * 2 / 3;

         for(int blk = 0; blk < height / 6; ++blk) {
            ++j;

            for(int var15 = 0; var15 < width; ++var15) {
               for(int k = 0; k < width; ++k) {
                  if (k != 0 && var15 != 0 && k != width - 1 && var15 != width - 1) {
                     this.FastSetBlock(world, cposx + var15, cposy + j, cposz + k, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var15, cposy + j, cposz + k, Blocks.field_150360_v);
                  }
               }
            }

            ++j;

            for(int var16 = -1; var16 < width + 1; ++var16) {
               for(int k = -1; k < width + 1; ++k) {
                  if (k != -1 && var16 != -1 && k != width && var16 != width) {
                     this.FastSetBlock(world, cposx + var16, cposy + j, cposz + k, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var16, cposy + j, cposz + k, Blocks.field_150360_v);
                  }
               }
            }
         }

         ++j;

         for(int var17 = 0; var17 < width; ++var17) {
            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150360_v);
            }
         }

         j = height * 2 / 3 + 1;

         for(int var18 = -1; var18 < 1; ++var18) {
            for(int k = 2; k < 4; ++k) {
               this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150350_a);
               this.FastSetBlock(world, cposx + var18, cposy + j + 1, cposz + k, Blocks.field_150350_a);
               this.FastSetBlock(world, cposx + var18, cposy + j + 2, cposz + k, Blocks.field_150350_a);
            }
         }

         for(int var34 = 0; var34 < 3; ++var34) {
            world.func_147465_d(cposx + 1, cposy + var34 + j, cposz + 1, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + var34 + j, cposz + 1);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Bee");
            }
         }

         chestContents = this.beeContentsList;
         world.func_147465_d(cposx + width / 2, cposy + j, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
         world.func_72921_c(cposx + width / 2, cposy + j, cposz + width / 2, 5, 3);
         chest = this.getChestTileEntity(world, cposx + width / 2, cposy + j, cposz + width / 2);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 7 + world.field_73012_v.nextInt(5));
         }

      }
   }

   public void makeShadowDungeon(World world, int cposx, int cposy, int cposz) {
      int totalwidth = 19;
      TileEntityMobSpawner tileentitymobspawner = null;
      String whichmob = null;
      if (!world.field_72995_K) {
         int yoff = 0;
         int zoff = 0;
         int xoff = 0;

         for(int width = totalwidth; width > 0; width -= 2) {
            for(int i = 0; i < width; ++i) {
               for(int k = 0; k < width; ++k) {
                  if (k != 0 && k != width - 1 && i != 0 && i != width - 1) {
                     this.FastSetBlock(world, cposx + i + xoff, cposy - yoff, cposz + k + zoff, Blocks.field_150350_a);
                  } else {
                     Block blk = Blocks.field_150343_Z;
                     if ((yoff & 1) != 0) {
                        blk = Blocks.field_150357_h;
                     }

                     if (k >= width / 2 - 1 && k <= width / 2 + 1 || i >= width / 2 - 1 && i <= width / 2 + 1) {
                        blk = Blocks.field_150425_aM;
                     }

                     this.FastSetBlock(world, cposx + i + xoff, cposy - yoff, cposz + k + zoff, blk);
                  }
               }
            }

            if (width <= 15 && width >= 9) {
               if ((yoff & 1) != 0) {
                  this.fill_shadow_chests(world, cposx + xoff, cposy - yoff, cposz + zoff, width, 0);
                  whichmob = "Ender Reaper";
               } else {
                  whichmob = "Nightmare";
               }

               world.func_147465_d(cposx + xoff + 1, cposy - yoff, cposz + zoff + 1, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff + 1, cposy - yoff, cposz + zoff + 1);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(whichmob);
               }

               world.func_147465_d(cposx + xoff + width - 2, cposy - yoff, cposz + zoff + 1, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff + width - 2, cposy - yoff, cposz + zoff + 1);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(whichmob);
               }

               world.func_147465_d(cposx + xoff + 1, cposy - yoff, cposz + zoff + width - 2, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff + 1, cposy - yoff, cposz + zoff + width - 2);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(whichmob);
               }

               world.func_147465_d(cposx + xoff + width - 2, cposy - yoff, cposz + zoff + width - 2, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff + width - 2, cposy - yoff, cposz + zoff + width - 2);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(whichmob);
               }
            }

            ++xoff;
            ++zoff;
            ++yoff;
         }

         yoff = 0;
         zoff = 0;
         xoff = 0;

         for(int var18 = totalwidth; var18 > 0; var18 -= 2) {
            for(int i = 0; i < var18; ++i) {
               for(int k = 0; k < var18; ++k) {
                  if (k != 0 && k != var18 - 1 && i != 0 && i != var18 - 1) {
                     this.FastSetBlock(world, cposx + i + xoff, cposy + yoff, cposz + k + zoff, Blocks.field_150350_a);
                  } else {
                     Block blk = Blocks.field_150343_Z;
                     if ((yoff & 1) != 0) {
                        blk = Blocks.field_150357_h;
                     }

                     this.FastSetBlock(world, cposx + i + xoff, cposy + yoff, cposz + k + zoff, blk);
                  }
               }
            }

            ++xoff;
            ++zoff;
            ++yoff;
         }

      }
   }

   private void fill_shadow_chests(World world, int cposx, int cposy, int cposz, int width, int height) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.shadowContentsList;
      world.func_147465_d(cposx + 1, cposy + height, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + 1, cposy + height, cposz + width / 2, 5, 3);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + height, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width - 2, cposy + height, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width - 2, cposy + height, cposz + width / 2, 4, 3);
      chest = this.getChestTileEntity(world, cposx + width - 2, cposy + height, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width / 2, cposy + height, cposz + 1, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + height, cposz + 1, 3, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + height, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

      world.func_147465_d(cposx + width / 2, cposy + height, cposz + width - 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + height, cposz + width - 2, 2, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + height, cposz + width - 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(7));
      }

   }

   public void makeAlienWTFDungeon(World world, int cposx, int cposy, int cposz) {
      int width = 5;
      int height = 5;
      int xwidth = 3;
      int zwidth = 6;
      int depth = 20;
      cposy -= depth - 3;

      for(int i = 0; i < width; ++i) {
         for(int j = 0; j < height; ++j) {
            for(int k = 0; k < width; ++k) {
               if (i != 0 && j != 0 && k != 0 && i != width - 1 && j != height - 1 && k != width - 1) {
                  this.FastSetBlock(world, cposx + i - 2, cposy + j, cposz + k - 2, Blocks.field_150350_a);
               } else {
                  this.FastSetBlock(world, cposx + i - 2, cposy + j, cposz + k - 2, Blocks.field_150369_x);
               }
            }
         }
      }

      int s = 0;
      --cposx;
      --cposz;

      for(int j = 3; j < depth; ++j) {
         for(int var22 = 0; var22 < 4; ++var22) {
            for(int k = 0; k < 4; ++k) {
               Block blk = Blocks.field_150350_a;
               if (var22 == 0 || k == 0 || var22 == 3 || k == 3) {
                  blk = Blocks.field_150369_x;
               }

               OreSpawnMain.setBlockFast(world, cposx + var22, cposy + j, cposz + k, blk, 0, 2);
            }
         }

         switch (s) {
            case 0:
               OreSpawnMain.setBlockFast(world, cposx + 1, cposy + j, cposz + 1, Blocks.field_150348_b, 0, 2);
               break;
            case 1:
               OreSpawnMain.setBlockFast(world, cposx + 2, cposy + j, cposz + 1, Blocks.field_150348_b, 0, 2);
               break;
            case 2:
               OreSpawnMain.setBlockFast(world, cposx + 2, cposy + j, cposz + 2, Blocks.field_150348_b, 0, 2);
               break;
            default:
               OreSpawnMain.setBlockFast(world, cposx + 1, cposy + j, cposz + 2, Blocks.field_150348_b, 0, 2);
         }

         ++s;
         if (s > 3) {
            s = 0;
         }
      }

      ++cposx;
      ++cposz;
      this.makePart(world, cposx, cposy, cposz + 7, 9, 5, 1, 1, 1);

      for(int var23 = 0; var23 < xwidth; ++var23) {
         for(int k = 0; k < zwidth; ++k) {
            for(int var28 = 0; var28 < 4; ++var28) {
               Block blk = Blocks.field_150350_a;
               if (var28 == 0 || var28 == 3) {
                  blk = Blocks.field_150369_x;
               }

               if (var23 == 0 || var23 == xwidth - 1) {
                  blk = Blocks.field_150369_x;
               }

               this.FastSetBlock(world, cposx + var23, cposy + var28, cposz + k + 2, blk);
            }
         }
      }

      this.makePart(world, cposx + 7, cposy, cposz, 11, 6, 1, -1, 2);
      xwidth = 6;
      zwidth = 3;

      for(int var24 = 0; var24 < xwidth; ++var24) {
         for(int k = 0; k < zwidth; ++k) {
            for(int var29 = 0; var29 < 4; ++var29) {
               Block blk = Blocks.field_150350_a;
               if (var29 == 0 || var29 == 3) {
                  blk = Blocks.field_150369_x;
               }

               if (k == 0 || k == zwidth - 1) {
                  blk = Blocks.field_150369_x;
               }

               this.FastSetBlock(world, cposx + var24 + 2, cposy + var29, cposz - k, blk);
            }
         }
      }

      this.makePart(world, cposx - 7, cposy, cposz, 13, 7, -1, 1, 3);
      xwidth = 6;
      zwidth = 3;

      for(int var25 = 0; var25 < xwidth; ++var25) {
         for(int k = 0; k < zwidth; ++k) {
            for(int var30 = 0; var30 < 4; ++var30) {
               Block blk = Blocks.field_150350_a;
               if (var30 == 0 || var30 == 3) {
                  blk = Blocks.field_150369_x;
               }

               if (k == 0 || k == zwidth - 1) {
                  blk = Blocks.field_150369_x;
               }

               this.FastSetBlock(world, cposx - var25 - 2, cposy + var30, cposz + k, blk);
            }
         }
      }

      this.makePart(world, cposx, cposy, cposz - 7, 15, 8, -1, -1, 4);
      xwidth = 3;
      zwidth = 6;

      for(int var26 = 0; var26 < xwidth; ++var26) {
         for(int k = 0; k < zwidth; ++k) {
            for(int var31 = 0; var31 < 4; ++var31) {
               Block blk = Blocks.field_150350_a;
               if (var31 == 0 || var31 == 3) {
                  blk = Blocks.field_150369_x;
               }

               if (var26 == 0 || var26 == xwidth - 1) {
                  blk = Blocks.field_150369_x;
               }

               this.FastSetBlock(world, cposx - var26, cposy + var31, cposz - k - 2, blk);
            }
         }
      }

   }

   private void makePart(World world, int cposx, int cposy, int cposz, int width, int height, int dx, int dz, int difficulty) {
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int i = 0; i < width; ++i) {
         for(int j = 0; j < height; ++j) {
            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + i * dx, cposy + j, cposz + k * dz, Blocks.field_150350_a);
            }
         }
      }

      for(int var17 = 0; var17 < width; ++var17) {
         int j = 0;

         for(int k = 0; k < width; ++k) {
            Block blk = Blocks.field_150371_ca;
            if (var17 == width / 2 || k == width / 2) {
               blk = Blocks.field_150343_Z;
            }

            this.FastSetBlock(world, cposx + var17 * dx, cposy + j, cposz + k * dz, blk);
         }
      }

      for(int var18 = 0; var18 < width; ++var18) {
         int j = height;

         for(int k = 0; k < width; ++k) {
            Block blk = Blocks.field_150343_Z;
            this.FastSetBlock(world, cposx + var18 * dx, cposy + j, cposz + k * dz, blk);
         }
      }

      for(int var19 = 0; var19 < width; ++var19) {
         for(int j = 0; j < height; ++j) {
            Block blk = Blocks.field_150343_Z;
            int k = 0;
            this.FastSetBlock(world, cposx + var19 * dx, cposy + j, cposz + k * dz, blk);
            k = width - 1;
            this.FastSetBlock(world, cposx + var19 * dx, cposy + j, cposz + k * dz, blk);
         }
      }

      for(int k = 0; k < width; ++k) {
         for(int j = 0; j < height; ++j) {
            int var20 = 0;
            this.FastSetBlock(world, cposx + var20 * dx, cposy + j, cposz + k * dz, Blocks.field_150343_Z);
            var20 = width - 1;
            this.FastSetBlock(world, cposx + var20 * dx, cposy + j, cposz + k * dz, Blocks.field_150343_Z);
         }
      }

      for(int j = 0; j < difficulty; ++j) {
         world.func_147465_d(cposx + dx * width / 2, cposy + j + 2, cposz + dz * width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + dx * width / 2, cposy + j + 2, cposz + dz * width / 2);
         if (tileentitymobspawner != null) {
            int t = world.field_73012_v.nextInt(2);
            if (t == 0) {
               tileentitymobspawner.func_145881_a().func_98272_a("Alien");
            }

            if (t == 1) {
               tileentitymobspawner.func_145881_a().func_98272_a("WTF?");
            }
         }

         world.func_147465_d(cposx + dx * width / 2 + dx, cposy + j + 2, cposz + dz * width / 2 + dz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + dx * width / 2 + dx, cposy + j + 2, cposz + dz * width / 2 + dz);
         if (tileentitymobspawner != null) {
            int t = world.field_73012_v.nextInt(2);
            if (t == 0) {
               tileentitymobspawner.func_145881_a().func_98272_a("Alien");
            }

            if (t == 1) {
               tileentitymobspawner.func_145881_a().func_98272_a("WTF?");
            }
         }
      }

      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.AlienWTFContentsList;
      world.func_147465_d(cposx + width * dx / 2, cposy + 1, cposz + dz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + width * dx / 2, cposy + 1, cposz + dz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      if (difficulty > 1) {
         world.func_147465_d(cposx + width * dx / 2, cposy + 1, cposz + (width - 2) * dz, Blocks.field_150486_ae, 0, 2);
         chest = this.getChestTileEntity(world, cposx + width * dx / 2, cposy + 1, cposz + (width - 2) * dz);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
         }
      }

      if (difficulty > 2) {
         world.func_147465_d(cposx + dx, cposy + 1, cposz + width / 2 * dz, Blocks.field_150486_ae, 0, 2);
         chest = this.getChestTileEntity(world, cposx + dx, cposy + 1, cposz + width / 2 * dz);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
         }
      }

      if (difficulty > 3) {
         world.func_147465_d(cposx + (width - 2) * dx, cposy + 1, cposz + width / 2 * dz, Blocks.field_150486_ae, 0, 2);
         chest = this.getChestTileEntity(world, cposx + (width - 2) * dx, cposy + 1, cposz + width / 2 * dz);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
         }
      }

   }

   public void makeEnderKnightDungeon(World world, int cposx, int cposy, int cposz) {
      int height = 6;
      int zwidth = 5;
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int i = 0; i < 4; ++i) {
         for(int k = 0; k < 5; ++k) {
            for(int j = 0; j < 5; ++j) {
               this.FastSetBlock(world, cposx, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }

         ++cposx;
      }

      zwidth = 5;

      for(int k = 0; k < zwidth; ++k) {
         for(int j = 0; j < height; ++j) {
            Block blk = Blocks.field_150343_Z;
            if (k == 2 && j >= 1 && j <= 3) {
               blk = Blocks.field_150350_a;
            }

            this.FastSetBlock(world, cposx, cposy + j, cposz + k, blk);
         }
      }

      ++cposx;
      --cposz;
      zwidth = 7;

      for(int var26 = 0; var26 < zwidth; ++var26) {
         for(int j = 0; j < height; ++j) {
            Block blk = Blocks.field_150350_a;
            if (j == 0 || j == height - 1) {
               blk = Blocks.field_150343_Z;
            }

            if (j == 0 && var26 > 0 && var26 < zwidth - 1) {
               blk = Blocks.field_150377_bs;
            }

            if (var26 == 0 || var26 == zwidth - 1) {
               blk = Blocks.field_150343_Z;
            }

            this.FastSetBlock(world, cposx, cposy + j, cposz + var26, blk);
         }

         if (var26 == 1 || var26 == 2 || var26 == zwidth - 3 || var26 == zwidth - 2) {
            this.makeShelves(world, cposx, cposy + 1, cposz + var26);
         }
      }

      --cposz;

      for(int m = 0; m < 5; ++m) {
         ++cposx;
         zwidth = 9;

         for(int var27 = 0; var27 < zwidth; ++var27) {
            for(int j = 0; j < height; ++j) {
               Block blk = Blocks.field_150350_a;
               if (j == 0 || j == height - 1) {
                  blk = Blocks.field_150343_Z;
               }

               if (j == 0 && var27 > 0 && var27 < zwidth - 1) {
                  blk = Blocks.field_150377_bs;
               }

               if (var27 == 0 || var27 == zwidth - 1) {
                  blk = Blocks.field_150343_Z;
               }

               this.FastSetBlock(world, cposx, cposy + j, cposz + var27, blk);
            }

            if (var27 == 1 || var27 == 2 || var27 == zwidth - 3 || var27 == zwidth - 2) {
               this.makeShelves(world, cposx, cposy + 1, cposz + var27);
            }

            if (m == 2 && var27 == 4) {
               world.func_147465_d(cposx, cposy + 2, cposz + var27, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz + var27);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
               }

               world.func_147465_d(cposx, cposy + 3, cposz + var27, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz + var27);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
               }
            }
         }
      }

      ++cposz;
      ++cposx;
      zwidth = 7;

      for(int var28 = 0; var28 < zwidth; ++var28) {
         for(int j = 0; j < height; ++j) {
            Block blk = Blocks.field_150350_a;
            if (j == 0 || j == height - 1) {
               blk = Blocks.field_150343_Z;
            }

            if (j == 0 && var28 > 0 && var28 < zwidth - 1) {
               blk = Blocks.field_150377_bs;
            }

            if (var28 == 0 || var28 == zwidth - 1) {
               blk = Blocks.field_150343_Z;
            }

            this.FastSetBlock(world, cposx, cposy + j, cposz + var28, blk);
         }

         if (var28 == 1 || var28 == 2 || var28 == zwidth - 3 || var28 == zwidth - 2) {
            this.makeShelves(world, cposx, cposy + 1, cposz + var28);
         }
      }

      ++cposz;
      ++cposx;
      zwidth = 5;

      for(int var29 = 0; var29 < zwidth; ++var29) {
         for(int j = 0; j < height; ++j) {
            Block blk = Blocks.field_150343_Z;
            this.FastSetBlock(world, cposx, cposy + j, cposz + var29, blk);
         }
      }

   }

   private void makeShelves(World world, int cposx, int cposy, int cposz) {
      int i = world.field_73012_v.nextInt(4);
      Block blk = Blocks.field_150350_a;
      if (i == 0) {
         TileEntityChest chest = null;
         WeightedRandomChestContent[] chestContents = null;
         chestContents = this.KnightContentsList;
         world.func_147465_d(cposx, cposy, cposz, Blocks.field_150486_ae, 0, 2);
         chest = this.getChestTileEntity(world, cposx, cposy, cposz);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
         }
      }

      if (i == 1) {
         blk = Blocks.field_150342_X;
         int k = 1 + world.field_73012_v.nextInt(4);

         for(int j = 0; j < k; ++j) {
            this.FastSetBlock(world, cposx, cposy + j, cposz, blk);
         }
      }

      if (i == 2) {
         blk = Blocks.field_150321_G;
         int k = 1 + world.field_73012_v.nextInt(4);

         for(int j = 0; j < k; ++j) {
            this.FastSetBlock(world, cposx, cposy + j, cposz, blk);
         }
      }

   }

   public void makePlayPool(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.SquidContentsList;

      for(int i = 0; i < 4; ++i) {
         world.func_147465_d(cposx + i, cposy + 16, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + i, cposy + 16, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Attack Squid");
         }
      }

      world.func_147465_d(cposx + 1, cposy + 17, cposz, Blocks.field_150486_ae, 0, 2);
      world.func_147465_d(cposx + 2, cposy + 17, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + 17, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      for(int var9 = 0; var9 < 4; ++var9) {
         world.func_147465_d(cposx + var9, cposy + 18, cposz, Blocks.field_150355_j, 0, 3);
      }

      world.func_147465_d(cposx - 1, cposy + 18, cposz, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx + 4, cposy + 18, cposz, Blocks.field_150358_i, 0, 3);
   }

   public void makeWaterDragonLair(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.WaterDragonContentsList;
      float radius = 10.0F;

      for(float currad = 0.0F; currad < radius; currad += 0.33F) {
         for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
            float curx = (float)((double)currad * Math.cos(Math.toRadians((double)curdeg)));
            float curz = (float)((double)currad * Math.sin(Math.toRadians((double)curdeg)));
            Block blk = Blocks.field_150357_h;
            if (currad > 5.0F && currad < 6.0F) {
               blk = Blocks.field_150339_S;
            }

            this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 7, (int)((float)cposz + curz + 0.5F), blk);
         }
      }

      for(int i = 1; i < 10; ++i) {
         this.FastSetBlock(world, (int)((float)(cposx + i) + 0.5F), cposy + 7, (int)((float)cposz + 0.5F), Blocks.field_150339_S);
         this.FastSetBlock(world, (int)((float)(cposx - i) + 0.5F), cposy + 7, (int)((float)cposz + 0.5F), Blocks.field_150339_S);
         this.FastSetBlock(world, (int)((float)cposx + 0.5F), cposy + 7, (int)((float)(cposz + i) + 0.5F), Blocks.field_150339_S);
         this.FastSetBlock(world, (int)((float)cposx + 0.5F), cposy + 7, (int)((float)(cposz - i) + 0.5F), Blocks.field_150339_S);
      }

      this.FastSetBlock(world, (int)((float)cposx + 0.5F), cposy + 7, (int)((float)cposz + 0.5F), Blocks.field_150350_a);
      this.FastSetBlock(world, (int)((float)(cposx + 1) + 0.5F), cposy + 7, (int)((float)cposz + 0.5F), Blocks.field_150426_aN);
      this.FastSetBlock(world, (int)((float)(cposx - 1) + 0.5F), cposy + 7, (int)((float)cposz + 0.5F), Blocks.field_150426_aN);
      this.FastSetBlock(world, (int)((float)cposx + 0.5F), cposy + 7, (int)((float)(cposz + 1) + 0.5F), Blocks.field_150426_aN);
      this.FastSetBlock(world, (int)((float)cposx + 0.5F), cposy + 7, (int)((float)(cposz - 1) + 0.5F), Blocks.field_150426_aN);
      float var24 = 10.0F;

      for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
         float curx = (float)((double)var24 * Math.cos(Math.toRadians((double)curdeg)));
         float curz = (float)((double)var24 * Math.sin(Math.toRadians((double)curdeg)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 1, (int)((float)cposz + curz + 0.5F), Blocks.field_150426_aN);
         Block blk = Blocks.field_150368_y;
         if (world.field_73012_v.nextInt(2) == 0) {
            blk = OreSpawnMain.MyWaterDragonSpawnBlock;
         }

         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 2, (int)((float)cposz + curz + 0.5F), blk);
         blk = Blocks.field_150368_y;
         if (world.field_73012_v.nextInt(2) == 0) {
            blk = OreSpawnMain.MyWaterDragonSpawnBlock;
         }

         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 3, (int)((float)cposz + curz + 0.5F), blk);
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 4, (int)((float)cposz + curz + 0.5F), Blocks.field_150426_aN);
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 5, (int)((float)cposz + curz + 0.5F), Blocks.field_150357_h);
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 6, (int)((float)cposz + curz + 0.5F), Blocks.field_150357_h);
      }

      for(int var18 = -3; var18 <= 3; ++var18) {
         for(int j = -3; j <= 3; ++j) {
            this.FastSetBlock(world, cposx + var18, cposy, cposz + j, Blocks.field_150354_m);
            this.FastSetBlock(world, cposx + var18, cposy - 1, cposz + j, Blocks.field_150348_b);
         }
      }

      for(int var19 = -2; var19 <= 2; ++var19) {
         for(int j = -2; j <= 2; ++j) {
            this.FastSetBlock(world, cposx + var19, cposy + 3, cposz + j, Blocks.field_150362_t);
         }
      }

      this.FastSetBlock(world, cposx, cposy + 4, cposz, Blocks.field_150362_t);
      this.FastSetBlock(world, cposx, cposy + 3, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 2, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 1, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      world.func_147465_d(cposx + 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Water Dragon");
      }

      world.func_147465_d(cposx - 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Water Dragon");
      }

      world.func_147465_d(cposx, cposy + 3, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Water Dragon");
      }

      world.func_147465_d(cposx, cposy + 3, cposz - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Water Dragon");
      }

      world.func_147465_d(cposx, cposy + 1, cposz - 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz - 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeCloudSharkDungeon(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.CloudSharkContentsList;
      this.FastSetBlock(world, cposx, cposy, cposz, Blocks.field_150426_aN);
      this.FastSetBlock(world, cposx, cposy - 1, cposz, Blocks.field_150426_aN);
      world.func_147465_d(cposx + 1, cposy, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx - 1, cposy, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx, cposy, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx, cposy, cposz - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy, cposz - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeLeafMonsterDungeon(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.LeafMonsterContentsList;

      for(int i = -2; i < 6; ++i) {
         for(int k = -3; k < 2; ++k) {
            for(int j = 0; j < 4; ++j) {
               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }
      }

      for(int var21 = 0; var21 < 4; ++var21) {
         for(int k = 0; k < 4; ++k) {
            for(int j = -1; j > -5; --j) {
               Block blk = Blocks.field_150364_r;
               Block bid = world.func_147439_a(cposx + var21, cposy + j, cposz + k);
               if (bid == Blocks.field_150350_a || bid == Blocks.field_150329_H) {
                  this.FastSetBlock(world, cposx + var21, cposy + j, cposz + k, blk);
               }
            }
         }
      }

      for(int var22 = 0; var22 < 4; ++var22) {
         for(int k = 0; k < 4; ++k) {
            for(int j = 0; j < 10; ++j) {
               Block blk = Blocks.field_150364_r;
               if (j < 2 && (k == 0 || k == 1) && (var22 == 1 || var22 == 2)) {
                  blk = Blocks.field_150350_a;
               }

               if (k == 1 && (var22 == 1 || var22 == 2)) {
                  blk = Blocks.field_150350_a;
               }

               if (k != 2 || var22 != 1 && var22 != 2) {
                  this.FastSetBlock(world, cposx + var22, cposy + j, cposz + k, blk);
               }
            }
         }
      }

      for(int var23 = 0; var23 < 4; ++var23) {
         for(int k = 0; k < 4; ++k) {
            for(int j = 0; j < 10; ++j) {
               if (k == 2 && (var23 == 1 || var23 == 2)) {
                  Block blk = Blocks.field_150468_ap;
                  world.func_147465_d(cposx + var23, cposy + j, cposz + k, blk, 2, 3);
               }
            }
         }
      }

      this.FastSetBlock(world, cposx + 1, cposy + 2, cposz - 1, Blocks.field_150362_t);
      this.FastSetBlock(world, cposx + 2, cposy + 2, cposz - 1, Blocks.field_150362_t);

      for(int var24 = -3; var24 < 7; ++var24) {
         for(int k = -3; k < 7; ++k) {
            int j = 9;
            if (var24 < 0 || var24 > 3 || k < 0 || k > 3) {
               Block blk = Blocks.field_150364_r;
               if (var24 == -3 || var24 == 6 || k == -3 || k == 6) {
                  blk = Blocks.field_150362_t;
               }

               this.FastSetBlock(world, cposx + var24, cposy + j, cposz + k, blk);
            }
         }
      }

      for(int var25 = -3; var25 < 7; ++var25) {
         for(int k = -3; k < 7; ++k) {
            for(int j = 10; j < 13; ++j) {
               Block blk = Blocks.field_150350_a;
               if (var25 == -3 || var25 == 6 || k == -3 || k == 6) {
                  blk = Blocks.field_150362_t;
               }

               this.FastSetBlock(world, cposx + var25, cposy + j, cposz + k, blk);
            }
         }
      }

      for(int var26 = -2; var26 < 6; ++var26) {
         for(int k = -2; k < 6; ++k) {
            int j = 13;
            Block blk = Blocks.field_150350_a;
            if (var26 == -2 || var26 == 5 || k == -2 || k == 5) {
               blk = Blocks.field_150364_r;
            }

            if (var26 == -1 || var26 == 4 || k == -1 || k == 4) {
               blk = Blocks.field_150362_t;
            }

            this.FastSetBlock(world, cposx + var26, cposy + j, cposz + k, blk);
         }
      }

      for(int var27 = -1; var27 < 5; ++var27) {
         for(int k = -1; k < 5; ++k) {
            int j = 14;
            Block blk = Blocks.field_150362_t;
            this.FastSetBlock(world, cposx + var27, cposy + j, cposz + k, blk);
         }
      }

      for(int var28 = 0; var28 < 4; ++var28) {
         for(int k = 0; k < 4; ++k) {
            int j = 15;
            Block blk = Blocks.field_150364_r;
            this.FastSetBlock(world, cposx + var28, cposy + j, cposz + k, blk);
         }
      }

      for(int var29 = 1; var29 < 3; ++var29) {
         for(int k = 1; k < 3; ++k) {
            int j = 16;
            Block blk = Blocks.field_150362_t;
            this.FastSetBlock(world, cposx + var29, cposy + j, cposz + k, blk);
         }
      }

      world.func_147465_d(cposx - 2, cposy + 10, cposz - 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 2, cposy + 10, cposz - 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Leaf Monster");
      }

      world.func_147465_d(cposx + 5, cposy + 10, cposz + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 5, cposy + 10, cposz + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Leaf Monster");
      }

      world.func_147465_d(cposx - 2, cposy + 10, cposz + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 2, cposy + 10, cposz + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Leaf Monster");
      }

      world.func_147465_d(cposx + 5, cposy + 10, cposz - 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 5, cposy + 10, cposz - 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Leaf Monster");
      }

      world.func_147465_d(cposx + 1, cposy + 10, cposz + 5, Blocks.field_150486_ae, 0, 2);
      world.func_147465_d(cposx + 2, cposy + 10, cposz + 5, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + 10, cposz + 5);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 12 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeMiniDungeon(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.MiniContentsList;

      for(int i = 0; i < 10; ++i) {
         for(int k = 0; k < 10; ++k) {
            for(int j = 0; j < 7; ++j) {
               Block blk = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == 9 || k == 9) {
                  blk = Blocks.field_150411_aY;
               }

               if (i == 0 && k == 0) {
                  blk = Blocks.field_150347_e;
               }

               if (i == 9 && k == 9) {
                  blk = Blocks.field_150347_e;
               }

               if (i == 0 && k == 9) {
                  blk = Blocks.field_150347_e;
               }

               if (i == 9 && k == 0) {
                  blk = Blocks.field_150347_e;
               }

               if (j == 0) {
                  blk = Blocks.field_150347_e;
               }

               if (j == 6 && (i == 0 || k == 0 || i == 9 || k == 9)) {
                  blk = Blocks.field_150347_e;
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, blk);
            }
         }
      }

      for(int var16 = 1; var16 < 9; ++var16) {
         for(int k = 1; k < 9; ++k) {
            int j = 7;
            Block blk = Blocks.field_150350_a;
            if (var16 == 1 || var16 == 8 || k == 1 || k == 8) {
               blk = Blocks.field_150349_c;
            }

            this.FastSetBlock(world, cposx + var16, cposy + j, cposz + k, blk);
         }
      }

      for(int var17 = 2; var17 < 8; ++var17) {
         for(int k = 2; k < 8; ++k) {
            int j = 8;
            Block blk = Blocks.field_150350_a;
            if (var17 == 2 || var17 == 7 || k == 2 || k == 7) {
               blk = Blocks.field_150349_c;
            }

            this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, blk);
         }
      }

      int var18 = -6;
      int j = 1;
      int k = 3;

      for(int m = 0; m < 6; ++m) {
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150344_f);
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k + 1, Blocks.field_150344_f);
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k + 2, Blocks.field_150344_f);
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k + 3, Blocks.field_150344_f);
         this.FastSetBlock(world, cposx + var18, cposy + j + 1, cposz + k, Blocks.field_150422_aJ);
         this.FastSetBlock(world, cposx + var18, cposy + j + 1, cposz + k + 3, Blocks.field_150422_aJ);
         this.FastSetBlock(world, cposx + var18, cposy + j + 2, cposz + k, Blocks.field_150478_aa);
         this.FastSetBlock(world, cposx + var18, cposy + j + 2, cposz + k + 3, Blocks.field_150478_aa);
         ++var18;
         ++j;
      }

      for(int var19 = 3; var19 < 7; ++var19) {
         for(int var47 = 3; var47 < 7; ++var47) {
            j = 9;
            Block blk = Blocks.field_150350_a;
            if (var19 == 3 || var19 == 6 || var47 == 3 || var47 == 6) {
               world.func_147465_d(cposx + var19, cposy + j, cposz + var47, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var19, cposy + j, cposz + var47);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a("Butterfly");
               }
            }
         }
      }

      k = 0;
      var18 = 0;

      for(j = 7; j < 11; ++j) {
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150347_e);
      }

      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
      }

      k = 9;
      var18 = 9;

      for(j = 7; j < 11; ++j) {
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150347_e);
      }

      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Butterfly");
      }

      var18 = 0;
      k = 9;

      for(j = 7; j < 11; ++j) {
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150347_e);
      }

      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
      }

      var18 = 9;
      k = 0;

      for(j = 7; j < 11; ++j) {
         this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150347_e);
      }

      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Butterfly");
      }

      k = 1;
      var18 = 1;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
      }

      k = 8;
      var18 = 8;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Terrible Terror");
      }

      var18 = 8;
      k = 1;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Butterfly");
      }

      var18 = 1;
      k = 8;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Butterfly");
      }

      var18 = 4;
      k = 4;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
      }

      var18 = 5;
      k = 5;
      j = 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
      }

      world.func_147465_d(cposx + 3, cposy + 1, cposz + 3, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + 3, cposy + 1, cposz + 3);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeGoldFishBowl(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      int j = 1;
      Block blk = Blocks.field_150359_w;

      for(int i = 0; i < 5; ++i) {
         for(int k = 0; k < 5; ++k) {
            this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, blk);
         }
      }

      j = 2;

      for(int var17 = -1; var17 < 6; ++var17) {
         for(int k = -1; k < 6; ++k) {
            Block var11 = Blocks.field_150354_m;
            if (var17 == -1 || k == -1 || var17 == 5 || k == 5) {
               var11 = Blocks.field_150359_w;
            }

            this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, (Block)var11);
         }
      }

      j = 3;

      for(int var18 = -1; var18 < 6; ++var18) {
         for(int k = -1; k < 6; ++k) {
            blk = Blocks.field_150355_j;
            if (var18 == -1 || k == -1 || var18 == 5 || k == 5) {
               blk = Blocks.field_150359_w;
            }

            this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, blk);
         }
      }

      int k = 0;
      int var19 = 0;
      blk = Blocks.field_150426_aN;
      this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, blk);
      k = 4;
      var19 = 4;
      this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, blk);
      k = 4;
      var19 = 0;
      this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, blk);
      k = 0;
      var19 = 4;
      this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, blk);
      j = 4;

      for(int var23 = -1; var23 < 6; ++var23) {
         for(int var39 = -1; var39 < 6; ++var39) {
            blk = Blocks.field_150355_j;
            if (var23 == -1 || var39 == -1 || var23 == 5 || var39 == 5) {
               blk = Blocks.field_150359_w;
            }

            this.FastSetBlock(world, cposx + var23, cposy + j, cposz + var39, blk);
         }
      }

      for(int var30 = 5; var30 < 8; ++var30) {
         for(int var24 = -1; var24 < 6; ++var24) {
            for(int var40 = -1; var40 < 6; ++var40) {
               blk = Blocks.field_150350_a;
               if (var24 == -1 || var40 == -1 || var24 == 5 || var40 == 5) {
                  blk = Blocks.field_150359_w;
               }

               this.FastSetBlock(world, cposx + var24, cposy + var30, cposz + var40, blk);
            }
         }
      }

      j = 8;
      blk = Blocks.field_150359_w;

      for(int var25 = 0; var25 < 5; ++var25) {
         for(int var41 = 0; var41 < 5; ++var41) {
            this.FastSetBlock(world, cposx + var25, cposy + j, cposz + var41, blk);
         }
      }

      var19 = 2;
      k = 2;
      j = 6;
      world.func_147465_d(cposx + var19, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var19, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Gold Fish");
      }

   }

   public void makeEnderReaperGraveyard(World world, int cposx, int cposy, int cposz) {
      int width = 11;
      int length = 13;
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int j = 1; j < 5; ++j) {
         for(int i = 0; i < width; ++i) {
            for(int k = 0; k < length; ++k) {
               if (world.func_147439_a(cposx + i, cposy - j, cposz + k) == Blocks.field_150350_a) {
                  this.FastSetBlock(world, cposx + i, cposy - j, cposz + k, Blocks.field_150377_bs);
               }
            }
         }
      }

      int var20 = 0;
      Block blk = Blocks.field_150377_bs;

      for(int i = 0; i < width; ++i) {
         for(int k = 0; k < length; ++k) {
            this.FastSetBlock(world, cposx + i, cposy + var20, cposz + k, blk);
         }
      }

      for(int var21 = 1; var21 < 5; ++var21) {
         for(int var15 = 0; var15 < width; ++var15) {
            for(int k = 0; k < length; ++k) {
               blk = Blocks.field_150350_a;
               if (var15 == 0 || k == 0 || var15 == width - 1 || k == length - 1) {
                  blk = Blocks.field_150411_aY;
               }

               this.FastSetBlock(world, cposx + var15, cposy + var21, cposz + k, blk);
            }
         }
      }

      int var16 = 1;
      int k = 1;
      var20 = 1;
      world.func_147465_d(cposx + var16, cposy + var20, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var16, cposy + var20, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var16 = width - 2;
      k = length - 2;
      var20 = 1;
      world.func_147465_d(cposx + var16, cposy + var20, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var16, cposy + var20, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var16 = 1;
      k = length - 2;
      var20 = 1;
      world.func_147465_d(cposx + var16, cposy + var20, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var16, cposy + var20, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var16 = width - 2;
      k = 1;
      var20 = 1;
      world.func_147465_d(cposx + var16, cposy + var20, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var16, cposy + var20, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      this.makeAGrave(world, cposx, cposy, cposz, 1, 6);
      this.makeAGrave(world, cposx, cposy, cposz, 3, 4);
      this.makeAGrave(world, cposx, cposy, cposz, 5, 4);
      this.makeAGrave(world, cposx, cposy, cposz, 7, 4);
      this.makeAGrave(world, cposx, cposy, cposz, 3, 8);
      this.makeAGrave(world, cposx, cposy, cposz, 5, 8);
      this.makeAGrave(world, cposx, cposy, cposz, 7, 8);
      this.makeAGrave(world, cposx, cposy, cposz, 9, 6);
   }

   public void makeAGrave(World world, int cposx, int cposy, int cposz, int xoff, int zoff) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.GraveContentsList;
      this.FastSetBlock(world, cposx + xoff, cposy + 1, cposz + zoff - 1, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + xoff, cposy, cposz + zoff + 1, Blocks.field_150343_Z);
      world.func_147465_d(cposx + xoff, cposy, cposz + zoff, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + xoff, cposy, cposz + zoff);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(3));
      }

   }

   public void makeUrchinSpawner(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      int patchy = 3;

      for(int i = 0; i < patchy; ++i) {
         Block bid = OreSpawnMain.CrystalStone;
         if (i == 1) {
            bid = OreSpawnMain.CrystalCrystal;
         }

         if (i == 2) {
            bid = OreSpawnMain.TigersEye;
         }

         float dx = world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat();
         float dz = world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat();
         float dy = 0.5F + world.field_73012_v.nextFloat() / 2.0F;
         int width = world.field_73012_v.nextInt(2);
         int length = 10 + width * 3 + world.field_73012_v.nextInt(5);
         if (i != 0) {
            length /= 2;
         }

         float rx = (float)cposx;
         float ry = (float)cposy;
         float rz = (float)cposz;

         for(int iy = 0; iy <= length; ++iy) {
            for(int ix = 0; ix <= width; ++ix) {
               for(int iz = 0; iz <= width; ++iz) {
                  OreSpawnMain.setBlockFast(world, (int)(rx + (float)ix), (int)ry, (int)(rz + (float)iz), bid, 0, 2);
               }
            }

            ry += dy;
            rx += dx;
            rz += dz;
         }
      }

      world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Crystal Urchin");
      }

      world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Crystal Urchin");
      }

      world.func_147465_d(cposx, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Crystal Urchin");
      }

      world.func_147465_d(cposx, cposy, cposz, Blocks.field_150350_a, 0, 2);
      world.func_147465_d(cposx, cposy - 1, cposz, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx, cposy - 1, cposz, 2, 3);
      chest = this.getChestTileEntity(world, cposx, cposy - 1, cposz);
      if (chest != null) {
         chest.func_70299_a(1, new ItemStack(OreSpawnMain.UrchinEgg, 1 + world.field_73012_v.nextInt(5), 0));
         chest.func_70299_a(2, new ItemStack(OreSpawnMain.CrystalCoal, 4 + world.field_73012_v.nextInt(16), 0));
         chest.func_70299_a(3, new ItemStack(OreSpawnMain.CrystalCoal, 4 + world.field_73012_v.nextInt(16), 0));
      }

   }

   public void makeSpitBugLair(World world, int cposx, int cposy, int cposz) {
      int green = 5;
      int dark_green = 13;
      int width = 9;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.SpitBugContentsList;

      for(int i = 0; i < width; ++i) {
         OreSpawnMain.setBlockFast(world, cposx + i, cposy + width - i + 2, cposz, Blocks.field_150406_ce, dark_green, 2);
         OreSpawnMain.setBlockFast(world, cposx + i, cposy + width - i + 1, cposz, Blocks.field_150406_ce, dark_green, 2);
         OreSpawnMain.setBlockFast(world, cposx + i, cposy + width - i, cposz, Blocks.field_150341_Y, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - i, cposy + width - i + 2, cposz, Blocks.field_150406_ce, dark_green, 2);
         OreSpawnMain.setBlockFast(world, cposx - i, cposy + width - i + 1, cposz, Blocks.field_150406_ce, dark_green, 2);
         OreSpawnMain.setBlockFast(world, cposx - i, cposy + width - i, cposz, Blocks.field_150341_Y, 0, 2);
      }

      OreSpawnMain.setBlockFast(world, cposx, cposy + width + 3, cposz, Blocks.field_150412_bA, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + width + 2, cposz, Blocks.field_150412_bA, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + width + 1, cposz, Blocks.field_150412_bA, 0, 2);
      world.func_147465_d(cposx, cposy + width + 0, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + width + 0, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Spit Bug");
      }

      world.func_147465_d(cposx, cposy + width - 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + width - 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Spit Bug");
      }

      world.func_147465_d(cposx, cposy + width - 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + width - 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Spit Bug");
      }

      int k = 0;

      for(int var15 = 0; var15 < width; ++var15) {
         for(int j = -var15; j <= var15; ++j) {
            OreSpawnMain.setBlockFast(world, cposx - width + var15 + 1, cposy, cposz + j, Blocks.field_150406_ce, green, 2);
            OreSpawnMain.setBlockFast(world, cposx + width - var15 - 1, cposy, cposz + j, Blocks.field_150406_ce, green, 2);
            if (j != -var15 && j != var15) {
               OreSpawnMain.setBlockFast(world, cposx - width + var15 + 1, cposy + 1, cposz + j, Blocks.field_150350_a, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + width - var15 - 1, cposy + 1, cposz + j, Blocks.field_150350_a, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx - width + var15 + 1, cposy + 2, cposz + j, Blocks.field_150350_a, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + width - var15 - 1, cposy + 2, cposz + j, Blocks.field_150350_a, 0, 2);
            } else {
               OreSpawnMain.setBlockFast(world, cposx - width + var15 + 1, cposy + 1, cposz + j, Blocks.field_150406_ce, dark_green, 2);
               OreSpawnMain.setBlockFast(world, cposx + width - var15 - 1, cposy + 1, cposz + j, Blocks.field_150406_ce, dark_green, 2);
               OreSpawnMain.setBlockFast(world, cposx - width + var15 + 1, cposy + 2, cposz + j, Blocks.field_150417_aV, 3, 2);
               OreSpawnMain.setBlockFast(world, cposx + width - var15 - 1, cposy + 2, cposz + j, Blocks.field_150417_aV, 3, 2);
            }
         }
      }

      world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(4));
      }

   }

   public void makeIgloo(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      float currad = 6.0F;

      for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)curdeg)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)curdeg)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 1, (int)((float)cposz + curz + 0.5F), Blocks.field_150433_aE);
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 2, (int)((float)cposz + curz + 0.5F), Blocks.field_150432_aD);
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 3, (int)((float)cposz + curz + 0.5F), Blocks.field_150433_aE);
      }

      currad = 5.0F;

      for(float var15 = 0.0F; var15 < 360.0F; var15 += 5.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)var15)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)var15)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 4, (int)((float)cposz + curz + 0.5F), Blocks.field_150432_aD);
      }

      currad = 4.0F;

      for(float var16 = 0.0F; var16 < 360.0F; var16 += 5.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)var16)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)var16)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 5, (int)((float)cposz + curz + 0.5F), Blocks.field_150433_aE);
      }

      currad = 3.0F;

      for(float var17 = 0.0F; var17 < 360.0F; var17 += 10.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)var17)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)var17)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 5, (int)((float)cposz + curz + 0.5F), Blocks.field_150432_aD);
      }

      currad = 2.0F;

      for(float var18 = 0.0F; var18 < 360.0F; var18 += 15.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)var18)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)var18)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 5, (int)((float)cposz + curz + 0.5F), Blocks.field_150433_aE);
      }

      currad = 1.0F;

      for(float var19 = 0.0F; var19 < 360.0F; var19 += 15.0F) {
         float curx = (float)((double)currad * Math.cos(Math.toRadians((double)var19)));
         float curz = (float)((double)currad * Math.sin(Math.toRadians((double)var19)));
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + 5, (int)((float)cposz + curz + 0.5F), Blocks.field_150432_aD);
      }

      this.FastSetBlock(world, (int)((float)cposx - 6.0F + 0.5F), cposy, (int)((float)cposz + 0.5F), Blocks.field_150344_f);
      this.FastSetBlock(world, (int)((float)cposx - 6.0F + 0.5F), cposy + 1, (int)((float)cposz + 0.5F), Blocks.field_150350_a);
      this.FastSetBlock(world, (int)((float)cposx - 6.0F + 0.5F), cposy + 2, (int)((float)cposz + 0.5F), Blocks.field_150350_a);
      ItemDoor.func_150924_a(world, (int)((float)cposx - 6.0F + 0.5F), cposy + 1, (int)((float)cposz + 0.5F), 2, Blocks.field_150466_ao);
      world.func_147465_d(cposx + 2, cposy + 1, cposz - 4, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 2, cposy + 1, cposz - 4);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rat");
      }

      world.func_147465_d(cposx - 1, cposy + 1, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 1, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ghost");
      }

      world.func_147465_d(cposx + 3, cposy + 1, cposz + 4, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 3, cposy + 1, cposz + 4);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ghost Pumpkin Skelly");
      }

      world.func_147465_d(cposx - 3, cposy + 1, cposz - 3, Blocks.field_150486_ae, 2, 2);
      chest = this.getChestTileEntity(world, cposx - 3, cposy + 1, cposz - 3);
      if (chest != null) {
         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(0, new ItemStack(Items.field_151111_aL));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(1, new ItemStack(Items.field_151148_bJ));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(2, new ItemStack(Items.field_151157_am, 8));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(3, new ItemStack(Blocks.field_150478_aa, 32));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(4, new ItemStack(Items.field_151044_h, 16));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(5, new ItemStack(Items.field_151104_aV));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(6, new ItemStack(Items.field_151104_aV));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(7, new ItemStack(Items.field_151135_aq));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(8, new ItemStack(Items.field_151035_b));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(9, new ItemStack(Items.field_151040_l));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(10, new ItemStack(Items.field_151036_c));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(11, new ItemStack(Items.field_151133_ar));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(13, new ItemStack(Blocks.field_150486_ae));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(14, new ItemStack(Items.field_151074_bl, 6));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(15, new ItemStack(Items.field_151074_bl, 8));
         }

         if (world.field_73012_v.nextInt(2) == 0) {
            chest.func_70299_a(16, new ItemStack(Items.field_151074_bl, 10));
         }
      }

   }

   public void makeEnderDragonHospital(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.HospitalContentsList;

      for(int i = 0; i < 10; ++i) {
         for(int k = 0; k < 10; ++k) {
            for(int j = 0; j < 7; ++j) {
               Block blk = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == 9 || k == 9) {
                  blk = Blocks.field_150411_aY;
               }

               if (i == 0 && k == 0) {
                  blk = Blocks.field_150343_Z;
               }

               if (i == 9 && k == 9) {
                  blk = Blocks.field_150343_Z;
               }

               if (i == 0 && k == 9) {
                  blk = Blocks.field_150343_Z;
               }

               if (i == 9 && k == 0) {
                  blk = Blocks.field_150343_Z;
               }

               if (j == 0) {
                  blk = Blocks.field_150377_bs;
               }

               if (j == 6 && (i == 0 || k == 0 || i == 9 || k == 9)) {
                  blk = Blocks.field_150377_bs;
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, blk);
            }
         }
      }

      for(int var17 = 1; var17 < 9; ++var17) {
         for(int k = 1; k < 9; ++k) {
            int j = 7;
            Block blk = Blocks.field_150350_a;
            if (var17 == 1 || var17 == 8 || k == 1 || k == 8) {
               blk = OreSpawnMain.MyEyeOfEnderBlock;
            }

            this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, blk);
         }
      }

      for(int var18 = 2; var18 < 8; ++var18) {
         for(int k = 2; k < 8; ++k) {
            int j = 8;
            Block blk = Blocks.field_150350_a;
            if (var18 == 2 || var18 == 7 || k == 2 || k == 7) {
               blk = OreSpawnMain.MyEyeOfEnderBlock;
            }

            this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, blk);
         }
      }

      for(int var19 = 3; var19 < 7; ++var19) {
         for(int k = 3; k < 7; ++k) {
            int j = 9;
            Block blk = Blocks.field_150350_a;
            if (var19 == 3 || var19 == 6 || k == 3 || k == 6) {
               blk = OreSpawnMain.MyEyeOfEnderBlock;
            }

            this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, blk);
         }
      }

      int var20 = -6;
      int j = 1;
      int k = 3;

      for(int m = 0; m < 6; ++m) {
         this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k, Blocks.field_150377_bs);
         this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k + 1, Blocks.field_150377_bs);
         this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k + 2, Blocks.field_150377_bs);
         this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k + 3, Blocks.field_150377_bs);
         this.FastSetBlock(world, cposx + var20, cposy + j + 1, cposz + k, Blocks.field_150411_aY);
         this.FastSetBlock(world, cposx + var20, cposy + j + 1, cposz + k + 3, Blocks.field_150411_aY);
         this.FastSetBlock(world, cposx + var20, cposy + j + 2, cposz + k, Blocks.field_150426_aN);
         this.FastSetBlock(world, cposx + var20, cposy + j + 2, cposz + k + 3, Blocks.field_150426_aN);
         ++var20;
         ++j;
      }

      this.FastSetBlock(world, cposx + 0, cposy + 7, cposz + 0, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 0, cposy + 7, cposz + 9, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 9, cposy + 7, cposz + 0, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 9, cposy + 7, cposz + 9, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 0, cposy + 8, cposz + 0, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 0, cposy + 8, cposz + 9, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 9, cposy + 8, cposz + 0, Blocks.field_150343_Z);
      this.FastSetBlock(world, cposx + 9, cposy + 8, cposz + 9, Blocks.field_150343_Z);
      EntityEnderCrystal entityendercrystal = new EntityEnderCrystal(world);
      entityendercrystal.func_70012_b((double)((float)cposx + 0.5F), (double)(cposy + 9), (double)((float)cposz + 0.5F), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
      world.func_72838_d(entityendercrystal);
      this.FastSetBlock(world, cposx, cposy + 9, cposz, Blocks.field_150357_h);
      entityendercrystal = new EntityEnderCrystal(world);
      entityendercrystal.func_70012_b((double)((float)cposx + 0.5F), (double)(cposy + 9), (double)((float)cposz + 9.5F), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
      world.func_72838_d(entityendercrystal);
      this.FastSetBlock(world, cposx, cposy + 9, cposz + 9, Blocks.field_150357_h);
      entityendercrystal = new EntityEnderCrystal(world);
      entityendercrystal.func_70012_b((double)((float)cposx + 9.5F), (double)(cposy + 9), (double)((float)cposz + 0.5F), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
      world.func_72838_d(entityendercrystal);
      this.FastSetBlock(world, cposx + 9, cposy + 9, cposz, Blocks.field_150357_h);
      entityendercrystal = new EntityEnderCrystal(world);
      entityendercrystal.func_70012_b((double)((float)cposx + 9.5F), (double)(cposy + 9), (double)((float)cposz + 9.5F), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
      world.func_72838_d(entityendercrystal);
      this.FastSetBlock(world, cposx + 9, cposy + 9, cposz + 9, Blocks.field_150357_h);
      var20 = 3;
      k = 3;
      j = 9;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var20 = 3;
      k = 6;
      j = 9;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var20 = 6;
      k = 3;
      j = 9;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var20 = 6;
      k = 6;
      j = 9;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      var20 = 1;
      k = 1;
      j = 1;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
      }

      var20 = 1;
      k = 8;
      j = 1;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
      }

      var20 = 8;
      k = 1;
      j = 1;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
      }

      var20 = 8;
      k = 8;
      j = 1;
      world.func_147465_d(cposx + var20, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var20, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
      }

      world.func_147465_d(cposx + 4, cposy + 1, cposz + 4, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + 4, cposy + 1, cposz + 4);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeCrystalHauntedHouse(World world, int cposx, int cposy, int cposz) {
      int deltax = 0;
      int deltaz = 0;
      int bid = 0;
      int dirx = 0;
      int dirz = 0;
      int stuffdir = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      int length = 3;
      int width = 3;
      int height = 3;
      deltax = 1;
      stuffdir = 2;
      int x = cposx;
      int z = cposz;
      int y = cposy;
      if (!world.field_72995_K) {
         for(int i = -width; i <= width; ++i) {
            for(int j = -length; j <= length; ++j) {
               for(int k = 0; k <= height + 1; ++k) {
                  if (k == height + 1) {
                     world.func_147449_b(x + i, y + k, z + j, OreSpawnMain.CrystalPlanksBlock);
                  } else if (k == 0) {
                     world.func_147449_b(x + i, y + k, z + j, OreSpawnMain.CrystalStone);
                  } else if (i != width && j != length && i != -width && j != -length) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                  } else if (k == height) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150359_w);
                  } else if ((k == 1 || k == 2) && i == deltax * width && j == deltaz * length) {
                     world.func_147449_b(x + i, y + k, z + j, Blocks.field_150350_a);
                  } else {
                     world.func_147449_b(x + i, y + k, z + j, OreSpawnMain.CrystalPlanksBlock);
                  }
               }
            }
         }

         int var23 = 2;
         int k = 1;
         int j = length - 1;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, OreSpawnMain.CrystalFurnaceBlock);
         world.func_72921_c(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, stuffdir, 3);
         var23 = 1;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, OreSpawnMain.CrystalWorkbenchBlock);
         var23 = 0;
         world.func_147449_b(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, Blocks.field_150486_ae);
         world.func_72921_c(x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax, stuffdir, 3);
         TileEntityChest chest = this.getChestTileEntity(world, x + var23 * deltax + j * deltaz, y + k, z + var23 * deltaz + j * deltax);
         if (chest != null) {
            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(0, new ItemStack(Items.field_151111_aL));
            }

            if (world.field_73012_v.nextInt(3) != 0) {
               chest.func_70299_a(2, new ItemStack(OreSpawnMain.MyPeacock, 8));
            }

            if (world.field_73012_v.nextInt(3) != 0) {
               chest.func_70299_a(3, new ItemStack(OreSpawnMain.CrystalTorch, 32));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(4, new ItemStack(OreSpawnMain.CrystalCoal, 16));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(5, new ItemStack(Items.field_151104_aV));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(6, new ItemStack(Items.field_151104_aV));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(7, new ItemStack(Items.field_151135_aq));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(8, new ItemStack(OreSpawnMain.MyCrystalPinkPickaxe));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(9, new ItemStack(OreSpawnMain.MyCrystalPinkSword));
            }

            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(10, new ItemStack(OreSpawnMain.MyCrystalPinkAxe));
            }

            chest.func_70299_a(11, new ItemStack(OreSpawnMain.KrakenRepellent));
            if (world.field_73012_v.nextInt(2) == 0) {
               chest.func_70299_a(13, new ItemStack(Blocks.field_150486_ae));
            }
         }

         world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 1, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Ghost");
         }

         world.func_147465_d(cposx, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Ghost Pumpkin Skelly");
         }

      }
   }

   public void makeBouncyCastle(World world, int cposx, int cposy, int cposz) {
      int deltax = 0;
      int deltaz = 0;
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int dirx = 0;
      int dirz = 0;
      int stuffdir = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.BouncyContentsList;
      int length = 4;
      int width = 4;
      int height = 5;
      deltax = 1;
      stuffdir = 2;
      if (!world.field_72995_K) {
         for(int i = -width; i <= width; ++i) {
            for(int j = -length; j <= length; ++j) {
               for(int k = 0; k < height; ++k) {
                  bid = Blocks.field_150350_a;
                  meta = 0;
                  if (k == height - 1 || k == 0) {
                     bid = OreSpawnMain.MyLavafoamBlock;
                  }

                  if (i == -width || i == width) {
                     bid = OreSpawnMain.MyLavafoamBlock;
                  }

                  if (j == -length || j == length) {
                     bid = OreSpawnMain.MyLavafoamBlock;
                  }

                  if ((i == -width || i == width) && (j == -length || j == length)) {
                     bid = Blocks.field_150406_ce;
                     meta = 14;
                  }

                  if ((k == 1 || k == 2) && i == 0 && j == -length) {
                     meta = 0;
                     bid = Blocks.field_150350_a;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + k, cposz + j, bid, meta, 2);
               }
            }
         }

         world.func_147465_d(cposx - 1, cposy + 3, cposz + length - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 3, cposz + length - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Silverfish");
         }

         world.func_147465_d(cposx, cposy + 3, cposz + length - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz + length - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         world.func_147465_d(cposx + 1, cposy + 3, cposz + length - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 3, cposz + length - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         world.func_147465_d(cposx + width - 1, cposy + 3, cposz - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width - 1, cposy + 3, cposz - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Silverfish");
         }

         world.func_147465_d(cposx + width - 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width - 1, cposy + 3, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         world.func_147465_d(cposx + width - 1, cposy + 3, cposz + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width - 1, cposy + 3, cposz + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         world.func_147465_d(cposx - width + 1, cposy + 3, cposz - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - width + 1, cposy + 3, cposz - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Silverfish");
         }

         world.func_147465_d(cposx - width + 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - width + 1, cposy + 3, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rat");
         }

         world.func_147465_d(cposx - width + 1, cposy + 3, cposz + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - width + 1, cposy + 3, cposz + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         world.func_147465_d(cposx + width - 1, cposy + 3, cposz + length - 1, Blocks.field_150486_ae, 2, 2);
         chest = this.getChestTileEntity(world, cposx + width - 1, cposy + 3, cposz + length - 1);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
         }

      }
   }

   public void makeEnderCastle(World world, int cposx, int cposy, int cposz) {
      int width = 22;
      int height = 12;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      TileEntityMobSpawner tileentitymobspawner = null;
      chestContents = this.EnderCastleContentsList;
      Block bid = Blocks.field_150343_Z;

      for(int i = -3; i <= width + 3; ++i) {
         for(int k = -3; k <= width + 3; ++k) {
            for(int j = 0; j <= 1; ++j) {
               bid = Blocks.field_150350_a;
               if (j == 0) {
                  bid = Blocks.field_150343_Z;
               }

               if (j == 1 && (i == -3 || i == width + 3 || k == width + 3 | k == -3)) {
                  bid = Blocks.field_150411_aY;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      for(int var16 = 0; var16 <= width; ++var16) {
         for(int k = 0; k <= width; ++k) {
            for(int j = 1; j <= height; ++j) {
               Block var49 = Blocks.field_150350_a;
               if (var16 == 0 || var16 == width || k == width | k == 0) {
                  var49 = Blocks.field_150357_h;
               }

               if (j == height && var49 == Blocks.field_150357_h && (var16 + k & 1) == 0) {
                  var49 = Blocks.field_150350_a;
               }

               if (j == height - 2 && var49 == Blocks.field_150357_h && (var16 + k & 1) == 0) {
                  int which = world.field_73012_v.nextInt(4);
                  if (which == 0) {
                     var49 = OreSpawnMain.MyEnderKnightSpawnBlock;
                  }

                  if (which == 1) {
                     var49 = OreSpawnMain.MyEnderReaperSpawnBlock;
                  }

                  if (which == 2) {
                     var49 = OreSpawnMain.MyEndermanSpawnBlock;
                  }

                  if (which == 3) {
                     var49 = OreSpawnMain.MyEnderDragonSpawnBlock;
                  }
               }

               if (j == 7 && var49 == Blocks.field_150357_h && (var16 + k & 1) != 0) {
                  var49 = OreSpawnMain.MyEyeOfEnderBlock;
               }

               OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j, cposz + k, (Block)var49, 0, 2);
            }
         }
      }

      for(int var17 = -1; var17 <= width + 1; ++var17) {
         for(int k = -1; k <= width + 1; ++k) {
            for(int j = 1; j <= height - 1; ++j) {
               bid = Blocks.field_150350_a;
               if (j == 6 || j > 8) {
                  if (var17 == -1 || var17 == width + 1 || k == width + 1 | k == -1) {
                     bid = Blocks.field_150357_h;
                  }

                  if (j == 6 && bid != Blocks.field_150350_a && world.field_73012_v.nextInt(2) == 1) {
                     OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j - 1, cposz + k, OreSpawnMain.MyEnderPearlBlock, 0, 2);
                     if (world.field_73012_v.nextInt(3) == 1) {
                        OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j - 2, cposz + k, OreSpawnMain.MyEnderPearlBlock, 0, 2);
                     }
                  }
               }

               if (j == 7) {
                  if (var17 == -1 || var17 == width + 1 || k == width + 1 | k == -1) {
                     bid = Blocks.field_150357_h;
                  }

                  if (bid == Blocks.field_150357_h && (var17 + k & 1) == 0) {
                     bid = Blocks.field_150350_a;
                  }
               }

               if (bid != Blocks.field_150350_a) {
                  OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j, cposz + k, bid, 0, 2);
               }
            }
         }
      }

      this.makeAColumn(world, cposx - 2, cposy, cposz - 2, height + 1, 0);
      this.makeAColumn(world, cposx + width - 2, cposy, cposz - 2, height + 1, 1);
      this.makeAColumn(world, cposx - 2, cposy, cposz + width - 2, height + 1, 2);
      this.makeAColumn(world, cposx + width - 2, cposy, cposz + width - 2, height + 1, 3);
      int j = 8;

      for(int var18 = 1; var18 <= width - 1; ++var18) {
         for(int k = 1; k <= width - 1; ++k) {
            bid = Blocks.field_150343_Z;
            if (var18 == width / 2 || k == width / 2 || var18 == k || var18 == width - k) {
               bid = Blocks.field_150357_h;
            }

            OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      j = 9;

      for(int var19 = -2; var19 <= 2; ++var19) {
         for(int k = -2; k <= 2; ++k) {
            bid = Blocks.field_150353_l;
            OreSpawnMain.setBlockFast(world, cposx + var19 + width / 2, cposy + j, cposz + k + width / 2, bid, 0, 2);
         }
      }

      for(int m = -1; m <= 1; ++m) {
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + m, cposy + j, cposz + width / 2 + 3, Blocks.field_150357_h, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + m, cposy + j, cposz + width / 2 - 3, Blocks.field_150357_h, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + 3, cposy + j, cposz + width / 2 + m, Blocks.field_150357_h, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 - 3, cposy + j, cposz + width / 2 + m, Blocks.field_150357_h, 0, 2);
      }

      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 2, cposy + j, cposz + width / 2 - 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 2, cposy + j, cposz + width / 2 + 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 2, cposy + j, cposz + width / 2 + 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 2, cposy + j, cposz + width / 2 - 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      world.func_147465_d(cposx + width / 2, cposy + j + 1, cposz + width / 2, Blocks.field_150477_bB, 2, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 2, cposz + width / 2, Blocks.field_150343_Z, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 3, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + j + 3, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 1, cposy + j + 3, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 3, cposz + width / 2 - 1, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 3, cposz + width / 2 + 1, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + j + 4, cposz + width / 2, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 1, cposy + j + 4, cposz + width / 2, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 4, cposz + width / 2 - 1, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 4, cposz + width / 2 + 1, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 4, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 5, cposz + width / 2, Blocks.field_150357_h, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + j + 6, cposz + width / 2, Blocks.field_150380_bt, 0, 2);
      world.func_147465_d(cposx + width / 2 + 5, cposy + j, cposz + width / 2 + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 5, cposy + j, cposz + width / 2 + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      world.func_147465_d(cposx + width / 2 + 5, cposy + j + 1, cposz + width / 2 + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 5, cposy + j + 1, cposz + width / 2 + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
      }

      world.func_147465_d(cposx + width / 2 - 5, cposy + j, cposz + width / 2 + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 5, cposy + j, cposz + width / 2 + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      world.func_147465_d(cposx + width / 2 - 5, cposy + j + 1, cposz + width / 2 + 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 5, cposy + j + 1, cposz + width / 2 + 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
      }

      world.func_147465_d(cposx + width / 2 + 5, cposy + j, cposz + width / 2 - 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 5, cposy + j, cposz + width / 2 - 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      world.func_147465_d(cposx + width / 2 + 5, cposy + j + 1, cposz + width / 2 - 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 5, cposy + j + 1, cposz + width / 2 - 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
      }

      world.func_147465_d(cposx + width / 2 - 5, cposy + j, cposz + width / 2 - 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 5, cposy + j, cposz + width / 2 - 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      world.func_147465_d(cposx + width / 2 - 5, cposy + j + 1, cposz + width / 2 - 5, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 5, cposy + j + 1, cposz + width / 2 - 5);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
      }

      j = 4;

      for(int var20 = 1; var20 <= width - 1; ++var20) {
         for(int k = 1; k <= width - 1; ++k) {
            bid = Blocks.field_150350_a;
            if (var20 <= 5 || k <= 5 || var20 >= width - 5 || k >= width - 5) {
               bid = Blocks.field_150357_h;
            }

            if (bid != Blocks.field_150350_a) {
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j, cposz + k, bid, 0, 2);
            }

            if (var20 == 5 && k >= 5 && k <= width - 5) {
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 1, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 2, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 3, cposz + k, Blocks.field_150411_aY, 0, 2);
            }

            if (var20 == width - 5 && k >= 5 && k <= width - 5) {
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 1, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 2, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 3, cposz + k, Blocks.field_150411_aY, 0, 2);
            }

            if (k == 5 && var20 >= 5 && var20 <= width - 5) {
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 1, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 2, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 3, cposz + k, Blocks.field_150411_aY, 0, 2);
            }

            if (k == width - 5 && var20 >= 5 && var20 <= width - 5) {
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 1, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 2, cposz + k, Blocks.field_150411_aY, 0, 2);
               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j + 3, cposz + k, Blocks.field_150411_aY, 0, 2);
            }
         }
      }

      bid = Blocks.field_150357_h;
      j = 3;
      int k = width / 2;
      int var21 = width - 6;

      for(int var44 = -1; var44 <= 1; ++var44) {
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j, cposz + k + var44, bid, 0, 2);
      }

      j = 2;
      k = width / 2;
      var21 = width - 7;

      for(int var45 = -1; var45 <= 1; ++var45) {
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j, cposz + k + var45, bid, 0, 2);
      }

      j = 1;
      k = width / 2;
      var21 = width - 8;

      for(int var46 = -1; var46 <= 1; ++var46) {
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j, cposz + k + var46, bid, 0, 2);
      }

      j = 4;
      var21 = width - 5;

      for(int var47 = -1; var47 <= 1; ++var47) {
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j + 1, cposz + k + var47, Blocks.field_150350_a, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j + 2, cposz + k + var47, Blocks.field_150350_a, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j + 3, cposz + k + var47, Blocks.field_150350_a, 0, 2);
      }

      j = 1;
      world.func_147465_d(cposx + width / 2, cposy + j, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + j, cposz + width / 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Reaper");
      }

      world.func_147465_d(cposx + width / 2, cposy + j + 1, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + j + 1, cposz + width / 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ender Knight");
      }

      j = 5;
      world.func_147465_d(cposx + 1, cposy + j, cposz + width / 2 - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + j, cposz + width / 2 - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + 1, cposy + j, cposz + width / 2 + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + j, cposz + width / 2 + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + 1, cposy + j, cposz + width / 2, Blocks.field_150486_ae, 2, 2);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + j, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx + width / 2 - 1, cposy + j, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 1, cposy + j, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + width / 2 + 1, cposy + j, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 1, cposy + j, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + width / 2, cposy + j, cposz + 1, Blocks.field_150486_ae, 3, 2);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + j, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx + width / 2 - 1, cposy + j, cposz + width - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 1, cposy + j, cposz + width - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + width / 2 + 1, cposy + j, cposz + width - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 1, cposy + j, cposz + width - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("CaveFisher");
      }

      world.func_147465_d(cposx + width / 2, cposy + j, cposz + width - 1, Blocks.field_150486_ae, 4, 2);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + j, cposz + width - 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(5));
      }

   }

   private void makeAColumn(World world, int cposx, int cposy, int cposz, int height, int dir) {
      int width = 4;
      int halfwidth = 2;
      int step = dir;

      for(int i = -2; i <= width + 2; ++i) {
         for(int k = -2; k <= width + 2; ++k) {
            int j = height + 2;
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, Blocks.field_150343_Z, 0, 2);
         }
      }

      for(int var14 = -2; var14 <= width + 2; ++var14) {
         for(int k = -2; k <= width + 2; ++k) {
            Block bid = Blocks.field_150350_a;
            if (var14 == -2 || var14 == width + 2 || k == width + 2 | k == -2) {
               bid = Blocks.field_150343_Z;
            }

            int j = height + 3;
            if (bid != Blocks.field_150350_a && (var14 + k & 1) == 0) {
               bid = Blocks.field_150350_a;
            }

            OreSpawnMain.setBlockFast(world, cposx + var14, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      int var15;
      for(var15 = 0; var15 <= width; ++var15) {
         for(int k = 0; k <= width; ++k) {
            for(int j = 1; j <= height + 2; ++j) {
               Block bid = Blocks.field_150350_a;
               if (var15 == 0 || var15 == width || k == width | k == 0) {
                  bid = Blocks.field_150343_Z;
               }

               if ((j % 3 == 0 || j % 3 == 1) && j != height + 2 && bid == Blocks.field_150343_Z && (var15 == halfwidth || k == halfwidth)) {
                  bid = Blocks.field_150411_aY;
               }

               OreSpawnMain.setBlockFast(world, cposx + var15, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      if (dir == 0) {
         for(int j = 1; j <= 2; ++j) {
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width - 1, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz + width - 1, Blocks.field_150350_a, 0, 2);
         }

         for(int j = 9; j <= 10; ++j) {
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width - 1, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz + width - 1, Blocks.field_150350_a, 0, 2);
         }
      }

      if (dir == 1) {
         for(int j = 1; j <= 2; ++j) {
            OreSpawnMain.setBlockFast(world, cposx, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + 1, cposy + j, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + j, cposz + width - 1, Blocks.field_150350_a, 0, 2);
         }

         for(int var21 = 9; var21 <= 10; ++var21) {
            OreSpawnMain.setBlockFast(world, cposx, cposy + var21, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + 1, cposy + var21, cposz + width, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + var21, cposz + width - 1, Blocks.field_150350_a, 0, 2);
         }

         step = dir + 1;
         if (step > 3) {
            step = 0;
         }
      }

      if (dir == 2) {
         for(int j = 1; j <= 2; ++j) {
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width - 1, cposy + j, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + j, cposz + 1, Blocks.field_150350_a, 0, 2);
         }

         for(int var23 = 9; var23 <= 10; ++var23) {
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + var23, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width - 1, cposy + var23, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + width, cposy + var23, cposz + 1, Blocks.field_150350_a, 0, 2);
         }

         ++step;
         if (step > 3) {
            step = 0;
         }

         ++step;
         if (step > 3) {
            step = 0;
         }
      }

      if (dir == 3) {
         for(int j = 1; j <= 2; ++j) {
            OreSpawnMain.setBlockFast(world, cposx, cposy + j, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + 1, cposy + j, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + j, cposz + 1, Blocks.field_150350_a, 0, 2);
         }

         for(int var25 = 9; var25 <= 10; ++var25) {
            OreSpawnMain.setBlockFast(world, cposx, cposy + var25, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx + 1, cposy + var25, cposz, Blocks.field_150350_a, 0, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + var25, cposz + 1, Blocks.field_150350_a, 0, 2);
         }

         ++step;
         if (step > 3) {
            step = 0;
         }

         ++step;
         if (step > 3) {
            step = 0;
         }
      }

      Block bid = Blocks.field_150385_bj;
      int k = 0;

      for(int j = 1; j <= height + 2; ++j) {
         if (step == 0) {
            k = 1;
            var15 = 1;
         }

         if (step == 1) {
            var15 = 1;
            k = 3;
         }

         if (step == 2) {
            var15 = 3;
            k = 3;
         }

         if (step == 3) {
            var15 = 3;
            k = 1;
         }

         ++step;
         if (step > 3) {
            step = 0;
         }

         OreSpawnMain.setBlockFast(world, cposx + var15, cposy + j, cposz + k, bid, 0, 2);
      }

   }

   public void makeDamselInDistress(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int stuffdir = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.DamselContentsList;
      int length = 4;
      int width = 4;
      int height = 5;
      stuffdir = 2;
      if (!world.field_72995_K) {
         for(int i = -width; i <= width; ++i) {
            for(int j = -length; j <= length; ++j) {
               for(int k = 0; k < height; ++k) {
                  bid = Blocks.field_150350_a;
                  meta = 0;
                  if (k == 0) {
                     bid = Blocks.field_150347_e;
                  }

                  if (i == -width || i == width) {
                     bid = Blocks.field_150347_e;
                  }

                  if (j == -length || j == length) {
                     bid = Blocks.field_150347_e;
                  }

                  if (bid == Blocks.field_150347_e && world.field_73012_v.nextInt(8) == 1) {
                     bid = Blocks.field_150341_Y;
                  }

                  if ((k == 1 || k == 2 || k == 3) && (i == 0 || i == -1 || i == 1) && j == -length) {
                     meta = 0;
                     bid = Blocks.field_150350_a;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + k, cposz + j, bid, meta, 2);
               }
            }
         }

         meta = 0;

         for(int var19 = -width + 1; var19 <= width - 1; ++var19) {
            for(int j = -length; j <= length - 1; ++j) {
               bid = Blocks.field_150347_e;
               if (world.field_73012_v.nextInt(8) == 1) {
                  bid = Blocks.field_150341_Y;
               }

               OreSpawnMain.setBlockFast(world, cposx + var19, cposy + height, cposz + j, bid, meta, 2);
            }
         }

         for(int var20 = -width + 2; var20 <= width - 2; ++var20) {
            for(int j = -length; j <= length - 2; ++j) {
               int k = height + 1;
               bid = Blocks.field_150347_e;
               if (world.field_73012_v.nextInt(8) == 1) {
                  bid = Blocks.field_150341_Y;
               }

               OreSpawnMain.setBlockFast(world, cposx + var20, cposy + k, cposz + j, bid, meta, 2);
            }
         }

         int k = height;
         int j = -length;

         for(int m = width; m >= 0; --m) {
            for(int var21 = m; var21 >= 0; --var21) {
               bid = Blocks.field_150347_e;
               if (world.field_73012_v.nextInt(8) == 1) {
                  bid = Blocks.field_150341_Y;
               }

               OreSpawnMain.setBlockFast(world, cposx + var21, cposy + k, cposz + j, bid, meta, 2);
               bid = Blocks.field_150347_e;
               if (world.field_73012_v.nextInt(8) == 1) {
                  bid = Blocks.field_150341_Y;
               }

               OreSpawnMain.setBlockFast(world, cposx - var21, cposy + k, cposz + j, bid, meta, 2);
            }

            ++k;
         }

         for(int var22 = -width + 1; var22 < width; ++var22) {
            for(int var26 = 1; var26 < height; ++var26) {
               k = length - 3;
               OreSpawnMain.setBlockFast(world, cposx - var22, cposy + var26, cposz + k, Blocks.field_150411_aY, 0, 2);
            }
         }

         world.func_147465_d(cposx - width + 1, cposy + 1, cposz - length + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - width + 1, cposy + 1, cposz - length + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         world.func_147465_d(cposx + width - 1, cposy + 1, cposz - length + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width - 1, cposy + 1, cposz - length + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Scorpion");
         }

         world.func_147465_d(cposx + width - 1, cposy + 1, cposz + length - 1, Blocks.field_150486_ae, 2, 2);
         chest = this.getChestTileEntity(world, cposx + width - 1, cposy + 1, cposz + length - 1);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
         }

         Entity var8 = null;
         var8 = EntityList.func_75620_a("Girlfriend", world);
         if (var8 != null) {
            var8.func_70012_b((double)(cposx - width + 2), (double)(cposy + 1), (double)(cposz + length - 1), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
            world.func_72838_d(var8);
         }

      }
   }

   public void makeIncaPyramid(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      int width = 21;
      int depth = 11;
      int height = 9;
      int basewidth = 41;
      int basedepth = 31;
      int baseheight = 10;
      if (!world.field_72995_K) {
         for(int j = 0; j < baseheight; ++j) {
            for(int i = 0; i < basewidth - j * 2; ++i) {
               for(int k = 0; k < basedepth - j * 2; ++k) {
                  meta = 0;
                  bid = Blocks.field_150350_a;
                  if (i == 0 || k == 0 || i == basewidth - j * 2 - 1 || k == basedepth - j * 2 - 1) {
                     bid = Blocks.field_150348_b;
                     if (world.field_73012_v.nextInt(2) == 0) {
                        bid = Blocks.field_150347_e;
                     }

                     if (world.field_73012_v.nextInt(4) == 0) {
                        bid = Blocks.field_150341_Y;
                     }
                  }

                  if (j == 0) {
                     bid = Blocks.field_150417_aV;
                  }

                  if (k == 1 && j % 3 == 2 && i != 0 && i != basewidth - j * 2 - 1) {
                     bid = Blocks.field_150478_aa;
                     meta = 3;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i + j, cposy + j, cposz + k + j, bid, meta, 2);
                  if (k == basedepth - j * 2 - 1 && j % 3 == 2 && i != 0 && i != basewidth - j * 2 - 1) {
                     meta = 4;
                     OreSpawnMain.setBlockFast(world, cposx + i + j, cposy + j, cposz + k + j - 1, Blocks.field_150478_aa, meta, 2);
                  }
               }
            }
         }

         meta = 0;

         for(int m = 0; m < baseheight * 2 - 1; ++m) {
            int i = -baseheight + m;

            for(int p = -2; p <= 2; ++p) {
               int k = basedepth / 2;
               k += p;
               int var33 = m / 2;
               if (p >= -1 && p <= 1) {
                  if (m % 2 == 1) {
                     bid = world.func_147439_a(cposx + i, cposy + var33 + 1, cposz + k);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var33 + 1, cposz + k, Blocks.field_150333_U, meta, 2);
                     }
                  }
               } else {
                  bid = world.func_147439_a(cposx + i, cposy + var33 + 1, cposz + k);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var33 + 1, cposz + k, Blocks.field_150417_aV, meta, 2);
                     if (m == 0 || m == baseheight * 2 - 2) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var33 + 2, cposz + k, Blocks.field_150478_aa, meta, 2);
                     }
                  }
               }

               while(var33 >= 0) {
                  bid = world.func_147439_a(cposx + i, cposy + var33, cposz + k);
                  if (bid != Blocks.field_150350_a) {
                     break;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var33, cposz + k, Blocks.field_150348_b, meta, 2);
                  --var33;
               }
            }
         }

         meta = 0;

         for(int var49 = 0; var49 < baseheight * 2 - 1; ++var49) {
            int i = basewidth + baseheight - var49 - 1;

            for(int p = -2; p <= 2; ++p) {
               int k = basedepth / 2;
               k += p;
               int var34 = var49 / 2;
               if (p >= -1 && p <= 1) {
                  if (var49 % 2 == 1) {
                     bid = world.func_147439_a(cposx + i, cposy + var34 + 1, cposz + k);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var34 + 1, cposz + k, Blocks.field_150333_U, meta, 2);
                     }
                  }
               } else {
                  bid = world.func_147439_a(cposx + i, cposy + var34 + 1, cposz + k);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var34 + 1, cposz + k, Blocks.field_150417_aV, meta, 2);
                     if (var49 == 0 || var49 == baseheight * 2 - 2) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var34 + 2, cposz + k, Blocks.field_150478_aa, meta, 2);
                     }
                  }
               }

               while(var34 >= 0) {
                  bid = world.func_147439_a(cposx + i, cposy + var34, cposz + k);
                  if (bid != Blocks.field_150350_a) {
                     break;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var34, cposz + k, Blocks.field_150348_b, meta, 2);
                  --var34;
               }
            }
         }

         meta = 0;

         for(int var50 = 0; var50 < baseheight * 2 - 1; ++var50) {
            int k = -baseheight + var50;

            for(int p = -2; p <= 2; ++p) {
               int i = basewidth / 2;
               i += p;
               int var35 = var50 / 2;
               if (p >= -1 && p <= 1) {
                  if (var50 % 2 == 1) {
                     bid = world.func_147439_a(cposx + i, cposy + var35 + 1, cposz + k);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var35 + 1, cposz + k, Blocks.field_150333_U, meta, 2);
                     }
                  }
               } else {
                  bid = world.func_147439_a(cposx + i, cposy + var35 + 1, cposz + k);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var35 + 1, cposz + k, Blocks.field_150417_aV, meta, 2);
                     if (var50 == 0 || var50 == baseheight * 2 - 2) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var35 + 2, cposz + k, Blocks.field_150478_aa, meta, 2);
                     }
                  }
               }

               while(var35 >= 0) {
                  bid = world.func_147439_a(cposx + i, cposy + var35, cposz + k);
                  if (bid != Blocks.field_150350_a) {
                     break;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var35, cposz + k, Blocks.field_150348_b, meta, 2);
                  --var35;
               }
            }
         }

         meta = 0;

         for(int var51 = 0; var51 < baseheight * 2 - 1; ++var51) {
            int k = basedepth + baseheight - var51 - 1;

            for(int p = -2; p <= 2; ++p) {
               int i = basewidth / 2;
               i += p;
               int var36 = var51 / 2;
               if (p >= -1 && p <= 1) {
                  if (var51 % 2 == 1) {
                     bid = world.func_147439_a(cposx + i, cposy + var36 + 1, cposz + k);
                     if (bid == Blocks.field_150350_a) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var36 + 1, cposz + k, Blocks.field_150333_U, meta, 2);
                     }
                  }
               } else {
                  bid = world.func_147439_a(cposx + i, cposy + var36 + 1, cposz + k);
                  if (bid == Blocks.field_150350_a) {
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var36 + 1, cposz + k, Blocks.field_150417_aV, meta, 2);
                     if (var51 == 0 || var51 == baseheight * 2 - 2) {
                        OreSpawnMain.setBlockFast(world, cposx + i, cposy + var36 + 2, cposz + k, Blocks.field_150478_aa, meta, 2);
                     }
                  }
               }

               while(var36 >= 0) {
                  bid = world.func_147439_a(cposx + i, cposy + var36, cposz + k);
                  if (bid != Blocks.field_150350_a) {
                     break;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var36, cposz + k, Blocks.field_150348_b, meta, 2);
                  --var36;
               }
            }
         }

         cposx += baseheight;
         cposy += baseheight;
         cposz += baseheight;

         for(int var37 = 0; var37 < height; ++var37) {
            for(int i = 0; i < width; ++i) {
               for(int k = 0; k < depth; ++k) {
                  bid = Blocks.field_150350_a;
                  meta = 0;
                  if (i == 0 || k == 0 || i == width - 1 || k == depth - 1) {
                     bid = Blocks.field_150348_b;
                     if (world.field_73012_v.nextInt(2) == 0) {
                        bid = Blocks.field_150347_e;
                     }

                     if (world.field_73012_v.nextInt(4) == 0) {
                        bid = Blocks.field_150341_Y;
                     }
                  }

                  if (var37 == 0 || var37 == height - 1) {
                     bid = Blocks.field_150417_aV;
                  }

                  if (var37 == 1 || var37 == 2 || var37 == 3) {
                     if ((k == 0 || k == depth - 1) && i >= width / 2 - 1 && i <= width / 2 + 1) {
                        if (var37 == 3) {
                           bid = Blocks.field_150422_aJ;
                        } else {
                           bid = Blocks.field_150350_a;
                        }
                     }

                     if ((i == 0 || i == width - 1) && k >= depth / 2 - 1 && k <= depth / 2 + 1) {
                        if (var37 == 3) {
                           bid = Blocks.field_150422_aJ;
                        } else {
                           bid = Blocks.field_150350_a;
                        }
                     }
                  }

                  if ((var37 == height - 3 || var37 == height - 2) && (i + k) % 2 == 1) {
                     if (var37 == height - 3) {
                        if (bid != Blocks.field_150350_a) {
                           bid = Blocks.field_150374_bv;
                        }
                     } else {
                        bid = Blocks.field_150350_a;
                     }
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var37, cposz + k, bid, meta, 2);
               }
            }
         }

         Block var69 = Blocks.field_150333_U;
         meta = 0;
         int var38 = height;

         for(int i = -1; i <= width; ++i) {
            for(int k = -1; k <= depth; ++k) {
               if ((i == -1 || k == -1 || i == width || k == depth) && (i + k & 1) == 1) {
                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + var38, cposz + k, var69, meta, 2);
               }
            }
         }

         this.makepoolalter(world, cposx + 1, cposy, cposz + 1);
         this.makepoolalter(world, cposx + width - 2, cposy, cposz + depth - 2);
         this.makepoolalter(world, cposx + 1, cposy, cposz + depth - 2);
         this.makepoolalter(world, cposx + width - 2, cposy, cposz + 1);
         this.makepoolalter(world, cposx + width / 2, cposy, cposz + depth / 2);
         world.func_147465_d(cposx + width / 2 - 1, cposy + 2, cposz + depth / 2 - 1, OreSpawnMain.CreeperRepellent, 0, 2);
         world.func_147465_d(cposx + width / 2 + 1, cposy + 2, cposz + depth / 2 + 1, OreSpawnMain.CreeperRepellent, 0, 2);
         world.func_147465_d(cposx + width / 2 - 1, cposy + 2, cposz + depth / 2 + 1, OreSpawnMain.CreeperRepellent, 0, 2);
         world.func_147465_d(cposx + width / 2 + 1, cposy + 2, cposz + depth / 2 - 1, OreSpawnMain.CreeperRepellent, 0, 2);
         world.func_147465_d(cposx + width / 2 - 2, cposy + 1, cposz + depth / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 2, cposy + 1, cposz + depth / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Molenoid");
         }

         OreSpawnMain.setBlockFast(world, cposx + width / 2 + 2, cposy + 1, cposz + depth / 2, Blocks.field_150415_aT, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + 2, cposy, cposz + depth / 2, Blocks.field_150350_a, 0, 2);
         int var32 = cposx + width / 2 + 2;
         int k = cposz + depth / 2;

         for(int var39 = 1; var39 < baseheight; ++var39) {
            OreSpawnMain.setBlockFast(world, var32, cposy - var39, k + 1, Blocks.field_150347_e, 0, 2);
            OreSpawnMain.setBlockFast(world, var32, cposy - var39, k, Blocks.field_150468_ap, 2, 2);
         }

         this.makeincagraves(world, cposx - baseheight, cposy - baseheight, cposz - baseheight, basewidth, basedepth);
      }
   }

   private void makepoolalter(World world, int cposx, int cposy, int cposz) {
      for(int i = -1; i <= 1; ++i) {
         for(int k = -1; k <= 1; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + 1, cposz + k, Blocks.field_150347_e, 0, 2);
         }
      }

      OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz, Blocks.field_150355_j, 0, 2);
   }

   private void makeincagraves(World world, int cposx, int cposy, int cposz, int width, int depth) {
      for(int i = 5; i < width - 5; i += 6) {
         this.makeincagrave(world, cposx + i, cposy, cposz + 5, 1);
      }

      for(int var8 = 5; var8 < width - 5; var8 += 6) {
         this.makeincagrave(world, cposx + var8, cposy, cposz + 10, 1);
      }

      for(int var9 = 5; var9 < width - 5; var9 += 6) {
         this.makeincagrave(world, cposx + var9, cposy, cposz + 20, 3);
      }

      for(int var10 = 5; var10 < width - 5; var10 += 6) {
         this.makeincagrave(world, cposx + var10, cposy, cposz + 25, 3);
      }

   }

   private void makeincagrave(World world, int cposx, int cposy, int cposz, int dir) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.IncaPyramidContentsList;
      if (dir == 1) {
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz + 1, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz + 1, Blocks.field_150327_N, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz + 2, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz + 2, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz + 1, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + 1, Blocks.field_150327_N, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz + 2, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + 2, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz, Blocks.field_150348_b, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz + 1, Blocks.field_150333_U, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz + 2, Blocks.field_150333_U, 0, 2);
         if (world.field_73012_v.nextInt(3) == 1) {
            world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Ghost");
            }
         }

         world.func_147465_d(cposx, cposy + 1, cposz - 1, Blocks.field_150486_ae, 2, 2);
         chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz - 1);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
         }
      }

      if (dir == 3) {
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz - 1, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz - 1, Blocks.field_150327_N, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy, cposz - 2, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx - 1, cposy + 1, cposz - 2, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz - 1, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz - 1, Blocks.field_150327_N, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy, cposz - 2, Blocks.field_150349_c, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz - 2, Blocks.field_150328_O, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz, Blocks.field_150348_b, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz - 1, Blocks.field_150333_U, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz - 2, Blocks.field_150333_U, 0, 2);
         if (world.field_73012_v.nextInt(3) == 1) {
            world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Ghost");
            }
         }

         world.func_147465_d(cposx, cposy + 1, cposz + 1, Blocks.field_150486_ae, 2, 2);
         chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz + 1);
         if (chest != null) {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
         }
      }

   }

   public void makeRobotLab(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 10;
      int length = 20;
      int height = 5;
      if (!world.field_72995_K) {
         for(int j = 0; j <= height; ++j) {
            for(int i = 0; i < width; ++i) {
               for(int k = 0; k < length; ++k) {
                  bid = Blocks.field_150350_a;
                  if (i == 0 || k == 0 || i == width - 1 || k == length - 1) {
                     bid = Blocks.field_150371_ca;
                  }

                  if (j == 0) {
                     bid = Blocks.field_150371_ca;
                     if (i == width / 2 || i == width / 2 - 1) {
                        bid = Blocks.field_150339_S;
                     }
                  }

                  if (j == height) {
                     bid = Blocks.field_150371_ca;
                     if (i == 0 || k == 0 || i == width - 1 || k == length - 1) {
                        bid = Blocks.field_150350_a;
                     }
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
               }
            }
         }

         OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + 1, cposz, Blocks.field_150350_a, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + 2, cposz, Blocks.field_150350_a, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + 1, cposz, Blocks.field_150350_a, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + 2, cposz, Blocks.field_150350_a, 0, 2);
         ItemDoor.func_150924_a(world, cposx + width / 2, cposy + 1, cposz, 3, Blocks.field_150454_av);
         ItemDoor.func_150924_a(world, cposx + width / 2 - 1, cposy + 1, cposz, 3, Blocks.field_150454_av);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 - 2, cposy + 2, cposz - 1, Blocks.field_150430_aB, 4, 2);
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + 1, cposy + 2, cposz - 1, Blocks.field_150430_aB, 4, 2);
         this.makerobomain(world, cposx, cposy, cposz + length - 1);
         this.makerobopillar(world, cposx, cposy, cposz + length / 3, 0);
         this.makerobopillar(world, cposx, cposy, cposz + length * 2 / 3, 0);
         this.makerobopillar(world, cposx, cposy, cposz + (length - 1), 0);
         this.makerobopillar(world, cposx + width - 1, cposy, cposz + length / 3, 1);
         this.makerobopillar(world, cposx + width - 1, cposy, cposz + length * 2 / 3, 1);
         this.makerobopillar(world, cposx + width - 1, cposy, cposz + (length - 1), 1);
      }
   }

   private void makerobopillar(World world, int cposx, int cposy, int cposz, int dir) {
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int j = 0; j < 5; ++j) {
         for(int i = -1; i < 2; ++i) {
            for(int k = -1; k < 2; ++k) {
               Block bid = Blocks.field_150371_ca;
               if (j == 2 || j == 3) {
                  if (k == 0 && (i == -1 || i == 1)) {
                     bid = Blocks.field_150451_bX;
                  }

                  if (i == 0 && (k == -1 || k == 1)) {
                     bid = Blocks.field_150451_bX;
                  }
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      if (dir == 0) {
         world.func_147465_d(cposx + 1, cposy + 1, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 1, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Robo-Sniper");
         }
      }

      if (dir == 1) {
         world.func_147465_d(cposx - 1, cposy + 1, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 1, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Robo-Sniper");
         }
      }

   }

   public void makerobomain(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int width = 30;
      int length = 30;
      int height = 9;
      cposx -= 10;

      for(int j = 0; j <= height; ++j) {
         for(int i = 0; i < width; ++i) {
            for(int k = 0; k < length; ++k) {
               bid = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == width - 1 || k == length - 1) {
                  bid = Blocks.field_150371_ca;
               }

               if (j == 0) {
                  bid = Blocks.field_150371_ca;
                  if (i == width / 2 || i == width / 2 - 1) {
                     bid = Blocks.field_150339_S;
                  }
               }

               if (j == height) {
                  bid = Blocks.field_150371_ca;
                  if (i == 0 || k == 0 || i == width - 1 || k == length - 1) {
                     bid = Blocks.field_150350_a;
                  }
               }

               if ((j == 1 || j == 2 || j == 3) && k == 0 && i >= width / 3 && i < width * 2 / 3) {
                  bid = Blocks.field_150350_a;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      this.makeroboaltar(world, cposx + width / 2 - 4, cposy, cposz + 6);
      this.makeroborailway(world, cposx + 3, cposy, cposz + 10);
      this.makeroboassemblyline(world, cposx + width - 4, cposy, cposz + 4);
      this.makerobotreasureroom(world, cposx + 9, cposy, cposz + 18);
      this.makerobotower(world, cposx + width / 2 - 6, cposy + height, cposz + length / 2 - 6);
   }

   public void makerobotower(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int j = 0; j < 2; ++j) {
         for(int i = 0; i < 12; ++i) {
            for(int k = 0; k < 12; ++k) {
               bid = Blocks.field_150350_a;
               if (j == 1) {
                  if (i == 0 || k == 0 || i == 11 || k == 11) {
                     bid = Blocks.field_150411_aY;
                  }

                  if (i == 0 && (k == 0 || k == 11)) {
                     bid = Blocks.field_150451_bX;
                  }

                  if (i == 11 && (k == 0 || k == 11)) {
                     bid = Blocks.field_150451_bX;
                  }
               }

               if (j == 0) {
                  bid = Blocks.field_150371_ca;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      this.makerobopillar(world, cposx + 4, cposy + 1, cposz + 4, 1);
      this.makerobopillar(world, cposx + 7, cposy + 1, cposz + 7, 0);
      this.makerobopillar(world, cposx + 4, cposy + 1, cposz + 7, 1);
      this.makerobopillar(world, cposx + 7, cposy + 1, cposz + 4, 0);

      for(int var11 = 5; var11 < 35; ++var11) {
         for(int i = 0; i < 2; ++i) {
            for(int k = 0; k < 3; ++k) {
               bid = Blocks.field_150350_a;
               if (var11 < 15) {
                  bid = Blocks.field_150371_ca;
               } else if (var11 < 25) {
                  bid = Blocks.field_150371_ca;
                  if (k == 2) {
                     bid = Blocks.field_150411_aY;
                  }
               } else {
                  bid = Blocks.field_150371_ca;
                  if (k == 1) {
                     bid = Blocks.field_150411_aY;
                  }

                  if (k == 2) {
                     bid = Blocks.field_150350_a;
                  }
               }

               OreSpawnMain.setBlockFast(world, cposx + i + 5, cposy + var11, cposz + k + 5, bid, 0, 2);
            }
         }
      }

   }

   public void makeroboaltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      TileEntityMobSpawner tileentitymobspawner = null;
      bid = Blocks.field_150339_S;

      for(int i = 0; i < 8; ++i) {
         for(int k = 0; k < 8; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy, cposz + k, bid, 0, 2);
         }
      }

      bid = Blocks.field_150371_ca;

      for(int var10 = 0; var10 < 6; ++var10) {
         for(int k = 0; k < 6; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var10 + 1, cposy + 1, cposz + k + 1, bid, 0, 2);
         }
      }

      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 1, cposz + 2, Blocks.field_150451_bX, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 2, cposz + 2, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 5, cposy + 1, cposz + 5, Blocks.field_150451_bX, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 5, cposy + 2, cposz + 5, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 5, cposy + 1, cposz + 2, Blocks.field_150451_bX, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 5, cposy + 2, cposz + 2, Blocks.field_150478_aa, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 1, cposz + 5, Blocks.field_150451_bX, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 2, cposz + 5, Blocks.field_150478_aa, 0, 2);
      world.func_147465_d(cposx + 3, cposy + 2, cposz + 3, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 3, cposy + 2, cposz + 3);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Robo-Pounder");
      }

      world.func_147465_d(cposx + 4, cposy + 2, cposz + 4, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 4, cposy + 2, cposz + 4);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Robo-Pounder");
      }

   }

   public void makeroborailway(World world, int cposx, int cposy, int cposz) {
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 0, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 0, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 1, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 1, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 2, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + 2, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 1, cposz + 2, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 2, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 3, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 3, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 4, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 4, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 5, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 5, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 6, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + 6, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 1, cposz + 6, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 6, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 7, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 7, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 8, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 8, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 9, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 9, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 10, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + 10, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 2, cposy + 1, cposz + 10, Blocks.field_150442_at, 5, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 10, Blocks.field_150318_D, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 11, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 11, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 0, cposy + 1, cposz + 12, Blocks.field_150448_aq, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 3, cposy + 1, cposz + 12, Blocks.field_150448_aq, 0, 2);
   }

   public void makeroboassemblyline(World world, int cposx, int cposy, int cposz) {
      for(int k = 0; k < 24; ++k) {
         if (k % 3 == 1) {
            OreSpawnMain.setBlockFast(world, cposx - 2, cposy + 1, cposz + k, Blocks.field_150370_cb, 1, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + 2, cposz + k, Blocks.field_150320_F, 3, 2);
            OreSpawnMain.setBlockFast(world, cposx, cposy + 3, cposz + k, Blocks.field_150404_cg, 0, 2);
         }

         if (k % 3 == 0) {
            OreSpawnMain.setBlockFast(world, cposx, cposy + 2, cposz + k, Blocks.field_150442_at, 13, 2);
         }

         OreSpawnMain.setBlockFast(world, cposx, cposy + 1, cposz + k, Blocks.field_150371_ca, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + 1, cposy + 1, cposz + k, Blocks.field_150371_ca, 0, 2);
      }

   }

   public void makerobotreasureroom(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      TileEntityMobSpawner tileentitymobspawner = null;
      chestContents = this.RobotContentsList;

      for(int j = 1; j < 7; ++j) {
         for(int i = 0; i < 12; ++i) {
            for(int k = 0; k < 8; ++k) {
               bid = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == 11 || k == 7) {
                  bid = Blocks.field_150371_ca;
               }

               if (j == 2 && i == 11) {
                  bid = Blocks.field_150411_aY;
               }

               if (j == 3 && bid != Blocks.field_150350_a) {
                  bid = Blocks.field_150411_aY;
               }

               if ((j == 1 || j == 2 || j == 3) && k == 0 && (i == 1 || i == 2)) {
                  bid = Blocks.field_150350_a;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
            }
         }
      }

      world.func_147465_d(cposx + 10, cposy + 1, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 10, cposy + 1, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Robo-Warrior");
      }

      world.func_147465_d(cposx + 8, cposy + 1, cposz + 1, Blocks.field_150486_ae, 2, 2);
      chest = this.getChestTileEntity(world, cposx + 8, cposy + 1, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx + 6, cposy + 1, cposz + 1, Blocks.field_150486_ae, 2, 2);
      chest = this.getChestTileEntity(world, cposx + 6, cposy + 1, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeKingAltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int width = 51;
      int length = 51;
      int height = 48;
      if (!world.field_72995_K) {
         for(int j = 0; j <= height + 10; ++j) {
            for(int i = -5; i < width + 5; ++i) {
               for(int k = -5; k < length + 5; ++k) {
                  bid = Blocks.field_150350_a;
                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
               }
            }
         }

         int var17 = 0;

         for(int i = 0; i < width; ++i) {
            for(int k = 0; k < length; ++k) {
               Block var24 = Blocks.field_150349_c;
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + var17, cposz + k, var24, 0, 2);

               for(int v = 1; v < 10; ++v) {
                  Block var25 = world.func_147439_a(cposx + i, cposy + var17 - v, cposz + k);
                  if (var25 == Blocks.field_150350_a || var25 == Blocks.field_150329_H || var25 == Blocks.field_150355_j) {
                     var25 = Blocks.field_150346_d;
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var17 - v, cposz + k, var25, 0, 2);
                  }
               }
            }
         }

         this.makekingcolumn(world, cposx + 1, cposy + 1, cposz + 1);
         this.makekingcolumn(world, cposx + width - 8, cposy + 1, cposz + length - 8);
         this.makekingcolumn(world, cposx + 1, cposy + 1, cposz + length - 8);
         this.makekingcolumn(world, cposx + width - 8, cposy + 1, cposz + 1);
         var17 = height - 1;
         bid = Blocks.field_150371_ca;

         for(int var15 = 0; var15 < width; ++var15) {
            for(int k = 0; k < length; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + var15, cposy + var17, cposz + k, bid, 0, 2);
            }
         }

         var17 = height;
         bid = Blocks.field_150371_ca;

         for(int var16 = -1; var16 <= width; ++var16) {
            for(int k = -1; k <= length; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + var16, cposy + var17, cposz + k, bid, 0, 2);
            }
         }

         this.makekingbackground(world, cposx + 4, cposy + 10, cposz + 9);
         this.makekingcenteraltar(world, cposx + width / 2, cposy, cposz + length / 2);
      }
   }

   private void makekingcolumn(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 5;
      int length = 5;
      int height = 44;
      if (!world.field_72995_K) {
         int j = 0;
         bid = Blocks.field_150371_ca;

         for(int i = 0; i < width + 2; ++i) {
            for(int k = 0; k < length + 2; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, meta, 2);
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j + height + 1, cposz + k, bid, meta, 2);
            }
         }

         ++cposx;
         ++cposz;
         ++cposy;

         for(int var18 = 0; var18 < height; ++var18) {
            for(int var17 = 0; var17 < width; ++var17) {
               for(int k = 0; k < length; ++k) {
                  bid = Blocks.field_150350_a;
                  if (var17 == 0 || k == 0 || var17 == width - 1 || k == length - 1) {
                     bid = Blocks.field_150371_ca;
                  }

                  if (var18 % 4 == 0 && bid != Blocks.field_150350_a && (var17 == 2 || k == 2)) {
                     bid = Blocks.field_150340_R;
                  }

                  if (var18 % 4 == 1 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150340_R;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150340_R;
                     }
                  }

                  if (var18 % 4 == 2 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150340_R;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150340_R;
                     }

                     if (var17 == 2 || k == 2) {
                        bid = Blocks.field_150475_bE;
                     }
                  }

                  if (var18 % 4 == 3 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150340_R;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150340_R;
                     }
                  }

                  meta = 0;
                  if (bid == Blocks.field_150371_ca) {
                     meta = 2;
                  }

                  OreSpawnMain.setBlockFast(world, cposx + var17, cposy + var18, cposz + k, bid, meta, 2);
               }
            }
         }

      }
   }

   private void makekingbackground(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int curz = 0;
      int cury = 0;
      int height = 33;
      int width = 33;
      bid = Blocks.field_150348_b;

      for(int m = 0; m < this.king.length; ++m) {
         int v = this.king[m];
         if (v < 0) {
            for(bid = Blocks.field_150348_b; curz < width; ++curz) {
               OreSpawnMain.setBlockFast(world, cposx, cposy + cury, cposz + curz, bid, 0, 2);
            }

            ++cury;
            curz = 0;
         } else {
            for(int n = 0; n < v; ++n) {
               OreSpawnMain.setBlockFast(world, cposx, cposy + cury, cposz + curz, bid, 0, 2);
               ++curz;
            }

            if (bid == Blocks.field_150348_b) {
               bid = Blocks.field_150371_ca;
            } else {
               bid = Blocks.field_150348_b;
            }
         }
      }

      for(int i = 0; i < width; ++i) {
         OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz + i, Blocks.field_150340_R, 0, 2);
      }

      for(int var17 = 0; var17 < width; ++var17) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + height, cposz + var17, Blocks.field_150340_R, 0, 2);
      }

      for(int var18 = -1; var18 <= height; ++var18) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + var18, cposz - 1, Blocks.field_150340_R, 0, 2);
      }

      for(int var19 = -1; var19 <= height; ++var19) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + var19, cposz + width, Blocks.field_150340_R, 0, 2);
      }

      OreSpawnMain.setBlockFast(world, cposx, cposy - 2, cposz - 2, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 1, cposz + width + 1, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 2, cposz + width + 1, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 1, cposz - 2, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz - 2, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 2, cposz + width + 1, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz + width + 1, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 2, cposz - 2, OreSpawnMain.CrystalTorch, 0, 2);
   }

   private void makekingcenteraltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 10;
      int length = 10;
      int j = 0;
      bid = Blocks.field_150371_ca;

      for(int i = -width; i <= width; ++i) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 6;
      length = 20;
      j = 0;
      bid = Blocks.field_150371_ca;

      for(int var13 = -width; var13 <= width; ++var13) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var13, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 20;
      length = 6;
      j = 0;
      bid = Blocks.field_150371_ca;

      for(int var14 = -width; var14 <= width; ++var14) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var14, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 8;
      length = 8;
      j = 1;

      for(int var15 = -width; var15 <= width; ++var15) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150371_ca;
            OreSpawnMain.setBlockFast(world, cposx + var15, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 4;
      length = 18;
      j = 1;

      for(int var16 = -width; var16 <= width; ++var16) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150371_ca;
            if (var16 == width && (k == -length || k == length)) {
               bid = Blocks.field_150368_y;
            }

            if (var16 == -width && (k == -length || k == length)) {
               bid = Blocks.field_150368_y;
            }

            OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 18;
      length = 4;
      j = 1;

      for(int var17 = -width; var17 <= width; ++var17) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150371_ca;
            if (var17 == width && (k == -length || k == length)) {
               bid = Blocks.field_150368_y;
            }

            if (var17 == -width && (k == -length || k == length)) {
               bid = Blocks.field_150368_y;
            }

            OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 7;
      length = 7;
      j = 2;
      bid = Blocks.field_150371_ca;

      for(int var18 = -width; var18 <= width; ++var18) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j, cposz + k, bid, 0, 2);
            if (var18 == width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }

            if (var18 == -width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }
         }
      }

      width = 3;
      length = 17;
      j = 2;
      bid = Blocks.field_150371_ca;

      for(int var19 = -width; var19 <= width; ++var19) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var19, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 17;
      length = 3;
      j = 2;
      bid = Blocks.field_150371_ca;

      for(int var20 = -width; var20 <= width; ++var20) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 6;
      length = 6;
      j = 3;
      bid = Blocks.field_150371_ca;

      for(int var21 = -width; var21 <= width; ++var21) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 2;
      length = 16;
      j = 3;
      bid = Blocks.field_150371_ca;

      for(int var22 = -width; var22 <= width; ++var22) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var22, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 16;
      length = 2;
      j = 3;
      bid = Blocks.field_150371_ca;

      for(int var23 = -width; var23 <= width; ++var23) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var23, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 2;
      length = 2;
      j = 4;
      bid = Blocks.field_150371_ca;

      for(int var24 = -width; var24 <= width; ++var24) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j, cposz + k, bid, 0, 2);
            if (var24 == width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }

            if (var24 == -width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }
         }
      }

      world.func_147449_b(cposx, cposy + j, cposz, Blocks.field_150486_ae);
      world.func_72921_c(cposx, cposy + j, cposz, 2, 3);
      TileEntityChest chest = this.getChestTileEntity(world, cposx, cposy + j, cposz);
      if (chest != null) {
         chest.func_70299_a(13, new ItemStack(OreSpawnMain.TheKingEgg));
      }

   }

   public void makeLeonNest(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int rad = 10;
      int dist = 0;
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int j = 0; j <= rad; ++j) {
         for(int i = -rad; i <= rad; ++i) {
            for(int k = -rad; k <= rad; ++k) {
               Block var16 = Blocks.field_150350_a;
               dist = j * j + i * i + k * k;
               dist = (int)Math.sqrt((double)dist);
               if (dist <= rad) {
                  if (dist >= rad - 2) {
                     int which = world.field_73012_v.nextInt(6);
                     if (which == 0) {
                        var16 = Blocks.field_150362_t;
                     }

                     if (which == 1) {
                        var16 = Blocks.field_150364_r;
                     }

                     if (which == 2) {
                        var16 = Blocks.field_150344_f;
                     }

                     if (which == 3) {
                        var16 = Blocks.field_150346_d;
                     }

                     if (which == 4) {
                        var16 = Blocks.field_150347_e;
                     }

                     if (which == 5) {
                        var16 = Blocks.field_150341_Y;
                     }
                  }

                  OreSpawnMain.setBlockFast(world, cposx + i, cposy - j, cposz + k, (Block)var16, 0, 2);
               }
            }
         }
      }

      for(int var15 = 1; var15 <= 5; ++var15) {
         for(int i = -rad; i <= rad; ++i) {
            for(int k = -rad; k <= rad; ++k) {
               bid = Blocks.field_150350_a;
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + var15, cposz + k, bid, 0, 2);
            }
         }
      }

      world.func_147465_d(cposx, cposy - (rad - 4), cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy - (rad - 4), cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Leonopteryx");
      }

   }

   public void makeCephadromeAltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 4;
      int length = 4;
      int j = 0;
      bid = Blocks.field_150347_e;

      for(int i = -width; i <= width; ++i) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 3;
      length = 3;
      j = 1;
      bid = Blocks.field_150347_e;

      for(int var12 = -width; var12 <= width; ++var12) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150347_e;
            if (k == 0 || var12 == 0) {
               bid = Blocks.field_150417_aV;
            }

            if ((k == -length || k == length) && (var12 == -width || var12 == width)) {
               bid = Blocks.field_150417_aV;
            }

            OreSpawnMain.setBlockFast(world, cposx + var12, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 3;
      length = 3;
      j = 2;

      for(int var13 = -width; var13 <= width; ++var13) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150350_a;
            if ((k == -length || k == length) && (var13 == -width || var13 == width)) {
               bid = Blocks.field_150417_aV;
            }

            OreSpawnMain.setBlockFast(world, cposx + var13, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 3;
      length = 3;
      j = 3;

      for(int var14 = -width; var14 <= width; ++var14) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150350_a;
            if ((k == -length || k == length) && (var14 == -width || var14 == width)) {
               bid = Blocks.field_150377_bs;
            }

            OreSpawnMain.setBlockFast(world, cposx + var14, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 3;
      length = 3;
      j = 4;

      for(int var15 = -width; var15 <= width; ++var15) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150350_a;
            if ((k == -length || k == length) && (var15 == -width || var15 == width)) {
               bid = OreSpawnMain.ExtremeTorch;
            }

            OreSpawnMain.setBlockFast(world, cposx + var15, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 2;
      length = 2;
      j = 2;
      bid = Blocks.field_150347_e;

      for(int var16 = -width; var16 <= width; ++var16) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150347_e;
            if (k == 0 || var16 == 0) {
               bid = Blocks.field_150417_aV;
            }

            if ((k == -length || k == length) && (var16 == -width || var16 == width)) {
               bid = Blocks.field_150417_aV;
            }

            OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 1;
      length = 1;
      j = 3;
      bid = Blocks.field_150347_e;

      for(int var17 = -width; var17 <= width; ++var17) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150347_e;
            if (k == 0 && var17 == 0) {
               bid = OreSpawnMain.MyEyeOfEnderBlock;
            }

            if ((k == -length || k == length) && (var17 == -width || var17 == width)) {
               bid = Blocks.field_150377_bs;
            }

            OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j, cposz + k, bid, 0, 2);
         }
      }

   }

   public void makeCrystalBattleTower(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      float radius = 10.0F;

      for(int j = 0; j <= 20; ++j) {
         Block blk = OreSpawnMain.CrystalStone;
         if (j % 5 == 0) {
            for(float currad = 0.0F; currad < radius; currad += 0.33F) {
               for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
                  float curx = (float)((double)currad * Math.cos(Math.toRadians((double)curdeg)));
                  float curz = (float)((double)currad * Math.sin(Math.toRadians((double)curdeg)));
                  this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + j, (int)((float)cposz + curz + 0.5F), blk);
               }
            }
         } else {
            float currad = 10.0F;

            for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
               float curx = (float)((double)currad * Math.cos(Math.toRadians((double)curdeg)));
               float curz = (float)((double)currad * Math.sin(Math.toRadians((double)curdeg)));
               blk = OreSpawnMain.CrystalStone;
               if (j % 5 >= 1 && j % 5 <= 3 && (curdeg < 10.0F || curdeg > 350.0F)) {
                  blk = Blocks.field_150350_a;
               }

               this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + j, (int)((float)cposz + curz + 0.5F), blk);
            }
         }
      }

      radius = 10.0F;

      for(int var18 = 21; var18 <= 22; ++var18) {
         Block blk = OreSpawnMain.CrystalCrystal;
         float currad = 10.0F;

         for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
            float curx = (float)((double)currad * Math.cos(Math.toRadians((double)curdeg)));
            float curz = (float)((double)currad * Math.sin(Math.toRadians((double)curdeg)));
            this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), cposy + var18, (int)((float)cposz + curz + 0.5F), blk);
         }
      }

      int var19 = 1;
      chestContents = this.CrystalBattleTowerRatContentsList;
      world.func_147465_d(cposx, cposy + var19 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rat");
      }

      world.func_147465_d(cposx, cposy + var19 + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rat");
      }

      world.func_147465_d(cposx, cposy + var19, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + var19, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

      var19 = 6;
      chestContents = this.CrystalBattleTowerDungeonBeastContentsList;
      world.func_147465_d(cposx, cposy + var19 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      world.func_147465_d(cposx, cposy + var19 + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      world.func_147465_d(cposx, cposy + var19, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + var19, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

      var19 = 11;
      chestContents = this.CrystalBattleTowerUrchinContentsList;
      world.func_147465_d(cposx, cposy + var19 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Crystal Urchin");
      }

      world.func_147465_d(cposx, cposy + var19 + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Crystal Urchin");
      }

      world.func_147465_d(cposx, cposy + var19, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + var19, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

      var19 = 16;
      chestContents = this.CrystalBattleTowerRotatorContentsList;
      world.func_147465_d(cposx, cposy + var19 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx, cposy + var19 + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx, cposy + var19, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + var19, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

      var19 = 21;
      chestContents = this.CrystalBattleTowerVortexContentsList;
      world.func_147465_d(cposx, cposy + var19 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Vortex");
      }

      world.func_147465_d(cposx, cposy + var19 + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + var19 + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Vortex");
      }

      world.func_147465_d(cposx, cposy + var19, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + var19, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(6));
      }

   }

   public void makeGirlfriendIsland(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.DamselContentsList;

      for(int i = -5; i <= 5; ++i) {
         int k = 3;
         if (i == -5 || i == 5) {
            k = 1;
         }

         if (i == -4 || i == 4) {
            k = 2;
         }

         if (i == -3 || i == 3) {
            k = 2;
         }

         for(int j = -k; j <= k; ++j) {
            this.FastSetBlock(world, cposx + i, cposy, cposz + j, Blocks.field_150354_m);
            this.FastSetBlock(world, cposx + i, cposy - 1, cposz + j, Blocks.field_150348_b);
         }
      }

      for(int var12 = -2; var12 <= 2; ++var12) {
         for(int j = -2; j <= 2; ++j) {
            this.FastSetBlock(world, cposx + var12, cposy + 3, cposz + j, Blocks.field_150362_t);
         }
      }

      this.FastSetBlock(world, cposx, cposy + 4, cposz, Blocks.field_150362_t);
      this.FastSetBlock(world, cposx, cposy + 3, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 2, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 1, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      world.func_147465_d(cposx + 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Girlfriend");
      }

      world.func_147465_d(cposx - 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Boyfriend");
      }

      world.func_147465_d(cposx, cposy + 3, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Gold Fish");
      }

      world.func_147465_d(cposx, cposy + 3, cposz - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Gold Fish");
      }

      world.func_147465_d(cposx, cposy + 1, cposz - 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz - 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx, cposy + 1, cposz + 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeGreenhouseDungeon(World world, int cposx, int cposy, int cposz) {
      int height = 7;
      int width = 15;
      int length = 23;
      int t = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.GreenhouseContentsList;

      for(int i = 0; i < length; ++i) {
         for(int k = 0; k < width; ++k) {
            for(int j = 0; j < height; ++j) {
               Block blk = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == length - 1 || k == width - 1) {
                  blk = Blocks.field_150359_w;
               }

               if (j == height - 1) {
                  blk = Blocks.field_150339_S;
                  if (i % 4 == 3 && k % 4 == 3) {
                     blk = Blocks.field_150426_aN;
                  }

                  if (k % 4 == 1) {
                     blk = Blocks.field_150359_w;
                  }
               }

               if (j == 0) {
                  blk = Blocks.field_150349_c;
                  if (i != 0 && k != 0 && i != length - 1 && k != width - 1 && i % 3 == 2) {
                     blk = Blocks.field_150355_j;
                  }
               }

               if (j == 1 && i != 0 && k != 0 && i != length - 1 && k != width - 1 && i % 3 != 2 && world.field_73012_v.nextInt(3) != 1) {
                  Block var16 = Blocks.field_150458_ak;
                  this.FastSetBlock(world, cposx + i, cposy + j - 1, cposz + k, var16);
                  t = world.field_73012_v.nextInt(20);
                  blk = Blocks.field_150350_a;
                  if (t == 0) {
                     blk = Blocks.field_150327_N;
                  }

                  if (t == 1) {
                     blk = Blocks.field_150328_O;
                  }

                  if (t == 2) {
                     blk = Blocks.field_150338_P;
                  }

                  if (t == 3) {
                     blk = Blocks.field_150337_Q;
                  }

                  if (t == 4) {
                     blk = Blocks.field_150464_aj;
                  }

                  if (t == 5) {
                     blk = Blocks.field_150459_bM;
                  }

                  if (t == 6) {
                     blk = Blocks.field_150469_bN;
                  }

                  if (t == 7) {
                     blk = Blocks.field_150436_aH;
                  }

                  if (t == 9) {
                     blk = OreSpawnMain.MyCornPlant1;
                  }

                  if (t == 10) {
                     blk = OreSpawnMain.MyTomatoPlant1;
                  }

                  if (t == 11) {
                     blk = OreSpawnMain.MyStrawberryPlant;
                  }

                  if (t == 12) {
                     blk = OreSpawnMain.MyButterflyPlant;
                  }

                  if (t == 13) {
                     blk = OreSpawnMain.MyMothPlant;
                  }

                  if (t == 14) {
                     blk = OreSpawnMain.MyRadishPlant;
                  }

                  if (t == 15) {
                     blk = OreSpawnMain.MyLettucePlant1;
                  }

                  if (t == 16) {
                     blk = OreSpawnMain.MyFlowerPinkBlock;
                  }

                  if (t == 17) {
                     blk = OreSpawnMain.MyFlowerBlueBlock;
                  }

                  if (t == 18) {
                     blk = OreSpawnMain.MyQuinoaPlant1;
                  }

                  if (t == 19) {
                     blk = OreSpawnMain.MyRicePlant;
                  }
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, blk);
            }
         }
      }

      for(int var17 = 0; var17 < length; ++var17) {
         for(int k = 0; k < width; ++k) {
            for(int j = height; j <= height + 6; ++j) {
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }
      }

      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + 1, cposz, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2, cposy + 2, cposz, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + 1, cposz, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 1, cposy + 2, cposz, Blocks.field_150350_a, 0, 2);
      ItemDoor.func_150924_a(world, cposx + width / 2, cposy + 1, cposz, 3, Blocks.field_150454_av);
      ItemDoor.func_150924_a(world, cposx + width / 2 - 1, cposy + 1, cposz, 3, Blocks.field_150454_av);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 2, cposy + 2, cposz, Blocks.field_150348_b, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 1, cposy + 2, cposz, Blocks.field_150348_b, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 - 2, cposy + 2, cposz - 1, Blocks.field_150430_aB, 4, 2);
      OreSpawnMain.setBlockFast(world, cposx + width / 2 + 1, cposy + 2, cposz - 1, Blocks.field_150430_aB, 4, 2);
      int var18 = length / 2;
      int k = width / 2;
      int j = height + 1;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Triffid");
      }

      j = height + 2;
      world.func_147465_d(cposx + var18, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var18, cposy + j, cposz + k);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Triffid");
      }

      world.func_147465_d(cposx + var18, cposy + height, cposz + k, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + var18, cposy + height, cposz + k);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeMonsterIsland(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      String monster = "Sea Viper";
      chestContents = this.MonsterIslandContentsList;
      if (world.field_73012_v.nextInt(2) == 0) {
         monster = "Sea Monster";
      }

      for(int i = -5; i <= 5; ++i) {
         int k = 3;
         if (i == -5 || i == 5) {
            k = 1;
         }

         if (i == -4 || i == 4) {
            k = 2;
         }

         if (i == -3 || i == 3) {
            k = 2;
         }

         for(int j = -k; j <= k; ++j) {
            this.FastSetBlock(world, cposx + i, cposy, cposz + j, Blocks.field_150354_m);
            this.FastSetBlock(world, cposx + i, cposy - 1, cposz + j, Blocks.field_150348_b);
         }
      }

      for(int var13 = -2; var13 <= 2; ++var13) {
         for(int j = -2; j <= 2; ++j) {
            this.FastSetBlock(world, cposx + var13, cposy + 3, cposz + j, Blocks.field_150362_t);
         }
      }

      this.FastSetBlock(world, cposx, cposy + 4, cposz, Blocks.field_150362_t);
      this.FastSetBlock(world, cposx, cposy + 3, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 2, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx, cposy + 1, cposz, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx + 1, cposy + 3, cposz - 1, Blocks.field_150364_r);
      this.FastSetBlock(world, cposx - 1, cposy + 3, cposz + 1, Blocks.field_150364_r);
      world.func_147465_d(cposx + 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a(monster);
      }

      world.func_147465_d(cposx - 1, cposy + 3, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 3, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a(monster);
      }

      world.func_147465_d(cposx, cposy + 3, cposz + 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz + 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a(monster);
      }

      world.func_147465_d(cposx, cposy + 3, cposz - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 3, cposz - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a(monster);
      }

      world.func_147465_d(cposx, cposy + 1, cposz - 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz - 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx, cposy + 1, cposz + 1, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx, cposy + 1, cposz + 1);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeNightmareRookery(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      String monster = "Nightmare";
      chestContents = this.NightmareRookeryContentsList;
      int h = 0;
      int k = 0;
      int j = 0;
      int i = 0;

      for(int var14 = -5; var14 <= 20; ++var14) {
         k += world.field_73012_v.nextInt(3) - 1;
         h = world.field_73012_v.nextInt(20) + 1;

         for(int var16 = 0; var16 < h; ++var16) {
            this.FastSetBlock(world, cposx + var14, cposy + var16, cposz + k, Blocks.field_150348_b);
            if (world.field_73012_v.nextInt(var16 + 5) == 1) {
               this.FastSetBlock(world, cposx + var14 + 1, cposy + var16, cposz + k, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var16 + 5) == 1) {
               this.FastSetBlock(world, cposx + var14 - 1, cposy + var16, cposz + k, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var16 + 5) == 1) {
               this.FastSetBlock(world, cposx + var14, cposy + var16, cposz + k + 1, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var16 + 5) == 1) {
               this.FastSetBlock(world, cposx + var14, cposy + var16, cposz + k - 1, Blocks.field_150348_b);
            }

            if (var16 >= 18) {
               world.func_147465_d(cposx + var14, cposy + var16 + 2, cposz + k, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var14, cposy + var16 + 2, cposz + k);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(monster);
               }

               world.func_147465_d(cposx + var14, cposy + var16 + 1, cposz + k, Blocks.field_150486_ae, 0, 2);
               chest = this.getChestTileEntity(world, cposx + var14, cposy + var16 + 1, cposz + k);
               if (chest != null) {
                  WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
               }
               break;
            }
         }
      }

      for(int var15 = -5; var15 <= 20; ++var15) {
         k += world.field_73012_v.nextInt(3) - 1;
         h = world.field_73012_v.nextInt(20) + 1;

         for(int var17 = 0; var17 < h; ++var17) {
            this.FastSetBlock(world, cposx + var15, cposy + var17, cposz + k, Blocks.field_150348_b);
            if (world.field_73012_v.nextInt(var17 + 5) == 1) {
               this.FastSetBlock(world, cposx + var15 + 1, cposy + var17, cposz + k, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var17 + 5) == 1) {
               this.FastSetBlock(world, cposx + var15 - 1, cposy + var17, cposz + k, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var17 + 5) == 1) {
               this.FastSetBlock(world, cposx + var15, cposy + var17, cposz + k + 1, Blocks.field_150348_b);
            }

            if (world.field_73012_v.nextInt(var17 + 5) == 1) {
               this.FastSetBlock(world, cposx + var15, cposy + var17, cposz + k - 1, Blocks.field_150348_b);
            }

            if (var17 >= 18) {
               world.func_147465_d(cposx + var15, cposy + var17 + 2, cposz + k, Blocks.field_150474_ac, 0, 2);
               tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var15, cposy + var17 + 2, cposz + k);
               if (tileentitymobspawner != null) {
                  tileentitymobspawner.func_145881_a().func_98272_a(monster);
               }

               world.func_147465_d(cposx + var15, cposy + var17 + 1, cposz + k, Blocks.field_150486_ae, 0, 2);
               chest = this.getChestTileEntity(world, cposx + var15, cposy + var17 + 1, cposz + k);
               if (chest != null) {
                  WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 4 + world.field_73012_v.nextInt(5));
               }
               break;
            }
         }
      }

   }

   public void makeStinkyHouse(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.StinkyHouseContentsList;
      int height = 2;
      int width = 9;
      int length = 12;
      int yardwidth = 16;
      int yardlength = 24;

      for(int i = 0; i <= yardlength; ++i) {
         for(int k = 0; k <= yardwidth; ++k) {
            Block bid = Blocks.field_150350_a;
            if (i == 0 || i == yardlength || k == 0 || k == yardwidth) {
               bid = Blocks.field_150422_aJ;
            }

            if (bid == Blocks.field_150422_aJ && world.field_73012_v.nextInt(3) == 1) {
               bid = Blocks.field_150350_a;
            }

            if (bid == Blocks.field_150350_a && world.field_73012_v.nextInt(10) == 1) {
               bid = Blocks.field_150330_I;
            }

            if (bid != Blocks.field_150350_a) {
               this.FastSetBlock(world, cposx + i - 5, cposy + 1, cposz + k - 4, bid);
            }
         }
      }

      for(int var17 = 0; var17 <= length; ++var17) {
         for(int k = 0; k <= width; ++k) {
            for(int j = 0; j <= height; ++j) {
               Block bid = Blocks.field_150350_a;
               if (var17 == 0 || var17 == length || k == 0 || k == width) {
                  bid = Blocks.field_150344_f;
               }

               if (bid == Blocks.field_150344_f && j == 1 && (var17 == 1 || var17 == length - 1 || k == 1 || k == width - 1)) {
                  bid = Blocks.field_150410_aZ;
               }

               if (j == height) {
                  bid = Blocks.field_150344_f;
               }

               if (world.field_73012_v.nextInt(10) == 1) {
                  bid = Blocks.field_150350_a;
               }

               if ((j == 0 || j == 1) && var17 == 0 && (k == width / 2 || k == width / 2 + 1)) {
                  bid = Blocks.field_150350_a;
               }

               this.FastSetBlock(world, cposx + var17, cposy + j + 1, cposz + k, bid);
            }
         }
      }

      world.func_147465_d(cposx + 2, cposy + 1, cposz + 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 2, cposy + 1, cposz + 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Stink Bug");
      }

      world.func_147465_d(cposx + length - 2, cposy + 1, cposz + width - 2, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + length - 2, cposy + 1, cposz + width - 2);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Stinky");
      }

      world.func_147465_d(cposx + length / 2, cposy + 1, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + length / 2, cposy + 1, cposz + width / 2);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 8 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeRubberDuckyPond(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.RubberDuckyContentsList;

      for(int i = 0; i < 2; ++i) {
         world.func_147465_d(cposx + i, cposy + 6, cposz, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + i, cposy + 6, cposz);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Rubber Ducky");
         }
      }

      world.func_147465_d(cposx, cposy + 5, cposz, Blocks.field_150486_ae, 0, 2);
      world.func_147465_d(cposx + 1, cposy + 5, cposz, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + 5, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 8 + world.field_73012_v.nextInt(5));
      }

      world.func_147465_d(cposx, cposy + 4, cposz, Blocks.field_150359_w, 0, 2);
      world.func_147465_d(cposx + 1, cposy + 4, cposz, Blocks.field_150359_w, 0, 2);

      for(int var11 = 0; var11 < 2; ++var11) {
         world.func_147465_d(cposx + var11, cposy + 3, cposz, Blocks.field_150355_j, 0, 3);
      }

      world.func_147465_d(cposx - 1, cposy + 3, cposz, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx + 2, cposy + 3, cposz, Blocks.field_150358_i, 0, 3);

      for(int var12 = 0; var12 < 12; ++var12) {
         for(int k = 0; k < 11; ++k) {
            Block var13 = Blocks.field_150355_j;
            if (var12 == 0 || k == 0 || var12 == 11 || k == 10) {
               var13 = Blocks.field_150354_m;
            }

            this.FastSetBlock(world, cposx + var12 - 5, cposy, cposz + k - 5, (Block)var13);
            Block var14 = Blocks.field_150350_a;
            this.FastSetBlock(world, cposx + var12 - 5, cposy + 1, cposz + k - 5, var14);
            this.FastSetBlock(world, cposx + var12 - 5, cposy + 2, cposz + k - 5, var14);
         }
      }

   }

   public void makeWhiteHouse(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      this.makefountain(world, cposx - 5, cposy, cposz - 15);
      this.makefountain(world, cposx + 15, cposy, cposz - 15);
      this.makewalkway(world, cposx + 7, cposy, cposz - 15);
      this.makewhbase(world, cposx - 4, cposy, cposz - 6);
      this.makewhwalls(world, cposx - 3, cposy + 2, cposz - 5);
      this.makewhroof(world, cposx - 4, cposy, cposz - 6);
      this.makewhinterior(world, cposx - 1, cposy + 2, cposz - 3);
   }

   private void makefountain(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int i = 0; i < 7; ++i) {
         for(int k = 0; k < 5; ++k) {
            for(int j = 0; j < 15; ++j) {
               bid = Blocks.field_150355_j;
               if (i == 0 || k == 0 || i == 6 || k == 4) {
                  bid = Blocks.field_150371_ca;
               }

               if (j == 0) {
                  bid = Blocks.field_150371_ca;
               }

               if (j == 1 && i == 3 && k == 2) {
                  bid = Blocks.field_150426_aN;
               }

               if (j > 1) {
                  bid = Blocks.field_150350_a;
                  if (j <= 4 && i == 3 && k == 2) {
                     bid = Blocks.field_150371_ca;
                  }
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, bid);
            }
         }
      }

      world.func_147465_d(cposx + 3, cposy + 5, cposz + 2, Blocks.field_150355_j, 0, 3);
      world.func_147465_d(cposx + 2, cposy + 5, cposz + 2, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx + 4, cposy + 5, cposz + 2, Blocks.field_150358_i, 0, 3);
   }

   private void makewalkway(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int i = 0; i < 3; ++i) {
         for(int k = 0; k < 10; ++k) {
            for(int j = 0; j < 15; ++j) {
               bid = Blocks.field_150371_ca;
               if (j == 1) {
                  bid = Blocks.field_150350_a;
                  if (k > 6) {
                     bid = Blocks.field_150371_ca;
                  }
               }

               if (j > 1) {
                  bid = Blocks.field_150350_a;
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, bid);
            }
         }
      }

   }

   private void makewhbase(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int i = 0; i < 25; ++i) {
         for(int k = 0; k < 25; ++k) {
            bid = Blocks.field_150371_ca;
            this.FastSetBlock(world, cposx + i, cposy + 1, cposz + k, bid);
            if ((i == 0 || i == 24) && (k == 0 || k == 24)) {
               this.FastSetBlock(world, cposx + i, cposy + 2, cposz + k, OreSpawnMain.CrystalTorch);
            }
         }
      }

      for(int var9 = 1; var9 < 24; ++var9) {
         for(int k = 1; k < 24; ++k) {
            bid = Blocks.field_150371_ca;
            this.FastSetBlock(world, cposx + var9, cposy + 2, cposz + k, bid);
         }
      }

   }

   private void makewhwalls(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int i = 0; i < 23; ++i) {
         for(int k = 0; k < 23; ++k) {
            for(int j = 0; j < 6; ++j) {
               bid = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == 22 || k == 22) {
                  bid = Blocks.field_150371_ca;
               }

               if (j != 0 && bid != Blocks.field_150350_a) {
                  if (k == 22) {
                     if ((j & 1) == 1) {
                        if ((i & 1) == 0 || (k & 1) == 0) {
                           bid = Blocks.field_150410_aZ;
                        }
                     } else if ((i & 1) == 1 || (k & 1) == 1) {
                        bid = Blocks.field_150410_aZ;
                     }
                  } else if (k != 0) {
                     if ((j & 1) == 1) {
                        if (i == 2 || k == 2 || i == 20 || k == 20) {
                           bid = Blocks.field_150410_aZ;
                        }
                     } else if (i == 1 || k == 1 || i == 21 || k == 21) {
                        bid = Blocks.field_150410_aZ;
                     }

                     if (j > 0 && j < 5 && k > 7 && k < 15) {
                        bid = Blocks.field_150410_aZ;
                     }
                  } else if ((j & 1) == 1) {
                     if (i == 2 || k == 2 || i == 20 || k == 20) {
                        bid = Blocks.field_150410_aZ;
                     }
                  } else if (i == 1 || k == 1 || i == 21 || k == 21) {
                     bid = Blocks.field_150410_aZ;
                  }
               }

               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, bid);
            }
         }
      }

      OreSpawnMain.setBlockFast(world, cposx + 11, cposy, cposz, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + 11, cposy + 1, cposz, Blocks.field_150350_a, 0, 2);
      ItemDoor.func_150924_a(world, cposx + 11, cposy, cposz, 3, Blocks.field_150454_av);
      OreSpawnMain.setBlockFast(world, cposx + 12, cposy + 1, cposz - 1, Blocks.field_150430_aB, 4, 2);
   }

   private void makewhroof(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;

      for(int j = 0; j < 13; ++j) {
         for(int i = 0; i < 25 - 2 * j; ++i) {
            for(int k = 0; k < 25 - 2 * j; ++k) {
               bid = Blocks.field_150350_a;
               if (i == 0 || k == 0 || i == 24 - 2 * j || k == 24 - 2 * j) {
                  bid = Blocks.field_150371_ca;
               }

               if (j == 0 && bid != Blocks.field_150350_a && (i + k & 1) == 1) {
                  bid = Blocks.field_150475_bE;
               }

               if (j == 12) {
                  bid = Blocks.field_150475_bE;
               }

               this.FastSetBlock(world, cposx + i + j, cposy + 8 + j, cposz + k + j, bid);
               if ((i == 0 || i == 24 - 2 * j) && (k == 0 || k == 24 - 2 * j)) {
                  this.FastSetBlock(world, cposx + i + j, cposy + 8 + j + 1, cposz + k + j, OreSpawnMain.CrystalTorch);
               }
            }
         }
      }

      bid = Blocks.field_150422_aJ;
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 11, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 10, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 9, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 8, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 7, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 6, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 5, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 4, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 3, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 2, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 1, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 0, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 11, cposy + 8 + 0, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 13, cposy + 8 + 0, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 0, cposz + 11, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 0, cposz + 13, bid);
      bid = OreSpawnMain.CrystalTorch;
      this.FastSetBlock(world, cposx + 11, cposy + 8 + 1, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 13, cposy + 8 + 1, cposz + 12, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 1, cposz + 11, bid);
      this.FastSetBlock(world, cposx + 12, cposy + 8 + 1, cposz + 13, bid);
   }

   private void makewhinterior(World world, int cposx, int cposy, int cposz) {
      int zoff = 1;
      int xoff = 0;

      for(int i = 0; i < 8; ++i) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + i, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + i, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + i, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + i, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      xoff = 11;

      for(int var14 = 0; var14 < 8; ++var14) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + var14, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var14, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var14, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var14, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      zoff = 7;
      xoff = 0;

      for(int var15 = 0; var15 < 8; ++var15) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + var15, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var15, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var15, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var15, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      xoff = 11;

      for(int var16 = 0; var16 < 8; ++var16) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + var16, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var16, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var16, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var16, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      zoff = 13;
      xoff = 0;

      for(int var17 = 0; var17 < 8; ++var17) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + var17, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var17, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var17, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var17, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      xoff = 11;

      for(int var18 = 0; var18 < 8; ++var18) {
         OreSpawnMain.setBlockFast(world, cposx + xoff + var18, cposy, cposz + zoff, Blocks.field_150370_cb, 3, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var18, cposy, cposz + zoff + 1, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var18, cposy, cposz + zoff + 2, Blocks.field_150326_M, 1, 2);
         OreSpawnMain.setBlockFast(world, cposx + xoff + var18, cposy, cposz + zoff + 3, Blocks.field_150370_cb, 2, 2);
      }

      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.WhiteHouseContentsList;
      zoff = 18;
      xoff = 2;
      world.func_147465_d(cposx + xoff, cposy + 1, cposz + zoff, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff, cposy + 1, cposz + zoff);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Criminal");
      }

      world.func_147465_d(cposx + xoff, cposy, cposz + zoff, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + xoff, cposy, cposz + zoff);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      xoff = 6;
      world.func_147465_d(cposx + xoff, cposy + 1, cposz + zoff, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff, cposy + 1, cposz + zoff);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Criminal");
      }

      world.func_147465_d(cposx + xoff, cposy, cposz + zoff, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + xoff, cposy, cposz + zoff);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      xoff = 12;
      world.func_147465_d(cposx + xoff, cposy + 1, cposz + zoff, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff, cposy + 1, cposz + zoff);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Criminal");
      }

      world.func_147465_d(cposx + xoff, cposy, cposz + zoff, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + xoff, cposy, cposz + zoff);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

      xoff = 16;
      world.func_147465_d(cposx + xoff, cposy + 1, cposz + zoff, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + xoff, cposy + 1, cposz + zoff);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Criminal");
      }

      world.func_147465_d(cposx + xoff, cposy, cposz + zoff, Blocks.field_150486_ae, 0, 2);
      chest = this.getChestTileEntity(world, cposx + xoff, cposy, cposz + zoff);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 3 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeQueenAltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int width = 51;
      int length = 51;
      int height = 48;
      if (!world.field_72995_K) {
         for(int j = 0; j <= height + 10; ++j) {
            for(int i = -5; i < width + 5; ++i) {
               for(int k = -5; k < length + 5; ++k) {
                  bid = Blocks.field_150350_a;
                  OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
               }
            }
         }

         int var17 = 0;

         for(int i = 0; i < width; ++i) {
            for(int k = 0; k < length; ++k) {
               Block var24 = Blocks.field_150349_c;
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + var17, cposz + k, var24, 0, 2);

               for(int v = 1; v < 10; ++v) {
                  Block var25 = world.func_147439_a(cposx + i, cposy + var17 - v, cposz + k);
                  if (var25 == Blocks.field_150350_a || var25 == Blocks.field_150329_H || var25 == Blocks.field_150355_j) {
                     var25 = Blocks.field_150346_d;
                     OreSpawnMain.setBlockFast(world, cposx + i, cposy + var17 - v, cposz + k, var25, 0, 2);
                  }
               }
            }
         }

         this.makequeencolumn(world, cposx + 1, cposy + 1, cposz + 1);
         this.makequeencolumn(world, cposx + width - 8, cposy + 1, cposz + length - 8);
         this.makequeencolumn(world, cposx + 1, cposy + 1, cposz + length - 8);
         this.makequeencolumn(world, cposx + width - 8, cposy + 1, cposz + 1);
         var17 = height - 1;
         bid = Blocks.field_150343_Z;

         for(int var15 = 0; var15 < width; ++var15) {
            for(int k = 0; k < length; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + var15, cposy + var17, cposz + k, bid, 0, 2);
            }
         }

         var17 = height;
         bid = Blocks.field_150343_Z;

         for(int var16 = -1; var16 <= width; ++var16) {
            for(int k = -1; k <= length; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + var16, cposy + var17, cposz + k, bid, 0, 2);
            }
         }

         this.makequeenbackground(world, cposx + 4, cposy + 10, cposz + 9);
         this.makequeencenteraltar(world, cposx + width / 2, cposy, cposz + length / 2);
      }
   }

   private void makequeencolumn(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 5;
      int length = 5;
      int height = 44;
      if (!world.field_72995_K) {
         int j = 0;
         bid = Blocks.field_150343_Z;

         for(int i = 0; i < width + 2; ++i) {
            for(int k = 0; k < length + 2; ++k) {
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, meta, 2);
               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j + height + 1, cposz + k, bid, meta, 2);
            }
         }

         ++cposx;
         ++cposz;
         ++cposy;

         for(int var18 = 0; var18 < height; ++var18) {
            for(int var17 = 0; var17 < width; ++var17) {
               for(int k = 0; k < length; ++k) {
                  bid = Blocks.field_150350_a;
                  if (var17 == 0 || k == 0 || var17 == width - 1 || k == length - 1) {
                     bid = Blocks.field_150343_Z;
                  }

                  if (var18 % 4 == 0 && bid != Blocks.field_150350_a && (var17 == 2 || k == 2)) {
                     bid = Blocks.field_150451_bX;
                  }

                  if (var18 % 4 == 1 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150451_bX;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150451_bX;
                     }
                  }

                  if (var18 % 4 == 2 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150451_bX;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150451_bX;
                     }

                     if (var17 == 2 || k == 2) {
                        bid = OreSpawnMain.MyBlockAmethystBlock;
                     }
                  }

                  if (var18 % 4 == 3 && bid != Blocks.field_150350_a) {
                     if (var17 == 1 || k == 1) {
                        bid = Blocks.field_150451_bX;
                     }

                     if (var17 == 3 || k == 3) {
                        bid = Blocks.field_150451_bX;
                     }
                  }

                  meta = 0;
                  OreSpawnMain.setBlockFast(world, cposx + var17, cposy + var18, cposz + k, bid, meta, 2);
               }
            }
         }

      }
   }

   private void makequeenbackground(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int curz = 0;
      int cury = 0;
      int height = 33;
      int width = 33;
      bid = Blocks.field_150348_b;

      for(int m = 0; m < this.queen.length; ++m) {
         int v = this.queen[m];
         if (v < 0) {
            for(bid = Blocks.field_150348_b; curz < width; ++curz) {
               OreSpawnMain.setBlockFast(world, cposx, cposy + cury, cposz + curz, bid, 0, 2);
            }

            ++cury;
            curz = 0;
         } else {
            for(int n = 0; n < v; ++n) {
               OreSpawnMain.setBlockFast(world, cposx, cposy + cury, cposz + curz, bid, 0, 2);
               ++curz;
            }

            if (bid == Blocks.field_150348_b) {
               bid = OreSpawnMain.MyBlockRubyBlock;
            } else {
               bid = Blocks.field_150348_b;
            }
         }
      }

      for(int i = 0; i < width; ++i) {
         OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz + i, Blocks.field_150484_ah, 0, 2);
      }

      for(int var17 = 0; var17 < width; ++var17) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + height, cposz + var17, Blocks.field_150484_ah, 0, 2);
      }

      for(int var18 = -1; var18 <= height; ++var18) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + var18, cposz - 1, Blocks.field_150484_ah, 0, 2);
      }

      for(int var19 = -1; var19 <= height; ++var19) {
         OreSpawnMain.setBlockFast(world, cposx, cposy + var19, cposz + width, Blocks.field_150484_ah, 0, 2);
      }

      OreSpawnMain.setBlockFast(world, cposx, cposy - 2, cposz - 2, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 1, cposz + width + 1, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 2, cposz + width + 1, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 1, cposz - 2, Blocks.field_150484_ah, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz - 2, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 2, cposz + width + 1, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy - 1, cposz + width + 1, OreSpawnMain.CrystalTorch, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx, cposy + height + 2, cposz - 2, OreSpawnMain.CrystalTorch, 0, 2);
   }

   private void makequeencenteraltar(World world, int cposx, int cposy, int cposz) {
      Block bid = Blocks.field_150350_a;
      int meta = 0;
      int width = 10;
      int length = 10;
      int j = 0;
      bid = Blocks.field_150343_Z;

      for(int i = -width; i <= width; ++i) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 6;
      length = 20;
      j = 0;
      bid = Blocks.field_150343_Z;

      for(int var13 = -width; var13 <= width; ++var13) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var13, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 20;
      length = 6;
      j = 0;
      bid = Blocks.field_150343_Z;

      for(int var14 = -width; var14 <= width; ++var14) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var14, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 8;
      length = 8;
      j = 1;

      for(int var15 = -width; var15 <= width; ++var15) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150343_Z;
            OreSpawnMain.setBlockFast(world, cposx + var15, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 4;
      length = 18;
      j = 1;

      for(int var16 = -width; var16 <= width; ++var16) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150343_Z;
            if (var16 == width && (k == -length || k == length)) {
               bid = OreSpawnMain.MyBlockAmethystBlock;
            }

            if (var16 == -width && (k == -length || k == length)) {
               bid = OreSpawnMain.MyBlockAmethystBlock;
            }

            OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 18;
      length = 4;
      j = 1;

      for(int var17 = -width; var17 <= width; ++var17) {
         for(int k = -length; k <= length; ++k) {
            bid = Blocks.field_150343_Z;
            if (var17 == width && (k == -length || k == length)) {
               bid = OreSpawnMain.MyBlockAmethystBlock;
            }

            if (var17 == -width && (k == -length || k == length)) {
               bid = OreSpawnMain.MyBlockAmethystBlock;
            }

            OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 7;
      length = 7;
      j = 2;
      bid = Blocks.field_150343_Z;

      for(int var18 = -width; var18 <= width; ++var18) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j, cposz + k, bid, 0, 2);
            if (var18 == width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }

            if (var18 == -width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }
         }
      }

      width = 3;
      length = 17;
      j = 2;
      bid = Blocks.field_150343_Z;

      for(int var19 = -width; var19 <= width; ++var19) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var19, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 17;
      length = 3;
      j = 2;
      bid = Blocks.field_150343_Z;

      for(int var20 = -width; var20 <= width; ++var20) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 6;
      length = 6;
      j = 3;
      bid = Blocks.field_150343_Z;

      for(int var21 = -width; var21 <= width; ++var21) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var21, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 2;
      length = 16;
      j = 3;
      bid = Blocks.field_150343_Z;

      for(int var22 = -width; var22 <= width; ++var22) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var22, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 16;
      length = 2;
      j = 3;
      bid = Blocks.field_150343_Z;

      for(int var23 = -width; var23 <= width; ++var23) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var23, cposy + j, cposz + k, bid, 0, 2);
         }
      }

      width = 2;
      length = 2;
      j = 4;
      bid = Blocks.field_150343_Z;

      for(int var24 = -width; var24 <= width; ++var24) {
         for(int k = -length; k <= length; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j, cposz + k, bid, 0, 2);
            if (var24 == width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }

            if (var24 == -width && (k == -length || k == length)) {
               OreSpawnMain.setBlockFast(world, cposx + var24, cposy + j + 1, cposz + k, OreSpawnMain.CrystalTorch, 0, 2);
            }
         }
      }

      world.func_147449_b(cposx, cposy + j, cposz, Blocks.field_150486_ae);
      world.func_72921_c(cposx, cposy + j, cposz, 2, 3);
      TileEntityChest chest = this.getChestTileEntity(world, cposx, cposy + j, cposz);
      if (chest != null) {
         chest.func_70299_a(13, new ItemStack(OreSpawnMain.TheQueenEgg));
      }

   }

   public void makeFrogPond(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      world.func_147465_d(cposx, cposy + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Frog");
      }

      for(int i = -3; i <= 3; ++i) {
         for(int j = -3; j <= 3; ++j) {
            world.func_147465_d(cposx + i, cposy, cposz + j, Blocks.field_150355_j, 0, 3);
         }
      }

      world.func_147465_d(cposx, cposy + 1, cposz, Blocks.field_150355_j, 0, 3);
      world.func_147465_d(cposx - 1, cposy + 1, cposz, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx + 1, cposy + 1, cposz, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx, cposy + 1, cposz - 1, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx, cposy + 1, cposz + 1, Blocks.field_150358_i, 0, 3);
      world.func_147465_d(cposx - 1, cposy + 2, cposz, Blocks.field_150392_bi, 0, 3);
      world.func_147465_d(cposx + 1, cposy + 2, cposz, Blocks.field_150392_bi, 0, 3);
      world.func_147465_d(cposx, cposy + 2, cposz - 1, Blocks.field_150392_bi, 0, 3);
      world.func_147465_d(cposx, cposy + 2, cposz + 1, Blocks.field_150392_bi, 0, 3);
   }

   public void makePumpkin(World world, int cposx, int cposy, int cposz) {
      int width = 14;
      int depth = 12;
      int height = 14;
      int dark_green = 13;
      int orange = 1;
      int which_color = 0;
      Block blk = Blocks.field_150350_a;
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int i = 0; i < width; ++i) {
         for(int j = 0; j < height; ++j) {
            for(int k = 0; k < depth; ++k) {
               which_color = 0;
               blk = Blocks.field_150350_a;
               if (j == 0 || j == height - 1) {
                  blk = Blocks.field_150406_ce;
                  which_color = orange;
               }

               if (i == 0 || i == width - 1) {
                  blk = Blocks.field_150406_ce;
                  which_color = orange;
               }

               if (k == 0 || k == depth - 1) {
                  blk = Blocks.field_150406_ce;
                  which_color = orange;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, blk, which_color, 2);
            }
         }
      }

      int var16 = width / 2 - 1;
      int k = 0;
      int j = 11;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 10;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 9;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 8;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 7;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 4;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 3;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 2;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 + 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 1;
      OreSpawnMain.setBlockFast(world, cposx + var16 + 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      var16 = width / 2;
      k = 0;
      j = 11;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 10;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 9;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 5, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 8;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 7;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 4;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 3;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 2;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 1, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 3, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      OreSpawnMain.setBlockFast(world, cposx + var16 - 4, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      j = 1;
      OreSpawnMain.setBlockFast(world, cposx + var16 - 2, cposy + j, cposz + k, Blocks.field_150350_a, 0, 2);
      k = depth / 2 - 1;

      for(int var42 = 0; var42 < 4; ++var42) {
         for(int var18 = 0; var18 < 3; ++var18) {
            OreSpawnMain.setBlockFast(world, cposx + width / 2 - var18 - var42, cposy + height + var42, cposz + k, Blocks.field_150406_ce, dark_green, 2);
         }
      }

      for(int var43 = 0; var43 < 5; ++var43) {
         for(int var19 = 0; var19 < 2; ++var19) {
            for(int var50 = 0; var50 < 2; ++var50) {
               OreSpawnMain.setBlockFast(world, cposx + width / 2 + var19 - 1, cposy + var43 + 1, cposz + depth / 2 + var50 - 1, Blocks.field_150344_f, 0, 2);
            }
         }
      }

      j = 5;

      for(int var20 = 0; var20 < 2; ++var20) {
         for(int var51 = 0; var51 < 2; ++var51) {
            OreSpawnMain.setBlockFast(world, cposx + width / 2 + var20 - 1, cposy + j + 1, cposz + depth / 2 + var51 - 1, Blocks.field_150424_aL, 0, 2);
         }
      }

      j = 6;
      k = 0;

      for(int var21 = 0; var21 < 2; ++var21) {
         OreSpawnMain.setBlockFast(world, cposx + width / 2 + var21 - 1, cposy + j + 1, cposz + depth / 2 + k - 1, Blocks.field_150480_ab, 0, 2);
      }

      j = 6;
      k = 1;
      var16 = 0;
      world.func_147465_d(cposx + width / 2 + var16 - 1, cposy + j + 1, cposz + depth / 2 + k - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + var16 - 1, cposy + j + 1, cposz + depth / 2 + k - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ghost Pumpkin Skelly");
      }

      var16 = 1;
      world.func_147465_d(cposx + width / 2 + var16 - 1, cposy + j + 1, cposz + depth / 2 + k - 1, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + var16 - 1, cposy + j + 1, cposz + depth / 2 + k - 1);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Ghost Pumpkin Skelly");
      }

   }

   public void makeRoundRotator(World world, int cposx, int cposy, int cposz) {
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      float radius = 6.0F;

      for(float curdeg = 0.0F; curdeg < 360.0F; curdeg += 5.0F) {
         float curx = (float)((double)radius * Math.cos(Math.toRadians((double)curdeg)));
         float cury = (float)((double)radius * Math.sin(Math.toRadians((double)curdeg)));
         Block blk = Blocks.field_150357_h;
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), (int)((float)(cposy + 6) + cury + 0.5F), cposz, blk);
      }

      radius = 2.0F;

      for(float var19 = 0.0F; var19 < 360.0F; var19 += 5.0F) {
         float curx = (float)((double)radius * Math.cos(Math.toRadians((double)var19)));
         float cury = (float)((double)radius * Math.sin(Math.toRadians((double)var19)));
         Block blk = OreSpawnMain.MyCrystalPinkBlock;
         this.FastSetBlock(world, (int)((float)cposx + curx + 0.5F), (int)((float)(cposy + 6) + cury + 0.5F), cposz, blk);
      }

      world.func_147465_d(cposx + 1, cposy + 6 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 6 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx - 1, cposy + 6 - 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 6 - 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx + 1, cposy + 6 - 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 1, cposy + 6 - 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx - 1, cposy + 6 + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 1, cposy + 6 + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Rotator");
      }

      world.func_147465_d(cposx + 5, cposy + 6, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 5, cposy + 6, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      world.func_147465_d(cposx - 5, cposy + 6, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 5, cposy + 6, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      world.func_147465_d(cposx, cposy + 6 - 5, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 6 - 5, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      world.func_147465_d(cposx, cposy + 6 + 5, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx, cposy + 6 + 5, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Dungeon Beast");
      }

      Block blk = OreSpawnMain.CrystalCoal;
      this.FastSetBlock(world, cposx + 1, cposy + 6, cposz, blk);
      this.FastSetBlock(world, cposx - 1, cposy + 6, cposz, blk);
      this.FastSetBlock(world, cposx, cposy + 6 + 1, cposz, blk);
      this.FastSetBlock(world, cposx, cposy + 6 - 1, cposz, blk);
      world.func_147449_b(cposx, cposy + 6, cposz, Blocks.field_150486_ae);
      world.func_72921_c(cposx, cposy + 6, cposz, 2, 3);
      chest = this.getChestTileEntity(world, cposx, cposy + 6, cposz);
      if (chest != null) {
         chestContents = this.CrystalBattleTowerVortexContentsList;
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 6 + world.field_73012_v.nextInt(6));
      }

   }

   public void makeRainbow(World world, int cposx, int cposy, int cposz) {
      int width = 12;
      int depth = 1;
      int blk_color = 0;
      TileEntityMobSpawner tileentitymobspawner = null;
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      blk_color = 0;
      int j = 35;
      width = 12;
      depth = 1;

      for(int i = -width; i < width; ++i) {
         for(int k = -depth; k <= depth; ++k) {
            OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, Blocks.field_150406_ce, blk_color, 2);
         }
      }

      int k = 0;

      for(int var16 = -width + 1; var16 < width; var16 += 3) {
         OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j, cposz + k, Blocks.field_150355_j, 0, 2);
         OreSpawnMain.setBlockFast(world, cposx + var16, cposy + j - 1, cposz + k, Blocks.field_150358_i, 0, 2);
      }

      width = 13;
      depth = 2;
      j = 26;

      for(int var17 = -width; var17 < width; ++var17) {
         for(int var29 = -depth; var29 <= depth; ++var29) {
            Block blk = Blocks.field_150350_a;
            if (var17 == -width || var17 == width - 1) {
               blk = Blocks.field_150406_ce;
            }

            if (var29 == -depth || var29 == depth) {
               blk = Blocks.field_150406_ce;
            }

            OreSpawnMain.setBlockFast(world, cposx + var17, cposy + j, cposz + var29, blk, blk_color, 2);
         }
      }

      width = 14;
      depth = 3;
      j = 27;

      for(int var18 = -width; var18 < width; ++var18) {
         for(int var30 = -depth; var30 <= depth; ++var30) {
            Block blk = Blocks.field_150350_a;
            if (var18 == -width || var18 == width - 1) {
               blk = Blocks.field_150406_ce;
            }

            if (var30 == -depth || var30 == depth) {
               blk = Blocks.field_150406_ce;
            }

            OreSpawnMain.setBlockFast(world, cposx + var18, cposy + j, cposz + var30, blk, blk_color, 2);
         }
      }

      width = 13;
      depth = 2;
      j = 28;

      for(int var19 = -width; var19 < width; ++var19) {
         for(int var31 = -depth; var31 <= depth; ++var31) {
            Block blk = Blocks.field_150350_a;
            if (var19 == -width || var19 == width - 1) {
               blk = Blocks.field_150406_ce;
            }

            if (var31 == -depth || var31 == depth) {
               blk = Blocks.field_150406_ce;
            }

            OreSpawnMain.setBlockFast(world, cposx + var19, cposy + j, cposz + var31, blk, blk_color, 2);
         }
      }

      j = 29;
      width = 12;
      depth = 1;

      for(int var20 = -width; var20 < width; ++var20) {
         for(int var32 = -depth; var32 <= depth; ++var32) {
            OreSpawnMain.setBlockFast(world, cposx + var20, cposy + j, cposz + var32, Blocks.field_150406_ce, blk_color, 2);
         }
      }

      j = 30;

      for(int m = 3; m < 11; ++m) {
         blk_color = this.blkcolors[m - 3];

         for(int var21 = 0; var21 < m; ++var21) {
            OreSpawnMain.setBlockFast(world, cposx + m, cposy + j + var21, cposz, Blocks.field_150406_ce, blk_color, 2);
            OreSpawnMain.setBlockFast(world, cposx - (m + 1), cposy + j + var21, cposz, Blocks.field_150406_ce, blk_color, 2);
         }

         for(int var22 = -(m + 1); var22 <= m; ++var22) {
            OreSpawnMain.setBlockFast(world, cposx + var22, cposy + j + m, cposz, Blocks.field_150406_ce, blk_color, 2);
         }
      }

      world.func_147465_d(cposx + 2, cposy + j, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 2, cposy + j, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx - 3, cposy + j, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + j, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx + 2, cposy + j + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 2, cposy + j + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx - 3, cposy + j + 1, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + j + 1, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx + 2, cposy + j + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + 2, cposy + j + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      world.func_147465_d(cposx - 3, cposy + j + 2, cposz, Blocks.field_150474_ac, 0, 2);
      tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + j + 2, cposz);
      if (tileentitymobspawner != null) {
         tileentitymobspawner.func_145881_a().func_98272_a("Cloud Shark");
      }

      chestContents = this.RainbowContentsList;
      world.func_147449_b(cposx, cposy + j, cposz, Blocks.field_150486_ae);
      world.func_72921_c(cposx, cposy + j, cposz, 2, 3);
      chest = this.getChestTileEntity(world, cposx, cposy + j, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
      }

      world.func_147449_b(cposx - 1, cposy + j, cposz, Blocks.field_150486_ae);
      world.func_72921_c(cposx - 1, cposy + j, cposz, 2, 3);
      chest = this.getChestTileEntity(world, cposx - 1, cposy + j, cposz);
      if (chest != null) {
         WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 10 + world.field_73012_v.nextInt(5));
      }

   }

   public void makeEnormousCastleQ(World world, int cposx, int cposy, int cposz) {
      int width = 28;
      int height = 16;
      int platformwidth = 11;
      int level = 0;
      if (!world.field_72995_K) {
         level = 1 + world.field_73012_v.nextInt(6);
         if (level <= 3 && world.field_73012_v.nextInt(3) != 1) {
            level += 3;
         }

         for(int i = -20; i < width + 4; ++i) {
            for(int j = 1; j < height + 10; ++j) {
               for(int k = -4; k < width + 4; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
               }
            }
         }

         for(int var15 = 0; var15 < width; ++var15) {
            int j = 0;

            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var15, cposy + j, cposz + k, Blocks.field_150343_Z);
            }
         }

         for(int var16 = 0; var16 < width; ++var16) {
            int j = height;

            for(int k = 0; k < width; ++k) {
               this.FastSetBlock(world, cposx + var16, cposy + j, cposz + k, Blocks.field_150357_h);
            }
         }

         for(int var17 = 0; var17 < width; ++var17) {
            for(int j = 1; j < height; ++j) {
               int k = 0;
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150411_aY);
               k = width - 1;
               this.FastSetBlock(world, cposx + var17, cposy + j, cposz + k, Blocks.field_150411_aY);
            }
         }

         for(int k = 0; k < width; ++k) {
            for(int j = 1; j < height; ++j) {
               int var18 = 0;
               this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150411_aY);
               var18 = width - 1;
               this.FastSetBlock(world, cposx + var18, cposy + j, cposz + k, Blocks.field_150411_aY);
            }
         }

         world.func_147449_b(cposx + 1, cposy + 1, cposz + 1, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + 1, cposy + 1, cposz + width - 2, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + width - 2, cposy + 1, cposz + 1, OreSpawnMain.ExtremeTorch);
         world.func_147449_b(cposx + width - 2, cposy + 1, cposz + width - 2, OreSpawnMain.ExtremeTorch);

         for(int var20 = -4; var20 < width + 4; ++var20) {
            for(int var46 = -4; var46 < width + 4; ++var46) {
               if (var20 < 0 || var46 < 0 || var20 >= width || var46 >= width) {
                  this.FastSetBlock(world, cposx + var20, cposy, cposz + var46, Blocks.field_150343_Z);
               }

               if (var20 == -4 || var46 == -4 || var20 == width + 3 || var46 == width + 3) {
                  this.FastSetBlock(world, cposx + var20, cposy + 1, cposz + var46, Blocks.field_150386_bk);
               }
            }
         }

         TileEntityMobSpawner tileentitymobspawner = null;

         for(int j = 0; j < 4; ++j) {
            world.func_147465_d(cposx - 3, cposy + 1 + j, cposz - 3, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + 1 + j, cposz - 3);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
            }

            world.func_147465_d(cposx - 3, cposy + 1 + j, cposz + width + 2, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - 3, cposy + 1 + j, cposz + width + 2);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
            }

            world.func_147465_d(cposx + width + 2, cposy + 1 + j, cposz - 3, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + 2, cposy + 1 + j, cposz - 3);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
            }

            world.func_147465_d(cposx + width + 2, cposy + 1 + j, cposz + width + 2, Blocks.field_150474_ac, 0, 2);
            tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + 2, cposy + 1 + j, cposz + width + 2);
            if (tileentitymobspawner != null) {
               tileentitymobspawner.func_145881_a().func_98272_a("Lurking Terror");
            }
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         world.func_147465_d(cposx + width / 2, cposy + 4, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 4, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Emperor Scorpion");
         }

         this.buildLevelQ(world, cposx + 1, cposy + height, cposz + 1, width - 2, 10, 4, "Rotator", 1, -1, 5, 1, level);
         int var31 = height + 10;
         if (level >= 2) {
            this.buildLevelQ(world, cposx + 1, cposy + var31, cposz + 1, width - 2, 10, 4, "Bee", 0, 0, 4, 2, level);
         }

         var31 += 10;
         if (level >= 3) {
            this.buildLevelQ(world, cposx + 2, cposy + var31, cposz + 2, width - 4, 9, 4, "Mantis", 1, 1, 4, 3, level);
         }

         var31 += 9;
         if (level >= 4) {
            this.buildLevelQ(world, cposx + 2, cposy + var31, cposz + 2, width - 4, 9, 3, "Mothra", 0, 0, 4, 4, level);
         }

         var31 += 9;
         if (level >= 5) {
            this.buildLevelQ(world, cposx + 3, cposy + var31, cposz + 3, width - 6, 8, 3, "Brutalfly", 1, 1, 4, 5, level);
         }

         var31 += 8;
         if (level >= 6) {
            this.buildLevelQ(world, cposx + 3, cposy + var31, cposz + 3, width - 6, 16, 3, "Vortex", 0, 0, 3, 6, level);
         }

         var31 += 16;

         for(int var21 = 0; var21 < platformwidth; ++var21) {
            var31 = height;

            for(int var47 = -(platformwidth / 2); var47 <= platformwidth / 2; ++var47) {
               this.FastSetBlock(world, cposx + var21 - 20, cposy + var31, cposz + var47 + width / 2, OreSpawnMain.MyBlockAmethystBlock);
               if ((var21 == 0 || var21 == platformwidth - 1 || var47 == -(platformwidth / 2) || var47 == platformwidth / 2) && (var21 != 0 || var47 < -1 || var47 > 1)) {
                  this.FastSetBlock(world, cposx + var21 - 20, cposy + var31 + 1, cposz + var47 + width / 2, Blocks.field_150386_bk);
               }
            }
         }

         for(int var22 = -10; var22 <= -3; ++var22) {
            var31 = height;

            for(int var48 = -2; var48 < 3; ++var48) {
               if (var22 != -3 && var22 != -10) {
                  this.FastSetBlock(world, cposx + var22, cposy + var31, cposz + var48 + width / 2, OreSpawnMain.MyBlockAmethystBlock);
                  if (var48 == -2 || var48 == 2) {
                     this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150386_bk);
                  }
               } else if (var48 != -2 && var48 != 2) {
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150350_a);
               } else {
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 1, cposz + var48 + width / 2, Blocks.field_150424_aL);
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 2, cposz + var48 + width / 2, Blocks.field_150424_aL);
                  this.FastSetBlock(world, cposx + var22, cposy + var31 + 3, cposz + var48 + width / 2, Blocks.field_150480_ab);
               }
            }
         }

         int var23 = -21;

         for(int var39 = height; var39 >= 0; --var39) {
            for(int var49 = -2; var49 < 3; ++var49) {
               for(int t = 0; t < 6; ++t) {
                  this.FastSetBlock(world, cposx + var23, cposy + var39 + t + 1, cposz + var49 + width / 2, Blocks.field_150350_a);
               }

               if (var39 == 0) {
                  if (var49 != -2 && var49 != 2) {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150350_a);
                  } else {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150424_aL);
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 2, cposz + var49 + width / 2, Blocks.field_150424_aL);
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 3, cposz + var49 + width / 2, Blocks.field_150480_ab);
                  }
               } else {
                  this.FastSetBlock(world, cposx + var23, cposy + var39, cposz + var49 + width / 2, OreSpawnMain.MyBlockAmethystBlock);
                  if (var49 == -2 || var49 == 2) {
                     this.FastSetBlock(world, cposx + var23, cposy + var39 + 1, cposz + var49 + width / 2, Blocks.field_150386_bk);
                  }
               }
            }

            --var23;
         }

         if (level >= 6) {
            int span = width * 3;

            for(int tries = 0; tries < 100; ++tries) {
               var31 = -1;
               var23 = world.field_73012_v.nextInt(span);
               int var50 = world.field_73012_v.nextInt(span);
               if (var23 < span / 4 || var23 > span * 3 / 4 || var50 < span / 4 || var50 > span * 3 / 4) {
                  var23 -= span / 2;
                  var50 -= span / 2;
                  world.func_147465_d(cposx + var23 + width / 2, cposy + var31, cposz + var50 + width / 2, Blocks.field_150474_ac, 0, 2);
                  tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var23 + width / 2, cposy + var31, cposz + var50 + width / 2);
                  if (tileentitymobspawner != null) {
                     tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
                  }
               }
            }
         }

      }
   }

   public void buildLevelQ(World world, int cposx, int cposy, int cposz, int width, int height, int pw, String critter, int stepside, int stepoff, int holelen, int decor, int level) {
      for(int i = -pw; i < width + pw; ++i) {
         for(int j = 1; j < height; ++j) {
            for(int k = -pw; k < width + pw; ++k) {
               this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150350_a);
            }
         }
      }

      for(int var19 = 0; var19 < width; ++var19) {
         int j = 0;

         for(int k = 0; k < width; ++k) {
            this.FastSetBlock(world, cposx + var19, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int var20 = 0; var20 < width; ++var20) {
         int j = height;

         for(int k = 0; k < width; ++k) {
            this.FastSetBlock(world, cposx + var20, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int var21 = 0; var21 < width; ++var21) {
         for(int j = 1; j < height; ++j) {
            int k = 0;
            this.FastSetBlock(world, cposx + var21, cposy + j, cposz + k, Blocks.field_150357_h);
            k = width - 1;
            this.FastSetBlock(world, cposx + var21, cposy + j, cposz + k, Blocks.field_150357_h);
         }
      }

      for(int k = 0; k < width; ++k) {
         for(int j = 1; j < height; ++j) {
            Block blk = Blocks.field_150357_h;
            if (k == 0 || k == width - 1) {
               blk = OreSpawnMain.MyBlockRubyBlock;
            }

            int var22 = 0;
            this.FastSetBlock(world, cposx + var22, cposy + j, cposz + k, blk);
            var22 = width - 1;
            this.FastSetBlock(world, cposx + var22, cposy + j, cposz + k, blk);
         }
      }

      for(int var24 = -pw; var24 < width + pw; ++var24) {
         for(int var40 = -pw; var40 < width + pw; ++var40) {
            if (var24 < 0 || var40 < 0 || var24 >= width || var40 >= width) {
               this.FastSetBlock(world, cposx + var24, cposy, cposz + var40, Blocks.field_150343_Z);
            }

            if (var24 == -pw || var40 == -pw || var24 == width + (pw - 1) || var40 == width + (pw - 1)) {
               this.FastSetBlock(world, cposx + var24, cposy + 1, cposz + var40, Blocks.field_150386_bk);
            }
         }
      }

      int var25 = -(height / 2);
      var25 += width / 2;

      for(int j = 1; j < height; ++j) {
         if (stepside != 0) {
            int var41 = -1;
            this.FastSetBlock(world, cposx + var25, cposy + j, cposz + var41, Blocks.field_150343_Z);
         } else {
            this.FastSetBlock(world, cposx + var25, cposy + j, cposz + width, Blocks.field_150343_Z);
         }

         ++var25;
      }

      if (stepoff >= 0) {
         int var43;
         if (stepside == 0) {
            var43 = -1;
            var43 -= stepoff;
         } else {
            var43 = width + stepoff;
         }

         var25 = width / 2;
         int var33 = 0;

         for(int l = 0; l < holelen; ++l) {
            this.FastSetBlock(world, cposx + var25 + l, cposy + var33, cposz + var43, Blocks.field_150350_a);
         }
      }

      TileEntityMobSpawner tileentitymobspawner = null;

      for(int var34 = 0; var34 < 4; ++var34) {
         world.func_147465_d(cposx - (pw - 1), cposy + var34 + 1, cposz - (pw - 1), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - (pw - 1), cposy + var34 + 1, cposz - (pw - 1));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx - (pw - 1), cposy + var34 + 1, cposz + width + (pw - 2), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx - (pw - 1), cposy + var34 + 1, cposz + width + (pw - 2));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width + (pw - 2), cposy + var34 + 1, cposz - (pw - 1), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + (pw - 2), cposy + var34 + 1, cposz - (pw - 1));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width + (pw - 2), cposy + var34 + 1, cposz + width + (pw - 2), Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width + (pw - 2), cposy + var34 + 1, cposz + width + (pw - 2));
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }
      }

      this.addLevelDecorationsQ(world, cposx, cposy, cposz, width, height, decor, level);
   }

   public void addLevelDecorationsQ(World world, int cposx, int cposy, int cposz, int width, int height, int decor, int difficulty) {
      TileEntityMobSpawner tileentitymobspawner = null;
      int reward = 1;
      String critter = "T. Rex";
      if (decor == 6) {
         this.FastSetBlock(world, cposx, cposy + height, cposz, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx, cposy + height + 1, cposz, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx, cposy + height, cposz + width - 1, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx, cposy + height + 1, cposz + width - 1, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width - 1, cposy + height, cposz, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx + width - 1, cposy + height + 1, cposz, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width - 1, cposy + height, cposz + width - 1, Blocks.field_150424_aL);
         this.FastSetBlock(world, cposx + width - 1, cposy + height + 1, cposz + width - 1, Blocks.field_150480_ab);
         this.FastSetBlock(world, cposx + width / 2, cposy + height, cposz + width / 2, Blocks.field_150350_a);
         world.func_147465_d(cposx + width / 2 - 1, cposy + height + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 - 1, cposy + height + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2 + 1, cposy + height + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2 + 1, cposy + height + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2, cposy + height + 2, cposz + width / 2 - 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + height + 2, cposz + width / 2 - 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         world.func_147465_d(cposx + width / 2, cposy + height + 2, cposz + width / 2 + 1, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + height + 2, cposz + width / 2 + 1);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Nightmare");
         }

         for(int i = 1; i < width - 1; ++i) {
            for(int j = 1; j < 5; ++j) {
               for(int k = 1; k < width - 1; ++k) {
                  this.FastSetBlock(world, cposx + i, cposy + j, cposz + k, Blocks.field_150346_d);
               }
            }
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         world.func_147465_d(cposx + width / 2, cposy + 4, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 4, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Large Worm");
         }

         for(int j = 0; j < 10; ++j) {
            this.FastSetBlock(world, cposx + 1, cposy + j, cposz + 1, Blocks.field_150350_a);
         }

         this.fill_chests(world, cposx, cposy + 4, cposz, width, height, decor, reward);
      }

      if (decor == 5) {
         if (difficulty == 5) {
            critter = "T. Rex";
            reward = 1;
         }

         if (difficulty == 6) {
            critter = "Nastysaurus";
            reward = 2;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width - 2, cposy, cposz + width - 2, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 4) {
         if (difficulty == 4) {
            critter = "T. Rex";
            reward = 1;
         }

         if (difficulty == 5) {
            critter = "Nastysaurus";
            reward = 2;
         }

         if (difficulty == 6) {
            critter = "Basilisk";
            reward = 3;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + 1, cposy, cposz + 1, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + width - 2, cposy + height, cposz + width - 2, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 3) {
         if (difficulty == 3) {
            critter = "T. Rex";
            reward = 1;
         }

         if (difficulty == 4) {
            critter = "Nastysaurus";
            reward = 2;
         }

         if (difficulty == 5) {
            critter = "Basilisk";
            reward = 3;
         }

         if (difficulty == 6) {
            critter = "Hercules Beetle";
            reward = 4;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width - 2, cposy, cposz + width - 2, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 2) {
         if (difficulty == 2) {
            critter = "T. Rex";
            reward = 1;
         }

         if (difficulty == 3) {
            critter = "Nastysaurus";
            reward = 2;
         }

         if (difficulty == 4) {
            critter = "Basilisk";
            reward = 3;
         }

         if (difficulty == 5) {
            critter = "Hercules Beetle";
            reward = 4;
         }

         if (difficulty == 6) {
            critter = "Jumpy Bug";
            reward = 5;
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + 1, cposy, cposz + 1, Blocks.field_150350_a);
         this.FastSetBlock(world, cposx + width - 2, cposy + height, cposz + width - 2, Blocks.field_150350_a);
         this.fill_chests(world, cposx, cposy, cposz, width, height, decor, reward);
      }

      if (decor == 1) {
         if (difficulty == 1) {
            critter = "T. Rex";
         }

         if (difficulty == 2) {
            critter = "Nastysaurus";
         }

         if (difficulty == 3) {
            critter = "Basilisk";
         }

         if (difficulty == 4) {
            critter = "Hercules Beetle";
         }

         if (difficulty == 5) {
            critter = "Jumpy Bug";
         }

         if (difficulty == 6) {
            critter = "CaterKiller";
         }

         world.func_147465_d(cposx + width / 2, cposy + 2, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 2, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         world.func_147465_d(cposx + width / 2, cposy + 3, cposz + width / 2, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + width / 2, cposy + 3, cposz + width / 2);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a(critter);
         }

         for(int j = 1; j < 5; ++j) {
            this.FastSetBlock(world, cposx + width / 2 - 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2 + 1, cposy + j, cposz + width / 2, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 - 1, Blocks.field_150357_h);
            this.FastSetBlock(world, cposx + width / 2, cposy + j, cposz + width / 2 + 1, Blocks.field_150357_h);
         }

         this.FastSetBlock(world, cposx + width / 2 - 1, cposy + 1, cposz + width / 2 - 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 + 1, cposy + 1, cposz + width / 2 + 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 + 1, cposy + 1, cposz + width / 2 - 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + width / 2 - 1, cposy + 1, cposz + width / 2 + 1, OreSpawnMain.MyRTPBlock);
         this.FastSetBlock(world, cposx + 1, cposy + height, cposz + 1, Blocks.field_150350_a);
         this.fill_chestsQ(world, cposx, cposy, cposz, width, height, decor, difficulty);
      }

   }

   private void fill_chestsQ(World world, int cposx, int cposy, int cposz, int width, int height, int decor, int reward) {
      TileEntityChest chest = null;
      WeightedRandomChestContent[] chestContents = null;
      chestContents = this.level1ContentsList;
      if (reward == 2) {
         chestContents = this.level2ContentsList;
      }

      if (reward == 3) {
         chestContents = this.level3ContentsList;
      }

      if (reward == 4) {
         chestContents = this.level4ContentsList;
      }

      if (reward == 5) {
         chestContents = this.level5ContentsList;
      }

      world.func_147465_d(cposx + 1, cposy + 1, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + 1, cposy + 1, cposz + width / 2, 5, 3);
      chest = this.getChestTileEntity(world, cposx + 1, cposy + 1, cposz + width / 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.ThePrincessEgg, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width - 2, cposy + 1, cposz + width / 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width - 2, cposy + 1, cposz + width / 2, 4, 3);
      chest = this.getChestTileEntity(world, cposx + width - 2, cposy + 1, cposz + width / 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.QueenHelmet, 1, 0));
            chest.func_70299_a(2, new ItemStack(OreSpawnMain.QueenBody, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + 1, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + 1, cposz + 1, 3, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + 1, cposz + 1);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.QueenLegs, 1, 0));
            chest.func_70299_a(2, new ItemStack(OreSpawnMain.QueenBoots, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

      world.func_147465_d(cposx + width / 2, cposy + 1, cposz + width - 2, Blocks.field_150486_ae, 0, 2);
      world.func_72921_c(cposx + width / 2, cposy + 1, cposz + width - 2, 2, 3);
      chest = this.getChestTileEntity(world, cposx + width / 2, cposy + 1, cposz + width - 2);
      if (chest != null) {
         if (reward == 6) {
            chest.func_70299_a(1, new ItemStack(OreSpawnMain.MyRoyal, 1, 0));
         } else {
            WeightedRandomChestContent.func_76293_a(world.field_73012_v, chestContents, chest, 5 + world.field_73012_v.nextInt(7));
         }
      }

   }

   public void makeSpiderHangout(World world, int cposx, int cposy, int cposz) {
      Entity var8 = null;
      TileEntityMobSpawner tileentitymobspawner = null;

      for(int i = 0; i < 20; ++i) {
         for(int j = -1; j < 20; ++j) {
            for(int k = 0; k < 20; ++k) {
               Block blk = Blocks.field_150350_a;
               if (j == -1) {
                  blk = Blocks.field_150348_b;
               }

               if (j == 0) {
                  blk = Blocks.field_150351_n;
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, blk, 0, 2);
            }
         }
      }

      for(int j = 1; j < 4; ++j) {
         int k = 0;
         int var11 = 0;
         world.func_147465_d(cposx + var11, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var11, cposy + j, cposz + k);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Spider Driver");
         }

         k = 19;
         var11 = 19;
         world.func_147465_d(cposx + var11, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var11, cposy + j, cposz + k);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Spider Driver");
         }

         k = 0;
         var11 = 19;
         world.func_147465_d(cposx + var11, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var11, cposy + j, cposz + k);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Spider Driver");
         }

         k = 19;
         var11 = 0;
         world.func_147465_d(cposx + var11, cposy + j, cposz + k, Blocks.field_150474_ac, 0, 2);
         tileentitymobspawner = this.getSpawnerTileEntity(world, cposx + var11, cposy + j, cposz + k);
         if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().func_98272_a("Spider Driver");
         }
      }

      var8 = EntityList.func_75620_a("Robot Spider", world);
      if (var8 != null) {
         var8.func_70012_b((double)(cposx + 10), (double)(cposy + 1), (double)(cposz + 10), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
         world.func_72838_d(var8);
      }

   }

   public void makeRedAntHangout(World world, int cposx, int cposy, int cposz) {
      Entity var8 = null;

      for(int i = 0; i < 16; ++i) {
         for(int j = -1; j < 16; ++j) {
            for(int k = 0; k < 16; ++k) {
               Block blk = Blocks.field_150350_a;
               if (j == -1) {
                  blk = Blocks.field_150348_b;
               }

               if (j == 0) {
                  blk = Blocks.field_150351_n;
                  if ((i < 3 || i > 12) && (k < 3 || k > 12)) {
                     blk = OreSpawnMain.MyRedAntBlock;
                  }
               }

               OreSpawnMain.setBlockFast(world, cposx + i, cposy + j, cposz + k, blk, 0, 2);
            }
         }
      }

      var8 = EntityList.func_75620_a("Robot Red Ant", world);
      if (var8 != null) {
         var8.func_70012_b((double)(cposx + 8), (double)(cposy + 1), (double)(cposz + 8), world.field_73012_v.nextFloat() * 360.0F, 0.0F);
         world.func_72838_d(var8);
      }

   }
}
