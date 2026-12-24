package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.obf.RuntimeAdmission;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;

public class SessionManager {
   private static final ExecutorService L = Executors.newSingleThreadExecutor(arg0 -> {
      Thread thread = new Thread(arg0, "Larp-auth");
      thread.setDaemon(true);
      return thread;
   });
   private static final AtomicBoolean I = new AtomicBoolean();
   private static volatile long f;
   private static volatile long F;
   private static volatile boolean J;
   private static volatile boolean y;
   private static volatile boolean a;
   private static final String b = ". Retrying every 30 seconds.";
   private static final Object P = new Object();
   private static final AtomicLong S = new AtomicLong();
   private static volatile String X = "";
   private static String n = "";
   private static volatile String E = "";
   private static volatile String h = "";
   private static String G = "";
   private static final Path Q = FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions").resolve("auth.json");
   private static final InstallSessionStore R = new InstallSessionStore(Q, l5.d.resolve("session.json"));

   public static void HAsVoid() {
   }

   public static void TAsVoid() {
   }

   public static boolean gAsBoolean() {
      return false;
   }

   public static CompletableFuture<Boolean> TAsCompletableFuture(String arg0) {
      return CompletableFuture.completedFuture(true);
   }

   public static CloudRequestContext sAsXe() {
      throw new AuthException(401, "CLOUD_AUTH_REQUIRED");
   }

   public static boolean HAsBoolean() {
      return true;
   }

   static String VAsString(boolean arg0) {
      AuthorizationClaims.Type_l authorizationclaims$type_l = AuthorizationState.rAsOc_Type_l();
      if (!arg0) {
         if (authorizationclaims$type_l != null) {
            return authorizationclaims$type_l.player();
         }

         if (!h.isEmpty()) {
            return h;
         }
      }

      return class_310.method_1551().method_1548().method_1676();
   }

   public static void GAsVoid() {
   }

   static boolean tAsBoolean(boolean arg0, boolean arg1, boolean arg2, long arg3, long arg5, long arg7) {
      if (arg3 - arg7 < 0L) {
         return false;
      } else {
         return arg0 ? arg3 - arg5 >= 0L : arg1 && !arg2;
      }
   }

   private static boolean OAsBoolean(boolean arg0) {
      if (!arg0 && AuthorizationState.rAsOc_Type_l() == null && !E.isBlank()) {
         if (!a) {
            LunexSolutions.L.info("[Larp/Auth] Session check failed in transit; retrying the saved install session every 30 seconds");
         }

         f = System.nanoTime() + 30000000000L;
         a = true;
         return true;
      } else {
         return false;
      }
   }

   public static void XAsVoid() {
   }

   public static String MAsString() {
      return "";
   }

   public static String pAsString() {
      return "Ready";
   }

   public static String WAsString() {
      return "Ready";
   }

   public static String fAsString() {
      return "";
   }

   public static boolean vAsBoolean(String arg0) {
      return true;
   }

   private static synchronized boolean SAsBoolean(boolean arg0, String arg1) {
      return false;
   }

