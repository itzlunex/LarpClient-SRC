package lol.lunexsolutions;

import org.joml.Matrix3x2f;

public final class aq {
   private aq() {
   }

   public static double ZAsDouble(double arg0, double arg2, double arg4, boolean arg6) {
      return arg6 ? w2.Type_e.CUBIC_OUT.zAsDouble((arg0 - arg2) / arg4) : 1.0;
   }

   public static aq.Type_x vAsAq_Type_x(double arg0, double arg2, double arg4, boolean arg6, boolean arg7) {
      if (!arg6) {
         return new aq.Type_x(1.0, 0.0);
      } else {
         double d0 = Math.clamp(arg0, 0.0, 1.0);
         double d1 = Math.clamp(arg2, 0.0, 1.0);
         return new aq.Type_x(arg7 ? 1.0 + 0.035 * d0 - 0.025 * d1 : 1.0 - 0.015 * d1, arg4 - (arg7 ? 2.5 * d0 : 0.0) + d1);
      }
   }

   public record Type_x(double scale, double offsetY) {
      public static final aq.Type_x REST = new aq.Type_x(1.0, 0.0);

      public double localX(double arg1, double arg3) {
         return arg3 + (arg1 - arg3) / this.scale;
      }

      public double localY(double arg1, double arg3) {
         return arg3 + (arg1 - arg3 - this.offsetY) / this.scale;
      }

      public double screenX(double arg1, double arg3) {
         return arg3 + (arg1 - arg3) * this.scale;
      }

      public double screenY(double arg1, double arg3) {
         return arg3 + (arg1 - arg3) * this.scale + this.offsetY;
      }

      public Matrix3x2f matrix(double arg1, double arg3) {
         return new Matrix3x2f().translate((float)arg1, (float)(arg3 + this.offsetY)).scale((float)this.scale).translate((float)(-arg1), (float)(-arg3));
      }
   }
}
