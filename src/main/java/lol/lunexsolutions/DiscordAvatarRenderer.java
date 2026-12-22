package lol.lunexsolutions;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1011;
import net.minecraft.class_10537;
import net.minecraft.class_10539;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_1084;
import net.minecraft.class_12253;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_332;

public final class DiscordAvatarRenderer {
   private static final int C = 128;
   private static final int n = 262144;
   private static final int W = 256;
   private static final int X = 512;
   private static final long P = TimeUnit.MINUTES.toNanos(1L);
   private static final AtomicInteger L = new AtomicInteger();
   private final class_2960 g = class_2960.method_60655("lunexsolutions", "discord/avatar-" + JumpFX.getAndIncrement());
   private volatile String H = "";
   private volatile CrosshairSettings.Type_q G;
   private volatile boolean p;
   private volatile long t;
   private DiscordAvatarRenderer.Type_d Q;
   private class_1060 q;
   private int y;

   public boolean CAsBoolean(class_332 arg1, int arg2, int arg3, int arg4) {
      DiscordAvatarClient discordavatarclient = DiscordPresenceStatus.current().account();
      if (discordavatarclient != null && arg4 > 0) {
         String s = discordavatarclient.id() + "/" + discordavatarclient.avatar();
         if (!s.equals(this.H)) {
            this.EmptyActionMarker();
            this.H = s;
         }

         CrosshairSettings.Type_q crosshairsettings$type_q = this.G;
         if (crosshairsettings$type_q == null) {
            if (!this.p && System.nanoTime() >= this.t) {
               this.gAsVoid(discordavatarclient, s);
            }

            return false;
         } else {
            int i = (int)Math.clamp(Math.ceil(class_310.method_1551().method_22683().method_4495()), 1.0, 6.0);
            int j = Math.min(256, arg4 * i);
            if (!this.HAsBoolean(crosshairsettings$type_q, j)) {
               return false;
            } else {
               arg1.method_25293(class_10799.field_56883, this.g, arg2, arg3, 0.0F, 0.0F, arg4, arg4, this.y, this.y, this.y, this.y, AutoCloseableQg.iAsInt(-1));
               return true;
            }
         }
      } else {
         this.EmptyActionMarker();
         return false;
      }
   }

   public void EmptyActionMarker() {
      if (this.Q != null || !this.H.isEmpty()) {
         if (this.Q != null) {
            class_310.method_1551().method_1531().method_4615(this.g);
            this.Q = null;
         }

         this.H = "";
         this.G = null;
         this.y = 0;
         this.t = 0L;
      }
   }

   private boolean HAsBoolean(CrosshairSettings.Type_q arg1, int arg2) {
      class_1060 class_1060 = class_310.method_1551().method_1531();
      if (class_1060 != this.q) {
         this.Q = null;
         this.y = 0;
         this.q = class_1060;
      }

      if (this.Q != null && this.y == arg2) {
         return true;
      } else {
         DiscordAvatarRenderer.Type_d discordavatarrenderer$type_d = new DiscordAvatarRenderer.Type_d(this.g, arg1, arg2);

         try {
            class_1060.method_65876(this.g, discordavatarrenderer$type_d);
         } catch (RuntimeException runtimeexception) {
            discordavatarrenderer$type_d.close();
            this.G = null;
            this.Q = null;
            this.y = 0;
            this.t = System.nanoTime() + P;
            ClientLog.hAsVoid("Discord", "Avatar upload failed; the account card keeps the game head", runtimeexception);
            return false;
         }

         this.Q = discordavatarrenderer$type_d;
         this.y = arg2;
         ClientLog.XVoidOps("Discord", "Prepared the linked avatar AtEStateHelper {} pixels", arg2);
         return true;
      }
   }

