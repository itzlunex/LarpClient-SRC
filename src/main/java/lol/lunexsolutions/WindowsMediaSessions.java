package lol.lunexsolutions;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Guid.GUID;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.IOException;
import java.time.Instant;
import java.util.Locale;

public final class WindowsMediaSessions implements DesktopMediaPlatform {
   private static final String b = "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager";
   private static final String S = "2050C4EE-11A0-57DE-AED7-C97C70338245";
   private static final String K = "00000036-0000-0000-C000-000000000046";
   private static final long t = 4000000000L;
   private volatile boolean T;
   private boolean a;

   @Override
   public synchronized MediaSessionMetadata read() throws IOException, InterruptedException {
      if (this.T) {
         return null;
      } else if (!Platform.isWindows()) {
         throw new IOException("Windows media sessions require Windows");
      } else if (Thread.currentThread().isVirtual()) {
         throw new IOException("Windows media sessions require the lyrics platform worker");
      } else {
         byte AuraEffectDispatcher = 0;

         Object object;
         try {
            AAsVoid(WindowsMediaSessions.Type_b.ZAsFunction("RoInitialize").invokeInt(new Object[]{1}), "initialize WinRT");
            AuraEffectDispatcher = 1;
            long i = System.nanoTime() + 4000000000L;

            try (
               WindowsMediaSessions.Type_p windowsmediasessions$type_p = this.zAsR1_Type_p();
               WindowsMediaSessions.Type_p windowsmediasessions$type_p1 = this.fAsR1_Type_p(
                  windowsmediasessions$type_p.KAsR1_Type_p(6, "request media sessions"), i
               );
               WindowsMediaSessions.Type_p windowsmediasessions$type_p2 = windowsmediasessions$type_p1.KAsR1_Type_p(7, "enumerate media sessions");
            ) {
               if (!this.a) {
                  ClientLog.GenericVoidOps("WorldLyrics", "Direct Windows media-session reader ready through JNA");
                  this.a = true;
               }

               try (WindowsMediaSessions.Type_p windowsmediasessions$type_p3 = this.QAsR1_Type_p(windowsmediasessions$type_p2)) {
                  if (windowsmediasessions$type_p3 != null) {
                     try (
                        WindowsMediaSessions.Type_p windowsmediasessions$type_p4 = this.fAsR1_Type_p(
                           windowsmediasessions$type_p3.KAsR1_Type_p(7, "request Spotify metadata"), i
                        );
                        WindowsMediaSessions.Type_p windowsmediasessions$type_p5 = windowsmediasessions$type_p3.KAsR1_Type_p(8, "read Spotify timeline");
                        WindowsMediaSessions.Type_p windowsmediasessions$type_p6 = windowsmediasessions$type_p3.KAsR1_Type_p(9, "read Spotify playback");
                     ) {
                        this.lAsVoid();
                        MediaSessionMetadata mediasessionmetadata = zAsX8(
                           windowsmediasessions$type_p3.RAsString(6, 1024),
                           windowsmediasessions$type_p4.RAsString(6, 512),
                           windowsmediasessions$type_p4.RAsString(9, 512),
                           windowsmediasessions$type_p4.RAsString(10, 512),
                           windowsmediasessions$type_p5.PAsLong(7),
                           windowsmediasessions$type_p5.PAsLong(10),
                           windowsmediasessions$type_p5.PAsLong(11),
                           windowsmediasessions$type_p6.IntTableOps(7) == 4,
                           Instant.now(),
                           System.nanoTime()
                        );
                        return this.T ? null : mediasessionmetadata;
                     }
                  }

                  object = null;
               }
            }
         } catch (RuntimeException | LinkageError linkageerror) {
            throw new IOException("Windows Spotify media access failed; re-enable WorldLyrics to retry", linkageerror);
         } finally {
            if (AuraEffectDispatcher != 0) {
               WindowsMediaSessions.Type_b.ZAsFunction("RoUninitialize").invokeVoid(new Object[0]);
            }
         }

         return (MediaSessionMetadata)object;
      }
   }

   private void lAsVoid() throws IOException, InterruptedException {
      if (Thread.currentThread().isInterrupted()) {
         throw new InterruptedException("Spotify reader interrupted");
      } else if (this.T) {
         throw new IOException("Windows Spotify reader stopped");
      }
   }

