package lol.lunexsolutions;

import net.minecraft.class_12075;
import net.minecraft.class_310;

public interface EfectName {
   String effectName();

   void tick(class_310 arg1);

   void prepare(float arg1, class_12075 arg2);

   void render(EffectGeometryRenderer arg1, boolean arg2);

   boolean glowing();

   default boolean soft() {
      return false;
   }

   void clear();

   default void TextStyleHelper() {
      this.clear();
   }
}
