package lol.lunexsolutions;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_2680;
import net.minecraft.class_6880;

public final class EnchantmentHelper {
   public static EnchantmentHelper.Type_b mAsQe_Type_b(class_1799 arg0, class_2680 arg1, boolean arg2) {
      double d0 = arg0.method_7924(arg1);
      if (d0 > 1.0) {
         for (class_6880 class_6880 : arg0.method_58657().method_57534()) {
            if (class_6880.method_40225(class_1893.field_9131)) {
               int i = arg0.method_58657().method_57536(class_6880);
               d0 += (double)i * i + 1.0;
            }
         }
      }

      int j = arg2 && arg0.method_7963() && arg0.method_7936() - arg0.method_7919() <= 1 ? 0 : 1;
      return new EnchantmentHelper.Type_b(d0, !arg1.method_29291() || arg0.method_7951(arg1), j != 0);
   }

   public static int lAsInt(List<EnchantmentHelper.Type_b> arg0, int arg1) {
      int i = arg1;

      for (int j = 0; j < arg0.size(); j++) {
         EnchantmentHelper.Type_b EnchantmentHelper$type_b = arg0.get(j);
         EnchantmentHelper.Type_b EnchantmentHelper$type_bx = arg0.get(i);
         if (EnchantmentHelper$type_b.usable()
            && (
               !EnchantmentHelper$type_bx.usable()
                  || EnchantmentHelper$type_b.harvest() && !EnchantmentHelper$type_bx.harvest()
                  || EnchantmentHelper$type_b.harvest() == EnchantmentHelper$type_bx.harvest() && EnchantmentHelper$type_b.speed() > EnchantmentHelper$type_bx.speed()
            )) {
            i = j;
         }
      }

      return i;
   }

   private EnchantmentHelper() {
   }

   public record Type_b(double speed, boolean harvest, boolean usable) {
   }

   public static final class Type_q {
      private int K = -1;
      private int C = -1;
      private boolean R;

      public void PAsVoid() {
         this.K = this.C = -1;
         this.R = true;
      }

      public int kAsInt(int arg1, int arg2) {
         if (this.C >= 0 && arg1 != this.C) {
            this.PAsVoid();
         }

         if (!this.R && arg1 != arg2) {
            if (this.K < 0) {
               this.K = arg1;
            }

            this.C = arg2;
            return arg2;
         } else {
            return arg1;
         }
      }

      public int qAsInt(int arg1, boolean arg2) {
         int i = arg2 && arg1 == this.C && this.K >= 0 ? this.K : arg1;
         this.K = this.C = -1;
         this.R = false;
         return i;
      }
   }
}
