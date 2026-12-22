package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.AuraCombatState;
import java.util.Locale;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_5498;

public final class SmoothCamera extends Module {
   private static SmoothCamera w;
   private final ModeSetting n = this.addSetting(new ModeSetting("Mode", "How the camera follows movement", "Default", "Default", "Smooth"));
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Enable First POV", "Also smooth camera movement in first person", false));
   private final BooleanSetting j = this.addSetting(new BooleanSetting("Reset On Perspective", "Reset smoothing when switching perspective", true));
   private final NumberSetting d = this.EAsNumberSetting("Horizontal Factor", "Higher values add more horizontal lag", 0.9);
   private final NumberSetting e = this.EAsNumberSetting("Vertical Factor", "Higher values add more vertical lag", 0.93);
   private final NumberSetting A = this.addSetting(
      new NumberSetting("Smooth Horizontal Speed", "Horizontal follow speed in blocks per second", 2.2, 0.1, 10.0, 0.1)
   );
   private final NumberSetting T = this.addSetting(
      new NumberSetting("Smooth Vertical Speed", "Higher values make vertical movement catch up faster", 1.4, 0.1, 10.0, 0.1)
   );
   private final SmoothCamera.Type_z H = new SmoothCamera.Type_z();
   private Object m;
   private Object I;
   private Object l;
   private class_243 B;
   private long x;

   public SmoothCamera() {
      super("SmoothCamera", "Smooth camera movement as you move", Category.PLAYER, -1);
      w = this;
      this.d.visibleWhen(() -> this.n.pAsBoolean("Default"));
      this.e.visibleWhen(() -> this.n.pAsBoolean("Default"));
      this.A.visibleWhen(() -> this.n.pAsBoolean("Smooth"));
      this.T.visibleWhen(() -> this.n.pAsBoolean("Smooth"));

      for (Setting setting : this.getSettings()) {
         setting.onChanged(arg1 -> this.wAsVoid());
      }
   }

   public static SmoothCamera XAsSmoothCamera() {
      return w;
   }

   public static boolean oAsBoolean(AuraCombatState.Type_u arg0) {
      return arg0 == AuraCombatState.Type_u.NONE
         || arg0 == AuraCombatState.Type_u.AURA
         || arg0 == AuraCombatState.Type_u.AUTOTRAP
         || arg0 == AuraCombatState.Type_u.AUTOWEB
         || arg0 == AuraCombatState.Type_u.AUTOANCHOR
         || arg0 == AuraCombatState.Type_u.MACE
         || arg0 == AuraCombatState.Type_u.AUTOCRYSTAL
         || arg0 == AuraCombatState.Type_u.PEARLCATCH
         || arg0 == AuraCombatState.Type_u.WINDHOP;
   }

