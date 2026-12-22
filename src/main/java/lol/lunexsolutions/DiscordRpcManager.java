package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public final class DiscordRpcManager implements AutoCloseable {
   public static final String u = "1491537245591572480";
   private static final long Y = TimeUnit.SECONDS.toNanos(10L);
   private final Object w = new Object();
   private final List<String> S;
   private final DiscordRpcManager.Type_c Q;
   private final Consumer<String> K;
   private final long C;
   private final long P = System.currentTimeMillis() / 1000L;
   private final ScheduledExecutorService A = Executors.newSingleThreadScheduledExecutor(
      arg0 -> Thread.ofPlatform().daemon().name("lunex-Discord-Guard").unstarted(arg0)
   );
   private volatile boolean r;
   private volatile boolean F;
   private volatile long c;
   private volatile DiscordRpcManager.Type_y e;
   private Thread s;

   public DiscordRpcManager(boolean arg1) {
      this(
         DiscordPipeLocator.XAsList(System.getProperty("os.name", ""), System.getenv()),
         DiscordPipeLocator::iAsByteChannel,
         arg0 -> ClientLog.GenericVoidOps("Discord", arg0),
         15000L
      );
      this.rAsVoid(arg1);
   }

   DiscordRpcManager(List<String> arg1, DiscordRpcManager.Type_c arg2, Consumer<String> arg3, long arg4) {
      this.S = List.copyOf(arg1);
      this.Q = arg2;
      this.K = arg3;
      this.C = arg4;
   }

   public void rAsVoid(boolean arg1) {
      synchronized (this.w) {
         if (!this.F && this.r != arg1) {
            this.r = arg1;
            this.c++;
            DiscordPresenceStatus.publish(arg1 ? DiscordPresenceStatus.Type_d.WAITING : DiscordPresenceStatus.Type_d.OFF, null);
            if (this.s == null && arg1) {
               this.A.scheduleWithFixedDelay(this::PlayerActionHandler, 0L, 100L, TimeUnit.MILLISECONDS);
               this.s = Thread.ofPlatform().daemon().name("lunex-Discord-RPC").start(this::EmptyActionMarker);
            }

            this.w.notifyAll();
         }
      }
   }

   @Override
   public void close() {
      synchronized (this.w) {
         this.F = true;
         this.r = false;
         this.c++;
         DiscordPresenceStatus.publish(DiscordPresenceStatus.Type_d.OFF, null);
         this.w.notifyAll();
         if (this.s == null) {
            this.A.shutdown();
         }
      }
   }

   private boolean eAsBoolean(DiscordRpcManager.Type_y arg1) {
      return !this.F && this.r && arg1.D == this.c;
   }

   private void PlayerActionHandler() {
      DiscordRpcManager.Type_y discordrpcmanager$type_y = this.e;
      if (discordrpcmanager$type_y != null && (!this.eAsBoolean(discordrpcmanager$type_y) || System.nanoTime() > discordrpcmanager$type_y.G)) {
         discordrpcmanager$type_y.close();
      }
   }

   private void EmptyActionMarker() {
      byte AuraEffectDispatcher = 0;

      try {
         while (!this.F) {
            synchronized (this.w) {
               while (!this.r && !this.F) {
                  this.w.wait();
               }

               if (this.F) {
                  return;
               }
            }

            DiscordRpcManager.Type_y discordrpcmanager$type_y1 = new DiscordRpcManager.Type_y(this.c);
            this.e = discordrpcmanager$type_y1;
            String s = "desktop discovery";

            try {
               for (String s1 : this.S) {
                  if (!this.eAsBoolean(discordrpcmanager$type_y1)) {
                     break;
                  }

                  try {
                     discordrpcmanager$type_y1.t = this.Q.JAsByteChannel(s1);
                     break;
                  } catch (IOException ioexception) {
                  }
               }

               if (discordrpcmanager$type_y1.t == null) {
                  throw new IOException("Discord desktop unavailable");
               }

               label478:
               if (this.eAsBoolean(discordrpcmanager$type_y1)) {
                  s = "handshake";
                  discordrpcmanager$type_y1.G = System.nanoTime() + Y;
                  JsonObject jsonobject1 = new JsonObject();
                  jsonobject1.addProperty("v", 1);
                  jsonobject1.addProperty("client_id", "1491537245591572480");
                  lAsVoid(discordrpcmanager$type_y1, 0, jsonobject1);
                  JsonObject jsonobject2 = yAsJsonObject(discordrpcmanager$type_y1);
                  if ("DISPATCH".equals(pAsString(jsonobject2, "cmd")) && "READY".equals(pAsString(jsonobject2, "evt"))) {
                     DiscordAvatarClient discordavatarclient = DiscordAvatarClient.read(lAsJsonObject(lAsJsonObject(jsonobject2, "data"), "user"));
                     if (!this.eAsBoolean(discordrpcmanager$type_y1)) {
                        continue;
                     }

                     String s2 = UUID.randomUUID().toString();
                     s = "activity acknowledgement";
                     lAsVoid(discordrpcmanager$type_y1, 1, CAsJsonObject(this.P, s2));
                     JsonObject jsonobject = yAsJsonObject(discordrpcmanager$type_y1);
                     if ("SET_ACTIVITY".equals(pAsString(jsonobject, "cmd")) && s2.equals(pAsString(jsonobject, "nonce"))) {
                        if (!this.eAsBoolean(discordrpcmanager$type_y1)) {
                           continue;
                        }

                        discordrpcmanager$type_y1.G = 9223372036854775807L;
                        AuraEffectDispatcher = 0;
                        DiscordPresenceStatus.publish(DiscordPresenceStatus.Type_d.ONLINE, discordavatarclient);
                        this.K
                           .accept(
                              "Rich Presence connected: Playing with lunexsolutions.com"
                                 + (discordavatarclient == null ? "" : "; desktop account shown on the account card")
                           );
                        s = "connected session";

                        while (true) {
                           if (!this.eAsBoolean(discordrpcmanager$type_y1)) {
                              break label478;
                           }

                           yAsJsonObject(discordrpcmanager$type_y1);
                        }
                     }

                     throw new IOException("Discord activity acknowledgement missing");
                  }

                  throw new IOException("Discord handshake rejected");
               }
            } catch (RuntimeException | IOException ioexception1) {
               if (this.eAsBoolean(discordrpcmanager$type_y1) && AuraEffectDispatcher == 0) {
                  this.K.accept("Rich Presence unavailable AtEStateHelper " + s + "; retrying every 15 seconds while enabled");
                  AuraEffectDispatcher = 1;
               }
            } finally {
               discordrpcmanager$type_y1.close();
               this.e = null;
               DiscordPresenceStatus.publish(this.r && !this.F ? DiscordPresenceStatus.Type_d.WAITING : DiscordPresenceStatus.Type_d.OFF, null);
               if (!this.r && !this.F && discordrpcmanager$type_y1.t != null) {
                  this.K.accept("Rich Presence disabled; local IPC released");
               }
            }

            synchronized (this.w) {
               if (this.eAsBoolean(discordrpcmanager$type_y1)) {
                  this.w.wait(this.C);
               }
            }
         }
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
      } finally {
         DiscordRpcManager.Type_y discordrpcmanager$type_y = this.e;
         if (discordrpcmanager$type_y != null) {
            discordrpcmanager$type_y.close();
         }

         this.A.shutdown();
         this.K.accept("Rich Presence stopped; local IPC released");
      }
   }

   static JsonObject CAsJsonObject(long arg0, String arg2) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("type", 0);
      jsonobject.addProperty("name", "lunexsolutions.com");
      jsonobject.addProperty("details", "Playing with lunexsolutions.com");
      jsonobject.addProperty("state", "Minecraft " + BuildMetadata.e);
      JsonObject jsonobject1 = new JsonObject();
      jsonobject1.addProperty("start", arg0);
      jsonobject.add("timestamps", jsonobject1);
      JsonObject jsonobject2 = new JsonObject();
      jsonobject2.addProperty("label", "lunexsolutions.com");
      jsonobject2.addProperty("url", "https://lunexsolutions.com");
      JsonArray jsonarray = new JsonArray();
      jsonarray.add(jsonobject2);
      jsonobject.add("buttons", jsonarray);
      JsonObject jsonobject3 = new JsonObject();
      jsonobject3.addProperty("pid", ProcessHandle.current().pid());
      jsonobject3.add("activity", jsonobject);
      JsonObject jsonobject4 = new JsonObject();
      jsonobject4.addProperty("cmd", "SET_ACTIVITY");
      jsonobject4.addProperty("nonce", arg2);
      jsonobject4.add("args", jsonobject3);
      return jsonobject4;
   }

   private static void lAsVoid(DiscordRpcManager.Type_y arg0, int arg1, JsonObject arg2) throws IOException {
      DiscordPipeLocator.NAsVoid(arg0.t, arg1, arg2.toString().getBytes(StandardCharsets.UTF_8));
   }

   private static JsonObject yAsJsonObject(DiscordRpcManager.Type_y arg0) throws IOException {
      while (true) {
         DiscordPipeLocator.Type_i discordpipelocator$type_i = DiscordPipeLocator.cAsXg_Type_i(arg0.t);
         if (discordpipelocator$type_i.opcode() == 3) {
            DiscordPipeLocator.NAsVoid(arg0.t, 4, discordpipelocator$type_i.data());
         } else if (discordpipelocator$type_i.opcode() != 4) {
            if (discordpipelocator$type_i.opcode() != 1) {
               throw new IOException("Discord closed IPC");
            }

            JsonObject jsonobject = JsonParser.parseString(new String(discordpipelocator$type_i.data(), StandardCharsets.UTF_8)).getAsJsonObject();
            if ("ERROR".equals(pAsString(jsonobject, "evt"))) {
               throw new IOException("Discord rejected RPC command");
            }

            return jsonobject;
         }
      }
   }

   static JsonObject lAsJsonObject(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0 == null ? null : arg0.get(arg1);
      return jsonelement != null && jsonelement.isJsonObject() ? jsonelement.getAsJsonObject() : null;
   }

   static String pAsString(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0.get(arg1);
      return jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isString() ? jsonelement.getAsString() : "";
   }

   @FunctionalInterface
   interface Type_c {
      ByteChannel JAsByteChannel(String arg1) throws IOException;
   }

   private static final class Type_y implements AutoCloseable {
      final long D;
      volatile ByteChannel t;
      volatile long G = 9223372036854775807L;

      Type_y(long arg1) {
         this.D = arg1;
      }

      @Override
      public void close() {
         ByteChannel bytechannel = this.t;
         if (bytechannel != null) {
            try {
               bytechannel.close();
            } catch (IOException ioexception) {
            }
         }
      }
   }
}
