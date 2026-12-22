package lol.lunexsolutions;

import lol.lunexsolutions.module.AntiTrap;
import lol.lunexsolutions.module.AutoAnchor;
import lol.lunexsolutions.module.AutoTrap;
import lol.lunexsolutions.module.AutoWeb;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.IgnoreEntity;
import lol.lunexsolutions.module.MCFriend;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Scaffold;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2304;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class BlockPlacementController {
   private static final Map<Module, BlockPlacementController.Type_e> b = new LinkedHashMap<>();
   private static final Map<Module, String> O = new HashMap<>();
   private static final Map<Module, Long> T = new HashMap<>();
   private static final class_2350[] R = new class_2350[]{
      class_2350.field_11036, class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034, class_2350.field_11033
   };

   public static boolean rAsBoolean(Object arg0, Object arg1, Object arg2, Object arg3, int arg4, int arg5) {
      int i = arg5 - arg4;
      return arg0 != null && arg0 == arg1 && arg2 != null && arg2 == arg3 && i >= 0 && i <= 1;
   }

   public static String XAsString(Module arg0) {
      return O.getOrDefault(arg0, "No supported face within native reach");
   }

   private static void Obf_5819aee9(Module arg0, String arg1) {
      O.put(arg0, arg1);
   }

   private static void uAsVoid(Module arg0, String arg1) {
      Obf_5819aee9(arg0, arg1);
      long i = System.nanoTime();
      long j = T.getOrDefault(arg0, -9223372036854775808L);
      if (j == -9223372036854775808L || i - j >= 2000000000L) {
         T.put(arg0, i);
         ClientLog.GenericVoidOps(arg0.getName(), "Placement paused: {}", arg1);
      }
   }

   public static void WAsVoid(Module arg0) {
      PetGeometryBuilder.remove(arg0);
      b_.RenderKStage(arg0);
   }

   public static void dAsVoid() {
      PetGeometryBuilder.clear();
      O.clear();
      T.clear();
   }

   public static boolean tAsBoolean(Module arg0) {
      BlockPlacementController.Type_e blockplacementcontroller$type_e = PetGeometryBuilder.get(arg0);
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return blockplacementcontroller$type_e != null
         && class_310.field_1724 != null
         && rAsBoolean(
            blockplacementcontroller$type_e.world,
            class_310.field_1687,
            blockplacementcontroller$type_e.player,
            class_310.field_1724,
            blockplacementcontroller$type_e.tick,
            class_310.field_1724.field_6012
         );
   }

   public static int qAsInt(class_1792 arg0, boolean arg1) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 == null) {
         return -1;
      } else {
         int i = class_746.method_31548().method_67532();
         if (BAsBoolean(class_746.method_6047(), arg0)) {
            return i;
         } else if (BAsBoolean(class_746.method_6079(), arg0)) {
            return -2;
         } else {
            if (arg1) {
               for (int j = 0; j < 9; j++) {
                  if (BAsBoolean(class_746.method_31548().method_5438(j), arg0)) {
                     return j;
                  }
               }
            }

            return -1;
         }
      }
   }

   private static boolean BAsBoolean(class_1799 arg0, class_1792 arg1) {
      return arg1 == class_1802.field_8162 ? arg0.method_7960() : arg0.method_31574(arg1);
   }

   public static boolean jAsBoolean(class_2338 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1687 != null
         && class_310.field_1687.method_22340(arg0)
         && !class_310.field_1687.method_31606(arg0)
         && class_310.field_1687.method_8621().method_11952(arg0)
         && class_310.field_1687.method_8320(arg0).method_45474();
   }

   private static class_3965 hAsBlockHitResult(class_2338 arg0, class_243 arg1, double arg2, boolean arg4) {
      if (!b_.jAsBoolean()) {
         return null;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_243 class_243 = class_310.field_1724.method_33571();
         double d0 = Math.min(arg2, class_310.field_1724.method_55754());
         class_243 class_243x = class_243.method_1019(arg1.method_1029().method_1021(d0));
         class_3965 class_3965 = class_310.field_1687
            .method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, class_310.field_1724));
         if (class_3965.method_17783() == class_240.field_1332
            && class_3965.method_17777().equals(arg0)
            && !AntiTrap.YAsBoolean(class_310.field_1687.method_8320(arg0))) {
            if (arg4) {
               return class_3965;
            } else {
               for (class_1297 class_1297 : class_310.field_1687
                  .method_8335(class_310.field_1724, new class_238(class_243, class_3965.method_17784()).method_1014(1.0))) {
                  if (class_1297.method_5863()
                     && !class_1297.method_7325()
                     && !AntiTrap.TAsBoolean(class_1297)
                     && !IgnoreEntity.yAsBoolean(class_1297)
                     && BoxOptionalMath.EAsBoolean(class_243, class_3965.method_17784(), class_1297.method_5829())) {
                     return null;
                  }
               }

               return class_3965;
            }
         } else {
            return null;
         }
      }
   }

   public static class_3965 MAsBlockHitResult(class_2338 arg0, class_243 arg1, class_243 arg2, double arg3, boolean arg5, BlockPlacementController.Type_w arg6) {
      if (!arg6.replaceable(arg0)) {
         return null;
      } else {
         for (class_2350 class_2350 : class_2350.values()) {
            class_2338 class_2338 = arg0.method_10093(class_2350);
            if (arg6.usableSupport(class_2338)) {
               class_2350 class_2350x = class_2350.method_10153();

               for (class_243 class_243 : HAsList(class_2338, class_2350x)) {
                  class_3965 class_3965 = arg6.ray(class_2338, arg5 ? class_243.method_1020(arg1) : arg2, arg3);
                  if (class_3965 != null && class_3965.method_17780() == class_2350x && arg6.contextMatches(class_3965, arg0)) {
                     return class_3965;
                  }

                  if (!arg5) {
                     break;
                  }
               }
            }
         }

         return null;
      }
   }

   public static List<class_243> HAsList(class_2338 arg0, class_2350 arg1) {
      class_243 class_243 = net.minecraft.class_243.method_24953(arg0)
         .method_1019(new class_243(arg1.method_10148(), arg1.method_10164(), arg1.method_10165()).method_1021(0.499));
      ArrayList arraylist = new ArrayList(9);

      for (double d0 : new double[]{0.0, -0.42, 0.42}) {
         for (double PDoubleOps : new double[]{0.0, -0.42, 0.42}) {
            arraylist.add(switch (arg1.method_10166()) {
               case field_11048 -> class_243.method_1031(0.0, d0, PDoubleOps);
               case field_11052 -> class_243.method_1031(d0, 0.0, PDoubleOps);
               case field_11051 -> class_243.method_1031(d0, PDoubleOps, 0.0);
               default -> throw new MatchException(null, null);
            });
         }
      }

      return arraylist;
   }

   public static boolean CAsBoolean(class_2338 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!class_310.field_1687.method_22340(arg0)) {
         return false;
      } else {
         class_2680 class_2680 = class_310.field_1687.method_8320(arg0);
         return !class_2680.method_45474()
            && (
               class_310.field_1724.method_5715()
                  || !class_2680.method_31709() && !(class_2680.method_26204() instanceof class_4969) && !(class_2680.method_26204() instanceof class_2304)
            );
      }
   }

   public static class_3965 uAsBlockHitResult(class_2338 arg0, class_1792 arg1, double arg2, boolean arg4) {
      return HAsBlockHitResult(arg0, arg1, arg2, arg4, true);
   }

   public static class_3965 HAsBlockHitResult(class_2338 arg0, class_1792 arg1, double arg2, boolean arg4, boolean arg5) {
      if (arg1 instanceof class_1747 && b_.jAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return MAsBlockHitResult(
            arg0,
            class_310.field_1724.method_33571(),
            class_310.field_1724.method_5720(),
            Math.min(arg2, class_310.field_1724.method_55754()),
            arg4,
            new BlockPlacementController.Type_w() {
               @Override
               public boolean replaceable(class_2338 var1x) {
                  return BlockPlacementController.jAsBoolean(var1x);
               }

               @Override
               public boolean usableSupport(class_2338 var1x) {
                  return BlockPlacementController.CAsBoolean(var1x);
               }

               @Override
               public class_3965 ray(class_2338 var1x, class_243 var2x, double arg3) {
                  return BlockPlacementController.hAsBlockHitResult(var1x, var2x, arg3, true);
               }

               @Override
               public boolean contextMatches(class_3965 var1x, class_2338 var2x) {
                  return BlockPlacementController.hAsBoolean(var1x, var2x, arg1, arg5);
               }
            }
         );
      } else {
         return null;
      }
   }

   private static boolean hAsBoolean(class_3965 arg0, class_2338 arg1, class_1792 arg2, boolean arg3) {
      return kAsRe_Type_i(arg0, arg2, arg3, arg1) != null;
   }

   public static BlockPlacementController.Type_i vAsRe_Type_i(class_3965 arg0, class_1792 arg1, boolean arg2) {
      return kAsRe_Type_i(arg0, arg1, arg2, null);
   }

   private static BlockPlacementController.Type_i kAsRe_Type_i(class_3965 arg0, class_1792 arg1, boolean arg2, class_2338 arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = qAsInt(arg1, arg2);
      if (i != -1 && arg1 instanceof class_1747 class_1747) {
         class_1799 class_1799 = i == -2 ? class_310.field_1724.method_6079() : class_310.field_1724.method_31548().method_5438(i);
         class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
         class_1750 class_1750 = new class_1750(class_310.field_1724, class_1268, class_1799, arg0);
         if (!class_1750.method_7716()) {
            return null;
         } else {
            class_2338 class_2338 = class_1750.method_8037();
            if (arg3 != null && !class_2338.equals(arg3)) {
               return null;
            } else {
               class_2680 class_2680 = class_1747.method_7711().method_9605(class_1750);
               return class_2680 != null
                     && class_2680.method_26184(class_310.field_1687, class_2338)
                     && class_310.field_1687.method_8628(class_2680, class_2338, class_3726.method_67715(class_310.field_1724))
                  ? new BlockPlacementController.Type_i(class_2338, class_2680)
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   public static class_3965 BAsBlockHitResult(class_2338 arg0, class_243 arg1, double arg2) {
      return hAsBlockHitResult(arg0, arg1, arg2, true);
   }

   public static boolean sAsBoolean(
      Module arg0, class_2338 arg1, class_1792 arg2, double arg3, boolean arg5, boolean arg6, BooleanSupplier arg7, Consumer<Boolean> arg8
   ) {
      return JAsBoolean(arg0, arg1, arg2, arg3, arg5, arg6, arg7, () -> true, arg8);
   }

   public static boolean JAsBoolean(
      Module arg0,
      class_2338 arg1,
      class_1792 arg2,
      double arg3,
      boolean arg5,
      boolean arg6,
      BooleanSupplier arg7,
      BooleanSupplier arg8,
      Consumer<Boolean> arg9
   ) {
      if (qAsInt(arg2, arg6) == -1) {
         Obf_5819aee9(arg0, "Required item missing from held hands or hotbar");
         return false;
      } else {
         class_3965 class_3965 = HAsBlockHitResult(arg1, arg2, arg3, arg5, arg6);
         if (class_3965 == null) {
            Obf_5819aee9(arg0, "No valid supported face, collision-free position or aim within native reach");
            return false;
         } else {
            return nAsBoolean(arg0, arg1, class_3965, arg2, arg3, true, arg5, arg6, arg7, arg8, arg9);
         }
      }
   }

   public static boolean xAsBoolean(
      Module arg0, class_2338 arg1, class_1792 arg2, double arg3, boolean arg5, boolean arg6, BooleanSupplier arg7, Consumer<Boolean> arg8
   ) {
      if (b_.jAsBoolean() && qAsInt(arg2, arg6) != -1) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_243 class_243 = arg5 ? net.minecraft.class_243.method_24953(arg1).method_1020(class_310.field_1724.method_33571()) : class_310.field_1724.method_5720();
         class_3965 class_3965 = hAsBlockHitResult(arg1, class_243, arg3, false);
         if (class_3965 == null && arg5) {
            class_3965 = hAsBlockHitResult(arg1, class_310.field_1724.method_33571(), arg3);
         }

         return class_3965 == null ? false : nAsBoolean(arg0, arg1, class_3965, arg2, arg3, false, arg5, arg6, arg7, () -> true, arg8);
      } else {
         return false;
      }
   }

   private static class_3965 hAsBlockHitResult(class_2338 arg0, class_243 arg1, double arg2) {
      class_243 class_243 = net.minecraft.class_243.method_24953(arg0);

      for (class_2350 class_2350 : R) {
         class_243 class_243x = new class_243(class_2350.method_10148(), class_2350.method_10164(), class_2350.method_10165());
         if (!(arg1.method_1020(class_243.method_1019(class_243x.method_1021(0.5))).method_1026(class_243x) <= 0.0)) {
            for (class_243 class_243xx : HAsList(arg0, class_2350)) {
               class_3965 class_3965 = hAsBlockHitResult(arg0, class_243xx.method_1020(arg1), arg2, false);
               if (class_3965 != null && class_3965.method_17780() == class_2350) {
                  return class_3965;
               }
            }
         }
      }

      return null;
   }

   private static boolean nAsBoolean(
      Module arg0,
      class_2338 arg1,
      class_3965 arg2,
      class_1792 arg3,
      double arg4,
      boolean arg6,
      boolean arg7,
      boolean arg8,
      BooleanSupplier arg9,
      BooleanSupplier arg10,
      Consumer<Boolean> arg11
   ) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      BlockPlacementController.Type_e blockplacementcontroller$type_e = new BlockPlacementController.Type_e(
         arg0,
         arg1.method_10062(),
         arg2,
         arg3,
         arg4,
         arg6,
         arg7,
         arg9,
         arg10,
         arg11,
         class_310.field_1687,
         class_310.field_1724,
         class_310.field_1724.field_6012
      );
      PetGeometryBuilder.put(arg0, blockplacementcontroller$type_e);
      b_.UAsVoid(
         arg0,
         () -> tAsVoid(blockplacementcontroller$type_e, arg8),
         () -> JAsBoolean(blockplacementcontroller$type_e)
            && blockplacementcontroller$type_e.actionReady.getAsBoolean()
            && qAsInt(arg3, arg8) != -1
            && CAsBlockHitResult(blockplacementcontroller$type_e, arg8) != null
      );
      return true;
   }

   private static boolean JAsBoolean(BlockPlacementController.Type_e arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return PetGeometryBuilder.get(arg0.source) == arg0
         && rAsBoolean(
            arg0.world, class_310.field_1687, arg0.player, class_310.field_1724, arg0.tick, class_310.field_1724 == null ? 0 : class_310.field_1724.field_6012
         )
         && arg0.source.isRuntimeActive()
         && b_.jAsBoolean()
         && class_310.method_1569()
         && arg0.valid.getAsBoolean();
   }

   private static class_3965 CAsBlockHitResult(BlockPlacementController.Type_e arg0, boolean arg1) {
      if (!JAsBoolean(arg0)) {
         return null;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_3965 class_3965 = hAsBlockHitResult(arg0.hit.method_17777(), class_310.field_1724.method_5720(), arg0.range, arg0.place);
         if (class_3965 != null && class_3965.method_17780() == arg0.hit.method_17780()) {
            if (arg0.place && !class_310.field_1724.method_5715()) {
               class_2680 class_2680 = class_310.field_1687.method_8320(class_3965.method_17777());
               if (class_2680.method_31709() || class_2680.method_26204() instanceof class_4969 || class_2680.method_26204() instanceof class_2304) {
                  return null;
               }
            }

            if (arg0.place && (!jAsBoolean(arg0.target) || !hAsBoolean(class_3965, arg0.target, arg0.item, arg1))) {
               uAsVoid(arg0.source, "Native placement context rejects the current block position, support or entity collision");
               return null;
            } else {
               return class_3965;
            }
         } else {
            uAsVoid(arg0.source, "Current look does not reach the planned support face; check competing rotations or Crosshair aim");
            return null;
         }
      }
   }

   public static void wAsVoid() {
      PetGeometryBuilder.values().removeIf(var0x -> {
         if (JAsBoolean(var0x)) {
            return false;
         } else {
            uAsVoid(var0x.source, "Intent expired or its target, player, world, focus or pause condition changed");
            return true;
         }
      });
      Optional optional = PetGeometryBuilder.values()
         .stream()
         .filter(var0x -> var0x.visible && JAsBoolean(var0x) && b_.nAsBoolean(var0x.source))
         .max(Comparator.comparingInt(var0x -> b_.bAsInt(var0x.source.getName())));
      if (optional.isEmpty() || !(((BlockPlacementController.Type_e)optional.get()).source instanceof AutoTrap)) {
         AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOTRAP);
      }

      if (optional.isEmpty() || !(((BlockPlacementController.Type_e)optional.get()).source instanceof AutoWeb)) {
         AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOWEB);
      }

      if (optional.isEmpty() || !(((BlockPlacementController.Type_e)optional.get()).source instanceof AutoAnchor)) {
         AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOANCHOR);
      }

      if (optional.isPresent() && !(((BlockPlacementController.Type_e)optional.get()).source instanceof Scaffold)) {
         AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.SCAFFOLD);
      }

      if (!optional.isEmpty()) {
         BlockPlacementController.Type_e blockplacementcontroller$type_e = (BlockPlacementController.Type_e)optional.get();
         class_310 class_310 = net.minecraft.class_310.method_1551();
         float[] afloat = PlayerStateCheck.QAsFloatArray(class_310.field_1724.method_33571(), blockplacementcontroller$type_e.hit.method_17784());
         if (blockplacementcontroller$type_e.source instanceof BlockPlacementController.Type_n blockplacementcontroller$type_n) {
            blockplacementcontroller$type_n.aimPlacement(afloat[0], afloat[1]);
         } else {
            PlayerStateCheck.yAsVoid(PlayerStateCheck.Type_s.PLACEMENT, afloat[0], afloat[1], 1.0);
         }

         PlayerStateCheck.aAsVoid();
      }
   }

   private static void tAsVoid(BlockPlacementController.Type_e arg0, boolean arg1) {
      if (arg0.actionReady.getAsBoolean()) {
         class_3965 class_3965 = CAsBlockHitResult(arg0, arg1);
         int i = qAsInt(arg0.item, arg1);
         if (class_3965 != null && i != -1) {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            int j = class_310.field_1724.method_31548().method_67532();

            try {
               if (i >= 0) {
                  class_310.field_1724.method_31548().method_61496(i);
               }

               class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
               boolean flag = class_310.field_1761.method_2896(class_310.field_1724, class_1268, class_3965).method_23665();
               if (flag) {
                  class_310.field_1724.method_6104(class_1268);
               }

               arg0.completed.accept(flag);
            } finally {
               class_310.field_1724.method_31548().method_61496(j);
               PetGeometryBuilder.remove(arg0.source, arg0);
            }
         } else {
            uAsVoid(arg0.source, "Execution lost its valid support ray or inventory item");
         }
      }
   }

   private BlockPlacementController() {
   }

   private record Type_e(
      Module source,
      class_2338 target,
      class_3965 hit,
      class_1792 item,
      double range,
      boolean place,
      boolean visible,
      BooleanSupplier valid,
      BooleanSupplier actionReady,
      Consumer<Boolean> completed,
      Object world,
      Object player,
      int tick
   ) {
   }

   public record Type_i(class_2338 target, class_2680 state) {
   }

   public abstract static class Type_k extends Module implements BlockPlacementController.Type_n {
      protected final NumberSetting h = this.KAsNumberSetting("Range", "Placement reach capped by native block reach", 4.1, 1.0, 6.0, 0.1);
      protected final NumberSetting p = this.KAsNumberSetting("Target Range", "Search distance for survival opponents", 6.0, 1.0, 12.0, 0.5);
      protected final NumberSetting d;
      protected final ModeSetting Z;
      protected final BooleanSetting J;
      protected final BooleanSetting Q;
      protected final BooleanSetting j;
      private long k;
      private String B = "Waiting for a target";

      protected Type_k(String arg1, String arg2) {
         this(arg1, arg2, 0);
      }

      protected Type_k(String arg1, String arg2, int arg3) {
         super(arg1, arg2, Category.COMBAT, -1);
         this.d = this.KAsNumberSetting("Delay Per Action", "Ticks between native placement attempts", arg3, 0.0, 20.0, 1.0);
         this.Z = this.addSetting(new ModeSetting("Rotation", "Visible turns the player; Crosshair waits for your aim", "Visible", "Visible", "Crosshair"));
         this.J = this.UAsBooleanSetting("Auto AuraEffectDispatcher", "Use hotbar blocks and restore the selected slot", true);
         this.Q = this.UAsBooleanSetting("Pause Using Item", "Pause while eating or using an item", true);
         this.j = this.UAsBooleanSetting("Pause Mining", "Pause while the attack key is held", true);
      }

      protected void aim(float arg1, float arg2) {
         if (this.isEnabled() && true) {
            PlayerStateCheck.yAsVoid(PlayerStateCheck.Type_s.PLACEMENT, arg1, arg2, 1.0);
         }
      }

      @Override
      public final void aimPlacement(float arg1, float arg2) {
         if (this.isEnabled() && true) {
            this.aim(arg1, arg2);
         }
      }

      protected final void WAsVoid(boolean arg1) {
         this.k = Lunexheadles.field_1687.method_75260() + Math.max(1, this.d.getValue().intValue());
         this.RenderKStage(arg1 ? "Waiting for world update" : "Placement rejected; retrying");
      }

      protected final NumberSetting KAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
         return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
      }

      protected final BooleanSetting UAsBooleanSetting(String arg1, String arg2, boolean arg3) {
         return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
      }

      @Override
      public Module.Type_s getTickPhase() {
         return Module.Type_s.INTENT;
      }

      @Override
      public Set<lol.lunexsolutions.module.ModuleKeystrokesHud> getNetworkImpacts() {
         return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
      }

      protected final void RenderKStage(String arg1) {
         if (!arg1.equals(this.B) && !arg1.startsWith("Preparing") && !arg1.equals("Waiting for world update")) {
            BlockPlacementController.uAsVoid(this, arg1);
         }

         this.B = arg1;
      }

      @Override
      public String getStatus() {
         return this.B;
      }

      protected final boolean rAsBoolean() {
         return this.isEnabled() && true ? this.cAsBoolean() && Lunexheadles.field_1687.method_75260() >= this.k : false;
      }

      protected final boolean cAsBoolean() {
         return this.isEnabled() && true
            ? b_.jAsBoolean()
               && Lunexheadles.method_1569()
               && (!this.Q.getValue() || !Lunexheadles.field_1724.method_6115())
               && (!this.j.getValue() || !Lunexheadles.field_1690.field_1886.method_1434())
            : false;
      }

      protected final boolean PAsBoolean(class_2338 arg1, class_1792 arg2) {
         return this.isEnabled() && true
            ? BlockPlacementController.qAsInt(arg2, this.J.getValue()) != -1
               && BlockPlacementController.HAsBlockHitResult(arg1, arg2, this.h.getValue(), this.Z.pAsBoolean("Visible"), this.J.getValue()) != null
            : false;
      }

      protected final boolean oAsBoolean(class_1657 arg1) {
         if (arg1 != null
            && arg1 != Lunexheadles.field_1724
            && arg1.method_73183() == Lunexheadles.field_1687
            && arg1.method_5805()
            && !arg1.method_7325()
            && !arg1.method_68878()
            && !arg1.method_31481()
            && !(Lunexheadles.field_1724.method_5858(arg1) > this.p.getValue() * this.p.getValue())) {
            MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
            return mcfriend == null || !mcfriend.SAsBoolean(arg1.method_5477().getString());
         } else {
            return false;
         }
      }

      protected final class_1657 qAsPlayerEntity() {
         return Lunexheadles.field_1687.method_18456().stream().filter(this::oAsBoolean).min(Comparator.comparingDouble(Lunexheadles.field_1724::method_5858)).orElse(null);
      }

      protected final boolean LAsBoolean(class_2338 arg1, class_1792 arg2, class_1657 arg3) {
         return this.isEnabled() && true
            ? BlockPlacementController.sAsBoolean(
               this,
               arg1,
               arg2,
               this.h.getValue(),
               this.Z.pAsBoolean("Visible"),
               this.J.getValue(),
               () -> this.rAsBoolean() && this.oAsBoolean(arg3),
               this::WAsVoid
            )
            : false;
      }

      @Override
      public void onEnable() {
         if (false) {
            throw new IllegalStateException();
         } else {
            this.k = 0L;
            BlockPlacementController.T.remove(this);
            BlockPlacementController.O.remove(this);
            ClientLog.GenericVoidOps(
               this.getName(), "Native placement enabled; rotation={}, range={}, autoSwitch={}", this.Z.getValue(), this.h.getValue(), this.J.getValue()
            );
         }
      }

      @Override
      public void onDisable() {
         BlockPlacementController.WAsVoid(this);
         this.k = 0L;
         this.B = "Waiting for a target";
         ClientLog.XVoidOps(this.getName(), "Placement intents cleared");
      }
   }

   public interface Type_n {
      void aimPlacement(float arg1, float arg2);
   }

   public interface Type_w {
      boolean replaceable(class_2338 arg1);

      boolean usableSupport(class_2338 arg1);

      class_3965 ray(class_2338 arg1, class_243 arg2, double arg3);

      boolean contextMatches(class_3965 arg1, class_2338 arg2);
   }
}
