package com.larpclient;

import com.larpclient.module.AnchorTap;
import com.larpclient.module.AutoCrystal;
import com.larpclient.module.Criticals;
import com.larpclient.module.Module;
import com.larpclient.module.RodSwap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2831;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class BlockPlaceQueue {
   private static final List<BlockPlaceQueue.Type_p> s = new ArrayList<>();
   private static boolean F;
   private static boolean c;
   private static final List<BlockPlaceQueue.Type_c> L = new ArrayList<>();
   private static BlockPlaceQueue.Type_c K;
   private static int j;
   private static long M = -9223372036854775808L;
   private static final Set<Integer> y = new HashSet<>();
   private static String R;
   private static boolean f;

   public static void UAsVoid(Module arg0, Runnable arg1, BooleanSupplier arg2) {
      s.add(new BlockPlaceQueue.Type_p(arg0, arg1, arg2));
   }

   public static boolean nAsBoolean(Module arg0) {
      XAsVoid();
      return tAsBoolean(arg0) && (R == null || R.equals(arg0.getName()));
   }

   public static boolean VAsBoolean(Module arg0, Runnable arg1, BooleanSupplier arg2) {
      if (false) {
         return false;
      } else {
         XAsVoid();
         if (arg0 != null
            && arg0.isRuntimeActive()
            && jAsBoolean()
            && arg2.getAsBoolean()
            && K == null
            && !F
            && y.isEmpty()
            && (R == null || R.equals(arg0.getName()))) {
            R = arg0.getName();
            F = true;
            c = true;

            try {
               arg1.run();
            } finally {
               c = false;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static boolean ZAsBoolean(Module arg0, class_1297 arg1, double arg2) {
      XAsVoid();
      if (arg0 != null && arg1 != null && arg0.isRuntimeActive() && K == null && !F && LAsBoolean(arg0.getName(), arg1) && nAsBoolean(arg1, arg2)) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         BlockPlaceQueue.Type_c b_$type_c = new BlockPlaceQueue.Type_c(arg0, arg1, arg2, false, () -> true, 1);
         GAsVoid(b_$type_c);
         return PacketQueueHelper.BAsBoolean(class_310.field_1724);
      } else {
         return false;
      }
   }

   public static boolean WAsBoolean(Module arg0, class_1297 arg1, Runnable arg2) {
      if (false) {
         return false;
      } else {
         XAsVoid();
         if (arg0 != null && arg1 != null && arg0.isRuntimeActive() && tAsBoolean(arg0) && K == null && !F && YAsBoolean(arg0.getName(), arg1)) {
            f = true;

            try {
               arg2.run();
            } finally {
               f = false;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static boolean DAsBoolean(Module arg0, class_1297 arg1, Runnable arg2) {
      XAsVoid();
      if (arg0 != null && arg1 != null && arg0.isRuntimeActive() && tAsBoolean(arg0) && y.contains(arg1.method_5628())) {
         f = true;

         try {
            arg2.run();
         } finally {
            f = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean EAsBoolean() {
      return f || c;
   }

   public static boolean JAsBoolean() {
      if (!jAsBoolean()) {
         return false;
      } else {
         XAsVoid();
         if (c) {
            return true;
         } else if (AnchorTap.YAsBoolean()) {
            return false;
         } else if (K != null || R != null && !R.equals("Manual")) {
            return false;
         } else {
            F = true;
            R = "Manual";
            return true;
         }
      }
   }

   public static boolean PAsBoolean() {
      return SAsBoolean() && class_310.method_1551().field_1755 == null;
   }

   private static boolean SAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null
         && class_310.field_1687 != null
         && class_310.field_1761 != null
         && class_310.field_1724.method_5805()
         && !class_310.field_1724.method_7325();
   }

   public static boolean jAsBoolean() {
      return PAsBoolean() && !FreecamCamera.oAsBoolean();
   }

   public static boolean tAsBoolean(Module arg0) {
      return fAsBoolean(arg0) && !FreecamCamera.oAsBoolean();
   }

   public static boolean fAsBoolean(Module arg0) {
      return SAsBoolean() && AAsBoolean(class_310.method_1551().field_1755 != null, arg0);
   }

   public static boolean AAsBoolean(boolean arg0, Module arg1) {
      return !arg0 || arg1 != null && arg1.isRuntimeActive() && arg1.allowsScreenInteractions();
   }

   public static boolean NAsBoolean() {
      return !L.isEmpty() || !s.isEmpty() || K != null;
   }

   public static void KAsVoid() {
      L.clear();
      s.clear();
      XAsVoid();
   }

   private static void XAsVoid() {
      class_638 class_638 = class_310.method_1551().field_1687;
      if (class_638 != null) {
         uAsVoid(class_638.method_75260());
      }
   }

   private static void uAsVoid(long arg0) {
      if (M != arg0) {
         M = arg0;
         y.clear();
         R = null;
         F = false;
      }
   }

   public static void AAsVoid() {
      InventorySlotHelper.tAsVoid();
      BlockPlacementController.dAsVoid();
      L.clear();
      s.clear();
      F = false;
      c = false;
      K = null;
      y.clear();
      R = null;
      M = -9223372036854775808L;
      f = false;
   }

   public static void KAsVoid(Module arg0) {
      L.removeIf(arg1 -> arg1.source == arg0);
      s.removeIf(arg1 -> arg1.source == arg0);
      if (K != null && K.source == arg0) {
         K = null;
      }
   }

   public static void zAsVoid(Module arg0, class_1297 arg1, double arg2, boolean arg4, BooleanSupplier arg5) {
      BAsVoid(arg0, arg1, arg2, arg4, arg5, 1);
   }

   public static void BAsVoid(Module arg0, class_1297 arg1, double arg2, boolean arg4, BooleanSupplier arg5, int arg6) {
      L.add(new BlockPlaceQueue.Type_c(arg0, arg1, arg2, arg4, arg5, arg6));
   }

   public static void zAsVoid(Module arg0, class_1297 arg1, double arg2, BooleanSupplier arg4, Supplier<float[]> arg5, Runnable arg6) {
      L.add(new BlockPlaceQueue.Type_c(arg0, arg1, arg2, false, arg4, 1, arg5, arg6, var0x -> {}));
   }

   public static double HAsDouble(class_1297 arg0) {
      return TextWrapHelper.lAsDouble(class_310.method_1551().field_1724.method_33571(), arg0.method_5829());
   }

   public static boolean nAsBoolean(class_1297 arg0, double arg1) {
      class_746 class_746 = class_310.method_1551().field_1724;
      return class_746 != null && eAsBoolean(arg0, arg1, class_746.method_5720());
   }

   public static void tAsVoid(Module arg0, class_1297 arg1, double arg2, boolean arg4, BooleanSupplier arg5, int arg6, Runnable arg7, Consumer<String> arg8) {
      L.add(new BlockPlaceQueue.Type_c(arg0, arg1, arg2, arg4, arg5, arg6, null, arg7, arg8));
   }

   public static boolean VAsBoolean() {
      return class_310.method_1551().field_1724 != null && class_310.method_1551().field_1724.method_7261(0.0F) >= 1.0F;
   }

   public static double MAsDouble(double arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      return class_746 == null ? 0.0 : Math.max(0.0, Math.min(arg0, class_746.method_55755()));
   }

   public static boolean eAsBoolean(class_1297 arg0, double arg1, class_243 arg3) {
      return MAsString(arg0, arg1, arg3) == null;
   }

   public static String MAsString(class_1297 arg0, double arg1, class_243 arg3) {
      if (!jAsBoolean() || arg0 == null) {
         return "interaction ownership";
      } else if (RodSwap.DAsBoolean()) {
         return "temporary rod selection";
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (arg0 != class_310.field_1724
            && arg0.method_73183() == class_310.field_1687
            && arg0.method_5805()
            && !arg0.method_31481()
            && !arg0.method_7325()
            && arg0.method_5863()) {
            double d0 = MAsDouble(arg1);
            class_243 class_243 = class_310.field_1724.method_33571();
            if (HAsDouble(arg0) > d0 + 1.0E-7) {
               return "range";
            } else {
               Optional optional = TextWrapHelper.iAsOptional(class_243, arg3, arg0.method_5829(), d0);
               if (optional.isEmpty()) {
                  return "alignment";
               } else {
                  return QAsBoolean(arg0, class_243, (class_243)optional.get(), CAsList(arg0, class_243)) ? null : "obstruction";
               }
            }
         } else {
            return "target invalid";
         }
      }
   }

   private static List<class_1297> CAsList(class_1297 arg0, class_243 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1687.method_8335(class_310.field_1724, arg0.method_5829().method_991(new class_238(arg1, arg1)).method_1014(1.0));
   }

   private static boolean QAsBoolean(class_1297 arg0, class_243 arg1, class_243 arg2, List<class_1297> arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_3965 class_3965 = class_310.field_1687.method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, class_310.field_1724));
      if (class_3965.method_17783() != class_240.field_1333 && arg1.method_1025(class_3965.method_17784()) + 1.0E-7 < arg1.method_1025(arg2)) {
         return false;
      } else {
         for (class_1297 class_1297 : arg3) {
            if (class_1297 != arg0 && class_1297.method_5863() && !class_1297.method_7325() && TextWrapHelper.EAsBoolean(arg1, arg2, class_1297.method_5829())) {
               return false;
            }
         }

         return true;
      }
   }

   public static class_3965 TAsBlockHitResult(class_2338 arg0, double arg1) {
      return !jAsBoolean() ? null : eAsBlockHitResult(arg0, arg1, class_310.method_1551().field_1724.method_5720());
   }

   public static class_3965 eAsBlockHitResult(class_2338 arg0, double arg1, class_243 arg3) {
      if (!jAsBoolean()) {
         return null;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         double d0 = Math.max(0.0, Math.min(arg1, class_310.field_1724.method_55754()));
         class_243 class_243 = class_310.field_1724.method_33571();
         class_243 class_243x = class_243.method_1019(arg3.method_1029().method_1021(d0));
         class_3965 class_3965 = class_310.field_1687
            .method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, class_310.field_1724));
         if (class_3965.method_17783() == class_240.field_1332 && class_3965.method_17777().equals(arg0)) {
            for (class_1297 class_1297 : class_310.field_1687.method_8335(class_310.field_1724, new class_238(class_243, class_243x).method_1014(1.0))) {
               if (class_1297.method_5863() && !class_1297.method_7325() && TextWrapHelper.EAsBoolean(class_243, class_3965.method_17784(), class_1297.method_5829())) {
                  return null;
               }
            }

            return class_3965;
         } else {
            return null;
         }
      }
   }

   public static Optional<class_243> nAsOptional(class_1297 arg0, double arg1, class_243 arg3, class_243 arg4) {
      if (jAsBoolean() && arg0 != null && !(HAsDouble(arg0) > arg1 + 1.0E-7)) {
         class_243 class_243 = class_310.method_1551().field_1724.method_33571();
         List list = CAsList(arg0, class_243);
         return com.larpclient.EntityOutlineHelper.bAsOptional(arg0.method_5829(), class_243, arg3, arg4, var5xx -> {
            Optional optional = TextWrapHelper.iAsOptional(class_243, var5xx.method_1020(class_243), arg0.method_5829(), arg1);
            return optional.isPresent() && QAsBoolean(arg0, class_243, (class_243)optional.get(), list);
         });
      } else {
         return Optional.empty();
      }
   }

   public static int bAsInt(String arg0) {
      return switch (arg0) {
         case "Aura" -> 4;
         case "AutoCart" -> 5;
         case "AutoCrystal" -> 6;
         case "Auto MLG" -> 7;
         case "Auto Pearl Catch" -> 8;
         case "Wind Charge Hop" -> 8;
         case "TriggerBot" -> 2;
         case "AutoClicker" -> 1;
         case "Scaffold" -> 1;
         case "Auto Drain" -> 1;
         case "Rod Swap" -> 0;
         default -> 5;
      };
   }

   private static class_243 HAsVec3d(BlockPlaceQueue.Type_c arg0) {
      if (arg0.aim != null) {
         float[] afloat = arg0.aim.get();
         return class_243.method_1030(afloat[1], afloat[0]);
      } else {
         return class_310.method_1551().field_1724.method_5720();
      }
   }

   public static void wAsVoid() {
      XAsVoid();
      if (jAsBoolean()) {
         AutoCrystal autocrystal = AutoCrystal.vAsAutoCrystal();
         if (autocrystal != null) {
            autocrystal.LAsVoid();
         }

         BlockPlacementController.wAsVoid();
      }
   }

   private static boolean xAsBoolean(BlockPlaceQueue.Type_c arg0) {
      Object object = null;
      if ((arg0.source == null || arg0.source.isRuntimeActive()) && arg0.valid.getAsBoolean()) {
         if (arg0.cooldown && !VAsBoolean()) {
            object = "cooldown";
         } else {
            object = MAsString(arg0.target, arg0.range, HAsVec3d(arg0));
         }
      } else {
         object = "intent expired / item use";
      }

      if (object != null) {
         arg0.rejected.accept((String)object);
      }

      return object == null;
   }

   public static void aAsVoid() {
      if (true) {
         XAsVoid();
         if (SAsBoolean() && !FreecamCamera.oAsBoolean()) {
            if (!PAsBoolean()) {
               L.clear();
               K = null;
               BlockPlacementController.dAsVoid();
            }

            class_310 class_310 = net.minecraft.class_310.method_1551();
            L.sort(Comparator.<BlockPlaceQueue.Type_c>comparingInt(var0x -> bAsInt(var0x.source.getName())).reversed());
            if (K != null) {
               int i = !s.stream()
                        .anyMatch(
                           var0x -> var0x.source.isRuntimeActive() && var0x.valid.getAsBoolean() && bAsInt(var0x.source.getName()) > bAsInt(iAsString(K))
                        )
                     && xAsBoolean(K)
                     && Criticals.dAsBoolean()
                     && (class_310.field_1724.field_6012 == j || !class_310.field_1724.method_24828())
                     && L.stream().noneMatch(var0x -> xAsBoolean(var0x) && bAsInt(iAsString(var0x)) > bAsInt(iAsString(K)))
                  ? 1
                  : 0;
               switch (WorldTimeHelper.UAsMk_Type_g(class_310.field_1724.field_6012 - j, i != 0, Criticals.yAsBoolean())) {
                  case CANCEL:
                     K.rejected.accept("critical delay cancelled");
                     K = null;
                     break;
                  case READY:
                     GAsVoid(K);
                     K = null;
                     break;
                  case WAIT:
                     L.clear();
                     s.clear();
                     return;
               }
            }

            s.sort(Comparator.<BlockPlaceQueue.Type_p>comparingInt(var0x -> bAsInt(var0x.source.getName())).reversed());

            for (BlockPlaceQueue.Type_c b_$type_c : List.copyOf(L)) {
               if (s.stream()
                  .anyMatch(
                     var1x -> var1x.source.isRuntimeActive() && var1x.valid.getAsBoolean() && bAsInt(var1x.source.getName()) > bAsInt(iAsString(b_$type_c))
                  )) {
                  b_$type_c.rejected.accept("interaction ownership");
               } else if (!LAsBoolean(iAsString(b_$type_c), b_$type_c.target) || y.size() >= b_$type_c.limit) {
                  b_$type_c.rejected.accept("interaction ownership");
               } else if (xAsBoolean(b_$type_c)) {
                  if (JAsBoolean(b_$type_c)) {
                     break;
                  }

                  GAsVoid(b_$type_c);
               }
            }

            L.clear();
            if (K == null && !F) {
               for (BlockPlaceQueue.Type_p b_$type_p : List.copyOf(s)) {
                  if (tAsBoolean(b_$type_p.source)
                     && b_$type_p.source.isRuntimeActive()
                     && b_$type_p.valid.getAsBoolean()
                     && (R == null || R.equals(b_$type_p.source.getName()))) {
                     R = b_$type_p.source.getName();
                     F = true;
                     c = true;

                     try {
                        b_$type_p.action.run();
                        break;
                     } finally {
                        c = false;
                     }
                  }
               }
            }

            s.clear();
         } else {
            AAsVoid();
         }
      }
   }

   private static String iAsString(BlockPlaceQueue.Type_c arg0) {
      return arg0.source == null ? "Manual" : arg0.source.getName();
   }

   private static boolean JAsBoolean(BlockPlaceQueue.Type_c arg0) {
      if (arg0.target instanceof class_1309 && Criticals.qAsBoolean()) {
         arg0.rejected.accept("critical delay");
         K = arg0;
         j = class_310.method_1551().field_1724.field_6012;
         return true;
      } else {
         return false;
      }
   }

   private static void GAsVoid(BlockPlaceQueue.Type_c arg0) {
      if (true && xAsBoolean(arg0) && y.size() < arg0.limit && YAsBoolean(iAsString(arg0), arg0.target)) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         int i = arg0.aim != null ? 1 : 0;
         f = true;

         try {
            if (i != 0) {
               float[] afloat = arg0.aim.get();
               class_310.field_1724
                  .field_3944
                  .method_52787(new class_2831(afloat[0], afloat[1], class_310.field_1724.method_24828(), class_310.field_1724.field_5976));
            }

            class_310.field_1761.method_2918(class_310.field_1724, arg0.target);
            class_310.field_1724.method_6104(class_1268.field_5808);
            arg0.completed.run();
         } finally {
            f = false;
            if (i != 0) {
               class_310.field_1724
                  .field_3944
                  .method_52787(
                     new class_2831(
                        class_310.field_1724.method_36454(),
                        class_310.field_1724.method_36455(),
                        class_310.field_1724.method_24828(),
                        class_310.field_1724.field_5976
                     )
                  );
            }
         }
      }
   }

   private static boolean LAsBoolean(String arg0, class_1297 arg1) {
      return (R == null || R.equals(arg0)) && !y.contains(arg1.method_5628());
   }

   private static boolean YAsBoolean(String arg0, class_1297 arg1) {
      if (!LAsBoolean(arg0, arg1)) {
         return false;
      } else {
         R = arg0;
         y.add(arg1.method_5628());
         return true;
      }
   }

   public static boolean YAsBoolean(class_1297 arg0) {
      if (!f) {
         RodSwap.xAsVoid();
      }

      if (f) {
         return true;
      } else if (!nAsBoolean(arg0, 1.7976931348623157E308)) {
         return false;
      } else {
         XAsVoid();
         if (K != null) {
            return false;
         } else {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            BlockPlaceQueue.Type_c b_$type_c = new BlockPlaceQueue.Type_c(
               null,
               arg0,
               class_310.field_1724.method_55755(),
               true,
               () -> class_310.field_1690.field_1886.method_1434()
                  && class_310.field_1765 instanceof class_3966 class_3966
                  && class_3966.method_17782() == arg0,
               1
            );
            return LAsBoolean("Manual", arg0) && !JAsBoolean(b_$type_c) ? YAsBoolean("Manual", arg0) : false;
         }
      }
   }

   public static boolean MAsBoolean() {
      return K != null;
   }

   public static boolean pAsBoolean() {
      return f;
   }

   private BlockPlaceQueue() {
   }

   private record Type_c(
      Module source,
      class_1297 target,
      double range,
      boolean cooldown,
      BooleanSupplier valid,
      int limit,
      Supplier<float[]> aim,
      Runnable completed,
      Consumer<String> rejected
   ) {
      Type_c(Module arg1, class_1297 arg2, double arg3, boolean arg5, BooleanSupplier arg6, int arg7) {
         this(arg1, arg2, arg3, arg5, arg6, arg7, null, () -> {}, arg0 -> {});
      }
   }

   private record Type_p(Module source, Runnable action, BooleanSupplier valid) {
   }
}
