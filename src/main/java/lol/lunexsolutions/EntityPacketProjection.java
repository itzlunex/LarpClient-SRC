package lol.lunexsolutions;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_310;
import net.minecraft.class_2848.class_2849;

public final class EntityPacketProjection {
   private static double O;
   private static double x;
   private static boolean i;
   private static boolean B = true;
   private static boolean D;
   private static float a;
   private static float v;
   private static boolean z;

   public static synchronized void uAsVoid(class_2596<?> arg0) {
      if (arg0 instanceof class_2828 class_2828) {
         if (class_2828.method_36172()) {
            a = class_2828.method_12271(a);
            v = class_2828.method_12270(v);
            z = true;
         }

         double d0 = class_2828.method_12268(O);
         if (class_2828.method_12273()) {
            x = 0.0;
         } else if (class_2828.method_36171() && i) {
            double PDoubleOps = O - d0;
            x = PDoubleOps < 0.0 ? 0.0 : x + PDoubleOps;
         }

         if (class_2828.method_36171()) {
            O = d0;
            i = true;
         }

         B = class_2828.method_12273();
      } else if (arg0 instanceof class_2848 class_2848) {
         if (class_2848.method_12365() == class_2849.field_12981) {
            D = true;
         } else if (class_2848.method_12365() == class_2849.field_12985) {
            D = false;
         }
      }
   }

   public static synchronized void tAsVoid() {
      i = false;
      x = 0.0;
      O = 0.0;
      B = true;
      D = false;
      z = false;
   }

   public static synchronized boolean mAsBoolean(boolean arg0) {
      return D == arg0;
   }

   public static synchronized class_243 JAsVec3d(class_243 arg0) {
      return z ? class_243.method_1030(v, a) : arg0;
   }

   public static boolean RAsBoolean(class_1657 arg0, class_1297 arg1) {
      if (!sAsBoolean(arg0, arg1)) {
         return false;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return class_310.method_1576() != null && ModuleKeyBinding.NAsBoolean("NoFall")
            ? false
            : QAsBoolean(arg0.method_23318(), arg0.method_18798().field_1351, arg0.method_7261(0.0F));
      }
   }

   public static boolean jAsBoolean(class_1657 arg0, class_1297 arg1) {
      return arg0 != null
         && fAsBoolean(
            arg0.method_18798().field_1351,
            arg0.method_7261(1.0F),
            arg0.method_24828(),
            arg0.method_6101(),
            arg0.method_5799() || arg0.method_5771(),
            arg0.method_74025(),
            arg0.method_5765(),
            arg0.method_31549().field_7479 || arg0.method_6128(),
            arg1 instanceof class_1309
         );
   }

   public static boolean fAsBoolean(double arg0, float arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
      return arg0 < 0.0 && arg2 >= 1.0F && !arg3 && !arg4 && !arg5 && !arg6 && !arg7 && !arg8 && arg9;
   }

   public static synchronized boolean QAsBoolean(double arg0, double arg2, float arg4) {
      return IAsBoolean(i, O, x, B, D, arg0, arg2, arg4);
   }

   public static boolean IAsBoolean(boolean arg0, double arg1, double arg3, boolean arg5, boolean arg6, double arg7, double arg9, float arg11) {
      return arg0 && !arg5 && !arg6 && arg3 > 0.0 && Math.abs(arg7 - arg1) <= 2.0E-4 && arg9 < 0.0 && arg11 >= 1.0F;
   }

   public static boolean sAsBoolean(class_1657 arg0, class_1297 arg1) {
      return arg0 != null
         && ZAsBoolean(
            arg0.field_6017,
            arg0.method_7261(0.5F),
            arg0.method_24828(),
            arg0.method_6101(),
            arg0.method_5799(),
            arg0.method_74025(),
            arg0.method_5765(),
            arg0.method_5624(),
            arg1 instanceof class_1309
         );
   }

   public static boolean ZAsBoolean(double arg0, float arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9) {
      return arg2 > 0.9F && arg0 > 0.0 && !arg3 && !arg4 && !arg5 && !arg6 && !arg7 && !arg8 && arg9;
   }

   private EntityPacketProjection() {
   }
}
