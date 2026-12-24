package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.qe;
import java.util.ArrayList;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;

public final class AutoTool extends Module {
   private static AutoTool n;
   private final BooleanSetting g = this.addSetting(new BooleanSetting("Switch Back", "Restore the previous slot after mining", true));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Protect Tools", "Avoid tools with only one durability remaining", true));
   private final qe.Type_q L = new qe.Type_q();
   private Object l;
   private Object D;
   private int B = -1;
   private class_1799 Y;

   public AutoTool() {
      super("AutoTool", "Select the best hotbar tool while mining", Category.PLAYER, -1);
      n = this;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(472) != 1001479861) {
         throw new AuthorizationChangedException();
      } else {
         this.L.qAsInt(-1, false);
         this.B = -1;
         this.Y = null;
         this.l = getMc().field_1687;
         this.D = getMc().field_1724;
         ClientLog.GAsVoid("AutoTool", "AutoTool active: hotbar tools, harvestability, Efficiency and durability protection");
      }
   }

   @Override
   public void onDisable() {
      this.ZAsVoid();
   }

   private boolean NAsBoolean() {
      return b_.jAsBoolean()
         && !mc.field_1724.method_68878()
         && !mc.field_1724.method_6115()
         && mc.field_1690.field_1886.method_1434()
         && mc.field_1765 instanceof class_3965 class_3965
         && class_3965.method_17783() == class_240.field_1332;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(473) == 1539950335) {
         if (this.l != getMc().field_1687 || this.D != getMc().field_1724) {
            this.L.qAsInt(-1, false);
            this.B = -1;
            this.Y = null;
            this.l = mc.field_1687;
            this.D = mc.field_1724;
         }

         if (RecoveredRuntimeOperations.m4(this.NAsBoolean(), 0, 1088603920) == 0) {
            this.ZAsVoid();
         }
      }
   }

   private void ZAsVoid() {
      if (getMc().field_1687 == this.l && mc.field_1724 == this.D && mc.field_1724 != null) {
         class_1661 class_1661 = mc.field_1724.method_31548();
         class_1661.method_61496(this.L.qAsInt(class_1661.method_67532(), this.g.getValue() && this.B >= 0 && class_1661.method_5438(this.B) == this.Y));
      } else {
         this.L.qAsInt(-1, false);
      }

      this.B = -1;
      this.Y = null;
   }

   public static boolean UAsBoolean(class_2338 arg0) {
      if (n != null && n.isEnabled() && RecoveredRuntimeOperations.m2(474) == 1841603815) {
         AutoTool autotool = n;
         if (autotool == null || !autotool.isRuntimeActive() || b_.EAsBoolean() || !autotool.NAsBoolean()) {
            return false;
         } else if (autotool.l == getMc().field_1687 && autotool.D == getMc().field_1724) {
            if (!(mc.field_1765 instanceof class_3965 class_3965 && class_3965.method_17777().equals(arg0) && mc.field_1687.method_22340(arg0))) {
               return false;
            } else if (!mc.field_1724.method_21701(mc.field_1687, arg0, mc.field_1761.method_2920()) && mc.field_1687.method_8621().method_11952(arg0)) {
               class_2680 class_2680 = mc.field_1687.method_8320(arg0);
               if (!class_2680.method_26215() && !(class_2680.method_26214(mc.field_1687, arg0) <= 0.0F)) {
                  class_1661 class_1661 = mc.field_1724.method_31548();
                  ArrayList arraylist = new ArrayList(9);

                  for (int i = 0; i < 9; i++) {
                     arraylist.add(qe.mAsQe_Type_b(class_1661.method_5438(i), class_2680, autotool.u.getValue()));
                  }

                  int k = class_1661.method_67532();
                  if (autotool.B == k && class_1661.method_5438(k) != autotool.Y) {
                     autotool.L.PAsVoid();
                  }

                  int j = autotool.L.kAsInt(k, qe.lAsInt(arraylist, k));
                  if (j != k) {
                     class_1661.method_61496(j);
                     autotool.B = j;
                     autotool.Y = class_1661.method_5438(j);
                  }

                  return j != k;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
