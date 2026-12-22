package lol.lunexsolutions;

import java.util.BitSet;

public final class CrosshairDrawingCodec {
   public static final int Z = 15;
   public static final int A = 7;
   private static final int G = 225;
   private static final int J = 57;
   public static final CrosshairDrawingCodec g = new CrosshairDrawingCodec(new BitSet(225));
   public static final CrosshairDrawingCodec O;
   private final BitSet W;

   private CrosshairDrawingCodec(BitSet arg1) {
      this.W = arg1;
   }

   private static int pAsInt(int arg0, int arg1) {
      if (arg0 >= 0 && arg1 >= 0 && arg0 < 15 && arg1 < 15) {
         return arg1 * 15 + arg0;
      } else {
         throw new IndexOutOfBoundsException("Cell outside the drawing");
      }
   }

   public boolean jAsBoolean(int arg1, int arg2) {
      return this.W.get(pAsInt(arg1, arg2));
   }

   public boolean QAsBoolean() {
      return this.W.isEmpty();
   }

   public int jAsInt() {
      return this.W.cardinality();
   }

   public CrosshairDrawingCodec qAsXp(int arg1, int arg2, boolean arg3) {
      int i = pAsInt(arg1, arg2);
      if (this.W.get(i) == arg3) {
         return this;
      } else {
         BitSet bitset = (BitSet)this.W.clone();
         bitset.set(i, arg3);
         return new CrosshairDrawingCodec(bitset);
      }
   }

   public String eAsString() {
      StringBuilder stringbuilder = new StringBuilder(57);

      for (int i = 0; i < 57; i++) {
         int j = 0;

         for (int k = 0; k < 4; k++) {
            if (this.W.get(i * 4 + k)) {
               j |= 8 >> k;
            }
         }

         stringbuilder.append(Character.forDigit(j, 16));
      }

      return stringbuilder.toString();
   }

   public static CrosshairDrawingCodec dAsXp(String arg0) {
      if (arg0 != null && arg0.length() == 57) {
         BitSet bitset = new BitSet(225);

         for (int i = 0; i < 57; i++) {
            int j = Character.digit(arg0.charAt(i), 16);
            if (j < 0) {
               throw new IllegalArgumentException("Expected hex digits");
            }

            for (int k = 0; k < 4; k++) {
               if ((j & 8 >> k) != 0) {
                  if (i * 4 + k >= 225) {
                     throw new IllegalArgumentException("Cell outside the drawing");
                  }

                  bitset.set(i * 4 + k);
               }
            }
         }

         return new CrosshairDrawingCodec(bitset);
      } else {
         throw new IllegalArgumentException("Expected 57 hex digits");
      }
   }

   @Override
   public boolean equals(Object arg1) {
      return arg1 instanceof CrosshairDrawingCodec crosshairdrawingcodec && this.W.equals(crosshairdrawingcodec.W);
   }

   @Override
   public int hashCode() {
      return this.W.hashCode();
   }

   static {
      BitSet bitset = new BitSet(225);
      bitset.set(pAsInt(7, 7));

      for (int i = 2; i <= 4; i++) {
         bitset.set(pAsInt(7 - i, 7));
         bitset.set(pAsInt(7 + i, 7));
         bitset.set(pAsInt(7, 7 - i));
         bitset.set(pAsInt(7, 7 + i));
      }

      O = new CrosshairDrawingCodec(bitset);
   }
}