   private void gAsVoid(DiscordAvatarClient arg1, String arg2) {
      this.p = true;
      String s = arg1.avatarUrl(128);
      Thread.ofPlatform().daemon().name("lunex-Discord-Avatar").start(() -> {
         try {
            byte[] abyte = HttpsJsonClient.gAsByteArray(s, 262144, "image/png");
            dAsVoid(abyte);
            CrosshairSettings.Type_c crosshairsettings$type_c = CrosshairSettings.KAsA0_Type_c(new ByteArrayInputStream(abyte));
            if (arg2.equals(this.H)) {
               this.G = crosshairsettings$type_c.picture();
            }
         } catch (Exception exception) {
            this.t = System.nanoTime() + P;
            ClientLog.hAsVoid("Discord", "Avatar download failed; the account card keeps the game head", exception);
         } finally {
            this.p = false;
         }
      });
   }

   private static void dAsVoid(byte[] arg0) throws IOException {
      if (arg0.length < 24) {
         throw new IOException("Avatar response is not a PNG");
      } else {
         ByteBuffer bytebuffer = ByteBuffer.wrap(arg0);
         if (bytebuffer.getLong() == -8552249625308161526L && bytebuffer.getInt() == 13 && bytebuffer.getInt() == 1229472850) {
            int i = bytebuffer.getInt();
            int j = bytebuffer.getInt();
            if (i < 1 || j < 1 || i > 512 || j > 512) {
               throw new IOException("Avatar is " + i + "x" + j + "; AtEStateHelper most 512 per side");
            }
         } else {
            throw new IOException("Avatar response is not a PNG");
         }
      }
   }

   private static int[] nAsIntArray(CrosshairSettings.Type_q arg0, int arg1) {
      int i = arg0.width();
      int j = arg0.height();
      int[] aint = new int[arg1 * arg1];

      for (int k = 0; k < arg1; k++) {
         int l = k * j / arg1;
         int i1 = Math.max(l + 1, (k + 1) * j / arg1);

         for (int j1 = 0; j1 < arg1; j1++) {
            int k1 = j1 * i / arg1;
            int l1 = Math.max(k1 + 1, (j1 + 1) * i / arg1);
            long i2 = 0L;
            long j2 = 0L;
            long k2 = 0L;
            long l2 = 0L;
            int i3 = 0;

            for (int j3 = l; j3 < i1; j3++) {
               for (int k3 = k1; k3 < l1; k3++) {
                  int l3 = arg0.pixels()[j3 * i + k3];
                  int i4 = l3 >>> 24;
                  i2 += i4;
                  j2 += (l3 >> 16 & 0xFF) * i4;
                  k2 += (l3 >> 8 & 0xFF) * i4;
                  l2 += (l3 & 0xFF) * i4;
                  i3++;
               }
            }

            aint[k * arg1 + j1] = i2 == 0L ? 0 : (int)(i2 / i3) << 24 | (int)(j2 / i2) << 16 | (int)(k2 / i2) << 8 | (int)(l2 / i2);
         }
      }

      return aint;
   }

   private static final class Type_d extends class_10537 {
      private final CrosshairSettings.Type_q t;
      private final int I;

      Type_d(class_2960 arg1, CrosshairSettings.Type_q arg2, int arg3) {
         super(arg1);
         this.t = arg2;
         this.I = arg3;
      }

      public class_10539 method_65809(class_3300 arg1) {
         int[] aint = DiscordAvatarRenderer.nAsIntArray(this.t, this.I);
         class_1011 class_1011 = new class_1011(this.I, this.I, false);

         try {
            double d0 = this.I / 2.0;

            for (int i = 0; i < this.I; i++) {
               for (int j = 0; j < this.I; j++) {
                  double PDoubleOps = d0 - Math.hypot(j + 0.5 - d0, i + 0.5 - d0);
                  int k = aint[i * this.I + j];
                  int l = (int)Math.round((k >>> 24) * Math.clamp(PDoubleOps + 0.5, 0.0, 1.0));
                  class_1011.method_61941(j, i, l << 24 | k & 16777215);
               }
            }

            return new class_10539(class_1011, new class_1084(true, true, class_12253.field_64077, 0.0F));
         } catch (RuntimeException runtimeexception) {
            class_1011.close();
            throw runtimeexception;
         }
      }
   }
}
