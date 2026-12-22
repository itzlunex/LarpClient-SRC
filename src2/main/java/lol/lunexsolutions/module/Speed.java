package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class Speed extends Module {
   private static Speed C;
   private final NumberSetting L = this.addSetting(new NumberSetting("Speed", "Speed multiplier", 1.5, 1.0, 10.0, 0.1));
   private final ModeSetting y = this.addSetting(new ModeSetting("Mode", "Speed method", "Vanilla", "Vanilla", "BHop", "Strafe", "LowHop", "Entity Collision"));
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Auto Jump", "Jump automatically", true));
   private final BooleanSetting T = this.addSetting(new BooleanSetting("Only On Ground", "Only boost when grounded", false));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Damage Boost", "Speed after taking damage", false));
   private final NumberSetting n = this.addSetting(new NumberSetting("Strafe", "Air strafe strength", 0.8, 0.1, 2.0, 0.1));
   private final BooleanSetting H = this.addSetting(new BooleanSetting("Smooth Accel", "Gradual speed increase", true));
   private final NumberSetting W = this.addSetting(
      new NumberSetting("Collision Boost", "Entity Collision only: horizontal boost per nearby entity", 0.02, 0.01, 0.06, 0.01)
   );
   private final NumberSetting u = this.addSetting(
      new NumberSetting("Collision Limit", "Entity Collision only: maximum entities contributing to the boost", 1.0, 1.0, 3.0, 1.0)
   );
   private double g;
   private String B = "";
   private boolean J;
   private int h;
   private boolean l;
   private String Y = "";
   private int a;
   private int x;

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   public Speed() {
      super("Speed", "Move faster", Category.MOVEMENT, -1);
      C = this;
      this.W.visibleWhen(() -> this.y.pAsBoolean("Entity Collision"));
      this.u.visibleWhen(() -> this.y.pAsBoolean("Entity Collision"));
      this.L.visibleWhen(() -> !this.y.pAsBoolean("Entity Collision"));
      this.f.visibleWhen(() -> this.y.pAsBoolean("BHop") || this.y.pAsBoolean("Strafe") || this.y.pAsBoolean("LowHop"));
      this.T.visibleWhen(() -> !this.y.pAsBoolean("Entity Collision"));
      this.v.visibleWhen(() -> !this.y.pAsBoolean("Entity Collision"));
      this.n.visibleWhen(() -> this.y.pAsBoolean("Strafe"));
      this.H.visibleWhen(() -> !this.y.pAsBoolean("Entity Collision"));
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(460) != 42103132) {
         throw new AuthorizationChangedException();
      } else {
         this.onDisable();
         this.Y = this.y.getValue();
      }
   }

   @Override
   public void onDisable() {
      this.JAsVoid();
      this.Y = "";
      this.a = 0;
      this.x = 0;
   }

   private void JAsVoid() {
      this.g = 0.0;
      this.B = "";
      this.h = 0;
      this.l = false;
      this.J = false;
   }

   public static void dAsVoid(class_746 arg0) {
      if (C != null && C.isRuntimeActive() && arg0 == getMc().field_1724) {
         C.a = 20;
         C.x = 0;
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(461) == 564681875) {
         this.x = 0;
         int i = RecoveredRuntimeOperations.m4(this.a, 0, 1026252360) == 0 ? 1 : 0;
         if (i != 0) {
            this.a = RecoveredRuntimeOperations.m4(this.a, 1, 1999714785);
         }

         if (this.isInGame()) {
            if (!this.Y.equals(this.y.getValue())) {
               this.JAsVoid();
               this.Y = this.y.getValue();
            }

            if (r6.VAsBoolean()
               && !TargetStrafe.HAsBoolean()
               && mc.field_1755 == null
               && !mc.field_1724.method_5799()
               && !mc.field_1724.method_5771()
               && !mc.field_1724.method_6101()) {
               class_243 class_243 = r6.JAsVec3d();
               boolean flag = mc.field_1724.method_24828();
               if (this.y.pAsBoolean("Entity Collision")) {
                  if (i == 0) {
                     this.bAsVoid(class_243);
                  }
               } else if (class_243.method_1027() != 0.0 && (!this.T.getValue() || flag)) {
                  if (!this.B.equals(this.y.getValue())) {
                     this.g = 0.0;
                     this.B = this.y.getValue();
                  }

                  int j = mc.field_1724.field_6235 > 0 ? 1 : 0;
                  if (this.v.getValue() && j != 0 && !this.l) {
                     this.h = 10;
                  }

                  int k;
                  label124: {
                     this.l = j != 0;
                     if (this.v.getValue()) {
                        k = this.h;
                        this.h = RecoveredRuntimeOperations.m4(this.h, 1, 1407476119);
                        if (k > 0) {
                           k = 1;
                           break label124;
                        }
                     }

                     k = 0;
                  }

                  this.J = k != 0;
                  if (RecoveredRuntimeOperations.m4(this.h, 0, 1422752049) == 0) {
                     this.h = 0;
                  }

                  if (!this.y.pAsBoolean("Vanilla") || flag) {
                     String arg14 = this.y.getValue();

                     double d0 = switch (arg14) {
                        case "BHop" -> 0.26;
                        case "Strafe" -> 0.28;
                        case "LowHop" -> 0.22;
                        default -> 0.13;
                     };
                     double d2 = d0 * this.L.getValue() * (this.J ? 1.15 : 1.0);
                     this.g = this.H.getValue() ? this.g + (d2 - this.g) * 0.3 : d2;
                     class_243 class_243x = mc.field_1724.method_18798();
                     class_243 class_243xx = class_243.method_1021(this.g);
                     class_243 class_243xxx = new class_243(class_243x.field_1352, 0.0, class_243x.field_1350);
                     double d1 = (this.y.pAsBoolean("Strafe") && !flag ? 0.04 * this.n.getValue() : 0.08) * yAsDouble(this.L.getValue());
                     class_243xxx = r6.PAsVec3d(class_243xxx, class_243xx, d1);
                     mc.field_1724.method_18800(class_243xxx.field_1352, class_243x.field_1351, class_243xxx.field_1350);
                     if (flag && this.f.getValue() && !this.y.pAsBoolean("Vanilla") && class_243x.field_1351 <= 0.0) {
                        if (this.y.pAsBoolean("LowHop")) {
                           mc.field_1724.method_18800(class_243xxx.field_1352, 0.32, class_243xxx.field_1350);
                        } else {
                           mc.field_1724.method_6043();
                        }
                     }
                  }
               } else {
                  this.g = 0.0;
               }
            } else {
               this.JAsVoid();
            }
         }
      }
   }

   public static double yAsDouble(double arg0) {
      return Math.max(1.0, arg0 - 4.0);
   }

   private void bAsVoid(class_243 arg1) {
      class_746 class_746 = mc.field_1724;
      if (arg1.method_1027() != 0.0
         && !class_746.method_5765()
         && !class_746.method_7325()
         && !class_746.method_31549().field_7479
         && !class_746.method_6128()
         && !class_746.method_18276()
         && class_746.field_6235 <= 0) {
         class_238 class_238 = class_746.method_5829().method_1014(0.19);

         for (class_1297 class_1297 : mc.field_1687
            .method_8333(
               class_746,
               class_238,
               arg0 -> arg0 instanceof class_1309
                  && !(arg0 instanceof class_1531)
                  && arg0.method_5805()
                  && !arg0.method_7325()
                  && !arg0.method_5765()
                  && arg0.method_5810()
            )) {
            if (class_1301.method_5911(class_1297).test(class_746) && ++this.x >= this.u.getValue().intValue()) {
               break;
            }
         }

         if (this.x != 0) {
            double d0 = Math.min(0.08, this.W.getValue() * this.x);
            class_243 class_243 = class_746.method_18798();
            class_746.method_18800(class_243.field_1352 + arg1.field_1352 * d0, class_243.field_1351, class_243.field_1350 + arg1.field_1350 * d0);
         }
      }
   }

   @Override
   public String getStatus() {
      if (!this.y.pAsBoolean("Entity Collision")) {
         return "";
      } else if (!this.isRuntimeActive()) {
         return "Inactive";
      } else if (this.a > 0) {
         return "Collision boost recovering";
      } else {
         return this.x == 0 ? "Waiting for collision" : "Collision boost active";
      }
   }
}
