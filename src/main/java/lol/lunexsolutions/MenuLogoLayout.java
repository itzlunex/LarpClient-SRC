package lol.lunexsolutions;

import lol.lunexsolutions.module.HUD;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7532;

public final class MenuLogoLayout {
   public static final int U = 17;
   public static final int L = 172;
   public static final int P = 72;
   public static final int o = 42;
   public static final int w = 6;
   public static final int r = 30;
   private static final int a = 9;
   private static final int k = 12;
   private static final int e = 14;
   private static final int R = 16;
   private static final int m = 11;
   private static final double H = 22.0;
   private static final double M = 4.0;
   private static final double A = 6.0;

   private MenuLogoLayout() {
   }

   public static int xAsInt(int arg0) {
      return arg0 + 12;
   }

   public static int zAsInt() {
      return -267645934;
   }

   public static int mAsInt() {
      return AutoCloseableResource.w;
   }

   public static void aAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4, boolean arg5) {
      int i = xAsInt(arg2);
      int j = arg3 - i;
      GuiTextureDrawing.EmptyActionMarker(arg0, j, arg4, i, 17, zAsInt());
      yAsVoid(arg0, j, arg4, i, 17, 0);
      GuiTextureDrawing.mAsVoid(arg0, arg5 ? arg3 - 2 : j, arg4, 2, 17, AutoCloseableResource.w, Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1, 0.45));
      HudRenderer.aAsVoid(arg0, arg1, j + (arg5 ? 5 : 7), arg4 + 3, AutoCloseableResource.w);
   }

   private static List<MenuLogoLayout.Type_z> OAsList(String arg0, String arg1, String arg2, String arg3) {
      HUD hud = HUD.EAsHUD();
      ArrayList arraylist = new ArrayList();
      if (hud == null || hud.r.getValue()) {
         arraylist.add(new MenuLogoLayout.Type_z(arg0, MenuLogoLayout.Type_b.USER));
      }

      if (hud == null || hud.X.getValue()) {
         arraylist.add(new MenuLogoLayout.Type_z(arg1, MenuLogoLayout.Type_b.SERVER));
      }

      if (hud == null || hud.v.getValue()) {
         arraylist.add(new MenuLogoLayout.Type_z(arg2, MenuLogoLayout.Type_b.FPS));
      }

      if (!arg3.isEmpty() && (hud == null || hud.h.getValue())) {
         arraylist.add(new MenuLogoLayout.Type_z(arg3, MenuLogoLayout.Type_b.TIME));
      }

      return arraylist;
   }

   public static int cAsInt(int... arg0) {
      return arg0.length == 0 ? 42 : 72 + Arrays.stream(arg0).sum() + (arg0.length - 1) * 14;
   }

   public static int QAsInt(String arg0, String arg1, String arg2, String arg3) {
      return cAsInt(OAsList(arg0, arg1, arg2, arg3).stream().mapToInt(MenuLogoLayout.Type_z::width).toArray());
   }

   public static void iAsVoid(class_332 arg0, int arg1, int arg2, int arg3, String arg4, String arg5, String arg6, String arg7) {
      HUD hud = HUD.EAsHUD();
      int i = hud != null && hud.a.pAsBoolean("Right") ? 1 : 0;
      double d0 = System.nanoTime() / 1.0E9;
      int j = i != 0 ? arg1 + arg3 - 42 : arg1;
      GuiTextureDrawing.AAsVoid(arg0, j, arg2, 42.0F, 42.0F, 9.0F, zAsInt());
      yAsVoid(arg0, j, arg2, 42, 42, 9);
      if (!HudSdfAtlas.NAsBoolean(arg0, "logo", j + 5, arg2 + 5, 32.0, -1)) {
         GuiTextureDrawing.AAsVoid(arg0, class_2960.method_60655("lunexsolutions", "textures/gui/logo.png"), j + 5, arg2 + 5, 32, 32, 64, 64);
      }

      List list = OAsList(arg4, arg5, arg6, arg7);
      if (!list.isEmpty()) {
         int k = i != 0 ? arg1 : arg1 + 42 + 6;
         int l = arg3 - 42 - 6;
         int i1 = arg2 + 6;
         GuiTextureDrawing.AAsVoid(arg0, k, i1, l, 30.0F, 6.0F, zAsInt());
         yAsVoid(arg0, k, i1, l, 30, 6);
         int j1 = k + 12;
         int k1 = i1 + 8;

         for (Object _o : list) {
            MenuLogoLayout.Type_z menulogolayout$type_z = (MenuLogoLayout.Type_z)_o;
            int l1 = j1;
            switch (menulogolayout$type_z.kind()) {
               case USER:
                  if (class_310.method_1551().field_1724 != null) {
                     class_7532.method_52722(arg0, class_310.method_1551().field_1724.method_52814(), j1, i1 + 7, 16);
                  }

                  j1 += 22;
                  break;
               case FPS:
                  QAsVoid(arg0, j1, i1 + 8, d0);
                  j1 += 17;
            }

            if (menulogolayout$type_z.kind() == MenuLogoLayout.Type_b.TIME) {
               Obf_5819aee9(arg0, menulogolayout$type_z.label(), j1, k1, d0);
            } else {
               HudRenderer.fAsVoid(arg0, menulogolayout$type_z.label(), j1, k1, 13.0, -1);
            }

            j1 = l1 + menulogolayout$type_z.width() + 14;
         }
      }
   }

   private static void QAsVoid(class_332 arg0, int arg1, int arg2, double arg3) {
      double[] adouble = new double[]{5.2, 7.1, 4.3};
      double[] adouble1 = new double[]{0.0, 1.7, 3.1};

      for (int i = 0; i < 3; i++) {
         int j = 4 + (int)Math.round(10.0 * (0.5 + 0.5 * Math.sin(arg3 * adouble[i] + adouble1[i])));
         RoundedShapePipeline.nAsVoid(arg0, arg1 + i * 4, arg2 + 14 - j, 3.0F, j, 1.0F, AutoCloseableResource.w);
      }
   }

   private static void Obf_5819aee9(class_332 arg0, String arg1, int arg2, int arg3, double arg4) {
      int i = arg1.indexOf(58);
      if (i < 0) {
         HudRenderer.fAsVoid(arg0, arg1, arg2, arg3, 13.0, -1);
      } else {
         String s = arg1.substring(0, i + 1);
         double d0 = 0.55 + 0.45 * Math.cos(arg4 * 3.141592653589793 * 2.0);
         HudRenderer.fAsVoid(arg0, arg1.substring(0, i), arg2, arg3, 13.0, -1);
         HudRenderer.fAsVoid(arg0, ":", arg2 + HudRenderer.WAsInt(arg1.substring(0, i), 13.0), arg3, 13.0, Obf_fb0f88b2.pAsInt(-1, d0));
         HudRenderer.fAsVoid(arg0, arg1.substring(i + 1), arg2 + HudRenderer.WAsInt(s, 13.0), arg3, 13.0, -1);
      }
   }

   public static void yAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      kAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, 1.0);
   }

   public static void kAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, double arg6) {
      HUD hud = HUD.EAsHUD();
      if ((hud == null || hud.PAsBoolean()) && !(arg6 <= 0.01)) {
         double d0 = System.nanoTime() / 1.0E9 % 6.0 / 4.0;
         float f = arg0.method_51448().m00();
         if (!(d0 >= 1.0) && !(f <= 0.0F)) {
            double PDoubleOps = -22.0 + d0 * (arg0.method_51421() + 44.0);
            double d2 = (PDoubleOps - arg0.method_51448().m20()) / f;
            double d3 = 11.0 / f;
            int i = arg1 + arg5;
            int j = arg1 + arg3 - arg5;
            if (!(d2 + d3 <= i) && !(d2 - d3 >= j)) {
               int k = (int)Math.round(d2 - d3);
               int l = Math.max(1, (int)Math.round(d3));
               int i1 = Obf_fb0f88b2.pAsInt(251658239, arg6);
               arg0.method_44379(i, arg2, j, arg2 + arg4);

               try {
                  RoundedShapePipeline.gAsVoid(arg0, k, arg2, l, arg4, 0.0F, i1 & 16777215, i1);
                  RoundedShapePipeline.gAsVoid(arg0, k + l, arg2, l, arg4, 0.0F, i1, i1 & 16777215);
               } finally {
                  arg0.method_44380();
               }
            }
         }
      }
   }

   public static int OAsInt(String arg0) {
      return 12 + HudRenderer.WAsInt("XYZ " + arg0, 15.0);
   }

   public static void Obf_5819aee9(class_332 arg0, int arg1, int arg2, int arg3, String arg4) {
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, 27.0F, 6.0F, zAsInt());
      yAsVoid(arg0, arg1, arg2, arg3, 27, 6);
      HudRenderer.fAsVoid(arg0, "XYZ", arg1 + 6, arg2 + 6, 15.0, AutoCloseableResource.w);
      HudRenderer.fAsVoid(arg0, " " + arg4, arg1 + 6 + HudRenderer.WAsInt("XYZ", 15.0), arg2 + 6, 15.0, -1);
   }

   public static String FAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f bps", arg0);
   }

   public static void zAsVoid(class_332 arg0, int arg1, int arg2, SVoid3Ops arg3, boolean arg4) {
      HUD hud = HUD.EAsHUD();
      int i = hud == null ? zAsInt() : hud.P.getValue();
      int j = hud == null ? -1374744817 : hud.b.getValue();
      int k = hud == null ? AutoCloseableResource.w : hud.D.getValue();
      arg0.method_44379(arg1, arg2 + 32, arg1 + 172, arg2 + 72);
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, 172.0F, 72.0F, 12.0F, j);
      arg0.method_44380();
      arg0.method_44379(arg1, arg2, arg1 + 172, arg2 + 32);
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, 172.0F, 72.0F, 12.0F, i);
      arg0.method_44380();
      yAsVoid(arg0, arg1, arg2, 172, 72, 12);
      RoundedShapePipeline.nAsVoid(arg0, arg1 + 2, arg2 + 32, 168.0F, 1.0F, 0.5F, 184549375);
      HudRenderer.fAsVoid(arg0, "Speed", arg1 + 12, FontPreset.vAsDouble(arg2, 32.0, 13.0), 13.0, SAsInt(i));
      HudRenderer.aAsVoid(arg0, "gauge", arg1 + 172 - 26, arg2 + 9, 14, AutoCloseableResource.w);
      HudRenderer.fAsVoid(arg0, FAsString(arg4 ? 4.3 : arg3.IAsDouble()), arg1 + 12, arg2 + 38, 12.8, SAsInt(j));
      GuiTextureDrawing.EmptyActionMarker(arg0, arg1 + 10, arg2 + 50, 152, 1, Obf_fb0f88b2.pAsInt(k, 0.15));
      GuiTextureDrawing.EmptyActionMarker(arg0, arg1 + 86, arg2 + 36, 1, 28, Obf_fb0f88b2.pAsInt(k, 0.15));
      int l = arg4 ? 40 : Math.min(40, arg3.xAsInt());
      float f = arg1 + 10;
      float f1 = yAsFloat(arg2, KAsDouble(arg3, arg4, 0, l));

      for (int i1 = 0; i1 + 1 < l; i1++) {
         double d0 = KAsDouble(arg3, arg4, Math.max(0, i1 - 1), l);
         double PDoubleOps = KAsDouble(arg3, arg4, i1, l);
         double d2 = KAsDouble(arg3, arg4, i1 + 1, l);
         double d3 = KAsDouble(arg3, arg4, Math.min(l - 1, i1 + 2), l);

         for (int j1 = 1; j1 <= 4; j1++) {
            double VoidPredicate3 = j1 / 4.0;
            float f2 = arg1 + 10 + (float)((i1 + VoidPredicate3) * 152.0 / (l - 1));
            float f3 = yAsFloat(arg2, DoubleFormatter.SAsDouble(d0, PDoubleOps, d2, d3, VoidPredicate3));
            arg0.method_51448().pushMatrix();
            arg0.method_51448().translate(f, f1).rotate((float)Math.atan2(f3 - f1, f2 - f));
            RoundedShapePipeline.nAsVoid(arg0, 0.0F, 0.0F, (int)Math.ceil(Math.hypot(f2 - f, f3 - f1)), 1.0F, 0.5F, k);
            arg0.method_51448().popMatrix();
            f = f2;
            f1 = f3;
         }
      }

      if (l < 2) {
         GuiTextureDrawing.EmptyActionMarker(arg0, arg1 + 10, arg2 + 62, 152, 1, k);
      }
   }

   private static double KAsDouble(SVoid3Ops arg0, boolean arg1, int arg2, int arg3) {
      return arg1 ? (Math.sin(arg2 * 0.18) + 1.0) * 2.2 : (arg3 == 0 ? 0.0 : arg0.mAsDouble(arg0.xAsInt() - arg3 + arg2));
   }

   public static float yAsFloat(int arg0, double arg1) {
      return arg0 + 62 - (float)(Math.clamp(arg1, 0.0, 10.0) / 10.0 * 24.0);
   }

   public static int SAsInt(int arg0) {
      double d0 = (arg0 >> 16 & 0xFF) * 0.2126 + (arg0 >> 8 & 0xFF) * 0.7152 + (arg0 & 0xFF) * 0.0722;
      return d0 > 150.0 ? -15197408 : -986637;
   }

   private static enum Type_b {
      USER,
      SERVER,
      FPS,
      TIME;
   }

   private record Type_z(String label, MenuLogoLayout.Type_b kind) {
      int width() {
         int i = HudRenderer.WAsInt(this.label, 13.0);

         return switch (this.kind) {
            case USER -> 22 + i;
            case FPS -> 17 + i;
            default -> i;
         };
      }
   }
}
