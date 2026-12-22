package lol.lunexsolutions;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class SahurMeshReader {
   public static final int d = 3000;

   public static SahurMeshReader.Type_u sAsAo_Type_u(InputStream arg0) throws IOException {
      if (arg0 == null) {
         throw new IOException("Sahur mesh missing");
      } else {
         DataInputStream datainputstream = new DataInputStream(arg0);
         if (datainputstream.readInt() != 1396787249) {
            throw new IOException("Invalid Sahur mesh header");
         } else {
            int i = datainputstream.readInt();
            if (i >= 3 && i <= 9000 && i % 3 == 0) {
               float[] afloat = new float[i * 5];
               int[] aint = new int[i];
               float f = 1.0F / 0.0F;
               float f1 = -1.0F / 0.0F;

               for (int j = 0; j < i; j++) {
                  for (int k = 0; k < 5; k++) {
                     float f2 = datainputstream.readFloat();
                     if (!Float.isFinite(f2) || (k < 3 ? Math.abs(f2) > 0.5F : f2 < 0.0F || f2 > 1.0F)) {
                        throw new IOException("Invalid Sahur " + (k < 3 ? "coordinate" : "texture coordinate"));
                     }

                     afloat[j * 5 + k] = f2;
                     if (k == 1) {
                        f = Math.min(f, f2);
                        f1 = Math.max(f1, f2);
                     }
                  }

                  int l = datainputstream.readInt();
                  if (l >>> 24 != 255) {
                     throw new IOException("Sahur mesh must be opaque");
                  }

                  aint[j] = l;
               }

               if (datainputstream.read() != -1) {
                  throw new IOException("Unexpected Sahur mesh trailer");
               } else if (f1 - f < 0.001F) {
                  throw new IOException("Invalid Sahur height");
               } else {
                  return new SahurMeshReader.Type_u(afloat, aint, f, f1 - f);
               }
            } else {
               throw new IOException("Invalid Sahur triangle budget");
            }
         }
      }
   }

   private SahurMeshReader() {
   }

   public record Type_u(float[] vertices, int[] colors, float minimumY, float height) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }
}
