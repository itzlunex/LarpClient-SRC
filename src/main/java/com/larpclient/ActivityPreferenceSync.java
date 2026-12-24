package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public final class ActivityPreferenceSync {
   public static final long V = 60000L;
   public static final long s = 120000L;
   public static final int j = 32;
   private final ActivityPreferenceSync.Type_t e;
   private final Consumer<String> k;
   private final LinkedHashMap<String, JsonObject> t = new LinkedHashMap<>();
   private final Map<UUID, Long> m = new LinkedHashMap<>();
   private String w = "";
   private String Y = "";
   private String a = "";
   private boolean d;
   private boolean G;
   private boolean h;
   private long x;
   private long P = -1L;
   private long v;
   private long Q;
   private long Z;
   private long K;
   private int L;
   private long y;
   private ActivityPreferenceSync.Type_y D;
   private String R;
   private String W;
   private JsonObject B;

   public ActivityPreferenceSync(ActivityPreferenceSync.Type_t arg1, Consumer<String> arg2, JsonObject arg3) {
      this.e = arg1;
      this.k = arg2;
      this.B = arg3;
   }

   public synchronized void bAsVoid(String arg1, String arg2, boolean arg3, long arg4, long arg6) {
      if (!Objects.equals(this.w, arg1)) {
         this.EAsVoid();
         this.w = arg1;
         if (this.B != null && arg1.equals(QAsString(this.B, "scope"))) {
            try {
               this.Y = QAsString(this.B, "owner");
               JsonArray jsonarray = this.B.getAsJsonArray("pending");
               if (jsonarray.size() > 32) {
                  throw new IllegalArgumentException();
               }

               for (JsonElement jsonelement : jsonarray) {
                  JsonObject jsonobject = jsonelement.getAsJsonObject();
                  BAsVoid(jsonobject, arg6);
                  this.t.put(QAsString(jsonobject, "sessionId"), jsonobject.deepCopy());
               }
            } catch (RuntimeException runtimeexception) {
               this.t.clear();
               this.Y = "";
               this.k.accept("Invalid queued activity discarded");
            }
         }

         this.B = null;
         this.k.accept(arg1.isEmpty() ? "Collection stopped: account unavailable" : "Checking dashboard consent");
      }

      if (arg1.isEmpty()) {
         this.P = arg4;
      } else {
         int k = this.d && arg4 < this.Q ? 1 : 0;
         String s = KAsString(arg2);
         if (!Objects.equals(this.R, s)) {
            this.R = null;
            this.W = null;
         }

         long l = this.K + Math.max(0L, arg4 - this.Z);
         int i = this.D != null && l / 86400000L != this.D.I / 86400000L ? 1 : 0;
         if (this.D != null && k != 0 && this.D.X.equals(s) && arg3 && this.h && this.P >= 0L) {
            this.D.L = this.D.L + Math.max(0L, Math.min(2000L, arg4 - this.P));
         }

         if (this.D != null && (s == null || !this.D.X.equals(s) || k == 0 || i != 0)) {
            int j = k != 0 && this.D.X.equals(s) ? 1 : 0;
            this.DAsVoid(j == 0);
         }

         if (k != 0 && s != null && this.D == null) {
            if (this.W == null) {
               this.W = UUID.randomUUID().toString();
               this.R = s;
            }

            this.D = new ActivityPreferenceSync.Type_y(s, l, this.W);
            if (i == 0) {
               this.m.clear();
            }

            this.h = false;
         }

         this.h = arg3;
         this.P = arg4;
         if ((s != null || !this.t.isEmpty()) && arg4 >= this.v && !this.G) {
            JsonObject jsonobject1 = k != 0 ? this.yAsJsonObject() : null;
            if (jsonobject1 != null || k == 0 || s != null || arg4 + 60000L >= this.Q) {
               this.VAsVoid(jsonobject1, arg4);
            }
         }
      }
   }

   private JsonObject yAsJsonObject() {
      if (!this.t.isEmpty()) {
         return this.t.values().iterator().next().deepCopy();
      } else {
         return this.D != null ? this.D.MAsJsonObject() : null;
      }
   }

   private void VAsVoid(JsonObject arg1, long arg2) {
      this.G = true;
      this.v = arg2 + 60000L;
      long i = this.x;

      CompletableFuture completablefuture;
      try {
         completablefuture = this.e.VAsCompletableFuture(this.w, arg1);
      } catch (RuntimeException runtimeexception) {
         completablefuture = CompletableFuture.failedFuture(runtimeexception);
      }

      completablefuture.whenComplete(
         (var6x, arg7) -> {
            synchronized (this) {
               if (i == this.x) {
                  this.G = false;
                  this.y++;
                  long j = Math.max(arg2, this.P);
                  if (arg7 != null) {
                     this.L = Math.min(5, this.L + 1);
                     this.v = j + Math.min(900000L, 60000L << this.L - 1);
                     if (this.L == 1) {
                        this.k.accept("Activity sync unavailable; retaining bounded queue and backing off");
                     }

                     AuthException authexception = PlatformService.BAsAh((Throwable)arg7);
                     if (authexception.vAsInt() == 401 || authexception.vAsInt() == 403) {
                        this.d = false;
                        this.KAsVoid();
                        this.Q = 0L;
                     } else if (arg1 != null && (authexception.vAsInt() == 400 || authexception.vAsInt() == 409 || authexception.vAsInt() == 413)) {
                        this.t.remove(QAsString(arg1, "sessionId"));
                        if (this.D != null && this.D.w.equals(QAsString(arg1, "sessionId"))) {
                           this.D = null;
                        }

                        this.v = j + 900000L;
                        this.k.accept("Activity snapshot rejected; collection paused before retrying consent");
                        this.Q = 0L;
                     }
                  } else {
                     try {
                        this.hAsVoid((JsonObject)var6x, j);
                        if (arg1 != null
                           && (((JsonObject)var6x).get("accepted").getAsBoolean() || "STALE_SNAPSHOT".equals(QAsString((JsonObject)var6x, "reason")))) {
                           String s = QAsString(arg1, "sessionId");
                           JsonObject jsonobject = this.t.get(s);
                           if (jsonobject != null && jsonobject.equals(arg1)) {
                              this.t.remove(s);
                           }
                        }

                        if (this.L > 0) {
                           this.k.accept("Activity sync recovered");
                        }

                        this.L = 0;
                     } catch (RuntimeException runtimeexception1) {
                        this.Q = 0L;
                        this.v = j + 60000L;
                        this.k.accept("Invalid activity consent response; collection suspended");
                     }
                  }
               }
            }
         }
      );
   }

   private void hAsVoid(JsonObject arg1, long arg2) {
      String s = QAsString(arg1, "ownerId");
      if (!s.matches("[0-9]{17,20}")) {
         throw new IllegalArgumentException();
      } else {
         int i = arg1.getAsJsonPrimitive("enabled").isBoolean() && arg1.get("enabled").getAsBoolean() ? 1 : 0;
         long j = Instant.parse(QAsString(arg1, "serverTime")).toEpochMilli();
         String s1 = i != 0 ? QAsString(arg1, "collectionStartsAt") : "";
         long k = i != 0 ? Instant.parse(s1).toEpochMilli() : 0L;
         if (i != 0 && k > j) {
            throw new IllegalArgumentException();
         } else {
            if (!this.Y.isEmpty() && !this.Y.equals(s)) {
               this.t.clear();
               this.D = null;
               this.m.clear();
               this.W = null;
               this.R = null;
            }

            this.Y = s;
            if (i == 0) {
               if (this.d || !this.t.isEmpty()) {
                  this.k.accept("Dashboard tracking off; queued gameplay erased");
               }

               this.t.clear();
               this.D = null;
               this.m.clear();
               this.W = null;
               this.R = null;
            } else if (!this.a.equals(s1)) {
               this.t.values().removeIf(var2x -> Instant.parse(QAsString(var2x, "startedAt")).toEpochMilli() < k);
               if (this.D != null && this.D.I < k) {
                  this.D = null;
                  this.m.clear();
               }

               if (!this.d) {
                  this.k.accept("Dashboard tracking on; collecting private gameplay activity");
               }
            }

            this.a = s1;
            this.d = i != 0;
            this.Q = arg2 + 120000L;
            this.K = j;
            this.Z = arg2;
         }
      }
   }

   public synchronized void DAsVoid(UUID arg1, boolean arg2, long arg3) {
      if (this.D != null && this.d && arg3 < this.Q) {
         this.m.remove(arg1);
         if (arg2) {
            this.m.put(arg1, arg3);
            if (this.m.size() > 128) {
               this.m.remove(this.m.keySet().iterator().next());
            }
         }
      }
   }

   public synchronized void bAsVoid(UUID arg1, long arg2) {
      Long olong = this.m.remove(arg1);
      if (this.D != null && this.d && arg2 < this.Q && olong != null && arg2 >= olong && arg2 - olong <= 15000L) {
         this.D.O = Math.min(100000, this.D.O + 1);
         this.k.accept("Server-attributed player kill queued for next activity snapshot");
      }
   }

   public synchronized void JAsVoid() {
      this.m.clear();
   }

   public synchronized void qAsVoid() {
      this.KAsVoid();
      this.h = false;
      this.W = null;
      this.R = null;
   }

   private void KAsVoid() {
      this.DAsVoid(true);
   }

   private void DAsVoid(boolean arg1) {
      if (this.D != null && (this.D.L >= 1000L || this.D.O > 0)) {
         this.t.put(this.D.w, this.D.MAsJsonObject());
         if (this.t.size() > 32) {
            this.t.remove(this.t.keySet().iterator().next());
            this.k.accept("Activity queue full; oldest unsent session discarded");
         }
      }

      this.D = null;
      if (arg1) {
         this.m.clear();
      }

      this.h = false;
   }

   private void EAsVoid() {
      this.y++;
      this.x++;
      this.t.clear();
      this.D = null;
      this.m.clear();
      this.Y = "";
      this.a = "";
      this.d = false;
      this.G = false;
      this.Q = 0L;
      this.v = 0L;
      this.L = 0;
      this.h = false;
      this.P = -1L;
      this.W = null;
      this.R = null;
   }

   public synchronized long eAsLong() {
      return this.y;
   }

   public synchronized JsonObject fAsJsonObject() {
      if (this.B != null && this.w.isEmpty()) {
         return this.B.deepCopy();
      } else {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("format", 1);
         jsonobject.addProperty("scope", this.w);
         jsonobject.addProperty("owner", this.Y);
         JsonArray jsonarray = new JsonArray();
         this.t.values().forEach(var1x -> jsonarray.add(var1x.deepCopy()));
         if (this.D != null && (this.D.L >= 1000L || this.D.O > 0)) {
            if (jsonarray.size() == 32) {
               jsonarray.remove(0);
            }

            jsonarray.add(this.D.MAsJsonObject());
         }

         jsonobject.add("pending", jsonarray);
         return jsonobject;
      }
   }

   static String QAsString(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0.get(arg1);
      return jsonelement != null && !jsonelement.isJsonNull() ? jsonelement.getAsString() : "";
   }

   public static String KAsString(String arg0) {
      if (arg0 != null && arg0.length() <= 253) {
         String s = arg0.trim().toLowerCase(Locale.ROOT);
         if (!s.matches("(?:[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?|\\[[0-9a-f:]+\\])(?::[0-9]{1,5})?")) {
            return null;
         } else {
            int i = s.startsWith("[") ? s.indexOf(58, s.indexOf(93)) : s.indexOf(58);
            if (i >= 0) {
               int j = Integer.parseInt(s.substring(i + 1));
               if (j < 1 || j > 65535) {
                  return null;
               }

               if (j == 25565) {
                  s = s.substring(0, i);
               }
            }

            return s;
         }
      } else {
         return null;
      }
   }

   static void BAsVoid(JsonObject arg0, long arg1) {
      UUID.fromString(QAsString(arg0, "sessionId"));
      if (arg0.has("connectionId")) {
         UUID.fromString(QAsString(arg0, "connectionId"));
      }

      if (KAsString(QAsString(arg0, "server")) == null) {
         throw new IllegalArgumentException();
      } else {
         long i = Instant.parse(QAsString(arg0, "startedAt")).toEpochMilli();
         if (i >= arg1 - 7776000000L && i <= arg1 + 86400000L) {
            int j = arg0.get("playedSeconds").getAsInt();
            int k = arg0.get("kills").getAsInt();
            if (j < 0 || j > 86400 || k < 0 || k > 100000) {
               throw new IllegalArgumentException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   public interface Type_t {
      CompletableFuture<JsonObject> VAsCompletableFuture(String arg1, JsonObject arg2);
   }

   private static final class Type_y {
      final String w = UUID.randomUUID().toString();
      final String X;
      final String Z;
      final long I;
      long L;
      int O;

      Type_y(String arg1, long arg2, String arg4) {
         this.X = arg1;
         this.I = arg2;
         this.Z = arg4 == null ? this.w : arg4;
      }

      JsonObject MAsJsonObject() {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("sessionId", this.w);
         jsonobject.addProperty("server", this.X);
         jsonobject.addProperty("connectionId", this.Z);
         jsonobject.addProperty("startedAt", Instant.ofEpochMilli(this.I).toString());
         jsonobject.addProperty("playedSeconds", this.L / 1000L);
         jsonobject.addProperty("kills", this.O);
         return jsonobject;
      }
   }
}
