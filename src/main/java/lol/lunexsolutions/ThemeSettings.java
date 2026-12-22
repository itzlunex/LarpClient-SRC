package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ColorSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.Comparator;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.StreamSupport;
import net.minecraft.class_12178;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_12187.class_12188;

public final class ThemeSettings {
   private final ModeSetting l = new ModeSetting(
      "Color", "Theme follows your live accent colors", "Theme", "Theme", "Category", "Custom", "Distance", "Health", "Rainbow"
   );
   private final ColorSetting w = new ColorSetting("Custom Color", "Color used by Custom mode", -4291585);
   private final NumberSetting k = new NumberSetting("Line Width", "Outline width in pixels", 1.5, 0.5, 4.0, 0.25);
   private final NumberSetting R = new NumberSetting("Fill Opacity", "Soft fill for Filled mode", 0.12, 0.0, 0.5, 0.02);
   private final BooleanSetting y = new BooleanSetting("Through Walls", "Show boxes and lines behind solid blocks; silhouettes always show through", true);

   public ThemeSettings(Consumer<Setting<?>> arg1) {
      this(arg1, true);
   }

   public ThemeSettings(Consumer<Setting<?>> arg1, boolean arg2) {
      this.w.visibleWhen(() -> this.l.pAsBoolean("Custom"));

      for (Setting setting : List.of(this.l, this.w, this.k, this.y)) {
         arg1.accept(setting);
      }

      if (arg2) {
         arg1.accept(this.R);
      }
   }

   public void DAsVoid(BooleanSupplier arg1, BooleanSupplier arg2, BooleanSupplier arg3, BooleanSupplier arg4) {
      this.l.visibleWhen(arg1);
      this.w.visibleWhen(() -> arg1.getAsBoolean() && this.l.pAsBoolean("Custom"));
      this.k.visibleWhen(arg2);
      this.y.visibleWhen(arg3);
      this.R.visibleWhen(arg4);
   }

   public List<Setting<?>> TAsList() {
      return List.of(this.l, this.w);
   }

   public List<Setting<?>> OAsList() {
      return List.of(this.k, this.y);
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.R);
   }

   public boolean jAsBoolean() {
      return this.y.getValue();
   }

   public double uAsDouble() {
      return this.R.getValue();
   }

   public float iAsFloat() {
      return this.k.getValue().floatValue();
   }

   public int iAsInt(int arg1, double arg2, double arg4, double arg6, int arg8) {
      String s = this.l.getValue();

      int i = switch (s) {
         case "Category" -> arg1;
         case "Custom" -> this.w.getValue();
         case "Distance" -> AutoCloseableResource.NAsInt(Math.clamp(arg2 / arg4, 0.0, 1.0));
         case "Health" -> Obf_fb0f88b2.xAsInt(-1017711, -7347266, arg6);
         case "Rainbow" -> Obf_fb0f88b2.sAsInt((float)(System.currentTimeMillis() % 6000L) / 6000.0F + arg8 * 0.037F, 0.45F, 1.0F);
         default -> AutoCloseableResource.NAsInt(0.25);
      };
      return Obf_fb0f88b2.pAsInt(i, RDoubleOps(arg2, arg4));
   }

   public static double RDoubleOps(double arg0, double arg2) {
      if (!(arg2 <= 0.0) && !(arg0 >= arg2)) {
         double d0 = Math.clamp((arg0 / arg2 - 0.65) / 0.35, 0.0, 1.0);
         return 1.0 - d0 * d0 * (3.0 - 2.0 * d0);
      } else {
         return 0.0;
      }
   }

   public static List<class_1297> jAsList(Iterable<class_1297> arg0, class_1297 arg1, double arg2, int arg4, Predicate<class_1297> arg5) {
      double d0 = arg2 * arg2;
      return StreamSupport.stream(arg0.spliterator(), false)
         .filter(var4x -> var4x != arg1 && var4x.method_5805() && arg1.method_5858(var4x) <= d0 && arg5.test(var4x))
         .sorted(Comparator.comparingDouble(arg1::method_5858))
         .limit(arg4)
         .toList();
   }

   public static class_238 GAsBox(class_1297 arg0, float arg1) {
      return arg0.method_5829().method_997(arg0.method_30950(arg1).method_1020(arg0.method_73189())).method_1014(0.025);
   }

   private void ZAsVoid(class_12178 arg1) {
      if (this.y.getValue()) {
         arg1.method_75533();
      }
   }

   public void IAsVoid(class_243 arg1, class_243 arg2, int arg3) {
      this.ZAsVoid(class_12180.method_75546(arg1, arg2, arg3, this.iAsFloat()));
   }

   public void AAsVoid(class_238 arg1, String arg2, int arg3) {
      if (arg3 >>> 24 != 0) {
         if (arg2.equals("Corners")) {
            double d0 = arg1.method_17939() * 0.25;
            double PDoubleOps = arg1.method_17940() * 0.18;
            double d2 = arg1.method_17941() * 0.25;

            for (int i = 0; i < 2; i++) {
               for (int j = 0; j < 2; j++) {
                  for (int k = 0; k < 2; k++) {
                     class_243 class_243 = new class_243(
                        i == 0 ? arg1.field_1323 : arg1.field_1320, j == 0 ? arg1.field_1322 : arg1.field_1325, k == 0 ? arg1.field_1321 : arg1.field_1324
                     );
                     this.IAsVoid(class_243, class_243.method_1031(i == 0 ? d0 : -d0, 0.0, 0.0), arg3);
                     this.IAsVoid(class_243, class_243.method_1031(0.0, j == 0 ? PDoubleOps : -PDoubleOps, 0.0), arg3);
                     this.IAsVoid(class_243, class_243.method_1031(0.0, 0.0, k == 0 ? d2 : -d2), arg3);
                  }
               }
            }
         } else {
            int l = arg2.equals("Filled") ? Obf_fb0f88b2.pAsInt(arg3, this.R.getValue()) : 0;
            this.ZAsVoid(class_12180.method_75541(arg1, class_12179.method_75537(arg3, this.iAsFloat(), l)));
         }
      }
   }

   public void uAsVoid(class_238 arg1, double arg2, int arg4) {
      class_243 class_243 = new class_243(arg1.field_1323 - 0.08, arg1.field_1322, arg1.field_1321);
      this.ZAsVoid(
         class_12180.method_75546(
            class_243, class_243.method_1031(0.0, arg1.method_17940(), 0.0), Obf_fb0f88b2.pAsInt(AutoCloseableResource.A, (arg4 >>> 24) / 255.0), this.iAsFloat() + 1.0F
         )
      );
      int i = Obf_fb0f88b2.xAsInt(-1017711, -7347266, arg2);
      this.IAsVoid(class_243, class_243.method_1031(0.0, arg1.method_17940() * Math.clamp(arg2, 0.0, 1.0), 0.0), Obf_fb0f88b2.Obf_fb0f88b2(i, (arg4 >>> 24) / 255.0));
   }

   public void NAsVoid(class_243 arg1, String arg2, int arg3) {
      this.ZAsVoid(class_12180.method_75551(arg2, arg1, class_12188.method_75566(arg3).method_75565(0.7F)));
   }

   public static double sAsDouble(class_1309 arg0) {
      return ScoreboardHealthResolver.jAsDouble(arg0);
   }
}
