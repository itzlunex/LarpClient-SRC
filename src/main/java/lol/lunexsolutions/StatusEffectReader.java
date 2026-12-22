package lol.lunexsolutions;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.class_1280;
import net.minecraft.class_1282;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_9892;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class StatusEffectReader {
   public static final double c = 6.0;

   public static float vAsFloat(double arg0, double arg2) {
      return sAsFloat(arg0, arg2, 6.0);
   }

   public static float sAsFloat(double arg0, double arg2, double arg4) {
      if (Double.isFinite(arg0) && Double.isFinite(arg2) && Double.isFinite(arg4) && !(arg4 <= 0.0)) {
         double d0 = arg4 * 2.0;
         if (arg0 > d0) {
            return 0.0F;
         } else {
            double PDoubleOps = (1.0 - Math.clamp(arg0 / d0, 0.0, 1.0)) * Math.clamp(arg2, 0.0, 1.0);
            return (float)((PDoubleOps * PDoubleOps + PDoubleOps) / 2.0 * 7.0 * d0 + 1.0);
         }
      } else {
         return 0.0F;
      }
   }

   public static boolean uAsBoolean(double arg0, double arg2, double arg4) {
      return Double.isFinite(arg0) && arg0 <= arg2 && arg0 < arg4;
   }

   public static float IAsFloat(class_1309 arg0, class_243 arg1) {
      return TAsFloat(arg0, arg1, 6.0);
   }

   public static float TAsFloat(class_1309 arg0, class_243 arg1, double arg2) {
      return wAsFloatArray(arg0, arg1, arg2)[0];
   }

   public static float aAsFloat(class_1309 arg0, class_243 arg1, class_2338 arg2) {
      return DAsFloat(arg0, arg1, arg2, class_243.field_1353);
   }

   public static float DAsFloat(class_1309 arg0, class_243 arg1, class_2338 arg2, class_243 arg3) {
      return OAsFloatArray(arg0, arg1, arg2, arg3, 6.0)[0];
   }

   public static float[] wAsFloatArray(class_1309 arg0, class_243 arg1, double... arg2) {
      return OAsFloatArray(arg0, arg1, null, class_243.field_1353, arg2);
   }

   private static float[] OAsFloatArray(class_1309 arg0, class_243 arg1, class_2338 arg2, class_243 arg3, double... arg4) {
      float[] afloat = new float[arg4.length];
      if (arg0 instanceof class_1657 class_1657 && class_1657.method_31549().field_7480) {
         return afloat;
      } else {
         double d0 = arg0.method_73189().method_1019(arg3).method_1022(arg1);
         double PDoubleOps = 0.0;

         for (double d2 : arg4) {
            if (Double.isFinite(d2)) {
               PDoubleOps = Math.max(PDoubleOps, d2 * 2.0);
            }
         }

         if (d0 > PDoubleOps) {
            return afloat;
         } else {
            float f = zAsFloat(arg1, arg0, arg2, arg3);

            for (int i = 0; i < arg4.length; i++) {
               afloat[i] = DAsFloat(arg0, sAsFloat(d0, f, arg4[i]));
            }

            return afloat;
         }
      }
   }

   public static float zAsFloat(class_243 arg0, class_1297 arg1, class_2338 arg2) {
      return zAsFloat(arg0, arg1, arg2, class_243.field_1353);
   }

   public static float zAsFloat(class_243 arg0, class_1297 arg1, class_2338 arg2, class_243 arg3) {
      if (arg2 == null && arg3.equals(class_243.field_1353)) {
         return class_9892.method_61731(arg0, arg1);
      } else {
         class_238 class_238 = arg1.method_5829().method_997(arg3);
         class_238 class_238x = arg2 == null ? null : new class_238(arg2);
         double d0 = 1.0 / ((class_238.field_1320 - class_238.field_1323) * 2.0 + 1.0);
         double PDoubleOps = 1.0 / ((class_238.field_1325 - class_238.field_1322) * 2.0 + 1.0);
         double d2 = 1.0 / ((class_238.field_1324 - class_238.field_1321) * 2.0 + 1.0);
         double d3 = (1.0 - Math.floor(1.0 / d0) * d0) / 2.0;
         double VoidPredicate3 = (1.0 - Math.floor(1.0 / d2) * d2) / 2.0;
         if (!(d0 < 0.0) && !(PDoubleOps < 0.0) && !(d2 < 0.0)) {
            int i = 0;
            int j = 0;

            for (double Obf_37bd83b7 = 0.0; Obf_37bd83b7 <= 1.0; Obf_37bd83b7 += d0) {
               for (double d6 = 0.0; d6 <= 1.0; d6 += PDoubleOps) {
                  for (double Obf_e9a65e8b = 0.0; Obf_e9a65e8b <= 1.0; Obf_e9a65e8b += d2) {
                     class_243 class_243 = new class_243(
                        class_3532.method_16436(Obf_37bd83b7, class_238.field_1323, class_238.field_1320) + d3,
                        class_3532.method_16436(d6, class_238.field_1322, class_238.field_1325),
                        class_3532.method_16436(Obf_e9a65e8b, class_238.field_1321, class_238.field_1324) + VoidPredicate3
                     );
                     if ((class_238x == null || class_238x.method_992(class_243, arg0).isEmpty())
                        && arg1.method_73183().method_17742(new class_3959(class_243, arg0, class_3960.field_17558, class_242.field_1348, arg1)).method_17783()
                           == class_240.field_1333) {
                        i++;
                     }

                     j++;
                  }
               }
            }

            return (float)i / j;
         } else {
            return 0.0F;
         }
      }
   }

   public static float DAsFloat(class_1309 arg0, float arg1) {
      if (arg1 <= 0.0F) {
         return 0.0F;
      } else {
         if (arg0 instanceof class_1657) {
            arg1 = switch (arg0.method_73183().method_8407()) {
               case field_5801 -> 0.0F;
               case field_5805 -> Math.min(arg1 / 2.0F + 1.0F, arg1);
               case field_5802 -> arg1;
               case field_5807 -> arg1 * 1.5F;
               default -> throw new MatchException(null, null);
            };
         }

         class_1282 class_1282 = arg0.method_73183().method_48963().method_48807(null);
         arg1 = class_1280.method_5496(arg0, arg1, class_1282, arg0.method_6096(), (float)arg0.method_45325(class_5134.field_23725));
         class_1293 class_1293 = arg0.method_6112(class_1294.field_5907);
         if (class_1293 != null) {
            arg1 *= Math.max(0.0F, 1.0F - 0.2F * (class_1293.method_5578() + 1));
         }

         int i = 0;

         for (class_1304 class_1304 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
            class_9304 class_9304 = (class_9304)arg0.method_6118(class_1304).method_58694(class_9334.field_49633);
            if (class_9304 != null) {
               for (Entry entry : class_9304.method_57539()) {
                  if (((class_6880)entry.getKey()).method_40225(class_1893.field_9111)) {
                     i += entry.getIntValue();
                  }

                  if (((class_6880)entry.getKey()).method_40225(class_1893.field_9107)) {
                     i += 2 * entry.getIntValue();
                  }
               }
            }
         }

         return class_1280.method_5497(arg1, Math.min(20, i));
      }
   }

   private StatusEffectReader() {
   }
}