   private WindowsMediaSessions.Type_p zAsR1_Type_p() throws IOException {
      PointerByReference pointerbyreference = new PointerByReference();
      GUID guid = new GUID("2050C4EE-11A0-57DE-AED7-C97C70338245");
      guid.write();
      Memory memory = new Memory(("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager".length() + 1L) * 2L);

      WindowsMediaSessions.Type_p windowsmediasessions$type_p;
      try {
         memory.setWideString(0L, "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager");
         PointerByReference pointerbyreference1 = new PointerByReference();
         AAsVoid(
            WindowsMediaSessions.Type_b.ZAsFunction("WindowsCreateString")
               .invokeInt(new Object[]{memory, "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager".length(), pointerbyreference1}),
            "create media class name"
         );

         try {
            AAsVoid(
               WindowsMediaSessions.Type_b.ZAsFunction("RoGetActivationFactory")
                  .invokeInt(new Object[]{pointerbyreference1.getValue(), guid.getPointer(), pointerbyreference}),
               "activate media sessions"
            );
            windowsmediasessions$type_p = new WindowsMediaSessions.Type_p(pointerbyreference.getValue());
         } finally {
            WindowsMediaSessions.Type_b.ZAsFunction("WindowsDeleteString").invokeInt(new Object[]{pointerbyreference1.getValue()});
         }
      } catch (Throwable throwable1) {
         try {
            memory.close();
         } catch (Throwable throwable) {
            throwable1.addSuppressed(throwable);
         }

         throw throwable1;
      }

      memory.close();
      return windowsmediasessions$type_p;
   }

   private WindowsMediaSessions.Type_p QAsR1_Type_p(WindowsMediaSessions.Type_p arg1) throws IOException, InterruptedException {
      WindowsMediaSessions.Type_p windowsmediasessions$type_p = null;

      WindowsMediaSessions.Type_p windowsmediasessions$type_p3;
      try {
         int i = arg1.IntTableOps(7);
         if (i < 0 || i > 256) {
            throw new IOException("Too many Windows media sessions");
         }

         for (int j = 0; j < i; j++) {
            this.lAsVoid();
            windowsmediasessions$type_p3 = arg1.KAsR1_Type_p(6, "read media session", j);

            try {
               if (windowsmediasessions$type_p3.RAsString(6, 1024).toLowerCase(Locale.ROOT).contains("spotify")) {
                  int k;
                  try (WindowsMediaSessions.Type_p windowsmediasessions$type_p1 = windowsmediasessions$type_p3.KAsR1_Type_p(9, "read media playback")) {
                     k = windowsmediasessions$type_p1.IntTableOps(7) == 4 ? 1 : 0;
                  }

                  if (windowsmediasessions$type_p == null || k != 0) {
                     if (windowsmediasessions$type_p != null) {
                        windowsmediasessions$type_p.close();
                     }

                     windowsmediasessions$type_p = windowsmediasessions$type_p3;
                     windowsmediasessions$type_p3 = null;
                     if (k != 0) {
                        break;
                     }
                  }
               }
            } finally {
               if (windowsmediasessions$type_p3 != null) {
                  windowsmediasessions$type_p3.close();
               }
            }
         }

         WindowsMediaSessions.Type_p windowsmediasessions$type_p2 = windowsmediasessions$type_p;
         windowsmediasessions$type_p = null;
         windowsmediasessions$type_p3 = windowsmediasessions$type_p2;
      } finally {
         if (windowsmediasessions$type_p != null) {
            windowsmediasessions$type_p.close();
         }
      }

      return windowsmediasessions$type_p3;
   }

   WindowsMediaSessions.Type_p fAsR1_Type_p(WindowsMediaSessions.Type_p arg1, long arg2) throws IOException, InterruptedException {
      WindowsMediaSessions.Type_p windowsmediasessions$type_p = arg1;

      WindowsMediaSessions.Type_p windowsmediasessions$type_p2;
      try (WindowsMediaSessions.Type_p windowsmediasessions$type_p1 = arg1.iAsR1_Type_p("00000036-0000-0000-C000-000000000046")) {
         byte AuraEffectDispatcher = 0;

         try {
            while (true) {
               this.lAsVoid();
               int i = windowsmediasessions$type_p1.IntTableOps(7);
               AuraEffectDispatcher = (byte)(i != 0 ? 1 : 0);
               if (i == 1) {
                  windowsmediasessions$type_p2 = arg1.KAsR1_Type_p(8, "complete media request");
                  break;
               }

               if (i == 2) {
                  throw new IOException("Windows Spotify media request cancelled");
               }

               if (i == 3) {
                  int j = windowsmediasessions$type_p1.IntTableOps(8);
                  throw new IOException("Windows Spotify media request failed (" + XAsString(j) + ")");
               }

               if (i != 0) {
                  throw new IOException("Invalid Windows media request state");
               }

               if (System.nanoTime() - arg2 >= 0L) {
                  throw new IOException("Windows Spotify media request timed out; re-enable WorldLyrics to retry");
               }

               Thread.sleep(10L);
            }
         } finally {
            if (AuraEffectDispatcher == 0) {
               windowsmediasessions$type_p1.kAsInt(9);
            }

            if (AuraEffectDispatcher != 0 || windowsmediasessions$type_p1.IntTableOps(7) != 0) {
               windowsmediasessions$type_p1.kAsInt(10);
            }
         }
      } catch (Throwable throwable1) {
         if (arg1 != null) {
            try {
               windowsmediasessions$type_p.close();
            } catch (Throwable throwable) {
               throwable1.addSuppressed(throwable);
            }
         }

         throw throwable1;
      }

      if (arg1 != null) {
         arg1.close();
      }

      return windowsmediasessions$type_p2;
   }

