package lol.lunexsolutions;

import lol.lunexsolutions.module.HUD;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_332;

public final class KeystrokesHud {
   public static final int M = 21;
   public static final int Q = 4;
   public static final int W = 13;
   public static final int T = 4;
   public static final int g = 10;
   public static final int j = 7;
   public static final double x = 34.0;
   public static final double q = 12.0;
   private static final Map<String, Float> s = new HashMap<>();
   private static final KeystrokesHud.Type_z F = new KeystrokesHud.Type_z();
   private static final KeystrokesHud.Type_z J = new KeystrokesHud.Type_z();
   private static Object A;
   private static long S;

   private KeystrokesHud() {
   }

   public static boolean WAsBoolean() {
      HUD hud = HUD.EAsHUD();
      return hud != null && hud.fAsBoolean("keystrokes");
   }

   public static void AAsVoid(int arg0) {
      if (WAsBoolean() && class_310.method_1551().field_1755 == null && arg0 <= 1 && arg0 >= 0) {
         (arg0 == 0 ? F : J).yAsVoid(System.nanoTime());
      }
   }

   public static int cAsInt(boolean arg0) {
      return (arg0 ? F : J).MAsInt(System.nanoTime());
   }

   public static int uAsInt(HUD arg0) {
      return yAsInt(arg0) * 2 + 63 + 8;
   }

   public static int QAsInt(HUD arg0) {
      int i = yAsInt(arg0) * 2 + 42 + 4;
      if (arg0.c.getValue()) {
         i += 25;
      }

      if (arg0.n.getValue()) {
         i += 17;
      }

      return i;
   }

   private static int yAsInt(HUD arg0) {
      return arg0.L.getValue().intValue();
   }

   public static float XAsFloat(float arg0, boolean arg1, double arg2) {
      double d0 = 1.0 - Math.exp(-(arg1 ? 34.0 : 12.0) * Math.clamp(arg2, 0.0, 0.1));
      return (float)(arg0 + ((arg1 ? 1 : 0) - arg0) * d0);
   }

   public static void IAsVoid(class_332 arg0, HUD arg1, int arg2, int arg3, boolean arg4) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      long i = System.nanoTime();
      double d0 = S == 0L ? 0.016666666666666666 : (i - S) / 1.0E9;
      S = i;
      if (A != class_310.field_1687) {
         s.clear();
         F.dAsVoid();
         PetMaterialCache.dAsVoid();
         A = class_310.field_1687;
      }

      int j = uAsInt(arg1);
      int k = QAsInt(arg1);
      GuiTextureDrawing.AAsVoid(arg0, arg2, arg3, j, k, 8.0F, Obf_fb0f88b2.Obf_fb0f88b2(-16119284, arg1.A.getValue() / 255.0));
      MenuLogoLayout.yAsVoid(arg0, arg2, arg3, j, k, 8);
      class_315 class_315 = class_310.field_1690;
      boolean flag = arg1.E.getValue();
      int l = arg2 + yAsInt(arg1);
      int i1 = arg3 + yAsInt(arg1);
      byte AuraEffectDispatcher = 25;
      rAsVoid(arg0, flag ? "↑" : "W", null, PAsBoolean(class_315.field_1894, arg4), l + AuraEffectDispatcher, i1, 21, 21, d0);
      i1 += AuraEffectDispatcher;
      rAsVoid(arg0, flag ? "←" : "A", null, PAsBoolean(class_315.field_1913, arg4), l, i1, 21, 21, d0);
      rAsVoid(arg0, flag ? "↓" : "S", null, PAsBoolean(class_315.field_1881, arg4), l + AuraEffectDispatcher, i1, 21, 21, d0);
      rAsVoid(arg0, flag ? "→" : "D", null, PAsBoolean(class_315.field_1849, arg4), l + AuraEffectDispatcher * 2, i1, 21, 21, d0);
      i1 += AuraEffectDispatcher;
      byte b1 = 71;
      if (arg1.c.getValue()) {
         int j1 = (b1 - 4) / 2;
         boolean flag1 = arg1.i.getValue();
         rAsVoid(arg0, "LMB", flag1 ? cAsInt(true) + " CPS" : null, PAsBoolean(class_315.field_1886, arg4), l, i1, j1, 21, d0);
         rAsVoid(arg0, "RMB", flag1 ? cAsInt(false) + " CPS" : null, PAsBoolean(class_315.field_1904, arg4), l + b1 - j1, i1, j1, 21, d0);
         i1 += AuraEffectDispatcher;
      }

      if (arg1.n.getValue()) {
         float f = oAsFloat("Space", PAsBoolean(class_315.field_1903, arg4), d0);
         kAsVoid(arg0, l, i1, b1, 13, f);
         int k1 = Math.round(b1 * 0.3F);
         GuiTextureDrawing.AAsVoid(arg0, l + (b1 - k1) / 2, i1 + 6 - 1, k1, 2.0F, 1.0F, Obf_fb0f88b2.xAsInt(-7697772, -1, f));
      }
   }

   private static boolean PAsBoolean(class_304 arg0, boolean arg1) {
      return !arg1 && arg0.method_1434();
   }

   private static float oAsFloat(String arg0, boolean arg1, double arg2) {
      float f = XAsFloat(s.getOrDefault(arg0, 0.0F), arg1, arg2);
      s.put(arg0, f);
      return f;
   }

   private static void kAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, float arg5) {
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, arg4, 4.0F, Obf_fb0f88b2.Obf_fb0f88b2(-1, 0.055 * (1.0F - arg5)));
      if (!(arg5 <= 0.01F)) {
         RoundedShapePipeline.EmptyActionMarker(arg0, arg1, arg2, arg3, arg4, 4.0F, 6.0F * arg5, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, 0.45 * arg5), Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, 0.45 * arg5));
         GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, arg4, 4.0F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, 0.9 * arg5));
      }
   }

   private static void rAsVoid(class_332 arg0, String arg1, String arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8) {
      float f = oAsFloat(arg1, arg3, arg8);
      kAsVoid(arg0, arg4, arg5, arg6, arg7, f);
      int i = Obf_fb0f88b2.xAsInt(AutoCloseableResource.e, -1, f);
      double d0 = arg4 + arg6 / 2.0;
      if (arg2 == null) {
         HudRenderer.fAsVoid(arg0, arg1, d0 - HudRenderer.WAsInt(arg1, 10.0) / 2.0, arg5 + (arg7 - 10) / 2.0, 10.0, i);
      } else {
         double PDoubleOps = arg5 + (arg7 - 10 - 7) / 2.0;
         HudRenderer.fAsVoid(arg0, arg1, d0 - HudRenderer.WAsInt(arg1, 10.0) / 2.0, PDoubleOps, 10.0, i);
         HudRenderer.fAsVoid(arg0, arg2, d0 - HudRenderer.WAsInt(arg2, 7.0) / 2.0, PDoubleOps + 10.0, 7.0, Obf_fb0f88b2.xAsInt(-7697772, -1, f));
      }
   }

   public static final class Type_z {
      public static final long W = 1000000000L;
      private final ArrayDeque<Long> a = new ArrayDeque<>();

      public void yAsVoid(long arg1) {
         this.a.addLast(arg1);
         this.gAsVoid(arg1);
      }

      public int MAsInt(long arg1) {
         this.gAsVoid(arg1);
         return this.a.size();
      }

      public void dAsVoid() {
         this.a.clear();
      }

      private void gAsVoid(long arg1) {
         while (!this.a.isEmpty() && arg1 - this.a.peekFirst() > 1000000000L) {
            this.a.removeFirst();
         }
      }
   }
}
