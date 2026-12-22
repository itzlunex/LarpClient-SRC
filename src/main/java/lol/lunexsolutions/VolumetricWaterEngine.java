package lol.lunexsolutions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3965;
import net.minecraft.class_638;

public final class VolumetricWaterEngine {
   public static final int h = 4096;
   private static final int z = 16384;
   private static final int U = 48;
   private static final int s = 8192;
   private static final double a = 0.1;
   private static final double M = 0.064;
   private static final double Y = 0.18;
   private static final double[] e = new double[4096];
   private static final double[] O = new double[4096];
   private static final double[] v = new double[4096];
   private static final double[] k = new double[4096];
   private static final double[] K = new double[4096];
   private static final double[] F = new double[4096];
   private static final double[] b = new double[4096];
   private static final double[] o = new double[4096];
   private static final double[] P = new double[4096];
   private static final double[] w = new double[4096];
   private static final double[] t = new double[4096];
   private static final double[] q = new double[4096];
   private static final double[] Q = new double[4096];
   private static final double[] y = new double[4096];
   private static final double[] J = new double[4096];
   private static final int[] x = new int[16384];
   private static final int[] d = new int[4096];
   private static final int[] L = new int[4096];
   private static final int[] B = new int[4096];
   private static final int[] H = new int[4096];
   private static final Set<Long> X = ConcurrentHashMap.newKeySet();
   private static final Map<Long, List<class_238>> i = new HashMap<>();
   private static final Map<Long, Long> S = new HashMap<>();
   private static class_638 Z;
   private static int I;
   private static long n;
   private static boolean f;

   private static boolean jAsBoolean() {
      RealisticWater realisticwater = RealisticWater.tAsRealisticWater();
      return realisticwater != null && realisticwater.isRuntimeActive() && realisticwater.L.getValue() && !WetReflectionEffect.NAsBoolean();
   }

   public static int jAsInt() {
      return I;
   }

   public static boolean LAsBoolean(class_2338 arg0) {
      return jAsBoolean() && X.contains(arg0.method_10063());
   }

   public static double fAsDouble() {
      return 0.064;
   }

   public static double HAsDouble(int arg0, float arg1) {
      return k[arg0] + (e[arg0] - k[arg0]) * arg1;
   }

   public static double RDoubleOps(int arg0, float arg1) {
      return K[arg0] + (O[arg0] - K[arg0]) * arg1;
   }

   public static double fAsDouble(int arg0, float arg1) {
      return F[arg0] + (v[arg0] - F[arg0]) * arg1;
   }

