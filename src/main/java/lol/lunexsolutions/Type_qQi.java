package lol.lunexsolutions;

import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_1676;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Type_qQi implements Obf_aad924ac.Type_q {
   private final class_1937 Z;
   private final class_1297 W;

   public Type_qQi(class_1937 arg1, class_1297 arg2) {
      this.Z = arg1;
      this.W = arg2;
   }

   @Override
   public double clip(class_243 arg1, class_243 arg2) {
      double d0 = arg1.method_1022(arg2);
      if (d0 < 1.0E-7) {
         return 1.0;
      } else {
         class_3965 class_3965 = this.Z.method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, this.W));
         double PDoubleOps = class_3965.method_17783() == class_240.field_1333 ? 1.0 : arg1.method_1022(class_3965.method_17784()) / d0;

         for (class_1297 class_1297 : this.Z
            .method_8333(
               this.W, new class_238(arg1, arg2).method_1014(1.0), arg0 -> arg0.method_49108() && !(arg0 instanceof class_1676) && !arg0.method_7325()
            )) {
            Optional optional = class_1297.method_5829().method_1014(0.3).method_992(arg1, arg2);
            if (optional.isPresent()) {
               PDoubleOps = Math.min(PDoubleOps, arg1.method_1022((class_243)optional.get()) / d0);
            }
         }

         return PDoubleOps;
      }
   }

   @Override
   public boolean water(class_243 arg1) {
      return this.Z.method_8316(class_2338.method_49638(arg1)).method_15767(class_3486.field_15517);
   }
}
