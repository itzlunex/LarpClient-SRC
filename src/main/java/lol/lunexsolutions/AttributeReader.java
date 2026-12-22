package lol.lunexsolutions;

import net.minecraft.class_1324;

public final class AttributeReader {
   private class_1324 i;
   private double C;
   private double b;

   public void dAsVoid(class_1324 arg1, double arg2) {
      if (arg1 != this.i) {
         this.Obf_863015af();
         this.i = arg1;
         if (arg1 != null) {
            this.C = arg1.method_6201();
         }
      }

      if (this.i != null) {
         if (this.i.method_6201() != this.b) {
            this.C = this.i.method_6201();
         }

         this.i.method_6192(arg2);
         this.b = arg2;
      }
   }

   public void Obf_863015af() {
      if (this.i != null && this.i.method_6201() == this.b) {
         this.i.method_6192(this.C);
      }

      this.i = null;
   }

   public void jAsVoid(class_1324 arg1) {
      if (this.i == arg1) {
         this.i = null;
      }
   }
}
