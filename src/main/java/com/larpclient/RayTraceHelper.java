package com.larpclient;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_265;

public record RayTraceHelper(class_238 bounds, List<RayTraceHelper.Type_z> edges, List<class_238> boxes) {
   public static final int MAX_EDGES = 128;
   public static final int MAX_BOXES = 32;

   public static RayTraceHelper build(class_265 arg0) {
      if (arg0 != null && !arg0.method_1110()) {
         class_238 class_238 = arg0.method_1107();
         ArrayList arraylist = new ArrayList();
         boolean[] aboolean = new boolean[]{false};
         arg0.method_1104(
            (var3xx, arg5, arg7, arg9, arg11, arg13) -> {
               if (arraylist.size() >= 128) {
                  aboolean[0] = true;
               } else {
                  arraylist.add(
                     new RayTraceHelper.Type_z(
                        normal(var3xx, class_238.field_1323, class_238.field_1320),
                        normal(arg5, class_238.field_1322, class_238.field_1325),
                        normal(arg7, class_238.field_1321, class_238.field_1324),
                        normal(arg9, class_238.field_1323, class_238.field_1320),
                        normal(arg11, class_238.field_1322, class_238.field_1325),
                        normal(arg13, class_238.field_1321, class_238.field_1324)
                     )
                  );
               }
            }
         );
         ArrayList arraylist1 = new ArrayList();
         arg0.method_1089(
            (var3xx, arg5, arg7, arg9, arg11, arg13) -> {
               if (arraylist1.size() >= 32) {
                  aboolean[0] = true;
               } else {
                  arraylist1.add(
                     new class_238(
                        normal(var3xx, class_238.field_1323, class_238.field_1320),
                        normal(arg5, class_238.field_1322, class_238.field_1325),
                        normal(arg7, class_238.field_1321, class_238.field_1324),
                        normal(arg9, class_238.field_1323, class_238.field_1320),
                        normal(arg11, class_238.field_1322, class_238.field_1325),
                        normal(arg13, class_238.field_1321, class_238.field_1324)
                     )
                  );
               }
            }
         );
         return !aboolean[0] && !arraylist.isEmpty() ? new RayTraceHelper(class_238, List.copyOf(arraylist), List.copyOf(arraylist1)) : null;
      } else {
         return null;
      }
   }

   private static double normal(double arg0, double arg2, double arg4) {
      return arg4 - arg2 < 1.0E-8 ? 0.5 : (arg0 - arg2) / (arg4 - arg2);
   }

   public static double map(double arg0, double arg2, double arg4) {
      return arg2 + arg0 * (arg4 - arg2);
   }

   public record Type_z(double ax, double ay, double az, double bx, double by, double bz) {
   }
}