   public static void jAsVoid(class_2338 arg0, class_2680 arg1, class_2680 arg2) {
      if (jAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310 != null
            && class_310.field_1687 != null
            && class_310.field_1724 != null
            && !(class_310.field_1724.method_5649(arg0.method_10263() + 0.5, arg0.method_10264() + 0.5, arg0.method_10260() + 0.5) > 49.0)) {
            kAsVoid(class_310.field_1687);
            boolean flag = arg1.method_26227().method_15767(class_3486.field_15517);
            boolean flag1 = arg2.method_26227().method_15767(class_3486.field_15517);
            if (!arg1.method_26215() && !flag && arg2.method_26215()) {
               if (S.size() < 128) {
                  S.put(arg0.method_10063(), n + 20L);
               }

               for (class_2350 class_2350 : class_2350.values()) {
                  if (class_310.field_1687.method_8316(arg0.method_10093(class_2350)).method_15767(class_3486.field_15517)) {
                     TextStyleHelper(arg0);
                     break;
                  }
               }
            }

            if (flag1 && (!flag || arg2.method_26227().method_15771() && !arg1.method_26227().method_15771())) {
               byte AuraEffectDispatcher = 0;

               for (class_2350 class_2350x : class_2350.values()) {
                  if (X.contains(arg0.method_10093(class_2350x).method_10063())) {
                     AuraEffectDispatcher = 1;
                     break;
                  }
               }

               int i = !class_310.field_1724.method_6047().method_31574(class_1802.field_8705)
                     && !class_310.field_1724.method_6079().method_31574(class_1802.field_8705)
                     && !class_310.field_1724.method_6047().method_31574(class_1802.field_8550)
                     && !class_310.field_1724.method_6079().method_31574(class_1802.field_8550)
                  ? 0
                  : 1;
               int j = class_310.field_1765 instanceof class_3965 class_3965
                     && (arg0.equals(class_3965.method_17777()) || arg0.equals(class_3965.method_17777().method_10093(class_3965.method_17780())))
                  ? 1
                  : 0;
               int k = arg2.method_26227().method_15771() && class_310.field_1690.field_1904.method_1434() && i != 0 && j != 0 ? 1 : 0;
               if (k != 0) {
                  iAsVoid(arg0, true);
               } else if (S.containsKey(arg0.method_10063())) {
                  TextStyleHelper(arg0);
               } else if (AuraEffectDispatcher != 0) {
                  PAsVoid(arg0);
               }
            }

            if (!flag1) {
               X.remove(arg0.method_10063());
            }
         }
      }
   }

   private static void PAsVoid(class_2338 arg0) {
      if (X.size() < 4096 && X.add(arg0.method_10063())) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (class_310 != null && class_310.field_1687 != null) {
            class_310.field_1769.method_18145(arg0.method_10263() >> 4, arg0.method_10264() >> 4, arg0.method_10260() >> 4);
         }
      }
   }

   private static void TextStyleHelper(class_2338 arg0) {
      iAsVoid(arg0, false);
   }

   private static void iAsVoid(class_2338 arg0, boolean arg1) {
      if (arg1 || !X.contains(arg0.method_10063())) {
         if (I + 1000 > 4096) {
            if (!f) {
               ClientLog.GenericVoidOps("TerrainMaterials", "Volumetric water capacity reached ({} droplets); further pours retain native water", 4096);
               f = true;
            }
         } else {
            for (int i = 0; i < 10; i++) {
               for (int j = 0; j < 10; j++) {
                  for (int kz = 0; kz < 10; kz++) {
                     int l = I++;
                     double d0 = ((kz * 7 + i * 13 + j * 17) % 11 - 5) * 5.0E-4;
                     e[l] = k[l] = arg0.method_10263() + (kz + 0.5) * 0.1 + d0;
                     O[l] = K[l] = arg0.method_10264() + (i + 0.5) * 0.1 - d0;
                     v[l] = F[l] = arg0.method_10260() + (j + 0.5) * 0.1;
                     b[l] = o[l] = P[l] = 0.0;
                  }
               }
            }

            PAsVoid(arg0);
            ClientLog.XVoidOps("TerrainMaterials", "Volumetric pour accepted AtEStateHelper {}; droplets={}", arg0, I);
         }
      }
   }

   public static void WAsVoid(class_310 arg0) {
      if (!jAsBoolean()) {
         if (I > 0 || !X.isEmpty()) {
            Obf_5819aee9();
         }
      } else if (arg0.field_1687 != null && arg0.field_1724 != null && !arg0.method_1493()) {
         kAsVoid(arg0.field_1687);
         n++;
         S.entrySet().removeIf(var0x -> var0x.getValue() < n);
         if (I != 0) {
            System.arraycopy(e, 0, k, 0, I);
            System.arraycopy(O, 0, K, 0, I);
            System.arraycopy(v, 0, F, 0, I);
            i.clear();

            for (int i = 0; i < 2; i++) {
               QAsVoid(arg0, 0.025);
            }
         }
      }
   }

   private static void kAsVoid(class_638 arg0) {
      if (Z != arg0) {
         Obf_5819aee9();
         Z = arg0;
      }
   }

   private static void QAsVoid(class_310 arg0, double arg1) {
      for (int i = 0; i < I; i++) {
         w[i] = e[i];
         t[i] = O[i];
         q[i] = v[i];
         if (!Z.method_22340(class_2338.method_49637(e[i], O[i], v[i]))) {
            b[i] = o[i] = P[i] = 0.0;
         } else {
            o[i] = Math.max(-6.0, o[i] - 9.8 * arg1);
            double d0 = e[i];
            double PDoubleOps = O[i];
            double d2 = v[i];
            e[i] = e[i] + b[i] * arg1;
            O[i] = O[i] + o[i] * arg1;
            v[i] = v[i] + P[i] * arg1;
            HAsVoid(i, d0, PDoubleOps, d2);
         }
      }

      for (int l1 = 0; l1 < 2; l1++) {
         DAsVoid();
         Arrays.fill(Q, 0, I, 0.0);
         Arrays.fill(y, 0, I, 0.0);
         Arrays.fill(J, 0, I, 0.0);

         label106:
         for (int i2 = 0; i2 < I; i2++) {
            int j = 0;

            for (int l2 = -1; l2 <= 1; l2++) {
               for (int k = -1; k <= 1; k++) {
                  for (int i3 = -1; i3 <= 1; i3++) {
                     int l = L[i2] + i3;
                     int i1 = B[i2] + k;
                     int j1 = H[i2] + l2;

                     for (int k1 = x[SAsInt(l, i1, j1)]; k1 >= 0; k1 = d[k1]) {
                        if (k1 != i2 && L[k1] == l && B[k1] == i1 && H[k1] == j1) {
                           double d3 = e[i2] - e[k1];
                           double VoidPredicate3 = O[i2] - O[k1];
                           double Obf_37bd83b7 = v[i2] - v[k1];
                           double d6 = d3 * d3 + VoidPredicate3 * VoidPredicate3 + Obf_37bd83b7 * Obf_37bd83b7;
                           if (!(d6 <= 1.0E-10) && !(d6 > 0.0289)) {
                              if (++j > 48) {
                                 continue label106;
                              }

                              double Obf_e9a65e8b = Math.sqrt(d6);
                              double d8 = Obf_e9a65e8b < 0.1 ? (0.1 - Obf_e9a65e8b) * 0.22 : -(Obf_e9a65e8b - 0.1) * 0.014 * (1.0 - Obf_e9a65e8b / 0.17);
                              double d9 = d8 / Obf_e9a65e8b;
                              Q[i2] = Q[i2] + d3 * d9;
                              y[i2] = y[i2] + VoidPredicate3 * d9;
                              J[i2] = J[i2] + Obf_37bd83b7 * d9;
                           }
                        }
                     }
                  }
               }
            }
         }

         for (int j2 = 0; j2 < I; j2++) {
            double d10 = e[j2];
            double d11 = O[j2];
            double d12 = v[j2];
            e[j2] = e[j2] + Math.clamp(Q[j2], -0.015, 0.015);
            O[j2] = O[j2] + Math.clamp(y[j2], -0.015, 0.015);
            v[j2] = v[j2] + Math.clamp(J[j2], -0.015, 0.015);
            HAsVoid(j2, d10, d11, d12);
         }
      }

      class_238 class_238 = arg0.field_1724.method_5829().method_1014(0.064);
      class_243 class_243 = arg0.field_1724.method_18798();

      for (int k2 = 0; k2 < I; k2++) {
         b[k2] = (e[k2] - w[k2]) / arg1;
         o[k2] = (O[k2] - t[k2]) / arg1;
         P[k2] = (v[k2] - q[k2]) / arg1;
         if (class_238.method_1008(e[k2], O[k2], v[k2])) {
            b[k2] = b[k2] + class_243.field_1352 * 3.0;
            P[k2] = P[k2] + class_243.field_1350 * 3.0;
            o[k2] = o[k2] + Math.max(0.0, class_243.field_1351) * 2.0;
         }

         b[k2] = Math.clamp(b[k2] * 0.99, -6.0, 6.0);
         o[k2] = Math.clamp(o[k2] * 0.99, -6.0, 6.0);
         P[k2] = Math.clamp(P[k2] * 0.99, -6.0, 6.0);
         if (!Double.isFinite(e[k2] + O[k2] + v[k2]) || O[k2] < Z.method_31607() - 8) {
            fAsVoid(k2--);
         }
      }
   }

   private static void DAsVoid() {
      Arrays.fill(x, -1);
      int i = 0;

      while (i < I) {
         L[i] = (int)Math.floor(e[i] / 0.18);
         B[i] = (int)Math.floor(O[i] / 0.18);
         H[i] = (int)Math.floor(v[i] / 0.18);
         int j = SAsInt(L[i], B[i], H[i]);
         d[i] = x[j];
         x[j] = i++;
      }
   }

   private static int SAsInt(int arg0, int arg1, int arg2) {
      return (arg0 * 73856093 ^ arg1 * 19349663 ^ arg2 * 83492791) & 16383;
   }

   private static void HAsVoid(int arg0, double arg1, double arg3, double arg5) {
      int i = (int)Math.floor(e[arg0]);
      int j = (int)Math.floor(O[arg0]);
      int k = (int)Math.floor(v[arg0]);

      for (int l = -1; l <= 1; l++) {
         for (int i1 = -1; i1 <= 1; i1++) {
            for (int j1 = -1; j1 <= 1; j1++) {
               class_2338 class_2338 = new class_2338(i + j1, j + i1, k + l);
               List<class_238> list = VolumetricWaterEngine.i.get(class_2338.method_10063());
               if (list == null) {
                  if (VolumetricWaterEngine.i.size() >= 8192 || !Z.method_22340(class_2338)) {
                     e[arg0] = arg1;
                     O[arg0] = arg3;
                     v[arg0] = arg5;
                     b[arg0] = o[arg0] = P[arg0] = 0.0;
                     return;
                  }

                  list = Z.method_8320(class_2338).method_26220(Z, class_2338).method_1090();
                  VolumetricWaterEngine.i.put(class_2338.method_10063(), list);
               }

               for (class_238 class_238 : list) {
                  double d0 = 0.0352;
                  double PDoubleOps = class_238.field_1323 + class_2338.method_10263() - d0;
                  double d2 = class_238.field_1320 + class_2338.method_10263() + d0;
                  double d3 = class_238.field_1322 + class_2338.method_10264() - d0;
                  double VoidPredicate3 = class_238.field_1325 + class_2338.method_10264() + d0;
                  double Obf_37bd83b7 = class_238.field_1321 + class_2338.method_10260() - d0;
                  double d6 = class_238.field_1324 + class_2338.method_10260() + d0;
                  if (!(e[arg0] <= PDoubleOps) && !(e[arg0] >= d2) && !(O[arg0] <= d3) && !(O[arg0] >= VoidPredicate3) && !(v[arg0] <= Obf_37bd83b7) && !(v[arg0] >= d6)) {
                     byte AuraEffectDispatcher = 0;
                     double Obf_e9a65e8b = e[arg0] - PDoubleOps;
                     double d8 = d2 - e[arg0];
                     if (d8 < Obf_e9a65e8b) {
                        Obf_e9a65e8b = d8;
                        AuraEffectDispatcher = 1;
                     }

                     d8 = O[arg0] - d3;
                     if (d8 < Obf_e9a65e8b) {
                        Obf_e9a65e8b = d8;
                        AuraEffectDispatcher = 2;
                     }

                     d8 = VoidPredicate3 - O[arg0];
                     if (d8 < Obf_e9a65e8b) {
                        Obf_e9a65e8b = d8;
                        AuraEffectDispatcher = 3;
                     }

                     d8 = v[arg0] - Obf_37bd83b7;
                     if (d8 < Obf_e9a65e8b) {
                        Obf_e9a65e8b = d8;
                        AuraEffectDispatcher = 4;
                     }

                     d8 = d6 - v[arg0];
                     if (d8 < Obf_e9a65e8b) {
                        AuraEffectDispatcher = 5;
                     }

                     switch (AuraEffectDispatcher) {
                        case 0:
                           e[arg0] = PDoubleOps - 1.0E-4;
                           b[arg0] = Math.min(0.0, b[arg0]) * 0.15;
                           break;
                        case 1:
                           e[arg0] = d2 + 1.0E-4;
                           b[arg0] = Math.max(0.0, b[arg0]) * 0.15;
                           break;
                        case 2:
                           O[arg0] = d3 - 1.0E-4;
                           o[arg0] = Math.min(0.0, o[arg0]) * 0.08;
                           break;
                        case 3:
                           O[arg0] = VoidPredicate3 + 1.0E-4;
                           o[arg0] = Math.max(0.0, o[arg0]) * 0.08;
                           b[arg0] = b[arg0] * 0.97;
                           P[arg0] = P[arg0] * 0.97;
                           break;
                        case 4:
                           v[arg0] = Obf_37bd83b7 - 1.0E-4;
                           P[arg0] = Math.min(0.0, P[arg0]) * 0.15;
                           break;
                        case 5:
                           v[arg0] = d6 + 1.0E-4;
                           P[arg0] = Math.max(0.0, P[arg0]) * 0.15;
                     }
                  }
               }
            }
         }
      }
   }

   private static void fAsVoid(int arg0) {
      int i = --I;
      e[arg0] = e[i];
      O[arg0] = O[i];
      v[arg0] = v[i];
      k[arg0] = k[i];
      K[arg0] = K[i];
      F[arg0] = F[i];
      b[arg0] = b[i];
      o[arg0] = o[i];
      P[arg0] = P[i];
   }

   public static void Obf_5819aee9() {
      int had = !X.isEmpty() ? 1 : 0;
      I = 0;
      n = 0L;
      f = false;
      X.clear();
      i.clear();
      S.clear();
      Z = null;
      if (had != 0) {
         WetReflectionEffect.Obf_863015af();
      }

      DropletSurfaceRenderer.EAsVoid();
   }

   private VolumetricWaterEngine() {
   }
}
