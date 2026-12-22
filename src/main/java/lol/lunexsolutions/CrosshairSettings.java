package lol.lunexsolutions;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Optional;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.class_1011;
import net.minecraft.class_10537;
import net.minecraft.class_10539;
import net.minecraft.class_1060;
import net.minecraft.class_1084;
import net.minecraft.class_12253;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;

public final class CrosshairSettings {
   public static final class_2960 x = class_2960.method_60655("lunexsolutions", "crosshair/crosshair.png");
   static final int E = 4096;
   static final int h = 512;
   static final int m = 16777216;
   private static final CrosshairSettings.Type_p Y = new CrosshairSettings.Type_p("live");
   private static final CrosshairSettings.Type_p j = new CrosshairSettings.Type_p("preview");
   private static CrosshairSettings.Type_q X;
   private static boolean w;
   private static class_1060 n;

   private CrosshairSettings() {
   }

   public static CrosshairSettings.Type_i dAsA0_Type_i(int arg0, boolean arg1) {
      if (!w) {
         w = true;
         X = AAsA0_Type_q();
      }

      if (X == null) {
         return null;
      } else {
         class_1060 class_1060 = class_310.method_1551().method_1531();
         if (class_1060 != n) {
            Y.R = j.R = null;
            Y.L = j.L = -1;
            n = class_1060;
         }

         CrosshairSettings.Type_p crosshairsettings$type_p = arg1 ? j : Y;
         int i = Math.clamp((long)arg0, 1, 512);
         int j = IntegerHelper(X, i);
         if (crosshairsettings$type_p.R == null || j != crosshairsettings$type_p.L) {
            CrosshairSettings.Type_h crosshairsettings$type_h = new CrosshairSettings.Type_h(crosshairsettings$type_p.B, VAsA0_Type_q(X, i));

            try {
               Aura.method_65876(crosshairsettings$type_p.B, crosshairsettings$type_h);
            } catch (RuntimeException runtimeexception) {
               crosshairsettings$type_h.close();
               X = null;
               Y.NAsVoid(n);
               CrosshairSettings.j.NAsVoid(n);
               ClientLog.lAsVoid("Crosshair", "Image upload failed; using Star of David until the module is re-enabled", runtimeexception);
               return null;
            }

            crosshairsettings$type_p.R = crosshairsettings$type_h;
            crosshairsettings$type_p.L = j;
            ClientLog.XVoidOps("Crosshair", "Prepared image AtEStateHelper {}x{} for {} pixels", crosshairsettings$type_h.g.width(), crosshairsettings$type_h.g.height(), i);
         }

         return new CrosshairSettings.Type_i(crosshairsettings$type_p.B, crosshairsettings$type_p.R.g.width(), crosshairsettings$type_p.R.g.height());
      }
   }

   public static void yAsVoid() {
      w = false;
      X = null;
      if (Y.R != null || j.R != null) {
         class_1060 class_1060 = class_310.method_1551().method_1531();
         Y.NAsVoid(class_1060);
         PetMaterialCache.NAsVoid(class_1060);
      }
   }

   private static CrosshairSettings.Type_q AAsA0_Type_q() {
      Optional optional = class_310.method_1551().method_1478().method_14486(x);
      if (optional.isEmpty()) {
         ClientLog.oAsVoid("Crosshair", "{} is not in the mod; using Star of David", x);
         return null;
      } else {
         try {
            CrosshairSettings.Type_q crosshairsettings$type_q;
            try (InputStream inputstream = ((class_3298)optional.get()).method_14482()) {
               CrosshairSettings.Type_c crosshairsettings$type_c = KAsA0_Type_c(inputstream);
               ClientLog.GenericVoidOps(
                  "Crosshair",
                  "Loaded {} ({}), kept AtEStateHelper {}x{}",
                  x,
                  crosshairsettings$type_c.original(),
                  crosshairsettings$type_c.picture().width(),
                  crosshairsettings$type_c.picture().height()
               );
               crosshairsettings$type_q = crosshairsettings$type_c.picture();
            }

            return crosshairsettings$type_q;
         } catch (RuntimeException | IOException ioexception) {
            ClientLog.oAsVoid("Crosshair", "Could not read {}; using Star of David: {}", x, ioexception.toString());
            return null;
         }
      }
   }

   public static CrosshairSettings.Type_c KAsA0_Type_c(InputStream arg0) throws IOException {
      byte[] abyte = arg0.readNBytes(16777217);
      if (abyte.length > 16777216) {
         throw new IOException("file is larger than 16 MB");
      } else {
         BufferedImage bufferedimage;
         try (ImageInputStream imageinputstream = ImageIO.createImageInputStream(new ByteArrayInputStream(abyte))) {
            Iterator iterator = ImageIO.getImageReaders(imageinputstream);
            if (!iterator.hasNext()) {
               throw new IOException("not a PNG image");
            }

            ImageReader imagereader = (ImageReader)iterator.next();

            try {
               imagereader.setInput(imageinputstream);
               if (!imagereader.getFormatName().equalsIgnoreCase("png")) {
                  throw new IOException("expected PNG, found " + imagereader.getFormatName());
               }

               int i = imagereader.getWidth(0);
               int j = imagereader.getHeight(0);
               if (i > 4096 || j > 4096) {
                  throw new IOException(i + "x" + j + " is too large; use AtEStateHelper most 4096 pixels per side");
               }

               bufferedimage = imagereader.read(0);
            } finally {
               imagereader.dispose();
            }
         }

         int k = bufferedimage.getWidth();
         int l = bufferedimage.getHeight();
         CrosshairSettings.Type_q crosshairsettings$type_q = new CrosshairSettings.Type_q(k, l, bufferedimage.getRGB(0, 0, k, l, null, 0, k));

         while (Math.max(crosshairsettings$type_q.width(), crosshairsettings$type_q.height()) > 512) {
            crosshairsettings$type_q = bAsA0_Type_q(crosshairsettings$type_q);
         }

         return new CrosshairSettings.Type_c(rAsA0_Type_q(crosshairsettings$type_q), k + "x" + l);
      }
   }

