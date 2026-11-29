package xol.lostinfinity.mob.entity.cthulhu;

import com.google.common.base.Optional;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import xol.lostinfinity.common.events.EventsClientRender;
import xol.lostinfinity.mob.entity.base.IConditionalDamage;
import xol.lostinfinity.util.animation.client.AnimationHandler;
import xol.lostinfinity.util.animation.entity.IXolAnimated;
import xol.lostinfinity.util.math.LMath;

public class EntityCelestialStatue extends AbstractCthulhuMinion implements IXolAnimated, IConditionalDamage {
   private static final DataParameter<Optional<UUID>> OWNER;
   private static final DataParameter<Integer> TYPE;
   private static final Vec3d OFFSET_1;
   private static final Vec3d OFFSET_2;
   private final AnimationHandler handler = new AnimationHandler();
   private EntityCthulhu owner;
   private float rot;

   public EntityCelestialStatue(World worldIn) {
      super(worldIn);
      this.func_70105_a(10.0F, 30.0F);
   }

   public void func_70636_d() {
      if (this.getOwner() != null && this.field_70173_aa % 100 == 0) {
         this.rot = LMath.toPitchYaw(this.getOwner().func_174791_d().func_178786_a(this.field_70165_t, this.field_70163_u, this.field_70161_v)).func_179416_c();
      }

      this.field_70177_z = this.rot;
      this.field_70759_as = this.rot;
      this.field_70761_aq = this.rot;
      super.func_70636_d();
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(OWNER, Optional.absent());
      this.field_70180_af.func_187214_a(TYPE, 0);
   }

   public void onAddedToWorld() {
      super.onAddedToWorld();
      if (this.getOwner() != null) {
         this.rot = LMath.toPitchYaw(this.getOwner().func_174791_d().func_178786_a(this.field_70165_t, this.field_70163_u, this.field_70161_v)).func_179416_c();
      }

      if (this.field_70170_p.field_72995_K) {
         this.playAnimation("pose_" + (this.getType() + 1), 1.0F);
         EventsClientRender.renderForce.put(this.func_145782_y(), this);
      }

   }

   public Vec3d getBeamOriginOffset() {
      switch (this.getType()) {
         case 1:
         case 3:
            return OFFSET_2;
         default:
            return OFFSET_1;
      }
   }

   public void setOwner(EntityCthulhu owner) {
      this.owner = owner;
      this.field_70180_af.func_187227_b(OWNER, Optional.of(owner.func_110124_au()));
   }

   public EntityCthulhu getOwner() {
      if (this.owner == null) {
         Optional<UUID> uuidOptional = (Optional)this.field_70180_af.func_187225_a(OWNER);
         if (uuidOptional.isPresent()) {
            UUID uuid = (UUID)uuidOptional.get();
            this.owner = (EntityCthulhu)this.field_70170_p.field_72996_f.stream().filter((entity) -> entity.func_110124_au().equals(uuid) && entity instanceof EntityCthulhu).map((entity) -> (EntityCthulhu)entity).findFirst().orElse((Object)null);
         }
      }

      return this.owner;
   }

   public void setType(int i) {
      this.field_70180_af.func_187227_b(TYPE, i);
   }

   public int getType() {
      return (Integer)this.field_70180_af.func_187225_a(TYPE);
   }

   public AnimationHandler getAnimationHandler() {
      return this.handler;
   }

   protected int numberOfLives() {
      return 10000;
   }

   public boolean canBeDamaged(Entity attacker) {
      return false;
   }

   static {
      OWNER = EntityDataManager.func_187226_a(EntityCelestialStatue.class, DataSerializers.field_187203_m);
      TYPE = EntityDataManager.func_187226_a(EntityCelestialStatue.class, DataSerializers.field_187192_b);
      OFFSET_1 = new Vec3d((double)-8.0F, (double)25.5F, (double)0.0F);
      OFFSET_2 = new Vec3d((double)8.0F, (double)25.5F, (double)0.0F);
   }
}
