package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.PlacementPreview;
import lol.lunexsolutions.dq;
import lol.lunexsolutions.p5;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2478;
import net.minecraft.class_2350.class_2353;

public final class AutoWeb extends BlockPlacementController.Type_k implements PlacementPreview.Type_e {
   private final PlacementPreview F = new PlacementPreview(this, arg1 -> this.addSetting(arg1));
   private static AutoWeb P;
   private Object s;
   private Object z;
   private int a;
   private final BooleanSetting N = this.UAsBooleanSetting("Legs", "Place webs at the opponent's feet", true);
   private final BooleanSetting C = this.UAsBooleanSetting("Head", "Place webs at the opponent's head", true);
   private final BooleanSetting i = this.UAsBooleanSetting("Surround", "Web the lower perimeter", false);
   private final BooleanSetting G = this.UAsBooleanSetting("Upper Surround", "Web the upper perimeter", false);
   private final BooleanSetting b = this.UAsBooleanSetting("Web Predict", "Predict movement unless the target is already in webs", false);
   private final NumberSetting D = this.KAsNumberSetting("Predict Ticks", "Ticks of displacement prediction", 2.0, 0.0, 10.0, 0.5);
   private final BooleanSetting x = this.UAsBooleanSetting("Integrate With Trap", "Choose the footprint used by the active AutoTrap", false);
   private final BooleanSetting g = this.UAsBooleanSetting("Auto Sign", "Use ordinary hotbar signs at head positions instead of head webs", false);

   @Override
   public PlacementPreview placementHighlight() {
      return this.F;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(243) != 371885761) {
         throw new AuthorizationChangedException();
      } else {
         super.onEnable();
         this.F.SAsVoid();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.F.rAsVoid();
      this.fAsVoid();
   }

   public AutoWeb() {
      super("AutoWeb", "Place cobwebs around opponents");
      P = this;
      this.D.visibleWhen(this.b::getValue);
      this.Z.onChanged(arg1 -> {
         BlockPlacementController.WAsVoid(this);
         this.fAsVoid();
      });
   }

   public static AutoWeb PAsAutoWeb() {
      return P;
   }

