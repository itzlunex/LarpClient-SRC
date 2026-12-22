package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import java.util.BitSet;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;

public class ChestStealer extends Module {
   private final NumberSetting d = this.addSetting(new NumberSetting("Delay", "Ticks between items", 2.0, 0.0, 10.0, 1.0));
   private int x;
   private class_1707 z;
   private class_1799[] a;
   private final BitSet q = new BitSet();
   private boolean N;

   public ChestStealer() {
      super("ChestStealer", "Automatically loot chests", Category.PLAYER, -1);
   }

   @Override
   public void onDisable() {
      this.LAsVoid();
   }

   private void LAsVoid() {
      this.x = 0;
      this.z = null;
      this.a = null;
      this.q.clear();
      this.N = false;
   }

   private void BAsVoid(class_1707 arg1) {
      if (arg1 != this.z) {
         this.LAsVoid();
         this.z = arg1;
      }

      int i = this.a != null && this.a.length == arg1.field_7761.size() ? 0 : 1;
      if (i == 0) {
         for (int j = 0; j < this.a.length; j++) {
            if (!class_1799.method_7973(this.a[j], arg1.method_7611(j).method_7677())) {
               i = 1;
               break;
            }
         }
      }

      if (i != 0) {
         this.a = new class_1799[arg1.field_7761.size()];

         for (int k = 0; k < this.a.length; k++) {
            this.a[k] = arg1.method_7611(k).method_7677().method_7972();
         }

         this.q.clear();
         this.N = false;
      }
   }

   private boolean AAsBoolean(class_1707 arg1, class_1799 arg2, int arg3) {
      for (int i = arg3; i < arg1.field_7761.size(); i++) {
         class_1735 class_1735 = arg1.method_7611(i);
         class_1799 class_1799 = class_1735.method_7677();
         if (class_1799.method_7960()) {
            if (class_1735.method_7680(arg2) && class_1735.method_7676(arg2) > 0) {
               return true;
            }
         } else if (arg2.method_7946() && class_1799.method_31577(arg2, class_1799) && class_1799.method_7947() < class_1735.method_7676(class_1799)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(438) == 720955839) {
         if (!(this.isInGame() && mc.field_1724.field_7512 instanceof class_1707 class_1707)) {
            this.LAsVoid();
         } else if (RecoveredRuntimeOperations.m4(AutoSell.vAsBoolean(class_1707), 0, 282876975) == 0) {
            this.LAsVoid();
         } else {
            this.BAsVoid(class_1707);
            if (RecoveredRuntimeOperations.m4(this.x, 0, 1574472075) == 0) {
               this.x = RecoveredRuntimeOperations.m4(this.x, 1, 1193557000);
            } else if (mc.field_1761 != null) {
               int j = class_1707.method_17388() * 9;
               byte b0 = 0;

               for (int i = 0; i < j; i++) {
                  class_1735 class_1735 = class_1707.method_7611(i);
                  class_1799 class_1799 = class_1735.method_7677();
                  if (!class_1799.method_7960()) {
                     b0 = 1;
                     if (!this.q.get(i) && class_1735.method_7674(mc.field_1724) && this.AAsBoolean(class_1707, class_1799, j)) {
                        this.q.set(i);
                        mc.field_1761.method_2906(class_1707.field_7763, i, 0, class_1713.field_7794, mc.field_1724);
                        this.x = this.d.getValue().intValue();
                        return;
                     }
                  }
               }

               if (b0 == 0) {
                  mc.field_1724.method_7346();
                  this.LAsVoid();
               } else if (RecoveredRuntimeOperations.m4(this.N, 0, 1706712485) == 0) {
                  this.N = true;
                  ClientLog.XAsVoid("ChestStealer", "Waiting for inventory capacity or container update");
               }
            }
         }
      }
   }
}
