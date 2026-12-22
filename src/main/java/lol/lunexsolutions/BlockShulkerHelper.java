package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_238;
import net.minecraft.class_2480;
import net.minecraft.class_2504;
import net.minecraft.class_2506;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2350.class_2351;

public final class BlockShulkerHelper {
   private static final Set<class_2248> S = Set.of(
      class_2246.field_10327, class_2246.field_23152, class_2246.field_10485, class_2246.field_46797, class_2246.field_10282, class_2246.field_10502
   );
   private static final Set<class_2248> b = Set.of(
      class_2246.field_10034, class_2246.field_10380, class_2246.field_16328, class_2246.field_10312, class_2246.field_10200, class_2246.field_10228
   );
   private static final Set<class_2248> T = Set.of(
      class_2246.field_9980,
      class_2246.field_10181,
      class_2246.field_16333,
      class_2246.field_16334,
      class_2246.field_10535,
      class_2246.field_10105,
      class_2246.field_10414,
      class_2246.field_10333,
      class_2246.field_16329,
      class_2246.field_10083,
      class_2246.field_16335,
      class_2246.field_16337,
      class_2246.field_16336,
      class_2246.field_16331,
      class_2246.field_17563
   );
   private static final Set<class_2248> t = Set.of(
      class_2246.field_10033,
      class_2246.field_10285,
      class_2246.field_27115,
      class_2246.field_10085,
      class_2246.field_10205,
      class_2246.field_10201,
      class_2246.field_10234,
      class_2246.field_22108,
      class_2246.field_10002,
      class_2246.field_28892,
      class_2246.field_28900,
      class_2246.field_28896
   );

   public static boolean GAsBoolean(class_2680 arg0) {
      return (arg0.method_27852(class_2246.field_20422) || arg0.method_27852(class_2246.field_20421))
         && (Integer)arg0.method_11654(class_2741.field_20432) == 5;
   }

   public static BlockShulkerHelper.Type_k xAsQv_Type_k(class_2680 arg0, int arg1, boolean arg2) {
      class_2248 class_2248 = arg0.method_26204();
      if (class_2248 instanceof class_2480 || S.contains(class_2248) || GAsBoolean(arg0)) {
         return BlockShulkerHelper.Type_k.DEDICATED;
      } else if (arg0.method_27852(class_2246.field_10443)) {
         return arg2 ? BlockShulkerHelper.Type_k.STORAGE : BlockShulkerHelper.Type_k.DEDICATED;
      } else if (PetGeometryBuilder.contains(class_2248)) {
         return BlockShulkerHelper.Type_k.STORAGE;
      } else if (T.contains(class_2248)) {
         return BlockShulkerHelper.Type_k.UTILITY;
      } else if (!t.contains(class_2248) && !(class_2248 instanceof class_2506) && !(class_2248 instanceof class_2504)) {
         if (arg0.method_27852(class_2246.field_28888) && arg0.method_11654(class_2741.field_12496) != class_2351.field_11052) {
            return BlockShulkerHelper.Type_k.ALTERED;
         } else {
            return arg0.method_27852(class_2246.field_29031) || arg1 >= 16 && arg0.method_27852(class_2246.field_28888) ? BlockShulkerHelper.Type_k.ALTERED : BlockShulkerHelper.Type_k.NONE;
         }
      } else {
         return BlockShulkerHelper.Type_k.CRAFTED;
      }
   }

   public static enum Type_k {
      NONE,
      STORAGE,
      UTILITY,
      CRAFTED,
      ALTERED,
      DEDICATED;
   }

   public static final class Type_s {
      private final Map<Integer, BlockShulkerHelper.Type_s.Type_z> C = new HashMap<>();

      public void AAsVoid() {
         this.C.clear();
      }

      public int UAsInt() {
         return this.C.size();
      }

      public void wAsVoid(class_2680 arg1, int arg2, boolean arg3, boolean arg4) {
         this.vAsVoid(arg1, 0, arg2, 0, arg3, arg4);
      }

