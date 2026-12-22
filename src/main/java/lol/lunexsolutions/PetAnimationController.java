package lol.lunexsolutions;

import java.util.List;
import net.minecraft.class_243;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class PetAnimationController {
   private static class_243 kAsVec3d(Matrix4fc arg0, class_243 arg1, int arg2) {
      Vector3f vector3f = arg0.transformPosition(new Vector3f((float)(arg2 * arg1.field_1352), (float)arg1.field_1351, (float)arg1.field_1350));
      return new class_243(vector3f.x, vector3f.y, vector3f.z);
   }

   public static PetAnimationController.Type_c dAsE_Type_c(float[] arg0) {
      double d0 = 1.0 / 0.0;
      double PDoubleOps = -1.0 / 0.0;

      for (int i = 0; i < arg0.length; i += 8) {
         d0 = Math.min(d0, (double)arg0[i + 1]);
         PDoubleOps = Math.max(PDoubleOps, (double)arg0[i + 1]);
      }

      if (Double.isFinite(d0 + PDoubleOps) && !(PDoubleOps - d0 < 0.02)) {
         class_243 class_243 = zAsVec3d(arg0, d0, d0 + (PDoubleOps - d0) * 0.055);
         class_243 class_243x = zAsVec3d(arg0, PDoubleOps - (PDoubleOps - d0) * 0.025, PDoubleOps);
         return new PetAnimationController.Type_c(class_243, class_243x);
      } else {
         return null;
      }
   }

   private static class_243 zAsVec3d(float[] arg0, double arg1, double arg3) {
      double d0 = 0.0;
      double PDoubleOps = 0.0;
      double d2 = 0.0;
      int i = 0;

      for (int j = 0; j < arg0.length; j += 8) {
         if (arg0[j + 1] >= arg1 && arg0[j + 1] <= arg3) {
            d0 += arg0[j];
            PDoubleOps += arg0[j + 1];
            d2 += arg0[j + 2];
            i++;
         }
      }

      return new class_243(d0 / i, PDoubleOps / i, d2 / i);
   }

   public static PetAnimationController.Type_c LAsE_Type_c(List<class_243> arg0) {
      if (arg0.size() < 4) {
         return null;
      } else {
         class_243 class_243 = net.minecraft.class_243.field_1353;

         for (class_243 class_243x : arg0) {
            class_243 = class_243.method_1019(class_243x);
         }

         class_243 = class_243.method_1021(1.0 / arg0.size());
         double Obf_e9a65e8b = 0.0;
         double d0 = 0.0;
         double PDoubleOps = 0.0;
         double d2 = 0.0;
         double d3 = 0.0;
         double VoidPredicate3 = 0.0;

         for (class_243 class_243x : arg0) {
            class_243 class_243xx = class_243x.method_1020(class_243);
            Obf_e9a65e8b += class_243xx.field_1352 * class_243xx.field_1352;
            d0 += class_243xx.field_1352 * class_243xx.field_1351;
            PDoubleOps += class_243xx.field_1352 * class_243xx.field_1350;
            d2 += class_243xx.field_1351 * class_243xx.field_1351;
            d3 += class_243xx.field_1351 * class_243xx.field_1350;
            VoidPredicate3 += class_243xx.field_1350 * class_243xx.field_1350;
         }

         class_243 class_243x = new class_243(0.6, 1.0, 0.05).method_1029();

         for (int i = 0; i < 12; i++) {
            class_243 class_243xx = new class_243(
               Obf_e9a65e8b * class_243x.field_1352 + d0 * class_243x.field_1351 + PDoubleOps * class_243x.field_1350,
               d0 * class_243x.field_1352 + d2 * class_243x.field_1351 + d3 * class_243x.field_1350,
               PDoubleOps * class_243x.field_1352 + d3 * class_243x.field_1351 + VoidPredicate3 * class_243x.field_1350
            );
            if (class_243xx.method_1027() < 1.0E-12) {
               return null;
            }

            class_243x = class_243xx.method_1029();
         }

         if (class_243x.field_1351 < 0.0) {
            class_243x = class_243x.method_1021(-1.0);
         }

         double d8 = 1.0 / 0.0;
         double Obf_37bd83b7 = -1.0 / 0.0;

         for (class_243 class_243xx : arg0) {
            double d6 = class_243xx.method_1020(class_243).method_1026(class_243x);
            d8 = Math.min(d8, d6);
            Obf_37bd83b7 = Math.max(Obf_37bd83b7, d6);
         }

         if (Obf_37bd83b7 - d8 < 0.1) {
            return null;
         } else {
            class_243 class_243xx = class_243.field_1353;
            int j = 0;

            for (class_243 class_243xxx : arg0) {
               if (class_243xxx.method_1020(class_243).method_1026(class_243x) >= Obf_37bd83b7 - (Obf_37bd83b7 - d8) * 0.025) {
                  class_243xx = class_243xx.method_1019(class_243xxx);
                  j++;
               }
            }

            class_243xx = class_243xx.method_1021(1.0 / j);
            class_243 class_243xxxx = class_243.method_1019(class_243x.method_1021(d8 + (Obf_37bd83b7 - d8) * 0.48));
            return new PetAnimationController.Type_c(class_243xxxx, class_243xx);
         }
      }
   }

   private PetAnimationController() {
   }

   public record Type_c(class_243 root, class_243 tip) {
      public PetAnimationController.Type_c transform(Matrix4fc arg1, int arg2) {
         return new PetAnimationController.Type_c(PetAnimationController.kAsVec3d(arg1, this.root, arg2), PetAnimationController.kAsVec3d(arg1, this.tip, arg2));
      }

      public double length() {
         return this.root.method_1022(this.tip);
      }
   }
}
