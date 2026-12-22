package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_11515;
import net.minecraft.class_1922;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2756;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3609;
import net.minecraft.class_3610;
import net.minecraft.class_4696;
import net.minecraft.class_777;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

public final class TerrainMaterialClassifier {
   private static final int g = 1;
   private static final int J = 2;
   private static final int X = 3;
   private static final int D = 4;
   private static final Set<String> W = Set.of(
      "short_grass",
      "tall_grass",
      "short_dry_grass",
      "tall_dry_grass",
      "fern",
      "large_fern",
      "dead_bush",
      "sweet_berry_bush",
      "azalea",
      "flowering_azalea",
      "pink_petals",
      "leaf_litter",
      "wildflowers",
      "bush",
      "firefly_bush",
      "cactus_flower",
      "torchflower_crop",
      "pitcher_crop",
      "pitcher_plant"
   );
   private static final ThreadLocal<TerrainMaterialClassifier.Type_b> O = new ThreadLocal<>();
   private static final ThreadLocal<Integer> U = new ThreadLocal<>();
   private static final ThreadLocal<TerrainMaterialClassifier.Type_e> z = new ThreadLocal<>();
   private static volatile boolean b;
   private static volatile int L = 3;
   public static final int M = 252;
   public static final int B = 251;
   public static final int f = 249;
   private static volatile boolean T;
   private static volatile boolean V;
   private static volatile boolean n;
   private static volatile boolean C;
   private static volatile boolean s;

   public static void hAsVoid() {
      SnowGround snowground = SnowGround.vAsSnowGround();
      b = snowground != null && snowground.isRuntimeActive();
      L = snowground != null && snowground.pAsInt() >= 2 ? 3 : 2;
      WavingFoliage wavingfoliage = WavingFoliage.DAsWavingFoliage();
      T = wavingfoliage != null && wavingfoliage.isRuntimeActive();
      V = T && wavingfoliage.n.getValue();
      n = V && wavingfoliage.G.getValue();
      C = T && wavingfoliage.R.getValue();
      RealisticWater realisticwater = RealisticWater.tAsRealisticWater();
      s = realisticwater != null && realisticwater.isRuntimeActive();
   }

   public static void QAsVoid(class_2680 arg0, float arg1, class_1922 arg2, class_2338 arg3) {
      QAsVoid(arg0, 0.0F, arg1, 0.0F, arg2, arg3);
   }

