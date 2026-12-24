package com.larpclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_9779;

public class NotificationHud implements HudElement {
   private static final NotificationHud n = new NotificationHud();
   private final List<NotificationHud.Type_m> j = new ArrayList<>();
   private static final int v = 5;
   private static final int r = 7;
   private static final int T = 260;
   private static final int F = 10;
   public static final int K = 30;
   private static final int G = 10;
   private static final int L = 52;
   private static final int S = 14;
   private static final int i = 5;
   private static final int Z = 16;
   private static final int H = 12;
   private static final int D = 7;
   private static final int P = 20;
   private static final int M = 30;
   private static final int y = 5;
   private static final double g = 12.0;
   private static final double J = 9.0;
   private static final int B = 330;
   private static final int U = 280;
   private static final int w = 240;
   private static final int h = 8;
   private static final int X = 14;
   private static final int E = -603321844;
   private static final int t = -1;
   private static final int a = -6908266;
   private static final int b = -5592406;
   private static final double p = 0.58;
   public static final String O = "Enabled";
   public static final String W = "Disabled";
   private static final long A = 2000L;

   public static NotificationHud GAsW8() {
      return n;
   }

   public void nAsVoid() {
      HudElementRegistry.addLast(class_2960.method_60655("lunexsolutions", "notificationmanager"), this);
   }

   public void RAsVoid(String arg1, String arg2, NotificationHud.Type_u arg3, long arg4) {
      Pets pets = Pets.VAsPets();
      if (pets == null || !pets.sAsBoolean(arg1, arg2, arg3, arg4)) {
         this.oAsVoid(arg1, arg2, arg3, arg4);
      }
   }

   public void oAsVoid(String arg1, String arg2, NotificationHud.Type_u arg3, long arg4) {
      this.rAsVoid(new NotificationHud.Type_m(arg1, arg2, arg3, Math.max(0L, arg4)));
   }

   public void MAsVoid(String arg1, String arg2, NotificationHud.Type_u arg3) {
      this.RAsVoid(arg1, arg2, arg3, 4000L);
   }

   public void KAsVoid(String arg1, boolean arg2) {
      this.oAsVoid(arg2 ? "Enabled" : "Disabled", arg1, NotificationHud.Type_u.INFO, 2000L);
   }

   private void rAsVoid(NotificationHud.Type_m arg1) {
      this.j.add(arg1);
      int i = 0;

      for (int j = this.j.size() - 5; i < j; i++) {
         this.j.get(i).OAsVoid();
      }

      while (this.j.size() > 10) {
         this.j.removeFirst();
      }
   }

   public void HAsVoid(String arg1) {
      this.j.removeIf(var1xx -> var1xx.Z.equals(arg1));
      Pets pets = Pets.VAsPets();
      if (pets != null) {
         pets.IAsVoid(arg1);
      }
   }

