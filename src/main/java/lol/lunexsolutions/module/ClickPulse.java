package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.HudRenderer;
import lol.lunexsolutions.RoundedShapePipeline;
import lol.lunexsolutions.bd;
import java.util.ArrayDeque;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.class_1297;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_408;
import net.minecraft.class_9779;

public final class ClickPulse extends Module {
   private static final int z = 12;
   private static ClickPulse q;
   private final ModeSetting g = this.addSetting(new ModeSetting("Trigger", "Which clicks start a pulse", "Both", "Both", "Left", "Right", "On Hit"));
   private final NumberSetting V = this.addSetting(new NumberSetting("Size", "Final ring radius", 14.0, 6.0, 40.0, 1.0));
   private final NumberSetting u = this.addSetting(new NumberSetting("Duration", "Milliseconds until the ring fades out", 350.0, 120.0, 1000.0, 10.0));
   private final NumberSetting E = this.addSetting(new NumberSetting("Thickness", "Ring width in screen pixels", 2.0, 2.0, 8.0, 2.0));
   private final BooleanSetting m = this.addSetting(new BooleanSetting("Theme Color", "Follow the interface accent color", true));
   private final ColorSetting s = this.addSetting(new ColorSetting("Color", "Ring color and opacity", -1));
   private final ArrayDeque<Long> H = new ArrayDeque<>();

   public ClickPulse() {
      super("Click Pulse", "A ring pulses out of the crosshair when you click", Category.RENDER, -1);
      q = this;
      this.s.visibleWhen(() -> !this.m.getValue());
      this.g.onChanged(arg1 -> {
         this.H.clear();
         ClientLog.GAsVoid("ClickPulse", "Trigger selected: {}", arg1);
      });
      HudElementRegistry.addLast(
         class_2960.method_60655("lunexsolutions", "clickpulse"),
         (arg1, arg2) -> {
            if (!this.H.isEmpty()) {
               class_310 class_310 = getMc();
               HudRenderer.wAsVoid(arg1);
               if (this.isOperational()
                  && this.isInGame()
                  && !class_310.field_1690.field_1842
                  && class_310.field_1690.method_31044().method_31034()
                  && (class_310.field_1755 == null || class_310.field_1755.getClass() == class_408.class)) {
                  int i = class_310.method_22683().method_4486();
                  int j = class_310.method_22683().method_4502();
                  HudRenderer.Type_m hudrenderer$type_m = HudRenderer.QAsLp_Type_m("crosshair");
                  if (CustomCrosshair.qAsBoolean() && !hudrenderer$type_m.EAsBoolean()) {
                     hudrenderer$type_m.PAsVoid(i, j);
                     hudrenderer$type_m.uAsVoid(arg1, hudrenderer$type_m.PAsInt(i), hudrenderer$type_m.ZAsInt(j));

                     try {
                        this.fAsVoid(arg1, hudrenderer$type_m.PAsInt(i) + hudrenderer$type_m.v / 2, hudrenderer$type_m.ZAsInt(j) + hudrenderer$type_m.y / 2);
                     } finally {
                        hudrenderer$type_m.IAsVoid(arg1);
                     }
                  } else {
                     this.fAsVoid(arg1, (i - 15) / 2 + 7.5, (j - 15) / 2 + 7.5);
                  }
               } else {
                  this.H.clear();
               }
            }
         }
      );
   }

   public static ClickPulse zAsClickPulse() {
      return q;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(323) != 462077959) {
         throw new AuthorizationChangedException();
      } else {
         this.H.clear();
      }
   }

   @Override
   public void onDisable() {
      this.H.clear();
   }

   public static void HAsVoid(int arg0) {
      if (q != null && q.isEnabled() && RecoveredRuntimeOperations.m2(324) == 1711405336) {
         ClickPulse clickpulse = q;
         if (clickpulse != null
            && arg0 <= 1
            && !clickpulse.g.pAsBoolean("On Hit")
            && (!clickpulse.g.pAsBoolean("Left") || arg0 == 0)
            && (!clickpulse.g.pAsBoolean("Right") || arg0 == 1)) {
            clickpulse.SAsVoid();
         }
      }
   }

   public void hAsVoid(class_1297 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(325) == 951024774 && arg1 != null && this.g.pAsBoolean("On Hit")) {
         this.SAsVoid();
      }
   }

   private void SAsVoid() {
      if (this.isOperational() && getMc().field_1724 != null && getMc().field_1755 == null) {
         if (this.H.size() >= 12) {
            this.H.removeFirst();
         }

         this.H.addLast(System.nanoTime());
      }
   }

   private int tAsInt() {
      return this.m.getValue() ? bd.w | 0xFF000000 : this.s.getValue();
   }

   private void fAsVoid(class_332 arg1, double arg2, double arg4) {
      long i = System.nanoTime();
      double d0 = this.u.getValue() * 1000000.0;

      while (!this.H.isEmpty() && i - this.H.peekFirst() >= d0) {
         this.H.removeFirst();
      }

      int j = this.tAsInt();
      int k = j >>> 24;
      if (!this.H.isEmpty() && k != 0) {
         double d1 = Math.hypot(arg1.method_51448().m00(), arg1.method_51448().m01()) * getMc().method_22683().method_4495();
         int l = Math.max(1, this.E.getValue().intValue() / 2);
         double d2 = 3.0 * d1;
         double d3 = this.V.getValue() * d1;
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate((float)arg2, (float)arg4);
            arg1.method_51448().scale((float)(1.0 / d1));

            for (long i1 : this.H) {
               double d4 = Math.clamp((i - i1) / d0, 0.0, 1.0);
               double d5 = 1.0 - Math.pow(1.0 - d4, 3.0);
               int j1 = (int)Math.round(k * (1.0 - d4) * (1.0 - d4));
               if (j1 > 0) {
                  int k1 = j1 << 24 | j & 16777215;
                  int l1 = (int)Math.round(d2 + (d3 - d2) * d5);

                  for (int i2 = 0; i2 < l; i2++) {
                     int j2 = l1 - i2 * 2;
                     if (j2 < 2) {
                        break;
                     }

                     RoundedShapePipeline.cAsVoid(arg1, -j2, -j2, 2 * j2, 2 * j2, j2, k1);
                  }
               }
            }
         } finally {
            arg1.method_51448().popMatrix();
         }
      }
   }
}