   private NumberSetting EAsNumberSetting(String arg1, String arg2, double arg3) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, 0.0, 1.0, 0.01) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, "%.2f", this.getValue());
         }
      });
   }

   public class_243 JAsVec3d(class_4184 arg1, class_243 arg2) {
      if (this.isEnabled() && true) {
         class_310 class_310 = getMc();
         if (this.isRuntimeActive()
            && class_310 != null
            && class_310.field_1687 != null
            && class_310.field_1724 != null
            && class_310.field_1724.method_5805()
            && arg1.method_19331() != null
            && !(arg1.method_19331() instanceof class_1309 class_1309 && class_1309.method_6113())
            && !Lunexheadles.field_1773.method_35765()
            && oAsBoolean(AuraCombatState.AuraCombatState())
            && (!class_310.field_1690.method_31044().method_31034() || this.p.getValue())) {
            long j = System.nanoTime();
            class_5498 class_5498 = class_310.field_1690.method_31044();
            double d0 = (j - this.x) * 1.0E-9;
            int i = this.m == class_310.field_1687
                  && this.I == arg1.method_19331()
                  && (!this.j.getValue() || this.l == class_5498)
                  && this.B != null
                  && !(this.B.method_1025(arg2) > 256.0)
                  && !(d0 > 0.25)
               ? 0
               : 1;
            this.m = class_310.field_1687;
            this.I = arg1.method_19331();
            this.l = class_5498;
            this.B = arg2;
            this.x = j;
            if (i != 0) {
               this.H.ChunkRegionHelper();
            }

            return this.H.KnockbackVectorHelper(arg2, d0, this.n.pAsBoolean("Smooth"), this.d.getValue(), this.e.getValue(), this.A.getValue(), this.T.getValue());
         } else {
            this.wAsVoid();
            return arg2;
         }
      } else {
         return arg2;
      }
   }

   private void wAsVoid() {
      this.H.ChunkRegionHelper();
      this.m = this.I = this.l = null;
      this.B = null;
      this.x = 0L;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.wAsVoid();
         ClientLog.XVoidOps("SmoothCamera", "Position smoothing enabled; mode={}, first POV={}", this.n.getValue(), this.p.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.wAsVoid();
   }

   public static final class Type_z {
      public static final double B = 1.0;
      private class_243 Y;
      private double k;

      public void ChunkRegionHelper() {
         this.Y = null;
         this.k = 0.0;
      }

      public class_243 KnockbackVectorHelper(class_243 arg1, double arg2, boolean arg4, double arg5, double arg7, double arg9, double arg11) {
         if (!Double.isFinite(arg1.field_1352) || !Double.isFinite(arg1.field_1351) || !Double.isFinite(arg1.field_1350)) {
            this.ChunkRegionHelper();
            return arg1;
         } else if (this.Y == null) {
            this.Y = arg1;
            return arg1;
         } else {
            double d0 = Math.clamp(arg2, 0.0, 0.05);
            if (d0 <= 0.0) {
               return this.Y;
            } else if (!arg4) {
               double d13 = Math.pow(arg5, d0 * 60.0);
               double d14 = Math.pow(arg7, d0 * 60.0);
               this.Y = new class_243(
                  arg1.field_1352 + (this.Y.field_1352 - arg1.field_1352) * d13,
                  arg1.field_1351 + (this.Y.field_1351 - arg1.field_1351) * d14,
                  arg1.field_1350 + (this.Y.field_1350 - arg1.field_1350) * d13
               );
               return this.Y;
            } else {
               double PDoubleOps = arg1.field_1352 - this.Y.field_1352;
               double d2 = arg1.field_1350 - this.Y.field_1350;
               double d3 = Math.hypot(PDoubleOps, d2);
               double VoidPredicate3 = Math.max(arg9 * d0, d3 - 1.0);
               double Obf_37bd83b7 = !(d3 <= VoidPredicate3) && !(d3 < 1.0E-5) ? VoidPredicate3 / d3 : 1.0;
               double d6 = this.Y.field_1351;
               if (Math.abs(arg1.field_1351 - d6) > 6.0) {
                  double Obf_e9a65e8b = arg11 * d0 * 4.0;
                  d6 += Math.clamp(arg1.field_1351 - d6, -Obf_e9a65e8b, Obf_e9a65e8b);
                  this.k = 0.0;
               } else {
                  double d15 = 2.0 / Math.max(0.06, 0.42 / Math.max(0.1, arg11));
                  double d8 = d15 * d0;
                  double d9 = 1.0 / (1.0 + d8 + 0.48 * d8 * d8 + 0.235 * d8 * d8 * d8);
                  double d10 = d6 - arg1.field_1351;
                  double d11 = (this.k + d15 * d10) * d0;
                  this.k = (this.k - d15 * d11) * d9;
                  double d12 = arg1.field_1351 + (d10 + d11) * d9;
                  if (arg1.field_1351 - d6 > 0.0 == d12 > arg1.field_1351) {
                     d12 = arg1.field_1351;
                     this.k = 0.0;
                  }

                  d6 = d12;
               }

               this.Y = new class_243(this.Y.field_1352 + PDoubleOps * Obf_37bd83b7, d6, this.Y.field_1350 + d2 * Obf_37bd83b7);
               return this.Y;
            }
         }
      }
   }
}
