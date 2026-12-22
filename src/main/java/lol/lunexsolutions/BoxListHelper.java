package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BoxListHelper {
   public static final double S = 8.0;
   public static final double H = 0.012;
   public static final int J = 361;
   public static final int O = 32;
   public static final int D = 128;
   public static final int f = 4096;

   public static List<BoxListHelper.Type_w> BoxListHelper(class_243 arg0, double arg1, BoxListHelper.Type_x arg3) {
      double d0 = Math.clamp(arg1, 0.5, 8.0);
      ArrayList<int[]> arraylist = new ArrayList<>();

      for (int i = (int)Math.floor(arg0.field_1352 - d0); i <= Math.floor(arg0.field_1352 + d0); i++) {
         for (int j = (int)Math.floor(arg0.field_1350 - d0); j <= Math.floor(arg0.field_1350 + d0); j++) {
            double PDoubleOps = Math.max(Math.max(i - arg0.field_1352, arg0.field_1352 - (i + 1)), 0.0);
            double d2 = Math.max(Math.max(j - arg0.field_1350, arg0.field_1350 - (j + 1)), 0.0);
            if (PDoubleOps * PDoubleOps + d2 * d2 <= d0 * d0) {
               arraylist.add(new int[]{i, j});
            }
         }
      }

      arraylist.sort(Comparator.comparingDouble(var1x -> Math.hypot(var1x[0] + 0.5 - arg0.field_1352, var1x[1] + 0.5 - arg0.field_1350)));
      LinkedHashMap linkedhashmap = new LinkedHashMap();
      int l = 0;

      for (int[] aint : arraylist) {
         if (l++ >= 361 || linkedhashmap.size() >= 4096) {
            break;
         }

         int i1 = aint[0];
         int k = aint[1];
         List list = arg3.NAsList(i1, k);
         if (list.size() <= 32) {
            List list1 = EAsList(list, i1, k, arg0.field_1351);

            for (Object _o : list1) {
               BoxListHelper.Type_h BoxListHelper$type_h = (BoxListHelper.Type_h)_o;
               yAsVoid(linkedhashmap, BoxListHelper$type_h, zAsDouble(list1, BoxListHelper$type_h, 0), 0, arg0, d0);
               yAsVoid(linkedhashmap, BoxListHelper$type_h, zAsDouble(list1, BoxListHelper$type_h, 1), 1, arg0, d0);
               yAsVoid(linkedhashmap, BoxListHelper$type_h, zAsDouble(list1, BoxListHelper$type_h, 2), 2, arg0, d0);
               yAsVoid(linkedhashmap, BoxListHelper$type_h, zAsDouble(list1, BoxListHelper$type_h, 3), 3, arg0, d0);
               if (linkedhashmap.size() >= 4096) {
                  break;
               }
            }
         }
      }

      return List.copyOf(linkedhashmap.values());
   }

   private static List<BoxListHelper.Type_h> EAsList(List<class_238> arg0, int arg1, int arg2, double arg3) {
      TreeSet<Double> treeset = new TreeSet<>(List.of((double)arg1, arg1 + 1.0));
      TreeSet<Double> treeset1 = new TreeSet<>(List.of((double)arg2, arg2 + 1.0));

      for (class_238 class_238 : arg0) {
         treeset.add(Math.clamp(class_238.field_1323, (double)arg1, (double)(arg1 + 1)));
         treeset.add(Math.clamp(class_238.field_1320, (double)arg1, (double)(arg1 + 1)));
         treeset1.add(Math.clamp(class_238.field_1321, (double)arg2, (double)(arg2 + 1)));
         treeset1.add(Math.clamp(class_238.field_1324, (double)arg2, (double)(arg2 + 1)));
      }

      if ((treeset.size() - 1) * (treeset1.size() - 1) > 128) {
         return List.of();
      } else {
         Double[] adouble = treeset.toArray(Double[]::new);
         Double[] adouble1 = treeset1.toArray(Double[]::new);
         ArrayList arraylist = new ArrayList();

         for (int i = 0; i + 1 < adouble.length; i++) {
            for (int j = 0; j + 1 < adouble1.length; j++) {
               double d0 = AAsDouble(arg0, (adouble[i] + adouble[i + 1]) / 2.0, (adouble1[j] + adouble1[j + 1]) / 2.0, arg3);
               if (Double.isFinite(d0)) {
                  arraylist.add(new BoxListHelper.Type_h(adouble[i], adouble1[j], adouble[i + 1], adouble1[j + 1], d0));
               }
            }
         }

         return arraylist;
      }
   }

   public static double AAsDouble(List<class_238> arg0, double arg1, double arg3, double arg5) {
      ArrayList<class_238> arraylist = new ArrayList<>();

      for (class_238 class_238 : arg0) {
         if (qAsBoolean(class_238, arg1, arg3)) {
            arraylist.add(class_238);
         }
      }

      arraylist.sort(Comparator.comparingDouble(var0x -> var0x.field_1322));
      double d2 = 0.0 / 0.0;
      int i = 0;

      while (i < arraylist.size()) {
         double d0 = arraylist.get(i).field_1322;
         double PDoubleOps = arraylist.get(i++).field_1325;

         while (i < arraylist.size() && arraylist.get(i).field_1322 <= PDoubleOps + 0.001) {
            PDoubleOps = Math.max(PDoubleOps, arraylist.get(i++).field_1325);
         }

         if (!(PDoubleOps < arg5 - 1.5)
            && !(PDoubleOps > arg5 + 1.05)
            && (!(PDoubleOps > arg5 + 0.05) || !(d0 > arg5 + 0.05))
            && (!Double.isFinite(d2) || Math.abs(PDoubleOps - arg5) < Math.abs(d2 - arg5))) {
            d2 = PDoubleOps;
         }
      }

      return d2;
   }

   private static boolean qAsBoolean(class_238 arg0, double arg1, double arg3) {
      return arg1 >= arg0.field_1323 && arg1 < arg0.field_1320 && arg3 >= arg0.field_1321 && arg3 < arg0.field_1324;
   }

   private static double zAsDouble(List<BoxListHelper.Type_h> arg0, BoxListHelper.Type_h arg1, int arg2) {
      double d0 = (arg1.x0 + arg1.x1) / 2.0;
      double PDoubleOps = (arg1.z0 + arg1.z1) / 2.0;
      if (arg2 == 0) {
         PDoubleOps = arg1.z0 - 1.0E-4;
      }

      if (arg2 == 1) {
         d0 = arg1.x1 + 1.0E-4;
      }

      if (arg2 == 2) {
         PDoubleOps = arg1.z1 + 1.0E-4;
      }

      if (arg2 == 3) {
         d0 = arg1.x0 - 1.0E-4;
      }

      for (BoxListHelper.Type_h BoxListHelper$type_h : arg0) {
         if (d0 >= BoxListHelper$type_h.x0 && d0 < BoxListHelper$type_h.x1 && PDoubleOps >= BoxListHelper$type_h.z0 && PDoubleOps < BoxListHelper$type_h.z1) {
            return BoxListHelper$type_h.y;
         }
      }

      return 0.0 / 0.0;
   }

   private static void yAsVoid(Map<String, BoxListHelper.Type_w> arg0, BoxListHelper.Type_h arg1, double arg2, int arg4, class_243 arg5, double arg6) {
      if (!(Math.abs(arg2 - arg1.y) < 0.001) && arg0.size() < 4096) {
         double d0 = arg1.y + 0.012;
         class_243 class_243;
         class_243 class_243x;
         if (arg4 == 0) {
            class_243 = new class_243(arg1.x0, d0, arg1.z0);
            class_243x = new class_243(arg1.x1, d0, arg1.z0);
         } else if (arg4 == 1) {
            class_243 = new class_243(arg1.x1, d0, arg1.z0);
            class_243x = new class_243(arg1.x1, d0, arg1.z1);
         } else if (arg4 == 2) {
            class_243 = new class_243(arg1.x0, d0, arg1.z1);
            class_243x = new class_243(arg1.x1, d0, arg1.z1);
         } else {
            class_243 = new class_243(arg1.x0, d0, arg1.z0);
            class_243x = new class_243(arg1.x0, d0, arg1.z1);
         }

         double PDoubleOps = Math.hypot(
            (class_243.field_1352 + class_243x.field_1352) / 2.0 - arg5.field_1352, (class_243.field_1350 + class_243x.field_1350) / 2.0 - arg5.field_1350
         );
         if (!(PDoubleOps > arg6)) {
            String s = class_243.toString() + "/" + class_243x;
            arg0.putIfAbsent(s, new BoxListHelper.Type_w(class_243, class_243x, PDoubleOps));
         }
      }
   }

   private BoxListHelper() {
   }

   private record Type_h(double x0, double z0, double x1, double z1, double y) {
   }

   public record Type_w(class_243 from, class_243 to, double distance) {
   }

   public interface Type_x {
      List<class_238> NAsList(int arg1, int arg2);
   }
}
