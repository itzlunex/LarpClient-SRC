package lol.lunexsolutions;

import java.util.Arrays;
import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_11719.class_11721;

public final class TextDrawing {
   private static int r;
   private static final RemoveEldestEntry K = new RemoveEldestEntry();
   private static final class_2583[] u = Arrays.stream(TextDrawing.Type_x.values())
      .map(
         arg0 -> arg0 == TextDrawing.Type_x.MINECRAFT
            ? class_2583.field_24360
            : class_2583.field_24360.method_27704(new class_11721(class_2960.method_60655("lunexsolutions", arg0.name().toLowerCase(Locale.ROOT))))
      )
      .toArray(class_2583[]::new);
   private static final class_2583 F = class_2583.field_24360.method_27704(new class_11721(class_2960.method_60655("lunexsolutions", "world_semibold")));
   private static int D;

   public static int lAsInt() {
      return r;
   }

   public static void XVoidOps() {
      K.DAsVoid(null, -1);
      r++;
   }

   public static int jAsInt(String arg0, TextDrawing.Type_s arg1) {
      return qAsBoolean() ? qAsInt(arg0, arg1.G) : (int)Math.ceil(mAsInt(arg0, arg1.q) * arg1.C);
   }

   public static String zAsString(String arg0, int arg1, TextDrawing.Type_s arg2) {
      return qAsBoolean() ? sAsString(arg0, arg1, arg2.G) : mAsString(arg0, Math.max(0, (int)Math.floor(arg1 / arg2.C)), arg2.q);
   }

