package xol.lostinfinity.projectile.entity;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.deviant.EntityDeviantAmalgam;
import xol.lostinfinity.mob.entity.deviant.EntityLostDeviant;

public class EntityDestabilizer extends EntityBaseThrowable {
   private int type = 0;

   public EntityDestabilizer(World par1World) {
      super(par1World);
   }

   public EntityDestabilizer(World par1World, EntityLivingBase par2EntityLiving) {
      super(par1World, par2EntityLiving);
   }

   public void setType(int t) {
      this.type = t;
   }

   protected void func_70184_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         EntityPlayer attack = null;
         if (result.field_72308_g != null && result.field_72308_g instanceof EntityPlayer) {
            attack = (EntityPlayer)result.field_72308_g;
         }

         if (this.type == 0) {
            this.impactType0(attack);
         } else if (this.type == 1) {
            this.impactType1(attack);
         }

         this.func_70106_y();
      }

      this.func_184185_a(SoundInit.DEVIATION, 3.0F, 1.0F);
   }

   private void impactType0(EntityPlayer targeted) {
      for(EntityMob creature : this.field_70170_p.func_72872_a(EntityMob.class, this.func_174813_aQ().func_72314_b((double)10.0F, (double)10.0F, (double)10.0F))) {
         creature.func_70106_y();
         this.summonLostDeviant(targeted, creature);
      }

   }

   private void impactType1(EntityPlayer targeted) {
      int count = 0;

      for(EntityLiving creature : this.field_70170_p.func_72872_a(EntityLiving.class, this.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
         ++count;
      }

      for(EntityLiving creature : this.field_70170_p.func_72872_a(EntityLiving.class, this.func_174813_aQ().func_72314_b((double)15.0F, (double)15.0F, (double)15.0F))) {
         creature.func_70106_y();
         if (count >= 4) {
            if (count % 4 == 0) {
               this.summonAmalgam(targeted);
            }
         } else {
            this.summonLostDeviant(targeted, creature);
         }

         --count;
      }

   }

   private void summonLostDeviant(EntityPlayer target, EntityLiving replace_creature) {
      EntityLostDeviant dev = new EntityLostDeviant(this.field_70170_p);
      dev.func_70107_b(replace_creature.field_70165_t, replace_creature.field_70163_u + 0.2, replace_creature.field_70161_v);
      if (target != null) {
         dev.func_70624_b(target);
      }

      this.field_70170_p.func_72838_d(dev);
   }

   private void summonAmalgam(EntityPlayer target) {
      EntityDeviantAmalgam dev = new EntityDeviantAmalgam(this.field_70170_p);
      dev.func_70107_b(this.field_70165_t, this.field_70163_u + 0.2, this.field_70161_v);
      dev.setMutation(1);
      if (target != null) {
         dev.func_70624_b(target);
      }

      this.field_70170_p.func_72838_d(dev);
   }

   protected float func_70185_h() {
      return 0.05F;
   }
}