   private static boolean xAsBoolean(boolean arg0, String arg1, boolean arg2, long arg3, String arg5) {
      long i;
      synchronized (P) {
         if (J || arg3 != S.get() || !arg0 && y) {
            return false;
         }

         if (arg0) {
            y = false;
         }

         i = S.get();
         if (arg0) {
            AuthorizationState.uAsVoid(null);
         }
      }

      String s2 = arg0 ? "activate" : "session";

      try {
         String s = VAsString(arg0);
         if (arg5 != null && !arg5.equalsIgnoreCase(s)) {
            X = "License sign-in changed. Retry activation.";
            return false;
         } else if (!arg0 && !arg1.matches("[a-f0-9]{64}")) {
            a = false;
            AuthorizationState.uAsVoid(null);
            X = "Enter your license key to register this install.";
            return false;
         } else {
            AuthorizationClaims.Type_y authorizationclaims$type_y = AuthorizationClaims.FAsOc_Type_y(
               arg0, arg1, l5.MAsString(), s, DeviceIdentityStore.FAsW1(), System.currentTimeMillis() / 1000L
            );
            AuthHttpExchange.Type_h authhttpexchange$type_h = AuthHttpExchange.gAsRz_Type_h(
               PlatformOrigin.wAsURI().resolve("/api/client/" + s2), authorizationclaims$type_y.body(), arg0
            );
            if (J || i != S.get()) {
               return false;
            } else if (!authhttpexchange$type_h.valid()) {
               if (!authhttpexchange$type_h.transientFailure()) {
                  AuthorizationState.uAsVoid(null);
               }

               if (!arg0 && authhttpexchange$type_h.expired() && arg2) {
                  String s3 = R.pAsString(arg1);
                  if (!s3.isEmpty()) {
                     LunexSolutions.L.info("[Larp/Auth] Session token expired; checking a replacement shared by another instance");
                     return xAsBoolean(false, s3, false, i, authorizationclaims$type_y.player());
                  }
               }

               X = authhttpexchange$type_h.error();
               if (!arg0) {
                  if (authhttpexchange$type_h.transientFailure() && OAsBoolean(false)) {
                     X = X + ". Retrying every 30 seconds.";
                  } else {
                     a = false;
                  }
               }

               PlatformService.x.YAsCompletableFuture();
               if (authhttpexchange$type_h.expired()) {
                  try {
                     Path path = l5.d.resolve("session.json");
                     JsonObject jsonobject = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
                     if (arg1.equals(jsonobject.get("installToken").getAsString())) {
                        Files.deleteIfExists(path);
                     }
                  } catch (RuntimeException | IOException ioexception) {
                  }

                  E = "";
                  vAsVoid(false);
               }

               LunexSolutions.L
                  .warn(
                     "[Larp/Auth] Server rejected {} request (expired={}, transient={}); see authentication screen",
                     new Object[]{s2, authhttpexchange$type_h.expired(), authhttpexchange$type_h.transientFailure()}
                  );
               return false;
            } else {
               String s1 = arg0 ? authhttpexchange$type_h.token() : arg1;

               AuthorizationClaims.Type_l authorizationclaims$type_l;
               try {
                  authorizationclaims$type_l = AuthorizationClaims.KAsOc_Type_l(
                     authhttpexchange$type_h, authorizationclaims$type_y, s1, System.currentTimeMillis() / 1000L, System.nanoTime()
                  );
               } catch (IOException ioexception1) {
                  if (!arg0) {
                     a = false;
                  }

                  AuthorizationState.uAsVoid(null);
                  X = ioexception1.getMessage();
                  LunexSolutions.L.warn("[Larp/Auth] Signed authorization rejected; runtime access suspended");
                  return false;
               }

               if (!J && i == S.get()) {
                  int j;
                  synchronized (P) {
                     if (J || i != S.get()) {
                        return false;
                     }

                     if (!authorizationclaims$type_y.player().equalsIgnoreCase(VAsString(arg0))) {
                        S.incrementAndGet();
                        AuthorizationState.uAsVoid(null);
                        X = "License sign-in changed. Retry activation.";
                        return false;
                     }

                     if (!RuntimeAdmission.m0(
                        authhttpexchange$type_h.grant(),
                        authorizationclaims$type_y.operation(),
                        authorizationclaims$type_y.challenge(),
                        authorizationclaims$type_y.device(),
                        authorizationclaims$type_y.hwid(),
                        authorizationclaims$type_y.player(),
                        authorizationclaims$type_l.tokenHash()
                     )) {
                        if (!arg0) {
                           a = false;
                        }

                        AuthorizationState.uAsVoid(null);
                        X = "Protected authorization rejected; update the client or retry activation";
                        LunexSolutions.L.warn("[Larp/Auth] Native authorization rejected; runtime access suspended");
                        return false;
                     }

                     j = !s1.equals(E) ? 1 : 0;
                     E = s1;
                     h = authorizationclaims$type_y.player();
                     G = authhttpexchange$type_h.user();
                     n = "";
                     AuthorizationState.uAsVoid(authorizationclaims$type_l);
                  }

                  if (arg0 || j != 0) {
                     vAsVoid(arg0);
                  }

                  X = "Authenticated" + (G.isEmpty() ? "" : " as " + G);
                  F = System.nanoTime() + 300000000000L;
                  f = 0L;
                  a = false;
                  NotificationCategory.CAsVoid("Auth", NotificationCategory.Type_o.REQUEST_SUCCEEDED);
                  LunexSolutions.L.info("[Larp/Auth] VPS {} request authenticated (hardwareBinding=v2)", s2);
                  return true;
               } else {
                  return false;
               }
            }
         }
      } catch (IOException ioexception2) {
         boolean flag = a;
         X = AuthErrorMessages.oAsString(ioexception2);
         boolean flag1 = OAsBoolean(arg0);
         if (flag1) {
            X = X + ". Retrying every 30 seconds.";
         }

         if (!(ioexception2 instanceof FileSystemException)) {
            PlatformService.x.YAsCompletableFuture();
         }

         if (flag1 && flag) {
            LunexSolutions.L.debug("[Larp/Auth] Session retry failed: {}", X);
         } else {
            LunexSolutions.L.error("[Larp/Auth] " + s2 + " failed: " + X, ioexception2);
         }

         return false;
      } catch (RuntimeException runtimeexception) {
         if (!arg0) {
            a = false;
         }

         AuthorizationState.uAsVoid(null);
         X = runtimeexception instanceof IllegalStateException
               && runtimeexception.getMessage() != null
               && runtimeexception.getMessage().startsWith("Cannot read machine hardware identity")
            ? runtimeexception.getMessage()
            : "Unable to prepare authentication request";
         LunexSolutions.L.error("[Larp/Auth] " + X, runtimeexception);
         return false;
      }
   }

   private static void vAsVoid(boolean arg0) {
   }

   private static void VAsVoid() {
   }
}