   @Override
   protected void aim(float arg1, float arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(244) == 1582767407 && p5.fAsBoolean(p5.Type_u.AUTOWEB)) {
         super.aim(arg1, arg2);
         if (dq.CAsBoolean(dq.Type_s.PLACEMENT)) {
            this.s = mc.field_1724;
            this.z = mc.field_1687;
            this.a = mc.field_1724.field_6012;
            p5.jAsVoid(p5.Type_u.AUTOWEB);
         } else {
            this.fAsVoid();
         }
      }
   }

   private void fAsVoid() {
      this.s = this.z = null;
      p5.GAsVoid(p5.Type_u.AUTOWEB);
   }

   public boolean kAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(245) == 1811205527
         ? this.isRuntimeActive()
            && this.Z.pAsBoolean("Visible")
            && mc.field_1724 != null
            && this.s == mc.field_1724
            && this.z == mc.field_1687
            && mc.field_1724.field_6012 >= this.a
            && mc.field_1724.field_6012 - this.a <= 1
            && (!this.Q.getValue() || !mc.field_1724.method_6115())
            && (!this.j.getValue() || !mc.field_1690.field_1886.method_1434())
         : false;
   }

   public float zAsFloat(float arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(246) != 2076826430) {
         return arg1;
      } else if (this.isRuntimeActive() && p5.NAsP5_Type_u() == p5.Type_u.AUTOWEB && dq.CAsBoolean(dq.Type_s.PLACEMENT)) {
         mc.field_1724.method_5847(mc.field_1724.method_36454());
         return mc.field_1724.method_36454();
      } else {
         return arg1;
      }
   }

   private boolean HAsBoolean(class_1657 arg1) {
      for (class_2338 class_2338 : AutoTrap.rAsList(arg1, arg1.method_73189())) {
         if (mc.field_1687.method_8320(class_2338).method_27852(class_2246.field_10343)) {
            return true;
         }
      }

      return false;
   }

   private class_1792 FAsItem() {
      for (int i = 0; i < 9; i++) {
         class_1792 class_1792 = mc.field_1724.method_31548().method_5438(i).method_7909();
         if (class_1792 instanceof class_1747 class_1747 && class_1747.method_7711() instanceof class_2478) {
            return class_1792;
         }
      }

      return null;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(247) == 758141707) {
         this.F.mAsVoid(null);
         BlockPlacementController.WAsVoid(this);
         boolean flag = this.rAsBoolean();
         if (flag || this.F.dAsBoolean() && this.cAsBoolean()) {
            class_1657 class_1657 = this.qAsPlayerEntity();
            if (class_1657 == null) {
               this.KAsVoid("Waiting for a target");
            } else {
               class_243 class_243 = AutoTrap.cAsVec3d(
                  class_1657, this.b.getValue() && RecoveredRuntimeOperations.m4(this.HAsBoolean(class_1657), 0, 1582450879) == 0 ? this.D.getValue() : 0.0
               );
               List list = AutoTrap.rAsList(class_1657, class_243);
               AutoTrap autotrap = AutoTrap.oAsAutoTrap();
               if (this.x.getValue() && autotrap != null && autotrap.isRuntimeActive()) {
                  LinkedHashSet linkedhashset = new LinkedHashSet();

                  for (class_2338 class_2338 : autotrap.eAsList(class_1657)) {
                     if (class_2338.method_10264() == ((class_2338)list.getFirst()).method_10264() - 1) {
                        linkedhashset.add(class_2338.method_10084());
                     }
                  }

                  if (!linkedhashset.isEmpty()) {
                     list = new ArrayList(linkedhashset);
                  }
               }

               class_1792 class_1792 = RecoveredRuntimeOperations.m4(this.g.getValue(), 0, 395014721) == 0 ? this.FAsItem() : null;
               LinkedHashSet linkedhashset1 = new LinkedHashSet();
               LinkedHashSet linkedhashset2 = new LinkedHashSet();

               for (Object _o : list) {
                  class_2338 class_2338x = (class_2338)_o;
                  if (this.N.getValue()) {
                     linkedhashset1.add(class_2338x);
                  }

                  if (class_1792 != null) {
                     linkedhashset2.add(class_2338x.method_10084());
                  } else if (this.C.getValue()) {
                     linkedhashset1.add(class_2338x.method_10084());
                  }

                  for (class_2350 class_2350 : class_2353.field_11062) {
                     class_2338 class_2338xx = class_2338x.method_10093(class_2350);
                     if (!list.contains(class_2338xx)) {
                        if (this.i.getValue()) {
                           linkedhashset1.add(class_2338xx);
                        }

                        if (this.G.getValue()) {
                           linkedhashset1.add(class_2338xx.method_10084());
                        }
                     }
                  }
               }

               if (RecoveredRuntimeOperations.m4(BlockPlacementController.qAsInt(class_1802.field_8786, this.J.getValue()), -1, 446939309) == 0) {
                  for (Object _o : linkedhashset1) {
                     class_2338 class_2338x = (class_2338)_o;
                     if (flag ? this.LAsBoolean(class_2338x, class_1802.field_8786, class_1657) : this.PAsBoolean(class_2338x, class_1802.field_8786)) {
                        this.F.mAsVoid(class_2338x);
                        if (flag) {
                           this.KAsVoid("Preparing web placement");
                        }

                        return;
                     }
                  }
               }

               if (class_1792 != null) {
                  for (Object _o : linkedhashset2) {
                     class_2338 class_2338xx = (class_2338)_o;
                     if (flag ? this.LAsBoolean(class_2338xx, class_1792, class_1657) : this.PAsBoolean(class_2338xx, class_1792)) {
                        this.F.mAsVoid(class_2338xx);
                        if (flag) {
                           this.KAsVoid("Preparing sign placement");
                        }

                        return;
                     }
                  }
               }

               this.KAsVoid(
                  RecoveredRuntimeOperations.m4(BlockPlacementController.qAsInt(class_1802.field_8786, this.J.getValue()), -1, 486832066) == 0
                     ? "Cobwebs missing from hotbar"
                     : "No reachable empty web position: " + BlockPlacementController.XAsString(this)
               );
            }
         }
      }
   }
}
