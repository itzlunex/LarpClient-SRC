package lol.lunexsolutions;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class BitcoinMeshReader {
   public static final int T = 1024;

   public static BitcoinMeshReader.Type_g SAsQ6_Type_g(InputStream arg0) throws IOException {
      if (arg0 == null) {
         throw new IOException("Bitcoin mesh missing");
      } else {
         DataInputStream datainputstream = new DataInputStream(arg0);
         if (datainputstream.readInt() != 1112818481) {
            throw new IOException("Invalid Bitcoin mesh header");
         } else {
            int i = datainputstream.readInt();
            if (i >= 3 && i <= 3072 && i % 3 == 0) {
               float[] afloat = new float[i * 5];
               int[] aint = new int[i];

               for (int j = 0; j < i; j++) {
                  for (int k = 0; k < 5; k++) {
                     float f = datainputstream.readFloat();
                     if (!Float.isFinite(f) || (k < 3 ? Math.abs(f) > 0.5F : f < 0.0F || f > 1.0F)) {
                        throw new IOException("Invalid Bitcoin " + (k < 3 ? "coordinate" : "texture coordinate"));
                     }

                     afloat[j * 5 + k] = f;
                  }

                  int l = datainputstream.readInt();
                  if (l >>> 24 != 255) {
                     throw new IOException("Bitcoin mesh must be opaque");
                  }

                  aint[j] = l;
               }

               if (datainputstream.read() != -1) {
                  throw new IOException("Unexpected Bitcoin mesh trailer");
               } else {
                  return new BitcoinMeshReader.Type_g(afloat, aint);
               }
            } else {
               throw new IOException("Invalid Bitcoin triangle budget");
            }
         }
      }
   }

   private BitcoinMeshReader() {
   }

   public record Type_g(float[] vertices, int[] colors) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }
}