   public static void QAsVoid(class_2680 arg0, float arg1, float arg2, float arg3, class_1922 arg4, class_2338 arg5) {
      O.remove();
      z.remove();
      if (b && WetReflectionEffect.RAsBoolean() && arg0.method_26227().method_15769()) {
         class_265 class_265 = arg0.method_26220(arg4, arg5);
         if (!class_265.method_1110()) {
            float f = (float)class_265.method_1105(class_2351.field_11052);
            boolean flag = arg4.method_8320(arg5.method_10084()).method_26206(arg4, arg5.method_10084(), class_2350.field_11033);
            ArrayList arraylist = new ArrayList();
            if (!flag) {
               for (int i = 0; i <= 1; i++) {
                  for (int j = -1; j <= 1; j++) {
                     for (int k = -1; k <= 1; k++) {
                        if (j != 0 || i != 0 || k != 0) {
                           class_2338 class_2338 = arg5.method_10069(j, i, k);
                           class_2680 class_2680 = arg4.method_8320(class_2338);
                           if (!class_2680.method_26215()) {
                              for (class_238 class_238 : class_2680.method_26220(arg4, class_2338).method_1090()) {
                                 if (!(i + class_238.field_1322 > f + 0.55F) && !(i + class_238.field_1325 <= f + 0.001)) {
                                    arraylist.add(class_238.method_989(j, i, k));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            z.set(
               new TerrainMaterialClassifier.Type_e(
                  arg1, arg2, arg3, flag ? 1.0F / 0.0F : arg2 + f, class_4696.method_23679(arg0) == class_11515.field_60923, List.copyOf(arraylist)
               )
            );
         }
      }

      if (T && !WetReflectionEffect.NAsBoolean()) {
         int l = hAsInt(arg0);
         if ((l != 1 && l != 2 || V) && (l != 3 || C) && (l != 4 || n) && l != 0) {
            float f1 = n && (l == 4 || l == 1) ? NAsFloat(arg0, l, arg4, arg5) : -1.0F;
            if (l != 4 || !(f1 < 0.0F)) {
               int i1 = arg0.method_28498(class_2741.field_12533) && arg0.method_11654(class_2741.field_12533) == class_2756.field_12609 ? 1 : 0;
               O.set(new TerrainMaterialClassifier.Type_b(l, arg2, f1, i1 != 0));
            }
         }
      }
   }

   public static void zAsVoid() {
      O.remove();
      z.remove();
   }

   static boolean gAsBoolean() {
      return b && WetReflectionEffect.RAsBoolean();
   }

   public static void NAsVoid(class_2680 arg0, class_2338 arg1, class_1922 arg2, class_2338 arg3) {
      if (b) {
         if (arg2 != null && class_4696.method_23679(arg0) != class_11515.field_60926) {
            QAsVoid(arg0, arg1.method_10263(), arg1.method_10264(), arg1.method_10260(), arg2, arg3);
         } else {
            zAsVoid();
         }
      }
   }

   public static void aAsVoid() {
      if (b) {
         zAsVoid();
      }
   }

   static boolean jAsBoolean() {
      return b && z.get() != null;
   }

   public static boolean aAsBoolean() {
      TerrainMaterialClassifier.Type_e terrainmaterialclassifier$type_e = z.get();
      return b && terrainmaterialclassifier$type_e != null && Float.isFinite(terrainmaterialclassifier$type_e.top) && O.get() == null;
   }

   public static int MAsInt(class_777 arg0, int[] arg1) {
      TerrainMaterialClassifier.Type_e terrainmaterialclassifier$type_e = z.get();
      if (b
         && terrainmaterialclassifier$type_e != null
         && Float.isFinite(terrainmaterialclassifier$type_e.top)
         && terrainmaterialclassifier$type_e.solid
         && O.get() == null
         && arg0.comp_3723() != class_2350.field_11033) {
         int i = 0;
         int j = 0;

         for (int k = 0; k < 4; k++) {
            if (Math.abs(arg0.method_76648(k).y() + terrainmaterialclassifier$type_e.y - terrainmaterialclassifier$type_e.top) < 0.001F) {
               i++;
            }

            j = Math.max(j, arg1[k] >>> 16 & 65535);
         }

         return i >= 2 && j >= 224 ? L : 0;
      } else {
         return 0;
      }
   }

   public static int DAsInt(int arg0, float arg1) {
      return OAsInt(arg0, 0.0F / 0.0F, arg1, 0.0F / 0.0F);
   }

   public static int OAsInt(int arg0, float arg1, float arg2, float arg3) {
      TerrainMaterialClassifier.Type_b terrainmaterialclassifier$type_b = O.get();
      if (terrainmaterialclassifier$type_b == null) {
         TerrainMaterialClassifier.Type_e terrainmaterialclassifier$type_e = z.get();
         if (terrainmaterialclassifier$type_e == null) {
            return arg0;
         } else {
            short short1 = 251;
            if (arg2 >= terrainmaterialclassifier$type_e.top - 0.001F) {
               short1 = 252;
               float f4 = arg1 - terrainmaterialclassifier$type_e.x;
               float f2 = arg3 - terrainmaterialclassifier$type_e.z;

               for (class_238 class_238 : terrainmaterialclassifier$type_e.blockers) {
                  if (f4 >= class_238.field_1323 - 0.001
                     && f4 <= class_238.field_1320 + 0.001
                     && f2 >= class_238.field_1321 - 0.001
                     && f2 <= class_238.field_1324 + 0.001) {
                     short1 = 249;
                     break;
                  }
               }
            }

            return arg0 & 16777215 | short1 << 24;
         }
      } else {
         float f = Math.clamp(arg2 - terrainmaterialclassifier$type_b.blockY, 0.0F, 1.0F);
         int i;
         if (terrainmaterialclassifier$type_b.height >= 0.0F) {
            float f1 = terrainmaterialclassifier$type_b.height + f;
            i = terrainmaterialclassifier$type_b.kind == 4
               ? 100 + Math.clamp((long)Math.round(f1 * 2.0F), 0, 49)
               : 2 + Math.clamp((long)Math.round(f1 * 4.0F), 0, 97);
         } else if (terrainmaterialclassifier$type_b.kind == 1) {
            i = 254;
         } else if (terrainmaterialclassifier$type_b.kind == 2) {
            i = 253;
         } else {
            float f3 = terrainmaterialclassifier$type_b.upper ? 1.0F + f * 0.8F : f;
            if (f3 < 0.001F) {
               return arg0;
            }

            i = 150 + Math.clamp((long)Math.round(f3 * 50.0F), 0, 90);
         }

         return arg0 & 16777215 | i << 24;
      }
   }

   public static void QAsVoid(class_1922 arg0, class_2338 arg1, class_3610 arg2) {
      PetUniformBinder.remove();
      if (s && !WetReflectionEffect.NAsBoolean() && arg2.method_15767(class_3486.field_15517)) {
         short short1;
         if (VolumetricWaterEngine.LAsBoolean(arg1)) {
            short1 = 150;
         } else if (!arg2.method_15771() && arg2.method_28498(class_3609.field_15902) && (Boolean)arg2.method_11654(class_3609.field_15902)) {
            short1 = 160;
         } else {
            class_243 class_243 = arg2.method_15758(arg0, arg1);
            short1 = (short)(
               class_243.field_1352 == 0.0 && class_243.field_1350 == 0.0
                  ? 224
                  : 192 + ((int)Math.round(Math.atan2(class_243.field_1350, class_243.field_1352) * 32.0 / 6.283185307179586) & 31)
            );
         }

         PetUniformBinder.set(Integer.valueOf(short1));
      }
   }

   public static int iAsInt(int arg0) {
      Integer integer = PetUniformBinder.get();
      return integer == null ? arg0 : arg0 & 16777215 | integer << 24;
   }

   public static void gAsVoid() {
      PetUniformBinder.remove();
   }

   private static int hAsInt(class_2680 arg0) {
      String s = class_7923.field_41175.method_10221(arg0.method_26204()).method_12832();
      if (s.endsWith("_leaves")) {
         return 1;
      } else if (s.equals("vine")) {
         return 2;
      } else if ((s.endsWith("_log") || s.endsWith("_stem")) && !s.startsWith("stripped_")) {
         return 4;
      } else {
         return !StartupPresentation.contains(s)
               && !s.endsWith("_sapling")
               && !arg0.method_26164(class_3481.field_20339)
               && !arg0.method_26164(class_3481.field_20341)
               && !(arg0.method_26204() instanceof class_2302)
            ? 0
            : 3;
      }
   }

   private static boolean YAsBoolean(class_2680 arg0) {
      return hAsInt(arg0) == 1 && (!arg0.method_28498(class_2741.field_12514) || !(Boolean)arg0.method_11654(class_2741.field_12514));
   }

   private static float NAsFloat(class_2680 arg0, int arg1, class_1922 arg2, class_2338 arg3) {
      if (arg1 == 1 && !YAsBoolean(arg0)) {
         return -1.0F;
      } else {
         class_2339 class_2339 = arg3.method_25503();
         int i = 0;
         if (arg1 == 1) {
            byte AuraEffectDispatcher;
            for (AuraEffectDispatcher = 0; i < 24; i++) {
               class_2339.method_10100(0, -1, 0);
               class_2680 class_2680 = arg2.method_8320(class_2339);
               if (hAsInt(class_2680) == 4) {
                  i++;
                  AuraEffectDispatcher = 1;
                  break;
               }

               if (!class_2680.method_26215() && hAsInt(class_2680) != 1) {
                  return -1.0F;
               }
            }

            if (AuraEffectDispatcher == 0) {
               return -1.0F;
            }
         } else {
            class_2339 class_2339x = arg3.method_25503();

            for (int k = 0; k < 24 && hAsInt(arg2.method_8320(class_2339x.method_10084())) == 4; k++) {
               class_2339x.method_10100(0, 1, 0);
            }

            byte b1 = 0;

            for (class_2350 class_2350 : class_2350.values()) {
               if (class_2350 != class_2350.field_11033 && YAsBoolean(arg2.method_8320(class_2339x.method_10093(class_2350)))) {
                  b1 = 1;
                  break;
               }
            }

            if (b1 == 0) {
               return -1.0F;
            }
         }

         int j;
         for (j = 0; j < 24 && hAsInt(arg2.method_8320(class_2339.method_10074())) == 4; j++) {
            class_2339.method_10100(0, -1, 0);
         }

         return i + j;
      }
   }

   private TerrainMaterialClassifier() {
   }

   private record Type_b(int kind, float blockY, float height, boolean upper) {
   }

   private record Type_e(float x, float y, float z, float top, boolean solid, List<class_238> blockers) {
   }
}
