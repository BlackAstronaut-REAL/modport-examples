package xol.lostinfinity.mob.model.cthulhu;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import xol.lostinfinity.util.animation.client.blueprint.AnimationBlueprint;
import xol.lostinfinity.util.animation.model.IXolModel;
import xol.lostinfinity.util.animation.model.ModelRenderer;

public abstract class AnimatedModelBase extends ModelBase implements IXolModel {
   protected AnimationBlueprint blueprint;
   protected final Map<String, ModelRenderer> index = new HashMap();

   public void setBlueprint(AnimationBlueprint blueprint) {
      this.blueprint = blueprint;
   }

   public AnimationBlueprint getBlueprint() {
      return this.blueprint;
   }

   public Map<String, ModelRenderer> getIndex() {
      return this.index;
   }
}
