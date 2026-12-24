package com.larpclient;

public final class OutlineBatchHelper {
   private OutlineBatchHelper() {
   }

   public static OutlineBatchHelper.Type_r tAsXo_Type_r(boolean arg0, boolean arg1, boolean arg2, double arg3, double arg5, double arg7, double arg9, double arg11) {
      if (arg2) {
         return new OutlineBatchHelper.Type_r(-arg7 + 0.1125, 0.0, 0.0, 0.0, true);
      } else if (arg0) {
         double d1 = arg11 + 0.005;
         return new OutlineBatchHelper.Type_r(d1, arg5 * 3.141592653589793 * 2.0, 1.5707963267948966, 0.0, false);
      } else if (arg1) {
         double d0 = arg3 / 8.0 + arg5 * 3.141592653589793 * 2.0;
         return new OutlineBatchHelper.Type_r(
            0.1 + Math.sin(d0) * 0.02,
            arg5 * 3.141592653589793 * 2.0 + arg3 * 0.004,
            1.5707963267948966 + Math.toRadians(Math.sin(d0 * 0.7) * 4.0),
            Math.toRadians(Math.cos(d0 * 0.5) * 3.0),
            false
         );
      } else {
         return new OutlineBatchHelper.Type_r(-arg7 + 0.0625, arg3 / 20.0 + arg5, Math.toRadians(arg3 * 7.5), Math.toRadians(arg3 * 3.25), false);
      }
   }

   public record Type_r(double height, double yaw, double pitch, double roll, boolean billboard) {
   }
}
