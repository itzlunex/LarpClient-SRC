package lol.lunexsolutions;

import net.minecraft.class_10185;
import net.minecraft.class_241;

public final class PlayerInputHelper {
   public static boolean LAsBoolean(boolean arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, float arg6, boolean arg7) {
      return arg0 && arg1 && arg2 && arg3 && !arg4 && !arg5 && Float.isFinite(arg6) && arg6 > 0.9F && arg7;
   }

   public static class_10185 ZAsPlayerInput(class_10185 arg0) {
      return new class_10185(false, arg0.comp_3160(), arg0.comp_3161(), arg0.comp_3162(), arg0.comp_3163(), arg0.comp_3164(), false);
   }

   public static class_241 eAsVec2f(class_10185 arg0) {
      return new class_241((arg0.comp_3161() ? 1 : 0) - (arg0.comp_3162() ? 1 : 0), (arg0.comp_3159() ? 1 : 0) - (arg0.comp_3160() ? 1 : 0)).method_35581();
   }

   private PlayerInputHelper() {
   }

   public static final class Type_d {
      private int e;
      private int P = -2147483648;
      private boolean H;

      public void cAsVoid(int arg1) {
         if (this.e == 0 && !this.H) {
            this.e = Math.clamp((long)arg1, 1, 3);
         }
      }

      public boolean uAsBoolean(int arg1, boolean arg2) {
         if (!arg2) {
            this.gAsVoid();
            return false;
         } else {
            if (arg1 != this.P) {
               this.P = arg1;
               this.H = this.e > 0;
               if (this.H) {
                  this.e--;
               }
            }

            return this.H;
         }
      }

      public boolean IAsBoolean(int arg1) {
         return this.H && this.P == arg1;
      }

      public boolean GAsBoolean() {
         return this.e > 0 || this.H;
      }

      public void gAsVoid() {
         this.e = 0;
         this.H = false;
         this.P = -2147483648;
      }
   }

   public static final class Type_s {
      private Object p;
      private Object I;
      private boolean t;
      private boolean f;

      public void TextStyleHelper(Object arg1, Object arg2, boolean arg3) {
         this.p = arg1;
         this.I = arg2;
         this.t = arg3;
         this.f = false;
      }

      public void ZAsVoid(Object arg1, Object arg2) {
         if (this.p == arg1 && this.I == arg2) {
            this.f = true;
         }
      }

      public boolean vAsBoolean(Object arg1, Object arg2) {
         int i = this.t && this.f && this.p == arg1 && this.I == arg2 ? 1 : 0;
         this.uAsVoid();
         return i != 0;
      }

      public void uAsVoid() {
         this.p = this.I = null;
         this.t = this.f = false;
      }
   }
}