   public void render(class_332 arg1, class_9779 arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      HudRenderer.wAsVoid(arg1);
      if (class_310.field_1724 != null
         && !class_310.field_1690.field_1842
         && !ModuleSearchPanel.lAsBoolean(class_310.field_1755)
         && !(class_310.field_1755 instanceof HudEditorScreen hudeditorscreen && !hudeditorscreen.pAsBoolean())) {
         SharedRenderEffects.HAsVoid(arg1);
         int k1 = class_310.method_22683().method_4486();
         int i = class_310.method_22683().method_4502();
         HudRenderer.Type_m hudrenderer$type_m = HudRenderer.QAsLp_Type_m("notifications");
         hudrenderer$type_m.v = 260;
         hudrenderer$type_m.y = 178;
         hudrenderer$type_m.PAsVoid(k1, i);
         Iterator iterator = this.j.iterator();
         int j = 0;

         while (iterator.hasNext()) {
            NotificationHud.Type_m notificationhud$type_m = (NotificationHud.Type_m)iterator.next();
            notificationhud$type_m.F.YAsDouble(1.0, 330, SmoothValue.Type_e.BACK_OUT);
            if (notificationhud$type_m.sAsLong() > notificationhud$type_m.a) {
               notificationhud$type_m.z.YAsDouble(1.0, 280, SmoothValue.Type_e.SINE_OUT);
            }

            if (notificationhud$type_m.z.yAsDouble() >= 0.95) {
               iterator.remove();
            } else {
               double d0 = Math.clamp(1.0 - notificationhud$type_m.z.yAsDouble(), 0.0, 1.0);
               if (!hudrenderer$type_m.EAsBoolean() && !(d0 <= 0.01)) {
                  int k = fAsInt(notificationhud$type_m.Z, notificationhud$type_m.p);
                  int l = mAsInt(hudrenderer$type_m.PAsInt(k1), k1, k);
                  int i1 = j * 37;
                  if (!notificationhud$type_m.I) {
                     notificationhud$type_m.I = true;
                     notificationhud$type_m.A.aAsVoid(i1 - 14);
                  }

                  int j1 = hudrenderer$type_m.ZAsInt(i)
                     + (int)Math.round(notificationhud$type_m.A.YAsDouble(i1, 240, SmoothValue.Type_e.QUAD_OUT) - (1.0 - notificationhud$type_m.F.yAsDouble()) * 8.0);
                  pAsVoid(arg1, hudrenderer$type_m, k1, i, l, j1, k, notificationhud$type_m.Z, notificationhud$type_m.p, notificationhud$type_m.v, d0);
                  j++;
               }
            }
         }

         if (j == 0 && !hudrenderer$type_m.EAsBoolean() && HudRenderer.TAsBoolean()) {
            int l1 = fAsInt("Enabled", "Kill Aura");
            pAsVoid(
               arg1,
               hudrenderer$type_m,
               k1,
               i,
               mAsInt(hudrenderer$type_m.PAsInt(k1), k1, l1),
               hudrenderer$type_m.ZAsInt(i),
               l1,
               "Enabled",
               "Kill Aura",
               NotificationHud.Type_u.INFO,
               1.0
            );
         }
      }
   }

