package lol.lunexsolutions;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerEntityAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.KeyBindingAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.module.MCFriend;
import lol.lunexsolutions.module.Mace;
import net.minecraft.class_10185;
import net.minecraft.class_10255;
import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1322;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_640;
import net.minecraft.class_6862;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class PlayerActionHandler {
   private static class_1657 y;
   private static Object i;
   private static int m = -1;
   private static class_1309 Z;
   private static int Q;
   private static final double w = Math.toRadians(10.0);

   public static void PlayerActionHandler(class_1657 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg0 == class_310.field_1724) {
         y = arg0;
         i = class_310.field_1687;
         m = arg0.field_6012;
      }
   }

   public static boolean BAsBoolean(class_746 arg0) {
      return arg0 != null && y == arg0 && i == arg0.method_73183() && m == arg0.field_6012;
   }

   public static void kAsVoid() {
      y = null;
      i = null;
      m = -1;
      Z = null;
   }

   public static boolean eAsBoolean(class_310 arg0) {
      return FAsBoolean(arg0, AuraCombatState.Type_u.NONE);
   }

   public static boolean FAsBoolean(class_310 arg0, AuraCombatState.Type_u arg1) {
      AuraCombatState.Type_u AuraCombatState$type_u = AuraCombatState.AuraCombatState();
      return b_.jAsBoolean()
         && arg0.method_18506() == null
         && arg0.method_1569()
         && arg0.method_1560() == arg0.field_1724
         && (AuraCombatState$type_u == AuraCombatState.Type_u.NONE || AuraCombatState$type_u == arg1);
   }

   public static boolean hAsBoolean(class_310 arg0, class_746 arg1) {
      if (!arg1.method_6115()
         && !arg1.method_3144()
         && !arg0.field_1761.method_2923()
         && !fAsBoolean(arg0.field_1690.field_1831)
         && !fAsBoolean(arg0.field_1690.field_1869)) {
         class_10185 class_10185 = arg1.method_71091();
         return !(arg1.method_5854() instanceof class_10255)
            || class_10185.comp_3159() == class_10185.comp_3160() && class_10185.comp_3161() == class_10185.comp_3162();
      } else {
         return false;
      }
   }

   public static boolean fAsBoolean(class_304 arg0) {
      return ((KeyBindingAccessor)arg0).clickCount() > 0;
   }

   public static boolean BAsBoolean(class_310 arg0) {
      return fAsBoolean(arg0.field_1690.field_1886);
   }

   public static boolean IAsBoolean(class_310 arg0) {
      return arg0.field_1690.field_1904.method_1434() || fAsBoolean(arg0.field_1690.field_1904);
   }

   public static class_10185 cAsPlayerInput(class_10185 arg0) {
      return !arg0.comp_3165()
         ? arg0
         : new class_10185(arg0.comp_3159(), arg0.comp_3160(), arg0.comp_3161(), arg0.comp_3162(), arg0.comp_3163(), arg0.comp_3164(), false);
   }

   public static int kAsInt(class_310 arg0) {
      return ((MinecraftClientAccessor)arg0).attackDelay();
   }

   public static void uAsVoid(class_310 arg0, int arg1) {
      ((MinecraftClientAccessor)arg0).attackDelay(arg1);
   }

   public static void DAsVoid(class_310 arg0) {
      while (arg0.field_1690.field_1886.method_1436()) {
      }

      while (arg0.field_1690.field_1904.method_1436()) {
      }

      MinecraftClientAccessor minecraftclientaccessor = (MinecraftClientAccessor)arg0;
      minecraftclientaccessor.attackDelay(Math.max(minecraftclientaccessor.attackDelay(), 1));
      minecraftclientaccessor.useDelay(Math.max(minecraftclientaccessor.useDelay(), 2));
   }

   public static boolean FAsBoolean(class_746 arg0, class_1297 arg1) {
      if (arg1 instanceof class_1309 class_1309
         && arg1 != arg0
         && !(arg1 instanceof class_1531)
         && arg1 != arg0.method_5854()
         && class_1309.method_5805()
         && arg1.method_5732()
         && !arg1.method_31481()
         && arg1.method_73183() == arg0.method_73183()) {
         if (arg1 instanceof class_1657 class_1657) {
            if (class_1657.method_7325()
               || class_1657.method_68878()
               || !arg0.method_7256(class_1657)
               || arg0.field_3944.method_2871(class_1657.method_5667()) == null) {
               return false;
            }

            LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
            MCFriend mcfriend = lunexsolutions != null && lunexsolutions.mAsF() != null ? lunexsolutions.mAsF().EAsModule(MCFriend.class) : null;
            if (mcfriend != null && mcfriend.SAsBoolean(class_1657.method_5477().getString())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean WAsBoolean(class_746 arg0, class_243 arg1, class_243 arg2) {
      class_3965 class_3965 = arg0.method_73183().method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, arg0));
      return class_3965.method_17783() == class_240.field_1333 || arg1.method_1025(class_3965.method_17784()) >= arg1.method_1025(arg2) - 0.001;
   }

   public static class_3966 CAsEntityHitResult(class_310 arg0) {
      if (arg0.field_1724 != null && arg0.field_1687 != null) {
         class_239 class_239 = arg0.field_1724.method_76762(1.0F, arg0.field_1724);
         return class_239 instanceof class_3966 class_3966 && WAsBoolean(arg0.field_1724, arg0.field_1724.method_33571(), class_239.method_17784())
            ? class_3966
            : null;
      } else {
         return null;
      }
   }

   public static float jAsFloat(class_746 arg0) {
      return arg0.method_7261(0.5F);
   }

   public static double DoubleFormatter(class_1799 arg0) {
      double[] adouble = new double[]{0.0};
      arg0.method_57354(class_1304.field_6173, (var1xx, arg2) -> {
         if (var1xx.equals(class_5134.field_23721) && arg2.comp_2450() == class_1323.field_6328) {
            adouble[0] += arg2.comp_2449();
         }
      });
      return adouble[0];
   }

   public static boolean CAsBoolean(class_746 arg0, class_1309 arg1) {
      return jAsFloat(arg0) > 0.9F
         && arg0.field_6017 > 0.0
         && !arg0.method_24828()
         && !arg0.method_6101()
         && !arg0.method_5799()
         && !arg0.method_74025()
         && !arg0.method_5765()
         && !arg0.method_5624();
   }

   public static boolean PAsBoolean(class_1309 arg0, class_746 arg1) {
      if (!arg0.method_6115()) {
         return false;
      } else {
         class_1799 class_1799 = arg0.method_6030();
         class_10707 class_10707 = (class_10707)class_1799.method_58694(class_9334.field_56396);
         if (class_10707 != null && arg0.method_6048() + WAsInt(arg1) >= class_10707.method_67197()) {
            class_1282 class_1282 = arg1.method_48923().method_48802(arg1);
            if (class_10707.comp_3637().map(var1x -> class_1282.method_48789(var1x)).orElse(false)) {
               return false;
            } else {
               class_243 class_243 = arg1.method_73189().method_1020(arg0.method_73189()).method_18805(1.0, 0.0, 1.0).method_1029();
               double d0 = Math.acos(Math.clamp(class_243.method_1026(class_243.method_1030(0.0F, arg0.method_5791())), -1.0, 1.0));
               return class_10707.method_67202(class_1282, 1.0F, Math.max(0.0, d0 - w)) > 0.0F;
            }
         } else {
            return false;
         }
      }
   }

   public static int WAsInt(class_746 arg0) {
      class_640 class_640 = arg0.field_3944.method_2871(arg0.method_5667());
      return class_640 == null ? 1 : Math.max(0, (class_640.method_2959() + 49) / 50) + 1;
   }

   public static void wAsVoid(class_1309 arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      Z = arg0;
      Q = arg0.field_6012 + Math.clamp(class_746 == null ? 3L : WAsInt(class_746) + 2, 3, 20);
   }

   public static boolean NAsBoolean(class_1309 arg0) {
      return arg0 == Z && arg0.field_6012 < Q;
   }

   public static int JAsInt(class_746 arg0) {
      int i = -1;
      double d0 = -1.0 / 0.0;

      for (int j = 0; j < class_1661.method_7368(); j++) {
         class_1799 class_1799 = arg0.method_31548().method_5438(j);
         class_10590 class_10590 = (class_10590)class_1799.method_58694(class_9334.field_55878);
         if (!class_1799.method_63692() && class_10590 != null && !(class_10590.comp_3602() <= 0.0F)) {
            double PDoubleOps = DoubleFormatter(class_1799);
            if (PDoubleOps > d0) {
               i = j;
               d0 = PDoubleOps;
            }
         }
      }

      return i;
   }

   public static boolean MAsBoolean(class_310 arg0, class_3966 arg1) {
      class_746 class_746 = arg0.field_1724;
      if (class_746 != null
         && kAsInt(arg0) <= 0
         && !BAsBoolean(class_746)
         && hAsBoolean(arg0, class_746)
         && !class_746.method_7325()
         && class_746.method_5624() == ((ClientPlayerEntityAccessor)class_746).wasSprinting()) {
         class_1799 class_1799 = class_746.method_6047();
         return !class_1799.method_57826(class_9334.field_63631)
               && class_1799.method_45435(arg0.field_1687.method_45162())
               && !class_746.method_75202(class_1799, 0)
            ? b_.ZAsBoolean(Mace.yAsMace(), arg1.method_17782(), class_746.method_55755())
            : false;
      } else {
         return false;
      }
   }

   private PlayerActionHandler() {
   }
}