   public static int IntegerHelper(CrosshairSettings.Type_q arg0, int arg1) {
      int i = 0;
      int j = Math.max(arg0.width(), arg0.height());

      for (int k = Math.min(arg0.width(), arg0.height()); j >= arg1 * 2 && k > 1; k = Math.max(1, k / 2)) {
         i++;
         j = Math.max(1, j / 2);
      }

      return i;
   }

   public static CrosshairSettings.Type_q VAsA0_Type_q(CrosshairSettings.Type_q arg0, int arg1) {
      CrosshairSettings.Type_q crosshairsettings$type_q = arg0;

      for (int i = IntegerHelper(arg0, arg1); i > 0; i--) {
         crosshairsettings$type_q = bAsA0_Type_q(crosshairsettings$type_q);
      }

      return crosshairsettings$type_q == arg0 ? arg0 : rAsA0_Type_q(crosshairsettings$type_q);
   }

   private static CrosshairSettings.Type_q bAsA0_Type_q(CrosshairSettings.Type_q arg0) {
      int i = Math.max(1, arg0.width() / 2);
      int j = Math.max(1, arg0.height() / 2);
      int[] aint = new int[i * j];

      for (int k = 0; k < j; k++) {
         for (int l = 0; l < i; l++) {
            long i1 = 0L;
            long j1 = 0L;
            long k1 = 0L;
            long l1 = 0L;

            for (int i2 = 0; i2 < 2; i2++) {
               for (int j2 = 0; j2 < 2; j2++) {
                  int k2 = arg0.pixels()[Math.min(k * 2 + i2, arg0.height() - 1) * arg0.width() + Math.min(l * 2 + j2, arg0.width() - 1)];
                  int l2 = k2 >>> 24;
                  i1 += l2;
                  j1 += (k2 >> 16 & 0xFF) * l2;
                  k1 += (k2 >> 8 & 0xFF) * l2;
                  l1 += (k2 & 0xFF) * l2;
               }
            }

            aint[k * i + l] = i1 == 0L ? 0 : (int)Math.round(i1 / 4.0) << 24 | (int)(j1 / i1) << 16 | (int)(k1 / i1) << 8 | (int)(l1 / i1);
         }
      }

      return new CrosshairSettings.Type_q(i, j, aint);
   }

   private static CrosshairSettings.Type_q rAsA0_Type_q(CrosshairSettings.Type_q arg0) {
      int i = arg0.width();
      int j = arg0.height();
      int[] aint = (int[])arg0.pixels().clone();

      for (int k = 0; k < j; k++) {
         for (int l = 0; l < i; l++) {
            if (arg0.pixels()[k * i + l] >>> 24 == 0) {
               for (int i1 = 0; i1 < 4; i1++) {
                  int j1 = l + (i1 == 0 ? -1 : (i1 == 1 ? 1 : 0));
                  int k1 = k + (i1 == 2 ? -1 : (i1 == 3 ? 1 : 0));
                  if (j1 >= 0 && k1 >= 0 && j1 < i && k1 < j) {
                     int l1 = arg0.pixels()[k1 * i + j1];
                     if (l1 >>> 24 != 0) {
                        aint[k * i + l] = l1 & 16777215;
                        break;
                     }
                  }
               }
            }
         }
      }

      return new CrosshairSettings.Type_q(i, j, aint);
   }

   public record Type_c(CrosshairSettings.Type_q picture, String original) {
   }

   private static final class Type_h extends class_10537 {
      final CrosshairSettings.Type_q g;

      Type_h(class_2960 arg1, CrosshairSettings.Type_q arg2) {
         super(arg1);
         this.g = arg2;
      }

      public class_10539 method_65809(class_3300 arg1) {
         class_1011 class_1011 = new class_1011(this.g.width(), this.g.height(), false);

         try {
            for (int i = 0; i < this.g.height(); i++) {
               for (int j = 0; j < this.g.width(); j++) {
                  class_1011.method_61941(j, i, this.g.pixels()[i * this.g.width() + j]);
               }
            }

            return new class_10539(class_1011, new class_1084(true, true, class_12253.field_64077, 0.0F));
         } catch (RuntimeException runtimeexception) {
            class_1011.close();
            throw runtimeexception;
         }
      }
   }

   public record Type_i(class_2960 id, int width, int height) {
   }

   private static final class Type_p {
      final class_2960 B;
      CrosshairSettings.Type_h R;
      int L = -1;

      Type_p(String arg1) {
         this.B = class_2960.method_60655("lunexsolutions", "crosshair/image-" + arg1);
      }

      void NAsVoid(class_1060 arg1) {
         if (this.R != null) {
            arg1.method_4615(this.B);
            this.R = null;
         }

         this.L = -1;
      }
   }

   public record Type_q(int width, int height, int[] pixels) {
   }
}
