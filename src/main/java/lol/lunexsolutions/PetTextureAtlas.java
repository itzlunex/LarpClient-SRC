package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_243;

public final class PetTextureAtlas {
   public static final int A = 6;
   private final List<PetTextureAtlas.Type_t> s = new ArrayList<>();

   public void NAsVoid(PetTextureAtlas.Type_t arg1) {
      if (this.s.size() == 6) {
         this.s.removeFirst();
      }

      this.s.add(arg1);
   }

   public void gAsVoid(double arg1) {
      this.s.removeIf(arg2 -> arg1 - arg2.born >= arg2.duration);
   }

   public void bAsVoid() {
      this.s.clear();
   }

   public List<PetTextureAtlas.Type_t> zAsList() {
      return Collections.unmodifiableList(this.s);
   }

   public static double zAsDouble(PetTextureAtlas.Type_t arg0, double arg1) {
      double d0 = Math.clamp((arg1 - arg0.born) / arg0.duration, 0.0, 1.0);
      return arg0.radius * (1.0 - Math.pow(1.0 - d0, 3.0));
   }

   public static double lAsDouble(PetTextureAtlas.Type_t arg0, double arg1) {
      double d0 = (arg1 - arg0.born) / arg0.duration;
      return !(d0 < 0.0) && !(d0 >= 1.0) ? RDoubleOps.Type_r.HOLD_FADE.fAsDouble(d0) : 0.0;
   }

   public static double AAsDouble(PetTextureAtlas.Type_t arg0, double arg1, double arg3) {
      double d0 = (arg3 - arg0.born) / arg0.duration;
      if (!(d0 < 0.0) && !(d0 >= 1.0) && !(arg1 > arg0.radius)) {
         double PDoubleOps = arg0.radius * (1.0 - Math.pow(1.0 - d0, 3.0));
         double d2 = RDoubleOps.RDoubleOps(1.0 - Math.abs(arg1 - PDoubleOps) / arg0.waveWidth);
         return d2 * RDoubleOps.Type_r.HOLD_FADE.fAsDouble(d0);
      } else {
         return 0.0;
      }
   }

   public static enum Type_g {
      TERRAIN,
      STAR_OF_DAVID;
   }

   public record Type_t(
      class_243 source,
      double born,
      double radius,
      double duration,
      double waveWidth,
      double thickness,
      int from,
      int to,
      double opacity,
      double glow,
      List<BoxListHelper.Type_w> edges,
      PetTextureAtlas.Type_g style
   ) {
      public Type_t(
         class_243 arg1,
         double arg2,
         double arg4,
         double arg6,
         double arg8,
         double arg10,
         int arg12,
         int arg13,
         double arg14,
         double arg16,
         List<BoxListHelper.Type_w> arg18
      ) {
         this(arg1, arg2, arg4, arg6, arg8, arg10, arg12, arg13, arg14, arg16, arg18, PetTextureAtlas.Type_g.TERRAIN);
      }
   }
}
