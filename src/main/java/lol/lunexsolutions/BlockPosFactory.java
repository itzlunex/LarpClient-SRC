package lol.lunexsolutions;

import java.util.Objects;
import net.minecraft.class_2338;

public final class BlockPosFactory {
   private class_2338 d;
   private Object Z;
   private Object z;
   private int b;
   private int i;
   private int q;
   private boolean y;

   public class_2338 BlockPosFactory() {
      return this.d;
   }

   public void oAsVoid() {
      this.d = null;
      this.Z = this.z = null;
      this.y = false;
   }

   public void aAsVoid(class_2338 arg1, Object arg2, Object arg3, int arg4) {
      if (!Objects.equals(this.d, arg1) || this.Z != arg2 || this.z != arg3 || arg4 - this.i != 1) {
         this.d = arg1 == null ? null : arg1.method_10062();
         this.Z = arg2;
         this.z = arg3;
         this.b = arg4;
         this.y = false;
      }

      this.i = arg4;
   }

   public boolean LAsBoolean(int arg1, int arg2, boolean arg3) {
      if (this.d == null || arg1 < this.b) {
         return false;
      } else if (!arg3) {
         this.y = false;
         return false;
      } else {
         if (!this.y) {
            this.y = true;
            this.q = arg1;
         }

         return arg1 - this.b >= Math.max(2, arg2) && arg1 - this.q >= 1;
      }
   }
}
