package lol.lunexsolutions;

import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.AutoAnchor;
import lol.lunexsolutions.module.AutoCrystal;
import lol.lunexsolutions.module.AutoPearlCatch;
import lol.lunexsolutions.module.AutoTrap;
import lol.lunexsolutions.module.AutoWeb;
import lol.lunexsolutions.module.Freecam;
import lol.lunexsolutions.module.Mace;
import lol.lunexsolutions.module.Scaffold;
import lol.lunexsolutions.module.WindChargeHop;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_5498;

public final class AuraCombatState {
   private static final AuraCombatState.Type_x T = new AuraCombatState.Type_x();
   private static class_5498 r;
   private static class_5498 o;
   private static float G;
   private static float y;
   private static class_243 v = class_243.field_1353;
   private static class_243 R = class_243.field_1353;

   public static boolean fAsBoolean(AuraCombatState.Type_u arg0) {
      AuraCombatState();
      return T.CAsBoolean(arg0);
   }

   public static void jAsVoid(AuraCombatState.Type_u arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      AuraCombatState();
      if (T.CAsBoolean(arg0)) {
         if (T.s == arg0) {
            if (!DAsBoolean(arg0)) {
               ChunkRegionHelper(arg0);
            }
         } else {
            if (DAsBoolean(T.s)) {
               GenericVoidOps(T.s);
            }

            if (T.s == AuraCombatState.Type_u.NONE && !DAsBoolean(arg0)) {
               r = class_310.field_1690.method_31044();
            }

            if (T.cAsBoolean(arg0, class_310.field_1724, class_310.field_1687)) {
               G = class_310.field_1724.method_36454();
               y = class_310.field_1724.method_36455();
               o = class_310.field_1690.method_31044();
               if (DAsBoolean(arg0) && o.method_31035()) {
                  G += 180.0F;
                  y = -y;
               }

               R = v = arg0 == AuraCombatState.Type_u.FREECAM
                  ? class_310.field_1724.method_73189().method_1031(0.0, class_310.field_1724.method_18381(class_4050.field_18076), 0.0)
                  : class_310.field_1724.method_33571();
               if (!DAsBoolean(arg0)) {
                  ChunkRegionHelper(arg0);
               } else {
                  sAsVoid("acquired");
               }
            }
         }
      }
   }

