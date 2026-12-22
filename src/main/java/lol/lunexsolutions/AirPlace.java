package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.NumberSetting;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class AirPlace extends ModuleNd {
   private final BooleanSetting n = this.QAsBooleanSetting("Legit", "Repeat normal crosshair placement AtEStateHelper normal use speed", false);
   private final NumberSetting l = this.HAsNumberSetting("Range", "Distance along your view to search for a supported position", 4.5, 1.0, 6.0, 0.5);
   private final NumberSetting N = this.HAsNumberSetting("Delay", "Ticks between placement attempts", 4.0, 0.0, 20.0, 1.0);
   private int C;

   public AirPlace() {
      super("Air Place", "Place held blocks along your crosshair using nearby support faces");
   }

   @Override
   public void onTick() {
      if (true) {
         if (((this.fAsBoolean()) == 0 ? 1 : 0) != 0 || !Lunexheadles.field_1690.field_1904.method_1434()) {
            BlockPlacementController.WAsVoid(this);
         } else if (((Lunexheadles.field_1724.field_6012) < (this.C) ? 1 : 0) == 0
            && ((Lunexheadles.field_1724.method_6047().method_7909() instanceof class_1747) != 0 ? 1 : 0) != 0) {
            if (this.n.getValue()) {
               if (Lunexheadles.field_1765 instanceof class_3965 class_3965 && class_3965.method_17783() == class_240.field_1332) {
                  class_2338 class_2338 = class_3965.method_17777().method_10093(class_3965.method_17780());
                  BlockPlacementController.sAsBoolean(
                     this,
                     class_2338,
                     Lunexheadles.field_1724.method_6047().method_7909(),
                     this.l.getValue(),
                     false,
                     false,
                     () -> this.fAsBoolean() && Lunexheadles.field_1690.field_1904.method_1434(),
                     var1x -> {
                        this.C = Lunexheadles.field_1724.field_6012 + Math.max(4, this.N.getValue().intValue());
                        this.TextStyleHelper(var1x ? "Placed" : "Placement rejected");
                     }
                  );
               }
            } else {
               class_2338 class_2338 = null;
               if (Lunexheadles.field_1765 instanceof class_3965 class_3965 && class_3965.method_17783() == class_240.field_1332) {
                  class_2338 class_2338x = class_3965.method_17777().method_10093(class_3965.method_17780());
                  if (((BlockPlacementController.jAsBoolean(class_2338x)) == 0 ? 1 : 0) == 0) {
                     class_2338 = class_2338x;
                  }
               }

               if (class_2338 == null) {
                  class_243 class_243 = Lunexheadles.field_1724.method_33571();
                  class_243 class_243x = Lunexheadles.field_1724.method_5720();
                  class_2338 class_2338x = null;
                  double d0 = Math.min(this.l.getValue(), Lunexheadles.field_1724.method_55754());

                  for (double PDoubleOps = 0.5; PDoubleOps <= d0; PDoubleOps += 0.25) {
                     class_2338 class_2338xx = class_2338.method_49638(class_243.method_1019(class_243x.method_1021(PDoubleOps)));
                     if (!class_2338xx.equals(class_2338x)) {
                        class_2338x = class_2338xx;
                        if (this.gAsBlockHitResult(class_2338xx) != null) {
                           class_2338 = class_2338xx;
                           break;
                        }
                     }
                  }
               }

               if (class_2338 == null) {
                  this.TextStyleHelper("No supported position along view");
               } else {
                  final class_2338 targetPos = class_2338;
                  class_2338 class_2338x = targetPos.method_10062();
                  class_1792 class_1792 = Lunexheadles.field_1724.method_6047().method_7909();
                  class_638 class_638 = Lunexheadles.field_1687;
                  class_746 class_746 = Lunexheadles.field_1724;
                  int i = Lunexheadles.field_1724.field_6012;
                  b_.UAsVoid(
                     this,
                     () -> {
                        class_3965 class_3965x = this.gAsBlockHitResult(targetPos);
                        if (class_3965x != null) {
                           boolean flag = Lunexheadles.field_1761.method_2896(Lunexheadles.field_1724, class_1268.field_5808, class_3965x).method_23665();
                           if (flag) {
                              Lunexheadles.field_1724.method_6104(class_1268.field_5808);
                           }

                           this.C = Lunexheadles.field_1724.field_6012 + Math.max(1, this.N.getValue().intValue());
                           this.TextStyleHelper(flag ? "Placed" : "Server or placement context rejected action");
                        }
                     },
                     () -> this.fAsBoolean()
                        && Lunexheadles.field_1690.field_1904.method_1434()
                        && Lunexheadles.field_1724.method_6047().method_31574(class_1792)
                        && BlockPlacementController.rAsBoolean(class_638, Lunexheadles.field_1687, class_746, Lunexheadles.field_1724, i, Lunexheadles.field_1724.field_6012)
                        && targetPos.equals(this.XAsBlockPos(targetPos))
                        && this.gAsBlockHitResult(targetPos) != null
                  );
               }
            }
         }
      }
   }

   private class_2338 XAsBlockPos(class_2338 arg1) {
      if (Lunexheadles.field_1765 instanceof class_3965 class_3965
         && class_3965.method_17783() == class_240.field_1332
         && class_3965.method_17777().method_10093(class_3965.method_17780()).equals(arg1)) {
         return arg1;
      } else {
         class_243 class_243 = Lunexheadles.field_1724.method_33571();

         for (double d0 = 0.5; d0 <= Math.min(this.l.getValue(), Lunexheadles.field_1724.method_55754()); d0 += 0.25) {
            if (class_2338.method_49638(class_243.method_1019(Lunexheadles.field_1724.method_5720().method_1021(d0))).equals(arg1)) {
               return arg1;
            }
         }

         return null;
      }
   }

   private class_3965 gAsBlockHitResult(class_2338 arg1) {
      if (BlockPlacementController.jAsBoolean(arg1) && Lunexheadles.field_1724.method_6047().method_7909() instanceof class_1747 class_1747) {
         for (class_2350 class_2350 : class_2350.values()) {
            class_2338 class_2338 = arg1.method_10093(class_2350);
            if (Lunexheadles.field_1687.method_22340(class_2338)) {
               class_2680 class_2680 = Lunexheadles.field_1687.method_8320(class_2338);
               if (!class_2680.method_45474() && !class_2680.method_26220(Lunexheadles.field_1687, class_2338).method_1110()) {
                  class_2350 class_2350x = class_2350.method_10153();
                  class_243 class_243 = net.minecraft.class_243.method_24953(class_2338)
                     .method_1031(class_2350x.method_10148() * 0.5, class_2350x.method_10164() * 0.5, class_2350x.method_10165() * 0.5);
                  double d0 = Math.min(this.l.getValue(), Lunexheadles.field_1724.method_55754());
                  if (!(Lunexheadles.field_1724.method_33571().method_1025(class_243) > d0 * d0)) {
                     class_3965 class_3965 = new class_3965(class_243, class_2350x, class_2338, false);
                     class_1750 class_1750 = new class_1750(Lunexheadles.field_1724, class_1268.field_5808, Lunexheadles.field_1724.method_6047(), class_3965);
                     if (class_1750.method_7716() && class_1750.method_8037().equals(arg1)) {
                        class_2680 class_2680x = class_1747.method_7711().method_9605(class_1750);
                        if (class_2680x != null
                           && class_2680x.method_26184(Lunexheadles.field_1687, arg1)
                           && Lunexheadles.field_1687.method_8628(class_2680x, arg1, class_3726.method_67715(Lunexheadles.field_1724))) {
                           return class_3965;
                        }
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         super.onEnable();
         this.C = 0;
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      BlockPlacementController.WAsVoid(this);
      this.C = 0;
   }
}
