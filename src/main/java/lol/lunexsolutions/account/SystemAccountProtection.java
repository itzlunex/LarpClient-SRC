package lol.lunexsolutions.account;

import com.sun.jna.NativeLibrary;
import com.sun.jna.NativeLong;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Crypt32Util;
import com.sun.jna.ptr.PointerByReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class SystemAccountProtection implements AccountVault.Protection {
   private static final byte[] CONTEXT = "LunexSolutions Microsoft accounts v2".getBytes(StandardCharsets.UTF_8);
   private static final String SERVICE = "lol.lunexsolutions.microsoft-accounts";

   @Override
   public byte[] protect(byte[] arg1) throws AccountVault.Failure {
      try {
         if (Platform.isWindows()) {
            return envelope(1, Crypt32Util.cryptProtectData(arg1, CONTEXT, 1, "lunex Minecraft accounts", null));
         } else {
            String s = UUID.randomUUID().toString();
            if (Platform.isMac()) {
               mac(s, arg1);
            } else {
               if (!Platform.isLinux()) {
                  throw new AccountVault.Failure("Automatic account encryption is unavailable on this system.");
               }

               linux(s, arg1);
            }

            return envelope(Platform.isMac() ? 2 : 3, s.getBytes(StandardCharsets.US_ASCII));
         }
      } catch (AccountVault.Failure accountvault$failure) {
         throw accountvault$failure;
      } catch (LinkageError | RuntimeException runtimeexception) {
         throw unavailable();
      }
   }

   @Override
   public byte[] unprotect(byte[] arg1) throws AccountVault.Failure {
      try {
         if (arg1.length < 2) {
            throw unavailable();
         } else {
            byte[] abyte = Arrays.copyOfRange(arg1, 1, arg1.length);
            if (arg1[0] == 1 && Platform.isWindows()) {
               return Crypt32Util.cryptUnprotectData(abyte, CONTEXT, 1, null);
            } else {
               String s = new String(abyte, StandardCharsets.US_ASCII);
               if (!UUID.fromString(s).toString().equals(s)) {
                  throw unavailable();
               } else if (arg1[0] == 2 && Platform.isMac()) {
                  return mac(s, null);
               } else if (arg1[0] == 3 && Platform.isLinux()) {
                  return linux(s, null);
               } else {
                  throw new AccountVault.Failure("These saved accounts belong to another system. Add them again on this computer.");
               }
            }
         }
      } catch (AccountVault.Failure accountvault$failure) {
         throw accountvault$failure;
      } catch (LinkageError | RuntimeException runtimeexception) {
         throw unavailable();
      }
   }

   private static byte[] envelope(int arg0, byte[] arg1) {
      byte[] abyte = new byte[arg1.length + 1];
      abyte[0] = (byte)arg0;
      System.arraycopy(arg1, 0, abyte, 1, arg1.length);
      return abyte;
   }

   private static AccountVault.Failure unavailable() {
      return new AccountVault.Failure("System account storage is unavailable or locked. Unlock your system keychain, then retry.");
   }

   private static Pointer symbol(NativeLibrary arg0, String arg1) {
      return arg0.getGlobalVariableAddress(arg1).getPointer(0L);
   }

   private static void release(NativeLibrary arg0, Pointer arg1) {
      if (arg1 != null) {
         arg0.getFunction("CFRelease").invokeVoid(new Object[]{arg1});
      }
   }

   private static byte[] mac(String arg0, byte[] arg1) throws AccountVault.Failure {
      NativeLibrary nativelibrary = NativeLibrary.getInstance("/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation");
      NativeLibrary nativelibrary1 = NativeLibrary.getInstance("/System/Library/Frameworks/Security.framework/Security");
      Pointer pointer = nativelibrary.getFunction("CFDictionaryCreateMutable")
         .invokePointer(
            new Object[]{
               null,
               new NativeLong(0L),
               nativelibrary.getGlobalVariableAddress("kCFTypeDictionaryKeyCallBacks"),
               nativelibrary.getGlobalVariableAddress("kCFTypeDictionaryValueCallBacks")
            }
         );
      ArrayList arraylist = new ArrayList();
      Pointer pointer1 = null;

      byte[] arg18;
      try {
         BiConsumer biconsumer = (var3xx, var4xx) -> nativelibrary.getFunction("CFDictionarySetValue")
            .invokeVoid(new Object[]{pointer, symbol(nativelibrary1, (String)var3xx), var4xx});
         Function function = var2xx -> {
            Pointer pointer4 = nativelibrary.getFunction("CFStringCreateWithCString").invokePointer(new Object[]{null, var2xx, 134217984});
            arraylist.add(pointer4);
            return pointer4;
         };
         biconsumer.accept("kSecClass", symbol(nativelibrary1, "kSecClassGenericPassword"));
         biconsumer.accept("kSecAttrService", (Pointer)function.apply("lol.lunexsolutions.microsoft-accounts"));
         biconsumer.accept("kSecAttrAccount", (Pointer)function.apply(arg0));
         biconsumer.accept("kSecUseAuthenticationUI", symbol(nativelibrary1, "kSecUseAuthenticationUIFail"));
         if (arg1 != null) {
            Pointer pointer3 = nativelibrary.getFunction("CFDataCreate").invokePointer(new Object[]{null, arg1, new NativeLong(arg1.length)});
            arraylist.add(pointer3);
            biconsumer.accept("kSecValueData", pointer3);
            biconsumer.accept("kSecAttrLabel", (Pointer)function.apply("lunex Minecraft accounts"));
            int k = nativelibrary1.getFunction("SecItemAdd").invokeInt(new Object[]{pointer, null});
            if (k != 0) {
               throw unavailable();
            }

            return null;
         }

         biconsumer.accept("kSecReturnData", symbol(nativelibrary, "kCFBooleanTrue"));
         biconsumer.accept("kSecMatchLimit", symbol(nativelibrary1, "kSecMatchLimitOne"));
         PointerByReference pointerbyreference = new PointerByReference();
         int i = nativelibrary1.getFunction("SecItemCopyMatching").invokeInt(new Object[]{pointer, pointerbyreference});
         pointer1 = pointerbyreference.getValue();
         if (i != 0 || pointer1 == null) {
            throw unavailable();
         }

         long j = ((NativeLong)nativelibrary.getFunction("CFDataGetLength").invoke(NativeLong.class, new Object[]{pointer1})).longValue();
         if (j != 32L) {
            throw unavailable();
         }

         arg18 = nativelibrary.getFunction("CFDataGetBytePtr").invokePointer(new Object[]{pointer1}).getByteArray(0L, 32);
      } finally {
         release(nativelibrary, pointer1);
         release(nativelibrary, pointer);

         for (Object _o : arraylist) {
            Pointer pointer2 = (Pointer)_o;
            release(nativelibrary, pointer2);
         }
      }

      return arg18;
   }

   private static byte[] linux(String arg0, byte[] arg1) throws AccountVault.Failure {
      NativeLibrary nativelibrary = NativeLibrary.getInstance("secret-1");
      NativeLibrary nativelibrary1 = NativeLibrary.getInstance("gio-2.0");
      NativeLibrary nativelibrary2 = NativeLibrary.getInstance("gobject-2.0");
      NativeLibrary nativelibrary3 = NativeLibrary.getInstance("glib-2.0");
      Pointer pointer = nativelibrary.getFunction("secret_schema_new").invokePointer(new Object[]{"lol.lunexsolutions.microsoft-accounts", 0, "vault", 0, null});
      Pointer pointer1 = nativelibrary1.getFunction("g_cancellable_new").invokePointer(new Object[0]);
      PointerByReference pointerbyreference = new PointerByReference();
      Object object = new Object();
      Pointer[] apointer = new Pointer[]{pointer1};
      CompletableFuture.delayedExecutor(30L, TimeUnit.SECONDS).execute(() -> {
         synchronized (object) {
            if (apointer[0] != null) {
               nativelibrary1.getFunction("g_cancellable_cancel").invokeVoid(new Object[]{apointer[0]});
            }
         }
      });
      Pointer pointer2 = null;

      byte[] abyte2;
      try {
         if (arg1 != null) {
            int j = nativelibrary.getFunction("secret_password_store_sync")
               .invokeInt(
                  new Object[]{
                     pointer, "default", "lunex Minecraft accounts", Base64.getEncoder().encodeToString(arg1), pointer1, pointerbyreference, "vault", arg0, null
                  }
               );
            if (j == 0 || pointerbyreference.getValue() != null) {
               throw unavailable();
            }

            return null;
         }

         pointer2 = nativelibrary.getFunction("secret_password_lookup_sync")
            .invokePointer(new Object[]{pointer, pointer1, pointerbyreference, "vault", arg0, null});
         if (pointer2 == null || pointerbyreference.getValue() != null) {
            throw unavailable();
         }

         byte[] abyte = new byte[44];

         byte[] abyte1;
         try {
            for (int i = 0; i < 44; i++) {
               abyte[i] = pointer2.getByte(i);
               if (abyte[i] == 0) {
                  throw unavailable();
               }
            }

            if (pointer2.getByte(44L) != 0) {
               throw unavailable();
            }

            abyte1 = Base64.getDecoder().decode(abyte);
         } finally {
            Arrays.fill(abyte, (byte)0);
         }

         if (abyte1.length != 32) {
            Arrays.fill(abyte1, (byte)0);
            throw unavailable();
         }

         abyte2 = abyte1;
      } finally {
         if (pointer2 != null) {
            nativelibrary.getFunction("secret_password_free").invokeVoid(new Object[]{pointer2});
         }

         if (pointerbyreference.getValue() != null) {
            nativelibrary3.getFunction("g_error_free").invokeVoid(new Object[]{pointerbyreference.getValue()});
         }

         nativelibrary.getFunction("secret_schema_unref").invokeVoid(new Object[]{pointer});
         synchronized (object) {
            apointer[0] = null;
            nativelibrary2.getFunction("g_object_unref").invokeVoid(new Object[]{pointer1});
         }
      }

      return abyte2;
   }
}
