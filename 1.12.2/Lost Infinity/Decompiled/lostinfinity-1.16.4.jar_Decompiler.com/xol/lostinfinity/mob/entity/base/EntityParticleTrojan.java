package xol.lostinfinity.mob.entity.base;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import xol.lostinfinity.init.ParticleInit;

public class EntityParticleTrojan extends EntityImmaterial {
   private static final DataParameter<Integer> PARTICLE_FX;
   private static final DataParameter<Integer> EXTRA_PARTICLE_DATA;

   public EntityParticleTrojan(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.001F, 0.001F);
      this.func_184224_h(true);
      this.func_82142_c(true);
      this.func_189654_d(true);
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(PARTICLE_FX, 0);
      this.field_70180_af.func_187214_a(EXTRA_PARTICLE_DATA, 0);
   }

   public int getFX() {
      return (Integer)this.field_70180_af.func_187225_a(PARTICLE_FX);
   }

   public void setFX(int fx) {
      this.field_70180_af.func_187227_b(PARTICLE_FX, fx);
   }

   public int getFXData() {
      return (Integer)this.field_70180_af.func_187225_a(EXTRA_PARTICLE_DATA);
   }

   public void setFX(int fx, int extraData) {
      this.field_70180_af.func_187227_b(PARTICLE_FX, fx);
      this.field_70180_af.func_187227_b(EXTRA_PARTICLE_DATA, extraData);
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      this.setFX(compound.func_74762_e("PartFX"), compound.func_74762_e("PartData"));
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      compound.func_74768_a("PartFX", this.getFX());
      compound.func_74768_a("PartData", this.getFXData());
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70173_aa == 1) {
         if (this.field_70170_p.field_72995_K) {
            switch (this.getFX()) {
               case 0:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.VENOM, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }

                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.VENOM_RING, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 1:
                  for(int i = 0; i < 4; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PLASMA_EXPLOSION, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[]{2});
                  }
                  break;
               case 2:
                  for(int i = 0; i < 5 + this.getFXData(); ++i) {
                     this.field_70170_p.func_175682_a(EnumParticleTypes.DRAGON_BREATH, true, this.field_70165_t + this.getROD(1), this.field_70163_u + (double)0.75F, this.field_70161_v + this.getROD(1), this.getROD(1), Math.abs(this.getROD(1)), this.getROD(1), new int[0]);
                  }

                  if (this.getFXData() != 0) {
                     this.field_70170_p.func_175682_a(EnumParticleTypes.EXPLOSION_HUGE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 3:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.QUANTUM_MARK, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 4:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.ATTRACT_FIELD, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 5:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.REPEL_FIELD, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 6:
                  for(int i = 0; i < 2; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.SLAM, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 7:
                  this.field_70170_p.func_175682_a(ParticleInit.WARP, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 8:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.GOO_RING, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 9:
                  this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 10:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_RING, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 11:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.ZAP, true, this.field_70165_t + this.getROD(3), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(3), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 12:
                  this.field_70170_p.func_175682_a(ParticleInit.DARK_MAGIC, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  this.field_70170_p.func_175682_a(ParticleInit.PLAGUE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 13:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.GLOOM_BURST, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 14:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.LIGHT_FLASH, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 15:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.DARK_FLASH, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 16:
                  for(int i = 0; i < 1 + this.getFXData(); ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.FLAME_SMALL, true, this.field_70165_t + this.getROD(1), this.field_70163_u, this.field_70161_v + this.getROD(1), (double)0.3F * this.getROD(1), (double)0.0F, (double)0.3F * this.getROD(1), new int[0]);
                  }
                  break;
               case 17:
                  for(int i = 0; i < 1 + 2 * this.getFXData(); ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.FLAME_MEDIUM, true, this.field_70165_t + this.getROD(1), this.field_70163_u, this.field_70161_v + this.getROD(1), (double)0.3F * this.getROD(1), (double)0.0F, (double)0.3F * this.getROD(1), new int[0]);
                  }
                  break;
               case 18:
                  for(int i = 0; i < 1 + 4 * this.getFXData(); ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.FLAME_LARGE, true, this.field_70165_t + this.getROD(1), this.field_70163_u, this.field_70161_v + this.getROD(1), (double)0.3F * this.getROD(1), (double)0.0F, (double)0.3F * this.getROD(1), new int[0]);
                  }
                  break;
               case 19:
                  for(int i = 0; i < 8; ++i) {
                     this.field_70170_p.func_175688_a(ParticleInit.FIREGOO, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), this.getROD(1), this.getROD(1), this.getROD(1), new int[0]);
                  }
                  break;
               case 20:
                  this.field_70170_p.func_175682_a(ParticleInit.BOMBER_EXPLOSION, true, this.field_70165_t + (double)0.5F, this.field_70163_u, this.field_70161_v + (double)0.5F, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 21:
                  this.field_70170_p.func_175682_a(ParticleInit.GLOMITE_WARP, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 22:
                  for(int i = 0; i < 8; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.SPACE_MAGIC, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 23:
                  this.field_70170_p.func_175682_a(ParticleInit.POWER_FIELD, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 24:
                  this.field_70170_p.func_175682_a(ParticleInit.POWER_LOSS, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 25:
                  for(int i = 0; i < 8; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PLAGUE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 26:
                  for(int i = 0; i < 14; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.ANCIENT_SPELL, true, this.field_70165_t + this.getROD(1), this.field_70163_u, this.field_70161_v + this.getROD(1), (double)0.3F * this.getROD(1), (double)0.0F, (double)0.3F * this.getROD(1), new int[0]);
                  }
                  break;
               case 27:
                  for(int i = 0; i < 8; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.CLAW_MARKS, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 28:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(this.field_70146_Z.nextBoolean() ? ParticleInit.ELECTRIC_EXPLOSION_BLUE : ParticleInit.ELECTRIC_EXPLOSION_YELLOW, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 29:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.CORRUPTION_MAGIC, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 30:
                  for(int i = 0; i < 3; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.NATURE_RING, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 31:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.NATURE_MAGIC, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 32:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.CRYSTAL_MAGIC, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 33:
                  for(int i = 0; i < 2; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.VENOM, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }

                  this.field_70170_p.func_175682_a(ParticleInit.VENOM_RING, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 34:
                  this.field_70170_p.func_175682_a(ParticleInit.SHADOW_BLAST, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 35:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.POISON_BUBBLE, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 36:
                  for(int i = 0; i < 12; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PURPLE_SKULL, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 37:
                  for(int i = 0; i < 4; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.BLIGHT_SPELL_GREEN, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 38:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.DARK_MAGIC, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 39:
                  this.field_70170_p.func_175682_a(ParticleInit.BLUE_SKULL, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 40:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.ION_BLAST, true, this.field_70165_t + this.getROD(6), this.field_70163_u + this.getROD(4), this.field_70161_v + this.getROD(6), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 41:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.NUCLEAR_BLAST, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 42:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION, true, this.field_70165_t + this.getROD(8), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(8), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 43:
                  for(int i = 0; i < 8; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PLASMA_RIFT, true, this.field_70165_t + this.getROD(3), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(3), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 44:
                  for(int i = 0; i < 20; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.MURK, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 45:
                  this.field_70170_p.func_175682_a(ParticleInit.SPECTRAL, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  break;
               case 46:
                  for(int i = 0; i < 5; ++i) {
                     switch (this.field_70146_Z.nextInt(3)) {
                        case 0:
                           this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE1, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                           break;
                        case 1:
                           this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE2, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                           break;
                        case 2:
                           this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE3, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }
                  break;
               case 47:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE1, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 48:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE2, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 49:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.PRISMATIC_EXPLOSION_TYPE3, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 50:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_RING_DARK, true, this.field_70165_t + this.getROD(1), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(1), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 51:
                  for(int i = 0; i < 3; ++i) {
                     if (this.field_70146_Z.nextBoolean()) {
                        this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_BLUE, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     } else {
                        this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_TEAL, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }

                  for(int i = 0; i < 7; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.MURK, true, this.field_70165_t + this.getROD(10), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(10), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 52:
                  for(int i = 0; i < 2; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.CLAW_MARKS, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     this.field_70170_p.func_175682_a(ParticleInit.BLOOD_DROP, true, this.field_70165_t + this.getROD(2), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(2), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 53:
                  for(int i = 0; i < 10; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.ION_BLAST, true, this.field_70165_t + this.getROD(6), this.field_70163_u + this.getROD(4), this.field_70161_v + this.getROD(6), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_LAVENDER, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 54:
                  for(int i = 0; i < 15; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.POISON_EXPLOSION, true, this.field_70165_t + this.getROD(15), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(15), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
               case 55:
                  switch (this.field_70146_Z.nextInt(4)) {
                     case 0:
                        this.field_70170_p.func_175682_a(ParticleInit.COSMIC_EXPLOSION_TYPE1, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                        break;
                     case 1:
                        this.field_70170_p.func_175682_a(ParticleInit.COSMIC_EXPLOSION_TYPE2, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                        break;
                     case 2:
                        this.field_70170_p.func_175682_a(ParticleInit.COSMIC_EXPLOSION_TYPE3, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                        break;
                     case 3:
                        this.field_70170_p.func_175682_a(ParticleInit.COSMIC_EXPLOSION_TYPE4, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }

                  for(int i = 0; i < 4; ++i) {
                     switch (this.field_70146_Z.nextInt(4)) {
                        case 0:
                           this.field_70170_p.func_175682_a(ParticleInit.BASIC_STAR_TYPE1, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(3), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                           break;
                        case 1:
                           this.field_70170_p.func_175682_a(ParticleInit.BASIC_STAR_TYPE2, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(3), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                           break;
                        case 2:
                           this.field_70170_p.func_175682_a(ParticleInit.BASIC_STAR_TYPE3, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(3), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                           break;
                        case 3:
                           this.field_70170_p.func_175682_a(ParticleInit.BASIC_STAR_TYPE4, true, this.field_70165_t + this.getROD(5), this.field_70163_u + this.getROD(3), this.field_70161_v + this.getROD(5), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }
                  break;
               case 56:
                  for(int i = 0; i < 4; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.VENOM_RING, true, this.field_70165_t + this.getROD(15), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(15), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_RING_DARK, true, this.field_70165_t + this.getROD(15), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(15), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
               case 57:
                  for(int i = 0; i < 5; ++i) {
                     this.field_70170_p.func_175682_a(ParticleInit.MIASMA, true, this.field_70165_t + this.getROD(4), this.field_70163_u + this.getROD(1), this.field_70161_v + this.getROD(4), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
                  break;
               case 58:
                  if (this.field_70146_Z.nextBoolean()) {
                     for(int i = 0; i < 2; ++i) {
                        this.field_70170_p.func_175682_a(ParticleInit.SUPERSONIC_BLUE, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  } else {
                     for(int i = 0; i < 2; ++i) {
                        this.field_70170_p.func_175682_a(ParticleInit.SUPERSONIC_RED, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }
                  break;
               case 59:
                  for(int i = 0; i < 15; ++i) {
                     if (this.field_70146_Z.nextBoolean()) {
                        this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_RED, true, this.field_70165_t + this.getROD(25), this.field_70163_u + this.getROD(4), this.field_70161_v + this.getROD(25), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     } else {
                        this.field_70170_p.func_175682_a(ParticleInit.EXPLOSION_ORANGE, true, this.field_70165_t + this.getROD(25), this.field_70163_u + this.getROD(4), this.field_70161_v + this.getROD(25), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                     }
                  }
                  break;
               case 60:
                  this.field_70170_p.func_175682_a(ParticleInit.POWER_FIELD, true, this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);

                  for(int i = 0; i < 12; ++i) {
                     this.field_70170_p.func_175682_a(this.field_70146_Z.nextBoolean() ? ParticleInit.EXPLOSION_BLUE : ParticleInit.EXPLOSION_LAVENDER, true, this.field_70165_t + this.getROD(18), this.field_70163_u + this.getROD(2), this.field_70161_v + this.getROD(18), (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
                  }
            }
         } else {
            this.func_70106_y();
         }
      }

   }

   public boolean func_70067_L() {
      return false;
   }

   public boolean func_70104_M() {
      return false;
   }

   private double getROD(int multi) {
      return ((double)-0.5F + this.field_70146_Z.nextDouble()) * (double)multi;
   }

   static {
      PARTICLE_FX = EntityDataManager.func_187226_a(EntityParticleTrojan.class, DataSerializers.field_187192_b);
      EXTRA_PARTICLE_DATA = EntityDataManager.func_187226_a(EntityParticleTrojan.class, DataSerializers.field_187192_b);
   }
}