   public static void NAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, TextDrawing.Type_s arg5) {
      if (qAsBoolean()) {
         oAsVoid(arg0, arg1, arg2, arg3, arg4, arg5.G);
      } else if (arg5.C == 1.0F) {
         Obf_863015af(arg0, arg1, arg2, arg3, arg4, arg5.q);
      } else {
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg2, arg3);
            arg0.method_51448().scale(arg5.C, arg5.C);
            Obf_863015af(arg0, arg1, 0, 0, arg4, arg5.q);
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   public static class_2561 UAsText(String arg0) {
      return class_2561.method_43470(arg0).method_10862(F);
   }

   public static TextDrawing.Type_l XAsV_Type_l() {
      D++;
      return () -> D--;
   }

   private static boolean qAsBoolean() {
      if (D > 0) {
         return true;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return class_310 != null && class_310.field_1705 != null && class_310.field_1755 instanceof ClickGuiScreen;
      }
   }

   private static TextDrawing.Type_x NAsV_Type_x(TextDrawing.Type_x arg0) {
      if (!qAsBoolean()) {
         return arg0;
      } else {
         return switch (arg0) {
            case REGULAR -> TextDrawing.Type_x.CLICK_MEDIUM;
            case MEDIUM -> TextDrawing.Type_x.CLICK_SEMIBOLD;
            case SEMIBOLD -> TextDrawing.Type_x.CLICK_SEMIBOLD;
            default -> arg0;
         };
      }
   }

   public static int UAsInt(String arg0) {
      return mAsInt(arg0, TextDrawing.Type_x.REGULAR);
   }

   public static int mAsInt(String arg0, TextDrawing.Type_x arg1) {
      return qAsInt(arg0, NAsV_Type_x(arg1));
   }

   public static void UAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4) {
      Obf_863015af(arg0, arg1, arg2, arg3, arg4, TextDrawing.Type_x.REGULAR);
   }

   public static void Obf_863015af(class_332 arg0, String arg1, int arg2, int arg3, int arg4, TextDrawing.Type_x arg5) {
      oAsVoid(arg0, arg1, arg2, arg3, arg4, NAsV_Type_x(arg5));
   }

   public static String HAsString(String arg0, int arg1) {
      return mAsString(arg0, arg1, TextDrawing.Type_x.REGULAR);
   }

   public static String mAsString(String arg0, int arg1, TextDrawing.Type_x arg2) {
      return sAsString(arg0, arg1, NAsV_Type_x(arg2));
   }

   public static class_2561 ZAsText(String arg0, TextDrawing.Type_x arg1) {
      return class_2561.method_43470(arg0).method_10862(u[arg1.ordinal()]);
   }

   public static int nAsInt(String arg0) {
      return qAsInt(arg0, TextDrawing.Type_x.REGULAR);
   }

   public static int qAsInt(String arg0, TextDrawing.Type_x arg1) {
      class_327 class_327 = class_310.method_1551().field_1772;
      K.DAsVoid(class_327, BloomQuality.J);
      return K.aAsInt(
         arg0,
         arg1.ordinal(),
         () -> ClickGuiTextRenderer.QAsBoolean(arg1, arg0) ? ClickGuiTextRenderer.IntTableOps(arg0, arg1) : class_327.method_27525(ZAsText(arg0, arg1))
      );
   }

   public static void EmptyActionMarker(class_332 arg0, String arg1, int arg2, int arg3, int arg4) {
      oAsVoid(arg0, arg1, arg2, arg3, arg4, TextDrawing.Type_x.REGULAR);
   }

   public static void oAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, TextDrawing.Type_x arg5) {
      arg4 = AutoCloseableQg.iAsInt(arg4);
      if (arg4 >>> 24 >= 4 && !ClickGuiTextRenderer.kAsBoolean(arg0, arg1, arg2, arg3, arg4, arg5)) {
         arg0.method_51439(class_310.method_1551().field_1772, ZAsText(arg1, arg5), arg2, arg3, arg4, false);
      }
   }

   public static void uAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4) {
      EmptyActionMarker(arg0, arg1, arg2 - nAsInt(arg1) / 2, arg3, arg4);
   }

   public static String LAsString(String arg0, int arg1) {
      return sAsString(arg0, arg1, TextDrawing.Type_x.REGULAR);
   }

   public static String sAsString(String arg0, int arg1, TextDrawing.Type_x arg2) {
      K.DAsVoid(class_310.method_1551().field_1772, BloomQuality.J);
      return K.nAsString(arg0, arg2.ordinal(), arg1, () -> {
         if (qAsInt(arg0, arg2) <= arg1) {
            return arg0;
         } else {
            int i = arg0.length();

            while (i > 0 && qAsInt(arg0.substring(0, i) + "…", arg2) > arg1) {
               i = arg0.offsetByCodePoints(i, -1);
            }

            return i == 0 ? "" : arg0.substring(0, i) + "…";
         }
      });
   }

   static {
      ClientLog.GenericVoidOps(
         "Font",
         "Inter UI/HUD and ClickUI faces registered AtEStateHelper native pixel sizes per role; ClickUI text is rasterized AtEStateHelper the on-screen pixel size, other text by Minecraft"
      );
   }

   public interface Type_l extends AutoCloseable {
      @Override
      void close();
   }

   public static enum Type_s {
      BRAND(TextDrawing.Type_x.SEMIBOLD, 1.2F, TextDrawing.Type_x.CLICK_BRAND),
      TITLE(TextDrawing.Type_x.SEMIBOLD, 1.15F, TextDrawing.Type_x.CLICK_TITLE),
      MODULE(TextDrawing.Type_x.MEDIUM, 1.0F, TextDrawing.Type_x.CLICK_MODULE),
      BODY(TextDrawing.Type_x.REGULAR, 1.0F, TextDrawing.Type_x.CLICK_BODY),
      NAVIGATION(TextDrawing.Type_x.MEDIUM, 0.9F, TextDrawing.Type_x.CLICK_NAVIGATION),
      SECTION(TextDrawing.Type_x.MEDIUM, 0.9F, TextDrawing.Type_x.CLICK_SECTION),
      HELP(TextDrawing.Type_x.REGULAR, 0.85F, TextDrawing.Type_x.CLICK_HELP),
      EYEBROW(TextDrawing.Type_x.SEMIBOLD, 0.8F, TextDrawing.Type_x.CLICK_EYEBROW);

      public final TextDrawing.Type_x q;
      public final float C;
      final TextDrawing.Type_x G;

      private Type_s(TextDrawing.Type_x arg3, float arg4, TextDrawing.Type_x arg5) {
         this.q = arg3;
         this.C = arg4;
         this.G = arg5;
      }

      public int zAsInt() {
         return (int)Math.ceil(9.0F * this.C);
      }
   }

   public static enum Type_x {
      REGULAR,
      MEDIUM,
      SEMIBOLD,
      CLOCK,
      HUD,
      HUD_SF_PRO,
      CLICK_REGULAR,
      CLICK_MEDIUM,
      CLICK_SEMIBOLD,
      CLICK_BRAND,
      CLICK_TITLE,
      CLICK_MODULE,
      CLICK_BODY,
      CLICK_NAVIGATION,
      CLICK_SECTION,
      CLICK_HELP,
      CLICK_EYEBROW,
      MINECRAFT;
   }
}
