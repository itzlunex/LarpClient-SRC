package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.module.FakeSpawner;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class DonutAuctionApi {
   private static final DonutAuctionApi z = new DonutAuctionApi();
   private static final String L = "https://api.donutsmp.net/v1/auction/list/";
   private static final long w = 10000L;
   private static final long p = 600L;
   private static final Pattern Y = Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");
   private static final Pattern S = Pattern.compile("(?<![A-Za-z0-9])[A-Za-z0-9]{16,}(?![A-Za-z0-9])");
   private final HttpClient c = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();
   private final Map<String, DonutAuctionApi.Type_i> O = new HashMap<>();
   private final ArrayDeque<DonutAuctionApi.Type_n> J = new ArrayDeque<>();
   private long D;
   private boolean k;

   private DonutAuctionApi() {
   }

   public static DonutAuctionApi ZAsA6() {
      return z;
   }

   public void IAsVoid(class_2561 arg1) {
      if (arg1 != null) {
         String s = arg1.getString();
         if (s != null && !s.isBlank()) {
            String s1 = s.toLowerCase(Locale.ROOT);
            if (s1.contains("api") && (s1.contains("key") || s1.contains("token"))) {
               String s2 = NAsString(s);
               if (s2 != null && !s2.equals(FakeSpawner.kAsFakeSpawner().PAsString())) {
                  FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
                  fakespawner.PlayerActionHandler(s2);
                  fakespawner.IAsVoid();
                  yAsVoid("DonutSMP API token captured", class_124.field_1060);
               }
            }
         }
      }
   }

   public void AAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      int i = class_310 != null && class_310.field_1724 != null && class_310.field_1687 != null ? 1 : 0;
      this.k = i != 0;
      if (i != 0 && !FakeSpawner.kAsFakeSpawner().PAsString().isBlank()) {
         long j = System.currentTimeMillis();
         if (j - this.D >= 600L && !this.J.isEmpty()) {
            DonutAuctionApi.Type_n donutauctionapi$type_n = this.J.poll();
            this.D = j;
            this.qAsVoid(class_310, donutauctionapi$type_n, 0);
         }
      }
   }

   public void vAsVoid(String arg1, Consumer<Long> arg2) {
      String s = GAsString(arg1);
      if (!s.isEmpty()) {
         DonutAuctionApi.Type_i donutauctionapi$type_i = this.O.get(s);
         if (donutauctionapi$type_i != null && System.currentTimeMillis() - donutauctionapi$type_i.AtEStateHelper() < 10000L) {
            arg2.accept(donutauctionapi$type_i.price());
         } else {
            for (DonutAuctionApi.Type_n donutauctionapi$type_n : this.J) {
               if (donutauctionapi$type_n.term().equals(s)) {
                  return;
               }
            }

            if (!FakeSpawner.kAsFakeSpawner().PAsString().isBlank()) {
               this.PAsVoid(new DonutAuctionApi.Type_n(s, arg2));
            }
         }
      }
   }

   public long WAsLong(String arg1) {
      DonutAuctionApi.Type_i donutauctionapi$type_i = this.O.get(GAsString(arg1));
      return donutauctionapi$type_i == null ? 0L : donutauctionapi$type_i.price();
   }

   private void PAsVoid(DonutAuctionApi.Type_n arg1) {
      this.J.add(arg1);
   }

   private void qAsVoid(class_310 arg1, DonutAuctionApi.Type_n arg2, int arg3) {
      String s = FakeSpawner.kAsFakeSpawner().PAsString();
      if (s != null && !s.isBlank() && arg3 <= 1) {
         Builder builder = HttpRequest.newBuilder(URI.create("https://api.donutsmp.net/v1/auction/list/1"))
            .timeout(Duration.ofSeconds(15L))
            .header("Authorization", "Bearer " + s)
            .header("Accept", "application/json");
         if (arg3 == 0) {
            builder.header("Content-Type", "application/json")
               .method("GET", BodyPublishers.ofString("{\"search\":\"" + arg2.term() + "\",\"sort\":\"lowest_price\"}"));
         } else {
            builder.GET();
         }

         this.c.sendAsync(builder.build(), BodyHandlers.ofString()).whenComplete((var4x, var5x) -> arg1.execute(() -> {
            if (var5x == null && var4x.statusCode() != 401) {
               if (var4x.statusCode() != 200) {
                  this.qAsVoid(arg1, arg2, arg3 + 1);
               } else {
                  long i = qAsLong((String)var4x.body(), arg2.term());
                  this.O.put(arg2.term(), new DonutAuctionApi.Type_i(i, System.currentTimeMillis()));
                  arg2.onResult().accept(i);
               }
            } else if (var4x != null && var4x.statusCode() == 401) {
               this.O.put(arg2.term(), new DonutAuctionApi.Type_i(0L, System.currentTimeMillis()));
               arg2.onResult().accept(0L);
            } else {
               this.qAsVoid(arg1, arg2, arg3 + 1);
            }
         }));
      } else {
         this.O.put(arg2.term(), new DonutAuctionApi.Type_i(0L, System.currentTimeMillis()));
         arg2.onResult().accept(0L);
      }
   }

   private static long qAsLong(String arg0, String arg1) {
      try {
         JsonElement jsonelement = JsonParser.parseString(arg0);
         if (!jsonelement.isJsonObject()) {
            return 0L;
         } else {
            JsonObject jsonobject = jsonelement.getAsJsonObject();
            JsonElement jsonelement1 = jsonobject.get("result");
            if (jsonelement1 != null && jsonelement1.isJsonArray()) {
               long i = 9223372036854775807L;

               for (JsonElement jsonelement2 : jsonelement1.getAsJsonArray()) {
                  if (jsonelement2.isJsonObject()) {
                     JsonObject jsonobject1 = jsonelement2.getAsJsonObject();
                     JsonElement jsonelement3 = jsonobject1.get("price");
                     if (jsonelement3 != null && !jsonelement3.isJsonNull()) {
                        double d0;
                        try {
                           d0 = jsonelement3.getAsDouble();
                        } catch (NumberFormatException numberformatexception) {
                           continue;
                        }

                        if (!(d0 <= 0.0)) {
                           JsonElement jsonelement4 = jsonobject1.get("item");
                           if (jsonelement4 != null && jsonelement4.isJsonObject()) {
                              JsonObject jsonobject2 = jsonelement4.getAsJsonObject();
                              if (XAsBoolean(jsonobject2, arg1)) {
                                 long j = 1L;
                                 JsonElement jsonelement5 = jsonobject2.get("count");
                                 if (jsonelement5 != null && !jsonelement5.isJsonNull()) {
                                    j = Math.max(1L, jsonelement5.getAsLong());
                                 }

                                 i = Math.min(i, Math.max(1L, Math.round(d0 / j)));
                              }
                           }
                        }
                     }
                  }
               }

               return i == 9223372036854775807L ? 0L : i;
            } else {
               return 0L;
            }
         }
      } catch (Exception exception) {
         return 0L;
      }
   }

   private static boolean XAsBoolean(JsonObject arg0, String arg1) {
      String s = IAsString(arg1);
      String s1 = GAsString(arg0, "id");
      if (s1 != null) {
         return IAsString(s1).equals(s);
      } else {
         String s2 = GAsString(arg0, "display_name");
         return s2 != null && IAsString(s2).equals(s);
      }
   }

   private static String IAsString(String arg0) {
      String s = GAsString(arg0).replace(' ', '_').replace('-', '_');
      int i = s.indexOf(58);
      return i >= 0 ? s.substring(i + 1) : s;
   }

   private static String GAsString(String arg0) {
      return arg0 == null ? "" : arg0.trim().toLowerCase(Locale.ROOT);
   }

   private static String GAsString(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && !jsonelement.isJsonNull()) {
         String s = jsonelement.getAsString();
         return s != null && !s.isBlank() ? s : null;
      } else {
         return null;
      }
   }

   private static String NAsString(String arg0) {
      Matcher matcher = Y.matcher(arg0);
      if (matcher.find()) {
         return matcher.group();
      } else {
         Matcher matcher1 = S.matcher(arg0);
         String s = null;

         while (matcher1.find()) {
            if (s == null || matcher1.group().length() > s.length()) {
               s = matcher1.group();
            }
         }

         return s;
      }
   }

   private static void yAsVoid(String arg0, class_124 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1724 != null) {
         class_310.execute(() -> {
            if (class_310.field_1724 != null) {
               ChatMessages.RAsVoid(class_2561.method_43470("[Fake Elytra] " + arg0).method_27692(arg1), false);
            }
         });
      }
   }

   private record Type_i(long price, long AtEStateHelper) {
   }

   private record Type_n(String term, Consumer<Long> onResult) {
   }
}