      public void vAsVoid(class_2680 arg1, int arg2, int arg3, int arg4, boolean arg5, boolean arg6) {
         BlockShulkerHelper.Type_k BlockShulkerHelper$type_k = BlockShulkerHelper.xAsQv_Type_k(arg1, arg3, arg5);
         if (BlockShulkerHelper$type_k != BlockShulkerHelper.Type_k.NONE && (BlockShulkerHelper$type_k != BlockShulkerHelper.Type_k.ALTERED || arg6)) {
            BlockShulkerHelper.Type_s.Type_z BlockShulkerHelper$type_s$type_z = this.C.computeIfAbsent(arg3 >> 4, var1x -> new BlockShulkerHelper.Type_s.Type_z(arg3));
            if (arg1.method_27852(class_2246.field_10443) && !arg5) {
               BlockShulkerHelper$type_s$type_z.X++;
            }

            if (BlockShulkerHelper$type_k != BlockShulkerHelper.Type_k.ALTERED) {
               BlockShulkerHelper$type_s$type_z.QAsVoid(arg2, arg3, arg4);
            }

            switch (BlockShulkerHelper$type_k) {
               case STORAGE:
                  BlockShulkerHelper$type_s$type_z.I++;
                  break;
               case UTILITY:
                  BlockShulkerHelper$type_s$type_z.i++;
                  break;
               case CRAFTED:
                  BlockShulkerHelper$type_s$type_z.L++;
                  break;
               case ALTERED:
                  BlockShulkerHelper$type_s$type_z.r++;
                  break;
               case DEDICATED:
                  BlockShulkerHelper$type_s$type_z.J++;
                  if (BlockShulkerHelper$type_s$type_z.A.isEmpty()) {
                     BlockShulkerHelper$type_s$type_z.A = arg1.method_26204().method_9518().getString();
                     BlockShulkerHelper$type_s$type_z.e = arg3;
                  }
            }
         }
      }

      public Ae zAsAe(String arg1, int arg2, int arg3) {
         return this.mAsAe(arg1, arg2, arg3, 1);
      }

      public Ae mAsAe(String arg1, int arg2, int arg3, int arg4) {
         Ae Ae = lol.lunexsolutions.Ae.EMPTY;

         for (BlockShulkerHelper.Type_s.Type_z BlockShulkerHelper$type_s$type_z : this.C.values()) {
            Ae aex = BlockShulkerHelper$type_s$type_z.hAsAe();
            boolean flag = aex.qualifies(arg1, arg2, arg3, arg4);
            boolean flag1 = Ae.qualifies(arg1, arg2, arg3, arg4);
            if (flag && !flag1 || flag == flag1 && (aex.weight() > Ae.weight() || aex.weight() == Ae.weight() && aex.sampleY() < Ae.sampleY())) {
               Ae = aex;
            }
         }

         return Ae;
      }

      private static final class Type_z {
         int I;
         int i;
         int L;
         int r;
         int J;
         int e;
         int X;
         String A = "";
         int U = 16;
         int F = 2147483647;
         int c = 16;
         int H;
         int R = -2147483648;
         int Z;

         Type_z(int arg1) {
            this.e = arg1;
         }

         void QAsVoid(int arg1, int arg2, int arg3) {
            this.U = Math.min(this.U, arg1);
            this.F = Math.min(this.F, arg2);
            this.c = Math.min(this.c, arg3);
            this.H = Math.max(this.H, arg1 + 1);
            this.R = Math.max(this.R, arg2 + 1);
            this.Z = Math.max(this.Z, arg3 + 1);
         }

         Ae hAsAe() {
            class_238 class_238 = this.F == 2147483647 ? null : new class_238(this.U, this.F, this.c, this.H, this.R, this.Z);
            return new Ae(this.I, this.i, this.L, this.r, this.J, this.e, this.A, class_238, this.X);
         }
      }
   }
}