   public static void GenericVoidOps(AuraCombatState.Type_u arg0) {
      if (T.s == arg0) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (DAsBoolean(arg0) && T.EAsBoolean(class_310.field_1724, class_310.field_1687, class_310.field_1724 != null && class_310.field_1724.method_5805())) {
            QuaternionDoubleMath();
            float[] afloat = sAsFloatArray(G, y, class_310.field_1690.method_31044().method_31035());
            class_310.field_1724.method_36456(afloat[0]);
            class_310.field_1724.method_36457(afloat[1]);
            if (arg0 == AuraCombatState.Type_u.SCAFFOLD) {
               class_310.field_1724.method_5847(afloat[0]);
            }

            class_310.field_1724.field_5982 = afloat[0];
            class_310.field_1724.field_6004 = afloat[1];
         }

         gAsVoid();
      }
   }

   private static boolean jAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return T.EAsBoolean(class_310.field_1724, class_310.field_1687, class_310.field_1724 != null && class_310.field_1724.method_5805())
         && class_310.field_1755 == null
         && class_310.method_1569()
         && !class_310.field_1724.method_7325();
   }

   public static void gAsVoid() {
      if (DAsBoolean(T.s)) {
         sAsVoid("released");
      }

      if (r != null) {
         class_310.method_1551().field_1690.method_31043(r);
      }

      r = null;
      o = null;
      T.XAsBoolean(T.s);
      R = v = class_243.field_1353;
      y = 0.0F;
      G = 0.0F;
   }

   public static AuraCombatState.Type_u AuraCombatState() {
      if (T.s == AuraCombatState.Type_u.SCAFFOLD) {
         Scaffold scaffold = Scaffold.FAsScaffold();
         if (!jAsBoolean() || scaffold == null || !scaffold.bAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.SCAFFOLD);
         }
      }

      if (T.s == AuraCombatState.Type_u.AUTOTRAP) {
         AutoTrap autotrap = AutoTrap.oAsAutoTrap();
         if (!jAsBoolean() || autotrap == null || !autotrap.VAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.AUTOTRAP);
         }
      }

      if (T.s == AuraCombatState.Type_u.AUTOWEB) {
         AutoWeb autoweb = AutoWeb.PAsAutoWeb();
         if (!jAsBoolean() || autoweb == null || !autoweb.kAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.AUTOWEB);
         }
      }

      if (T.s == AuraCombatState.Type_u.AUTOANCHOR) {
         AutoAnchor autoanchor = AutoAnchor.SAsAutoAnchor();
         if (!jAsBoolean() || autoanchor == null || !autoanchor.LAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.AUTOANCHOR);
         }
      }

      if (T.s == AuraCombatState.Type_u.AURA) {
         Aura aura = Aura.fAsAura();
         if (!jAsBoolean() || aura == null || !aura.wAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.AURA);
         }
      }

      if (T.s == AuraCombatState.Type_u.MACE) {
         Mace mace = Mace.yAsMace();
         if (!jAsBoolean() || mace == null || !mace.rAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.MACE);
         }
      }

      if (T.s == AuraCombatState.Type_u.AUTOCRYSTAL) {
         AutoCrystal autocrystal = AutoCrystal.vAsAutoCrystal();
         if (!jAsBoolean() || autocrystal == null || !autocrystal.zAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.AUTOCRYSTAL);
         }
      }

      if (T.s == AuraCombatState.Type_u.PEARLCATCH) {
         AutoPearlCatch autopearlcatch = AutoPearlCatch.cAsAutoPearlCatch();
         if (!jAsBoolean() || autopearlcatch == null || !autopearlcatch.NAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.PEARLCATCH);
         }
      }

      if (T.s == AuraCombatState.Type_u.WINDHOP) {
         WindChargeHop windchargehop = WindChargeHop.OAsWindChargeHop();
         if (!jAsBoolean() || windchargehop == null || !windchargehop.UAsBoolean()) {
            GenericVoidOps(AuraCombatState.Type_u.WINDHOP);
         }
      }

      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (T.s != AuraCombatState.Type_u.NONE
         && !T.EAsBoolean(class_310.field_1724, class_310.field_1687, class_310.field_1724 != null && class_310.field_1724.method_5805())) {
         gAsVoid();
      }

      if (DAsBoolean(T.s)) {
         QuaternionDoubleMath();
      }

      return T.s;
   }

   private static boolean DAsBoolean(AuraCombatState.Type_u arg0) {
      return arg0 == AuraCombatState.Type_u.AURA
         || arg0 == AuraCombatState.Type_u.MACE
         || arg0 == AuraCombatState.Type_u.AUTOTRAP
         || arg0 == AuraCombatState.Type_u.AUTOWEB
         || arg0 == AuraCombatState.Type_u.AUTOANCHOR
         || arg0 == AuraCombatState.Type_u.AUTOCRYSTAL
         || arg0 == AuraCombatState.Type_u.SCAFFOLD
         || arg0 == AuraCombatState.Type_u.PEARLCATCH
         || arg0 == AuraCombatState.Type_u.WINDHOP;
   }

   public static boolean TAsBoolean() {
      return DAsBoolean(AuraCombatState());
   }

   private static void QuaternionDoubleMath() {
      class_5498 class_5498 = class_310.method_1551().field_1690.method_31044();
      if (o != null && o.method_31035() != class_5498.method_31035()) {
         G = G + (class_5498.method_31035() ? 180.0F : -180.0F);
         y = -y;
      }

      o = class_5498;
   }

   public static boolean oAsBoolean() {
      return AuraCombatState() == AuraCombatState.Type_u.FREECAM;
   }

   public static void kAsVoid(double arg0, double arg2) {
      G += (float)arg0 * 0.15F;
      float f = oAsBoolean() ? 90.0F : 89.0F;
      y = class_3532.method_15363(y + (float)arg2 * 0.15F, -f, f);
   }

   public static float JAsFloat() {
      return G;
   }

   public static float jAsFloat() {
      return class_310.method_1551().field_1690.method_31044().method_31035() ? G - 180.0F : G;
   }

   public static float mAsFloat() {
      return y;
   }

   public static class_243 dAsVec3d(float arg0) {
      return R.method_35590(v, arg0);
   }

   public static void DAsVoid(double arg0, double arg2, boolean arg4) {
      if (true) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         R = v;
         if (oAsBoolean() && class_310.field_1755 == null && class_310.method_1569()) {
            v = FontPreset.method_1019(MovementInputVec.fAsVec3d(G, Freecam.xAsPlayerInput(), arg0, arg2, arg4));
         }
      }
   }

   private static void ChunkRegionHelper(AuraCombatState.Type_u arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_5498 class_5498 = r == null ? class_310.field_1690.method_31044() : r;
      class_5498 class_5498x = arg0 == AuraCombatState.Type_u.FREECAM
         ? (Freecam.bAsBoolean() && class_5498.method_31034() ? class_5498.field_26665 : class_5498)
         : class_5498.field_26665;
      if (class_310.field_1690.method_31044() != class_5498x) {
         class_310.field_1690.method_31043(class_5498x);
      }
   }

   public static float[] sAsFloatArray(float arg0, float arg1, boolean arg2) {
      return new float[]{arg2 ? arg0 - 180.0F : arg0, arg2 ? -arg1 : arg1};
   }

   private static void sAsVoid(String arg0) {
      if (T.s == AuraCombatState.Type_u.SCAFFOLD) {
         ClientLog.XVoidOps("Scaffold", "Independent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.AUTOTRAP) {
         ClientLog.GenericVoidOps("AutoTrap", "Independent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.AUTOWEB) {
         ClientLog.GenericVoidOps("AutoWeb", "Independent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.AUTOANCHOR) {
         ClientLog.GenericVoidOps("AutoAnchor", "Independent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.AUTOCRYSTAL) {
         ClientLog.XVoidOps("AutoCrystal", "Independent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.PEARLCATCH) {
         ClientLog.GenericVoidOps("PearlCatch", "Silent view {}", arg0);
      } else if (T.s == AuraCombatState.Type_u.WINDHOP) {
         ClientLog.GenericVoidOps("WindHop", "Silent view {}", arg0);
      } else {
         if (T.s == AuraCombatState.Type_u.AURA) {
            ClientLog.XVoidOps("Aura", "Independent view {}", arg0);
         }

         if (T.s == AuraCombatState.Type_u.MACE) {
            ClientLog.XVoidOps("Mace", "Independent view {}", arg0);
         }
      }
   }

   private AuraCombatState() {
   }

   public static enum Type_u {
      NONE,
      SCAFFOLD,
      AUTOTRAP,
      AUTOWEB,
      AUTOANCHOR,
      AURA,
      MACE,
      AUTOCRYSTAL,
      WINDHOP,
      PEARLCATCH,
      FREELOOK,
      FREECAM;
   }

   public static final class Type_x {
      private AuraCombatState.Type_u s = AuraCombatState.Type_u.NONE;
      private Object u;
      private Object T;

      public AuraCombatState.Type_u RAsP5_Type_u() {
         return this.s;
      }

      public boolean CAsBoolean(AuraCombatState.Type_u arg1) {
         if (arg1 == AuraCombatState.Type_u.SCAFFOLD) {
            return this.s == AuraCombatState.Type_u.NONE || this.s == arg1;
         } else if (OAsBoolean(arg1)) {
            return this.s == AuraCombatState.Type_u.NONE || this.s == AuraCombatState.Type_u.SCAFFOLD || OAsBoolean(this.s);
         } else if (arg1 == AuraCombatState.Type_u.AURA) {
            return this.s == AuraCombatState.Type_u.NONE || this.s == AuraCombatState.Type_u.SCAFFOLD || OAsBoolean(this.s) || this.s == arg1;
         } else if (arg1 == AuraCombatState.Type_u.MACE) {
            return this.s == AuraCombatState.Type_u.NONE || this.s == AuraCombatState.Type_u.SCAFFOLD || OAsBoolean(this.s) || this.s == AuraCombatState.Type_u.AURA || this.s == arg1;
         } else if (arg1 == AuraCombatState.Type_u.AUTOCRYSTAL) {
            return this.s == AuraCombatState.Type_u.NONE || this.s == AuraCombatState.Type_u.SCAFFOLD || OAsBoolean(this.s) || this.s == AuraCombatState.Type_u.AURA || this.s == arg1;
         } else if (arg1 == AuraCombatState.Type_u.WINDHOP) {
            return this.s != AuraCombatState.Type_u.FREELOOK && this.s != AuraCombatState.Type_u.FREECAM && this.s != AuraCombatState.Type_u.PEARLCATCH;
         } else if (arg1 != AuraCombatState.Type_u.PEARLCATCH) {
            return arg1 == AuraCombatState.Type_u.FREELOOK ? this.s != AuraCombatState.Type_u.FREECAM : true;
         } else {
            return this.s != AuraCombatState.Type_u.FREELOOK && this.s != AuraCombatState.Type_u.FREECAM;
         }
      }

      private static boolean OAsBoolean(AuraCombatState.Type_u arg0) {
         return arg0 == AuraCombatState.Type_u.AUTOTRAP || arg0 == AuraCombatState.Type_u.AUTOWEB || arg0 == AuraCombatState.Type_u.AUTOANCHOR;
      }

      public boolean cAsBoolean(AuraCombatState.Type_u arg1, Object arg2, Object arg3) {
         if (!this.CAsBoolean(arg1)) {
            return false;
         } else {
            this.s = arg1;
            this.u = arg2;
            this.T = arg3;
            return true;
         }
      }

      public boolean EAsBoolean(Object arg1, Object arg2, boolean arg3) {
         return arg1 != null && arg3 && this.u == arg1 && this.T == arg2;
      }

      public boolean XAsBoolean(AuraCombatState.Type_u arg1) {
         if (this.s != arg1) {
            return false;
         } else {
            this.s = AuraCombatState.Type_u.NONE;
            this.u = this.T = null;
            return true;
         }
      }
   }
}