   static MediaSessionMetadata zAsX8(
      String arg0, String arg1, String arg2, String arg3, long arg4, long arg6, long arg8, boolean arg10, Instant arg11, long arg12
   ) {
      if (!arg1.isBlank() && !arg2.isBlank()) {
         double d0 = Math.max(0.0, arg4 / 1.0E7);
         double PDoubleOps = arg6 / 1.0E7;
         if (arg10) {
            double d2 = arg11.getEpochSecond() + arg11.getNano() / 1.0E9;
            PDoubleOps += Math.max(0.0, d2 - (arg8 / 1.0E7 - 1.16444736E10));
         }

         PDoubleOps = Math.max(0.0, d0 > 0.0 ? Math.min(d0, PDoubleOps) : PDoubleOps);
         return new MediaSessionMetadata(arg0, arg1, arg2, arg3, d0, PDoubleOps, arg10, arg12);
      } else {
         return null;
      }
   }

   @Override
   public void close() {
      this.T = true;
   }

   private static String XAsString(int arg0) {
      return String.format(Locale.ROOT, "0x%08X", arg0);
   }

   static void AAsVoid(int arg0, String arg1) throws IOException {
      if (arg0 < 0) {
         throw new IOException("Windows Spotify: " + arg1 + " failed (" + XAsString(arg0) + "); re-enable WorldLyrics to retry");
      }
   }

   private static final class Type_b {
      private static final NativeLibrary O = NativeLibrary.getInstance("combase");

      static Function ZAsFunction(String arg0) {
         return O.getFunction(arg0, 63);
      }
   }

   static final class Type_p implements AutoCloseable {
      private Pointer G;

      Type_p(Pointer arg1) throws IOException {
         if (arg1 == null) {
            throw new IOException("Windows media API returned a missing interface");
         } else {
            this.G = arg1;
         }
      }

      int kAsInt(int arg1, Object... arg2) {
         if (this.G == null) {
            throw new IllegalStateException("Released Windows media interface");
         } else {
            Object[] aobject = new Object[arg2.length + 1];
            aobject[0] = this.G;
            System.arraycopy(arg2, 0, aobject, 1, arg2.length);
            Pointer pointer = this.G.getPointer(0L).getPointer((long)arg1 * Native.POINTER_SIZE);
            return Function.getFunction(pointer, 63).invokeInt(aobject);
         }
      }

      WindowsMediaSessions.Type_p KAsR1_Type_p(int arg1, String arg2, Object... arg3) throws IOException {
         PointerByReference pointerbyreference = new PointerByReference();
         Object[] aobject = new Object[arg3.length + 1];
         System.arraycopy(arg3, 0, aobject, 0, arg3.length);
         aobject[arg3.length] = pointerbyreference;
         WindowsMediaSessions.AAsVoid(this.kAsInt(arg1, aobject), arg2);
         return new WindowsMediaSessions.Type_p(pointerbyreference.getValue());
      }

      WindowsMediaSessions.Type_p iAsR1_Type_p(String arg1) throws IOException {
         GUID guid = new GUID(arg1);
         guid.write();
         return this.KAsR1_Type_p(0, "query media request status", guid.getPointer());
      }

      int IntTableOps(int arg1) throws IOException {
         IntByReference intbyreference = new IntByReference();
         WindowsMediaSessions.AAsVoid(this.kAsInt(arg1, intbyreference), "read media value");
         return intbyreference.getValue();
      }

      long PAsLong(int arg1) throws IOException {
         LongByReference longbyreference = new LongByReference();
         WindowsMediaSessions.AAsVoid(this.kAsInt(arg1, longbyreference), "read media time");
         return longbyreference.getValue();
      }

      String RAsString(int arg1, int arg2) throws IOException {
         PointerByReference pointerbyreference = new PointerByReference();
         WindowsMediaSessions.AAsVoid(this.kAsInt(arg1, pointerbyreference), "read media text");
         Pointer pointer = pointerbyreference.getValue();

         String s;
         try {
            IntByReference intbyreference = new IntByReference();
            Pointer pointer1 = WindowsMediaSessions.Type_b.ZAsFunction("WindowsGetStringRawBuffer").invokePointer(new Object[]{pointer, intbyreference});
            int i = intbyreference.getValue();
            if (i < 0 || i > arg2) {
               throw new IOException("Oversized Windows media metadata");
            }

            if (i != 0) {
               if (pointer1 == null) {
                  throw new IOException("Missing Windows media text buffer");
               }

               return new String(pointer1.getCharArray(0L, i));
            }

            s = "";
         } finally {
            WindowsMediaSessions.Type_b.ZAsFunction("WindowsDeleteString").invokeInt(new Object[]{pointer});
         }

         return s;
      }

      @Override
      public void close() {
         if (this.G != null) {
            this.kAsInt(2);
            this.G = null;
         }
      }
   }
}
