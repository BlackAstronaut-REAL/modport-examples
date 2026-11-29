package danger.orespawn;

import net.minecraft.world.World;

public class RubyBird extends Cockateil {
   public RubyBird(World par1World) {
      super(par1World);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.birdtype = 5;
      this.setBirdType(this.birdtype);
      this.setFlyUp();
   }

   protected String func_70639_aQ() {
      return this.field_70170_p.func_72935_r() && !this.field_70170_p.func_72896_J() ? "orespawn:rubybird" : null;
   }

   public boolean func_70601_bi() {
      return true;
   }
}