   private static void pAsVoid(
      class_332 arg0,
      HudRenderer.Type_m arg1,
      int arg2,
      int arg3,
      int arg4,
      int arg5,
      int arg6,
      String arg7,
      String arg8,
      NotificationHud.Type_u arg9,
      double arg10
   ) {
      arg1.uAsVoid(arg0, arg1.PAsInt(arg2), arg1.ZAsInt(arg3));

      try {
         AAsVoid(arg0, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
      } finally {
         arg1.IAsVoid(arg0);
      }

      HudRenderer.xAsVoid(
         arg1,
         new HudBounds.Type_p(
            arg1.PAsInt(arg2) + (int)Math.floor((arg4 - arg1.PAsInt(arg2)) * arg1.vAsDouble()),
            arg1.ZAsInt(arg3) + (int)Math.floor((arg5 - arg1.ZAsInt(arg3)) * arg1.vAsDouble()),
            (int)Math.ceil(arg6 * arg1.vAsDouble()),
            (int)Math.ceil(30.0 * arg1.vAsDouble())
         )
      );
   }

   public boolean XAsBoolean() {
      return this.j.stream().anyMatch(arg0 -> arg0.sAsLong() < arg0.a + 280L);
   }

   private static int mAsInt(int arg0, int arg1, int arg2) {
      return arg0 + (arg0 + 130 > arg1 / 2 ? 260 - arg2 : 0);
   }

   private static int eAsInt(String arg0, String arg1) {
      if (arg0.isBlank()) {
         return FontTextRenderer.WAsInt(arg1, 12.0);
      } else {
         int i = FontTextRenderer.WAsInt(arg0, 12.0);
         return arg1.isBlank() ? i : i + 5 + FontTextRenderer.WAsInt(arg1, 12.0);
      }
   }

   private static int fAsInt(String arg0, String arg1) {
      return Math.min(260, 52 + eAsInt(arg0, arg1) + 14);
   }

   private static NotificationHud.Type_h VAsW8_Type_h(String arg0) {
      return "Enabled".equals(arg0) ? NotificationHud.Type_h.ON : ("Disabled".equals(arg0) ? NotificationHud.Type_h.OFF : NotificationHud.Type_h.NONE);
   }

   private static String RAsString(String arg0, NotificationHud.Type_u arg1) {
      if (VAsW8_Type_h(arg0) != NotificationHud.Type_h.NONE) {
         return "power";
      } else {
         return switch (arg1) {
            case INFO, WARNING -> "bell";
            case DANGER -> "x";
            case SUCCESS -> "badge-check";
         };
      }
   }

   private static int NAsInt(String arg0, NotificationHud.Type_u arg1) {
      NotificationHud.Type_h notificationhud$type_h = VAsW8_Type_h(arg0);
      if (notificationhud$type_h != NotificationHud.Type_h.NONE) {
         return notificationhud$type_h == NotificationHud.Type_h.ON ? ShaderOverlayStyle.w : -6908266;
      } else {
         return switch (arg1) {
            case INFO, SUCCESS -> ShaderOverlayStyle.w;
            case WARNING -> -996986;
            case DANGER -> -6908266;
         };
      }
   }

   public static void xAsVoid(class_332 arg0, int arg1, int arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = fAsInt("Enabled", "Kill Aura");
      AAsVoid(arg0, mAsInt(arg1, class_310.method_22683().method_4486(), i), arg2, i, "Enabled", "Kill Aura", NotificationHud.Type_u.INFO, 1.0);
   }

   private static void AAsVoid(class_332 arg0, int arg1, int arg2, int arg3, String arg4, String arg5, NotificationHud.Type_u arg6, double arg7) {
      GuiTextureDrawing.AAsVoid(arg0, arg1, arg2, arg3, 30.0F, 10.0F, ColorMath.pAsInt(-603321844, arg7));
      FontTextRenderer.aAsVoid(arg0, RAsString(arg4, arg6), arg1 + 12, arg2 + 7, 16, ColorMath.pAsInt(NAsInt(arg4, arg6), arg7));
      FontTextRenderer.aAsVoid(arg0, "chevron-right", arg1 + 30, arg2 + 5, 20, ColorMath.pAsInt(-5592406, arg7 * 0.58));
      int i = arg3 - 52 - 14;
      if (arg4.isBlank()) {
         FontTextRenderer.fAsVoid(arg0, FontTextRenderer.xAsString(arg5, i, 12.0), arg1 + 52, arg2 + 9.0, 12.0, ColorMath.pAsInt(-1, arg7));
      } else {
         String s = FontTextRenderer.xAsString(arg4, i, 12.0);
         FontTextRenderer.fAsVoid(arg0, s, arg1 + 52, arg2 + 9.0, 12.0, ColorMath.pAsInt(-1, arg7));
         if (!arg5.isBlank()) {
            int j = FontTextRenderer.WAsInt(s, 12.0) + 5;
            FontTextRenderer.fAsVoid(arg0, FontTextRenderer.xAsString(arg5, i - j, 12.0), arg1 + 52 + j, arg2 + 9.0, 12.0, ColorMath.pAsInt(ShaderOverlayStyle.w, arg7));
         }
      }
   }

   private static enum Type_h {
      NONE,
      ON,
      OFF;
   }

   private static final class Type_m {
      final String Z;
      final String p;
      final NotificationHud.Type_u v;
      final long a;
      long X = System.nanoTime();
      boolean I;
      final SmoothValue F = new SmoothValue(0.0);
      final SmoothValue z = new SmoothValue(0.0);
      final SmoothValue A = new SmoothValue(0.0);

      Type_m(String arg1, String arg2, NotificationHud.Type_u arg3, long arg4) {
         this.Z = arg1 == null ? "" : arg1;
         this.p = arg2 == null ? "" : arg2;
         this.v = arg3;
         this.a = arg4;
      }

      long sAsLong() {
         return (System.nanoTime() - this.X) / 1000000L;
      }

      void OAsVoid() {
         this.X = Math.min(this.X, System.nanoTime() - this.a * 1000000L);
      }
   }

   public static enum Type_u {
      INFO,
      WARNING,
      DANGER,
      SUCCESS;
   }
}
