package danger.orespawn;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import org.lwjgl.opengl.GL11;

public class GirlfriendOverlayGui extends Gui {
   private Minecraft mc;
   private static final ResourceLocation texture = new ResourceLocation("orespawn", "girlfriendgui.png");

   public GirlfriendOverlayGui(Minecraft mc) {
      this.mc = mc;
   }

   @SubscribeEvent
   public void onRenderOverlay(RenderGameOverlayEvent event) {
      if (!event.isCancelable() && event.type == ElementType.HOTBAR) {
         int u = 0;
         int v = 0;
         String outstring = null;
         int color = 16725044;
         FontRenderer fr = this.mc.field_71466_p;
         int barWidth = 182;
         int barHeight = 5;
         float gfHealth = 0.0F;
         Entity entity = null;
         EntityPlayer player = null;
         if (!this.mc.field_71474_y.field_74319_N && this.mc.field_71462_r == null) {
            EntityPlayer var20 = this.mc.field_71439_g;
            if (var20 != null) {
               OreSpawnMain.current_dimension = var20.field_70170_p.field_73011_w.field_76574_g;
               if (this.mc.field_71474_y.field_74347_j) {
                  OreSpawnMain.FastGraphicsLeaves = 0;
               } else {
                  OreSpawnMain.FastGraphicsLeaves = 1;
               }

               if (OreSpawnMain.GuiOverlayEnable != 0) {
                  entity = this.mc.field_147125_j;
                  if (entity == null) {
                     entity = OreSpawnMain.getPointedAtEntity(this.mc.field_71441_e, var20, (double)16.0F);
                     if (entity == null) {
                        return;
                     }

                     if (!(entity instanceof EntityLivingBase)) {
                        return;
                     }
                  }

                  if (entity instanceof Girlfriend) {
                     Girlfriend gf = null;
                     gf = (Girlfriend)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.passenger != 0) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "Girlfriend";
                     }

                     gfHealth = (float)gf.getGirlfriendHealth() / gf.func_110138_aP();
                  }

                  if (entity instanceof Boyfriend) {
                     Boyfriend gf = null;
                     gf = (Boyfriend)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.passenger != 0) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "Boyfriend";
                     }

                     gfHealth = (float)gf.getBoyfriendHealth() / gf.func_110138_aP();
                  }

                  if (entity instanceof ThePrince) {
                     ThePrince gf = null;
                     gf = (ThePrince)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "The Toddler Prince";
                     }

                     gfHealth = gf.func_110143_aJ() / gf.func_110138_aP();
                  }

                  if (entity instanceof ThePrincess) {
                     ThePrincess gf = null;
                     gf = (ThePrincess)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "The Toddler Princess";
                     }

