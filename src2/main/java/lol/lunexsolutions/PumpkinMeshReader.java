package lol.lunexsolutions;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public final class PumpkinMeshReader {
   public static final int d = 12;
   public static final int N = 4000;
   public static final int V = -9416661;

   public static PumpkinMeshReader.Type_u XAsA7_Type_u(InputStream arg0) throws IOException {
      if (arg0 == null) {
         throw new IOException("Pumpkin mesh missing");
      } else {
         DataInputStream datainputstream = new DataInputStream(arg0);
         if (datainputstream.readInt() == 1347244081 && datainputstream.readInt() == 12) {
            ArrayList arraylist = new ArrayList(12);
            int i = 0;

            for (int j = 0; j < 12; j++) {
               int k = datainputstream.readInt();
               if (k < 3 || k % 3 != 0 || k > 12000 - i) {
                  throw new IOException("Invalid pumpkin geometry budget");
               }

               i += k;
               class_243 class_243 = new class_243(lAsFloat(datainputstream), lAsFloat(datainputstream), lAsFloat(datainputstream));
               float[] afloat = new float[k * 5];
               int[] aint = new int[k];

               for (int l = 0; l < k; l++) {
                  for (int i1 = 0; i1 < 5; i1++) {
                     float f = lAsFloat(datainputstream);
                     if (i1 >= 3 && (f < 0.0F || f > 1.0F)) {
                        throw new IOException("Invalid pumpkin UV");
                     }

                     afloat[l * 5 + i1] = f;
                  }

                  aint[l] = datainputstream.readInt();
                  if (aint[l] >>> 24 != 255) {
                     throw new IOException("Pumpkin vertex must be opaque");
                  }
               }

               arraylist.add(new PumpkinMeshReader.Type_l(class_243, afloat, aint));
            }

            if (datainputstream.read() != -1) {
               throw new IOException("Unexpected pumpkin mesh trailer");
            } else {
               return new PumpkinMeshReader.Type_u(List.copyOf(arraylist), i / 3);
            }
         } else {
            throw new IOException("Invalid pumpkin mesh header");
         }
      }
   }

   private static float lAsFloat(DataInputStream arg0) throws IOException {
      float f = arg0.readFloat();
      if (Float.isFinite(f) && !(Math.abs(f) > 1.0F)) {
         return f;
      } else {
         throw new IOException("Invalid pumpkin coordinate");
      }
   }

   private PumpkinMeshReader() {
   }

   public record Type_l(class_243 pivot, float[] vertices, int[] colors) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }

   public record Type_u(List<PumpkinMeshReader.Type_l> chunks, int triangles) {
   }
}
