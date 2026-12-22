package lol.lunexsolutions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Base64;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class SkinImageValidation {
   public static class_1011 FAsNativeImage(String arg0, boolean arg1) throws IOException {
      if (arg0.isEmpty()) {
         return null;
      } else if (arg0.length() > 175000) {
         throw new IOException("PNG exceeds 128 KiB");
      } else {
         byte[] abyte = Base64.getDecoder().decode(arg0);
         yAsVoid(abyte, arg1);
         return class_1011.method_4309(new ByteArrayInputStream(abyte));
      }
   }

   public static void yAsVoid(byte[] arg0, boolean arg1) throws IOException {
      if (arg0.length >= 33 && arg0.length <= 131072) {
         ByteBuffer bytebuffer = ByteBuffer.wrap(arg0);
         if (bytebuffer.getLong() == -8552249625308161526L && bytebuffer.getInt() == 13 && bytebuffer.getInt() == 1229472850) {
            int i = bytebuffer.getInt();
            int j = bytebuffer.getInt();
            if (arg1 ? i != 64 || j != 64 : i < 64 || i > 512 || j * 2 != i || (i & i - 1) != 0) {
               throw new IOException(arg1 ? "Skin must be 64x64 PNG" : "Cape must be 64x32, 128x64, 256x128 or 512x256 PNG");
            }
         } else {
            throw new IOException("Expected PNG");
         }
      } else {
         throw new IOException("PNG must be AtEStateHelper most 128 KiB");
      }
   }

   public static class_2960 JAsIdentifier(String arg0, class_1011 arg1) {
      if (arg1 == null) {
         return null;
      } else {
         class_2960 class_2960 = net.minecraft.class_2960.method_60655("lunexsolutions", "appearance/" + arg0);
         class_310.method_1551().method_1531().method_4616(class_2960, new class_1043(class_2960::toString, arg1));
         return class_2960;
      }
   }

   public static void XVoidOps(class_2960 arg0) {
      if (arg0 != null) {
         class_310.method_1551().method_1531().method_4615(arg0);
      }
   }
}