                     gfHealth = gf.func_110143_aJ() / gf.func_110138_aP();
                  }

                  if (entity instanceof ThePrinceTeen) {
                     ThePrinceTeen gf = null;
                     gf = (ThePrinceTeen)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "The Young Prince";
                     }

                     if (gf.getActivity() != 0) {
                        return;
                     }

                     gfHealth = gf.func_110143_aJ() / gf.func_110138_aP();
                  }

                  if (entity instanceof ThePrinceAdult) {
                     ThePrinceAdult gf = null;
                     gf = (ThePrinceAdult)entity;
                     if (!gf.func_152114_e(var20)) {
                        return;
                     }

                     if (gf.func_94056_bM()) {
                        outstring = gf.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "The Young Adult Prince";
                     }

                     if (gf.getActivity() != 0) {
                        return;
                     }

                     gfHealth = gf.func_110143_aJ() / gf.func_110138_aP();
                  }

                  if (entity instanceof Dragon) {
                     Dragon df = null;
                     df = (Dragon)entity;
                     if (df.func_94056_bM()) {
                        outstring = df.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "Dragon";
                     }

                     if (df.getActivity() != 0) {
                        return;
                     }

                     gfHealth = (float)df.getDragonHealth() / df.func_110138_aP();
                  }

                  if (entity instanceof EmperorScorpion) {
                     EmperorScorpion e = (EmperorScorpion)entity;
                     outstring = "Emperor Scorpion";
                     gfHealth = (float)e.getEmperorScorpionHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof Basilisk) {
                     Basilisk e = (Basilisk)entity;
                     outstring = "Basilisk";
                     gfHealth = (float)e.getBasiliskHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof Mothra) {
                     Mothra e = (Mothra)entity;
                     outstring = "Mothra!";
                     gfHealth = (float)e.getMothraHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof Spyro) {
                     Spyro e = (Spyro)entity;
                     if (e.func_94056_bM()) {
                        outstring = e.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "Baby Dragon";
                     }

                     gfHealth = (float)e.getSpyroHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof WormLarge) {
                     WormLarge e = (WormLarge)entity;
                     if (!e.field_70145_X) {
                        outstring = "Worm";
                        gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                     }
                  }

                  if (entity instanceof Alien) {
                     Alien e = (Alien)entity;
                     outstring = "Alien!";
                     gfHealth = (float)e.getAlienHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof WaterDragon) {
                     WaterDragon e = (WaterDragon)entity;
                     if (e.func_94056_bM()) {
                        outstring = e.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "WaterDragon";
                     }

                     gfHealth = (float)e.getWaterDragonHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof Kraken) {
                     Kraken e = (Kraken)entity;
                     outstring = "Kraken";
                     gfHealth = (float)e.getKrakenHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof Cephadrome) {
                     Cephadrome e = (Cephadrome)entity;
                     outstring = "Cephadrome";
                     gfHealth = (float)e.getCephadromeHealth() / e.func_110138_aP();
                     if (e.getActivity() != 0) {
                        return;
                     }
                  }

                  if (entity instanceof TrooperBug) {
                     TrooperBug e = (TrooperBug)entity;
                     outstring = "Jumpy Bug";
                     gfHealth = (float)e.getTrooperBugHealth() / e.func_110138_aP();
                  }

                  if (entity instanceof SpitBug) {
                     SpitBug e = (SpitBug)entity;
                     outstring = "Spit Bug";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof PitchBlack) {
                     PitchBlack e = (PitchBlack)entity;
                     outstring = "Nightmare";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Alosaurus) {
                     Alosaurus e = (Alosaurus)entity;
                     outstring = "Alosaurus";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Nastysaurus) {
                     Nastysaurus e = (Nastysaurus)entity;
                     outstring = "Nastysaurus";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof TRex) {
                     TRex e = (TRex)entity;
                     outstring = "T. Rex";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Kyuubi) {
                     Kyuubi e = (Kyuubi)entity;
                     outstring = "Kyuubi";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Robot2) {
                     Robot2 e = (Robot2)entity;
                     outstring = "Robo-Pounder";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Robot4) {
                     Robot4 e = (Robot4)entity;
                     outstring = "Robo-Warrior";
                     gfHealth = (float)e.getRobot4Health() / e.func_110138_aP();
                  }

                  if (entity instanceof Triffid) {
                     Triffid e = (Triffid)entity;
                     outstring = "Triffid";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Godzilla) {
                     Godzilla e = (Godzilla)entity;
                     outstring = "Mobzilla";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Vortex) {
                     Vortex e = (Vortex)entity;
                     outstring = "Vortex";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Irukandji) {
                     Irukandji e = (Irukandji)entity;
                     outstring = "Irukandji";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Mantis) {
                     Mantis e = (Mantis)entity;
                     outstring = "Mantis";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof HerculesBeetle) {
                     HerculesBeetle e = (HerculesBeetle)entity;
                     outstring = "Hercules Beetle";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof TheKing) {
                     TheKing e = (TheKing)entity;
                     outstring = "The King";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof TheQueen) {
                     TheQueen e = (TheQueen)entity;
                     outstring = "The Queen";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof SeaViper) {
                     SeaViper e = (SeaViper)entity;
                     outstring = "Sea Viper";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof SeaMonster) {
                     SeaMonster e = (SeaMonster)entity;
                     outstring = "Sea Monster";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Molenoid) {
                     Molenoid e = (Molenoid)entity;
                     outstring = "Molenoid";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof CaterKiller) {
                     CaterKiller e = (CaterKiller)entity;
                     outstring = "CaterKiller";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Leon) {
                     Leon e = (Leon)entity;
                     if (e.func_94056_bM()) {
                        outstring = e.func_94057_bL();
                     }

                     if (outstring == null || outstring.equals("")) {
                        outstring = "Leonopteryx";
                     }

                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Hammerhead) {
                     Hammerhead e = (Hammerhead)entity;
                     outstring = "Hammerhead";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof BandP) {
                     BandP e = (BandP)entity;
                     if (e.getWhat() == 0) {
                        outstring = "Banker";
                     } else {
                        outstring = "Politician";
                     }

                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof SpiderRobot) {
                     SpiderRobot e = (SpiderRobot)entity;
                     outstring = "Giant Robot Spider";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof GiantRobot) {
                     GiantRobot e = (GiantRobot)entity;
                     outstring = "Jeffery";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof AntRobot) {
                     AntRobot e = (AntRobot)entity;
                     outstring = "Giant Robot Red Ant";
                     gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                  }

                  if (entity instanceof Crab) {
                     Crab e = (Crab)entity;
                     float myf = e.getCrabScale();
                     if (myf > 0.75F) {
                        outstring = "Very Large Crab";
                        gfHealth = e.func_110143_aJ() / e.func_110138_aP();
                     }
                  }

                  if (outstring != null) {
                     ScaledResolution res = new ScaledResolution(this.mc, this.mc.field_71443_c, this.mc.field_71440_d);
                     int width = res.func_78326_a();
                     int barWidthFilled = (int)(gfHealth * (float)(barWidth + 1));
                     int x = width / 2 - barWidth / 2;
                     int y = 25;
                     if (((EntityPlayer)var20).func_70055_a(Material.field_151586_h) || ((EntityPlayer)var20).func_70658_aO() > 0) {
                        y -= 10;
                     }

                     fr.func_78261_a(outstring, width / 2 - fr.func_78256_a(outstring) / 2, y - 10, color);
                     this.mc.field_71446_o.func_110577_a(texture);
                     GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                     this.func_73729_b(x, y, u, v, barWidth, barHeight);
                     if (barWidthFilled > 0) {
                        this.func_73729_b(x, y, u, v + barHeight, barWidthFilled, barHeight);
                     }

                  }
               }
            }
         }
      }
   }
}
