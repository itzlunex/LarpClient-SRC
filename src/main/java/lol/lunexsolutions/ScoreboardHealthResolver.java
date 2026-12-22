package lol.lunexsolutions;

import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_8646;
import net.minecraft.class_9013;
import net.minecraft.class_274.class_275;

public final class ScoreboardHealthResolver {
   private static final Pattern x = Pattern.compile("\\bhp\\b");
   private static final ScoreboardHealthResolver.Type_c K = new ScoreboardHealthResolver.Type_c();
   private static final ScoreboardHealthResolver.Type_c y = new ScoreboardHealthResolver.Type_c();
   private static boolean W;

   private ScoreboardHealthResolver() {
   }

   public static float UAsFloat(class_1309 arg0) {
      float f = arg0.method_6032();
      if (arg0 instanceof class_1657 class_1657 && class_1657 != class_310.method_1551().field_1724) {
         int i = Obf_fb0f88b2(class_1657);
         if (i <= 0) {
            return f;
         } else {
            float f1 = Math.max(0.0F, arg0.method_6067());
            if (!(Math.abs(i - Math.ceil(f)) <= 1.0) && !(Math.abs(i - Math.ceil(f + f1)) <= 1.0)) {
               if (!W) {
                  W = true;
                  ClientLog.GenericVoidOps("ESP", "Synced health {} disagrees with scoreboard health {}; using scoreboard", f, i);
               }

               return Math.min((float)i, Math.max(1.0F, arg0.method_6063()));
            } else {
               return f;
            }
         }
      } else {
         return f;
      }
   }

   public static double jAsDouble(class_1309 arg0) {
      return Math.clamp(UAsFloat(arg0) / Math.max(1.0F, arg0.method_6063()), 0.0F, 1.0F);
   }

   private static int Obf_fb0f88b2(class_1657 arg0) {
      class_638 class_638 = class_310.method_1551().field_1687;
      if (class_638 == null) {
         return -1;
      } else {
         class_269 class_269 = class_638.method_8428();
         int i = fAsInt(class_269, class_269.method_1189(class_8646.field_45158), K, arg0);
         return i > 0 ? i : fAsInt(class_269, class_269.method_1189(class_8646.field_45156), y, arg0);
      }
   }

   private static int fAsInt(class_269 arg0, class_266 arg1, ScoreboardHealthResolver.Type_c arg2, class_1657 arg3) {
      if (arg1 != null && arg2.DAsBoolean(arg1)) {
         class_9013 class_9013 = arg0.method_55430(arg3, arg1);
         return class_9013 == null ? -1 : class_9013.method_55397();
      } else {
         return -1;
      }
   }

   private static final class Type_c {
      private class_266 M;
      private class_2561 o;
      private boolean T;

      boolean DAsBoolean(class_266 arg1) {
         if (arg1.method_1118() == class_275.field_1471) {
            return true;
         } else {
            class_2561 class_2561 = arg1.method_1114();
            if (arg1 == this.M && class_2561 == this.o) {
               return this.T;
            } else {
               String s = class_2561.getString().toLowerCase(Locale.ROOT);
               this.M = arg1;
               this.o = class_2561;
               this.T = s.contains("❤") || s.contains("♥") || s.contains("health") || ScoreboardHealthResolver.x.matcher(s).find();
               return this.T;
            }
         }
      }
   }
}
