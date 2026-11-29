package xol.lostinfinity.projectile.entity;

import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.client.fx.ClientParticleRenderer;
import xol.lostinfinity.init.ParticleInit;
import xol.lostinfinity.init.SoundInit;
import xol.lostinfinity.mob.entity.sea.leviathan.EntityLeviathanController;
import xol.lostinfinity.mob.entity.sea.leviathan.EntityLeviathanSegment;
import xol.lostinfinity.util.data.CustomParticleConfig;
import xol.lostinfinity.util.data.CustomRayTraceResult;
import xol.lostinfinity.util.data.IMaxAttack;
import xol.lostinfinity.util.data.RayTraceBuilder;
import xol.lostinfinity.util.math.LMath;

public class EntityLeviathanBreath extends Entity implements IMaxAttack {
   private static final List<String> DAMAGE_TYPE = Collections.singletonList("Aquatic");
   private static final DataParameter<Integer> OWNER;
   private static final double BREATH_RANGE = (double)192.0F;
   private EntityLeviathanController owner;
   private Vec3d direction;
   private Vec3d prevDirection;
   private float size;

   public EntityLeviathanBreath(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.25F, 0.25F);
      this.func_189654_d(true);
      this.field_70158_ak = true;
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(OWNER, 0);
   }

   public void setOwner(EntityLeviathanController owner) {
      this.owner = owner;
      this.field_70180_af.func_187227_b(OWNER, owner.func_145782_y());
   }

   public EntityLeviathanController getOwner() {
      return this.owner;
   }

   public void func_184206_a(DataParameter<?> key) {
      if (OWNER.equals(key)) {
         Entity entity = this.field_70170_p.func_73045_a((Integer)this.field_70180_af.func_187225_a(OWNER));
         if (entity instanceof EntityLeviathanController) {
            this.owner = (EntityLeviathanController)entity;
            this.size = (float)this.owner.getLeviathanSize();
         }
      }

   }

   public void onAddedToWorld() {
      super.onAddedToWorld();
      if (!this.field_70170_p.field_72995_K) {
         this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.GENERIC_WEAPON_14, SoundCategory.HOSTILE, 16.0F, 1.0F);
      }

   }

   public void func_70030_z() {
      if (this.field_70173_aa <= 200 && this.owner != null && !(this.owner.func_110143_aJ() <= 0.0F)) {
         super.func_70030_z();
         EntityLeviathanSegment head = this.owner.segments[0];
         this.func_70634_a(head.field_70165_t, head.field_70163_u + (double)(head.field_70131_O / 2.0F), head.field_70161_v);
         if (this.field_70170_p.field_72995_K) {
            this.prevDirection = this.direction;
            Vec3d lookVec = head.func_70040_Z();
            this.direction = lookVec.func_186678_a((double)192.0F);
            CustomParticleConfig config = new CustomParticleConfig();
            config.createInstance().setWeight(50).setParticle(ParticleInit.LARGE_BUBBLE).setSpread((double)this.size, (double)this.size, (double)this.size).setIgnoreRange(true);
            config.createInstance().setWeight(50).setParticle(ParticleInit.LARGE_BUBBLE_PURPLE).setSpread((double)this.size, (double)this.size, (double)this.size).setIgnoreRange(true);
            config.createInstance().setParticle(ParticleInit.TESLA_RING_YELLOW).setSpread((double)0.0F, (double)0.0F, (double)0.0F).setIgnoreRange(true);

            for(float i = 0.0F; (double)i < (double)192.0F; i += this.size) {
               config.setOrigin(head.field_70165_t + lookVec.field_72450_a * (double)i, head.field_70163_u + lookVec.field_72448_b * (double)i, head.field_70161_v + lookVec.field_72449_c * (double)i);
               ClientParticleRenderer.renderComplex(config);
            }
         } else if (this.field_70173_aa % 5 == 0) {
            CustomRayTraceResult result = RayTraceBuilder.entity(EntityLivingBase.class, 100).maxEntity(0).entityFilter((input) -> RayTraceBuilder.checkEntityImmaterial(input) && !(input instanceof EntityLeviathanSegment) && !(input instanceof EntityLeviathanController)).force(true).raySize(this.size / 2.0F).trace(head, true);
            if (result == null) {
               return;
            }

            for(Entity inline : result.getResultEntities()) {
               IMaxAttack.dealTrueDamage(this, (EntityLivingBase)inline, ((EntityLivingBase)inline).func_110138_aP() * 0.2F, DAMAGE_TYPE);
               this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, inline.field_70165_t, inline.field_70163_u, inline.field_70161_v, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }

            this.field_70170_p.func_184133_a((EntityPlayer)null, this.func_180425_c(), SoundInit.ELECTRIC_WOOSH, SoundCategory.HOSTILE, 16.0F, 1.0F);
         }

      } else {
         this.func_70106_y();
      }
   }

   public Vec3d getDirection(float partialTick) {
      if (this.owner == null) {
         return null;
      } else {
         if (this.direction == null) {
            this.direction = this.owner.segments[0].func_70040_Z().func_186678_a((double)192.0F);
         }

         return this.prevDirection != null ? LMath.lerp(this.prevDirection, this.direction, (double)partialTick) : this.direction;
      }
   }

   public float getOwnerSize() {
      return this.size;
   }

   protected void func_70037_a(NBTTagCompound compound) {
   }

   protected void func_70014_b(NBTTagCompound compound) {
   }

   public int func_70070_b() {
      return 15728880;
   }

   public float func_70013_c() {
      return 1.0F;
   }

   static {
      OWNER = EntityDataManager.func_187226_a(EntityLeviathanBreath.class, DataSerializers.field_187192_b);
   }
}
