package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import java.util.List;
import java.util.Set;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1322;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_9334;
import net.minecraft.class_1322.class_1323;

public class AutoArmor extends Module {
   private int u = 0;
   private final BooleanSetting J = new BooleanSetting("Diamond", "Equip diamond armor upgrades", true);
   private final BooleanSetting h = new BooleanSetting("Netherite", "Equip netherite armor upgrades", true);
   private final BooleanSetting L = new BooleanSetting("Gold", "Equip gold armor upgrades", true);
   private final BooleanSetting P = new BooleanSetting("Iron", "Equip iron armor upgrades", true);
   private static final Set<class_1792> b = Set.of(class_1802.field_8805, class_1802.field_8058, class_1802.field_8348, class_1802.field_8285);
   private static final Set<class_1792> T = Set.of(class_1802.field_22027, class_1802.field_22028, class_1802.field_22029, class_1802.field_22030);
   private static final Set<class_1792> i = Set.of(class_1802.field_8862, class_1802.field_8678, class_1802.field_8416, class_1802.field_8753);
   private static final Set<class_1792> q = Set.of(class_1802.field_8743, class_1802.field_8523, class_1802.field_8396, class_1802.field_8660);
   private static final Set<class_1792> f = Set.of(
      class_1802.field_8283,
      class_1802.field_8873,
      class_1802.field_8218,
      class_1802.field_8313,
      class_1802.field_61343,
      class_1802.field_61344,
      class_1802.field_61345,
      class_1802.field_61346,
      class_1802.field_8090
   );

   public AutoArmor() {
      super("AutoArmor", "Automatically equip better allowed armor", Category.PLAYER, -1);
      this.addSetting(this.J);
      this.addSetting(this.h);
      this.addSetting(this.L);
      this.addSetting(this.P);
   }

   public List<Setting<?>> mAsList() {
      return List.of(this.J, this.h, this.L, this.P);
   }

   public boolean xAsBoolean(class_1799 arg1, class_1304 arg2) {
      if (!pAsBoolean(arg1, arg2)) {
         return false;
      } else {
         class_1792 class_1792 = arg1.method_7909();
         if (b.contains(class_1792)) {
            return this.J.getValue();
         } else if (T.contains(class_1792)) {
            return this.h.getValue();
         } else if (i.contains(class_1792)) {
            return this.L.getValue();
         } else {
            return q.contains(class_1792) ? this.P.getValue() : f.contains(class_1792);
         }
      }
   }

   @Override
   public void onDisable() {
      this.u = 0;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(507) == 1715587477 && this.isInGame() && mc.field_1755 == null) {
         if (RecoveredRuntimeOperations.m4(this.u, 0, 1209200748) == 0) {
            this.u = RecoveredRuntimeOperations.m4(this.u, 1, 876617749);
         } else {
            for (class_1304 class_1304 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
               int i = this.RAsInt(class_1304);
               class_1799 class_1799 = mc.field_1724.method_6118(class_1304);
               int j = HAsInt(class_1799, class_1304);
               int k = -1;
               int l = j;

               for (int i1 = 0; i1 < 36; i1++) {
                  class_1799 class_1799x = mc.field_1724.method_31548().method_5438(i1);
                  if (this.xAsBoolean(class_1799x, class_1304)) {
                     int j1 = HAsInt(class_1799x, class_1304);
                     if (j1 > l) {
                        l = j1;
                        k = i1;
                     }
                  }
               }

               if (k != -1) {
                  int k1 = mc.field_1724.field_7512.field_7763;
                  int l1 = k < 9 ? k + 36 : k;
                  mc.field_1761.method_2906(k1, l1, 0, class_1713.field_7790, mc.field_1724);
                  mc.field_1761.method_2906(k1, i, 0, class_1713.field_7790, mc.field_1724);
                  if (!class_1799.method_7960()) {
                     mc.field_1761.method_2906(k1, l1, 0, class_1713.field_7790, mc.field_1724);
                  }

                  this.u = 3;
                  return;
               }
            }
         }
      }
   }

   private static boolean pAsBoolean(class_1799 arg0, class_1304 arg1) {
      if (arg0.method_7960()) {
         return false;
      } else {
         class_1792 class_1792 = arg0.method_7909();
         if (!b.contains(class_1792) && !T.contains(class_1792) && !i.contains(class_1792) && !q.contains(class_1792) && !f.contains(class_1792)) {
            return false;
         } else {
            class_10192 class_10192 = (class_10192)arg0.method_58694(class_9334.field_54196);
            return class_10192 != null && class_10192.comp_3174() == arg1;
         }
      }
   }

   private static int HAsInt(class_1799 arg0, class_1304 arg1) {
      if (!arg0.method_7960() && pAsBoolean(arg0, arg1)) {
         double[] adouble = new double[]{0.0};
         arg0.method_57354(arg1, (var1x, var2xx) -> {
            if (var1x.method_55838(class_5134.field_23724) && var2xx.comp_2450() == class_1323.field_6328) {
               adouble[0] += var2xx.comp_2449();
            }
         });
         return (int)Math.round(adouble[0]);
      } else {
         return -1;
      }
   }

   private int RAsInt(class_1304 arg1) {
      return switch (arg1) {
         case field_6169 -> 5;
         case field_6174 -> 6;
         case field_6172 -> 7;
         case field_6166 -> 8;
         default -> -1;
      };
   }
}
