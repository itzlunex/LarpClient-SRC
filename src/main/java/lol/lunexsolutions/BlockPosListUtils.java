package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2338;

public final class BlockPosListUtils {
   public static final int F = 4;
   public static final double N = 0.06;
   public static final double o = 0.06;
   public static final double W = 0.18;
   private final List<BlockPosListUtils.Type_b> q = new ArrayList<>(4);
   private double c = 0.0 / 0.0;

   public void gAsVoid() {
      this.q.clear();
      this.c = 0.0 / 0.0;
   }

   public List<BlockPosListUtils.Type_s> BlockPosListUtils(class_2338 arg1, double arg2) {
      return this.ZAsList(arg1, arg2, 0.06, 0.18);
   }

   public List<BlockPosListUtils.Type_s> ZAsList(class_2338 arg1, double arg2, double arg4, double arg6) {
      arg4 = Math.clamp(arg4, 0.0, 3.0);
      arg6 = Math.clamp(arg6, 0.01, 2.0);
      double d0 = arg4 + arg6;
      if (arg2 < this.c || arg2 - this.c > 1.0) {
         this.gAsVoid();
      }

      this.c = arg2;
      this.q.removeIf(var4x -> arg2 - var4x.w >= d0);
      if (arg1 != null) {
         BlockPosListUtils.Type_b BlockPosListUtils$type_b = this.q.stream().filter(var1xx -> var1xx.H.equals(arg1)).findFirst().orElse(null);
         if (BlockPosListUtils$type_b == null) {
            if (this.q.size() == 4) {
               this.q.removeFirst();
            }

            this.q.add(new BlockPosListUtils.Type_b(arg1, arg2));
         } else {
            if (arg2 - BlockPosListUtils$type_b.w > arg4) {
               BlockPosListUtils$type_b.l = xAsDouble(BlockPosListUtils$type_b, arg2, arg4, arg6);
               BlockPosListUtils$type_b.O = arg2;
            }

            BlockPosListUtils$type_b.w = arg2;
            this.q.remove(BlockPosListUtils$type_b);
            this.q.add(BlockPosListUtils$type_b);
         }
      }

      ArrayList arraylist = new ArrayList(this.q.size());

      for (BlockPosListUtils.Type_b BlockPosListUtils$type_b : this.q) {
         double PDoubleOps = xAsDouble(BlockPosListUtils$type_b, arg2, arg4, arg6);
         if (PDoubleOps > 0.001) {
            arraylist.add(new BlockPosListUtils.Type_s(BlockPosListUtils$type_b.H, PDoubleOps));
         }
      }

      return List.copyOf(arraylist);
   }

   private static double xAsDouble(BlockPosListUtils.Type_b arg0, double arg1, double arg3, double arg5) {
      return (arg0.l + (1.0 - arg0.l) * xAsDouble((arg1 - arg0.O) / 0.06)) * (1.0 - xAsDouble((arg1 - arg0.w - arg3) / arg5));
   }

   private static double xAsDouble(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return arg0 * arg0 * (3.0 - 2.0 * arg0);
   }

   private static final class Type_b {
      final class_2338 H;
      double O;
      double l;
      double w;

      Type_b(class_2338 arg1, double arg2) {
         this.H = arg1.method_10062();
         this.O = this.w = arg2;
      }
   }

   public record Type_s(class_2338 pos, double alpha) {
   }
}
