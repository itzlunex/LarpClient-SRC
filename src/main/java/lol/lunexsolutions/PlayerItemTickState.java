package lol.lunexsolutions;

import java.util.function.Predicate;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class PlayerItemTickState {
   private static final VoidPredicate3 h = new VoidPredicate3();

   public static void cAsVoid(VoidPredicate3.Type_q arg0, int arg1, Predicate<class_1799> arg2) {
      final class_310 class_310 = net.minecraft.class_310.method_1551();
      final class_746 class_746 = class_310.field_1724;
      if (class_746 == null) {
         h.TextStyleHelper(arg0);
      } else {
         h.qAsVoid(arg0, new VoidPredicate3.Type_b() {
            @Override
            public Object player() {
               return class_746;
            }

            @Override
            public int tick() {
               return class_746.field_6012;
            }

            @Override
            public boolean current() {
               return class_310.field_1724 == class_746 && class_310.field_1687 == class_746.method_73183() && class_746.method_5805();
            }

            @Override
            public boolean allowed() {
               return this.current() && !class_746.method_7325() && class_310.field_1755 == null && !AuraCombatState.oAsBoolean();
            }

            @Override
            public int selected() {
               return class_746.method_31548().field_7545;
            }

            @Override
            public void select(int arg1) {
               class_746.method_31548().field_7545 = arg1;
            }

            @Override
            public boolean usable(int arg1) {
               class_1799 class_1799 = class_746.method_31548().method_5438(arg1);
               return !class_1799.method_7960() && arg2.test(class_1799);
            }

            @Override
            public boolean usingItem() {
               return class_746.method_6115();
            }

            @Override
            public boolean manualUse() {
               return ModuleKeyBinding.pAsBoolean(class_310.field_1690.field_1904);
            }

            @Override
            public void holdUse(boolean arg1) {
               class_310.field_1690.field_1904.method_23481(arg1);
            }

            @Override
            public void releaseUse() {
               int i = class_310.field_1724 != null && class_310.field_1755 == null && this.manualUse() ? 1 : 0;
               class_310.field_1690.field_1904.method_23481(i != 0);
               if (class_310.field_1724 == class_746 && class_310.field_1761 != null && class_746.method_6115() && i == 0) {
                  class_310.field_1761.method_2897(class_746);
               }
            }
         }, arg1);
      }
   }

   public static void cAsVoid(VoidPredicate3.Type_q arg0) {
      h.TextStyleHelper(arg0);
   }

   public static void yAsVoid() {
      h.ZAsVoid();
   }

   private PlayerItemTickState() {
   }
}
