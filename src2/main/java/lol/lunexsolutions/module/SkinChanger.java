package lol.lunexsolutions.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.obf.q240a4660874b1b31.PlayerSkinTextureDownloaderInvoker;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.HttpsJsonClient;
import lol.lunexsolutions.SkinImageValidation;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import net.minecraft.class_1011;
import net.minecraft.class_1068;
import net.minecraft.class_156;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_10726;
import net.minecraft.class_12079.class_12081;

public final class SkinChanger extends Module {
   private static SkinChanger y;
   private static final ExecutorService C = Executors.newSingleThreadExecutor(arg0 -> {
      Thread thread = new Thread(arg0, "Larp-SkinChanger");
      thread.setDaemon(true);
      return thread;
   });
   private final ModeSetting p = this.addSetting(new ModeSetting("Skin", "Choose a PNG from the skins folder", "None", "None", "Default") {
      @Override
      public boolean isSearchable() {
         return true;
      }

      @Override
      public boolean acceptsValue(String arg1) {
         return super.acceptsValue(arg1) || SkinChanger.eAsBoolean(arg1);
      }

      @Override
      public void setValue(String arg1) {
         if (!this.getModes().contains(arg1) && SkinChanger.eAsBoolean(arg1)) {
            ArrayList arraylist = new ArrayList<>(this.getModes());
            arraylist.add(arg1);
            this.oAsVoid(arraylist);
         }

         super.setValue(arg1);
      }
   });
   private final ModeSetting I = this.addSetting(new ModeSetting("Model", "Auto uses the copied player's arm type", "Auto", "Auto", "Wide", "Slim"));
   private final TextSetting U = this.addSetting(new TextSetting("Copy Player", "Minecraft username; leave empty to use the selected skin", ""));
   private final AtomicLong T = new AtomicLong();
   private class_2960 a;
   private boolean l;
   private volatile boolean O;
   private volatile String F = "Select a skin or enter a username";
   private String i = "";
   private String f = "";
   private long g;
   private long h;
   private String Q = "";
   private boolean L;
   private boolean s;

   public SkinChanger() {
      super("Skin Changer", "Use a custom or copied skin locally", Category.VISUALS, -1);
      y = this;
      this.p.visibleWhen(() -> this.U.getValue().isBlank());
      this.I.visibleWhen(() -> !this.p.pAsBoolean("None") || !this.U.getValue().isBlank());
      this.p.onChanged(arg1 -> {
         this.h = 0L;
         if (this.OAsBoolean()) {
            this.KAsVoid();
         }
      });
      this.U.onChanged(arg1 -> {
         this.T.incrementAndGet();
         this.L = true;
         this.h = 0L;
         this.i = arg1.strip();
         this.g = System.nanoTime();
      });
   }

   public static SkinChanger pAsSkinChanger() {
      return y;
   }

   private Path vAsPath() {
      return mc.field_1697.toPath().resolve("config/lunexsolutions/skins");
   }

   @Override
   public String getStatus() {
      return this.F;
   }

   public void YAsVoid() {
      Path path = this.vAsPath();
      C.execute(() -> {
         try {
            Files.createDirectories(path);
            mc.execute(() -> class_156.method_668().method_60932(path));
         } catch (Exception exception) {
            this.F = "Could not open skins folder";
            ClientLog.lAsVoid("SkinChanger", "Folder stage failed", exception);
         }
      });
   }

   public void fAsVoid() {
      Path path = this.vAsPath();
      C.execute(
         () -> {
            try {
               Files.createDirectories(path);

               List list;
               try (Stream<Path> stream = Files.list(path)) {
                  list = stream.filter(arg0 -> Files.isRegularFile(arg0) && arg0.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".png"))
                     .map(arg0 -> arg0.getFileName().toString())
                     .filter(arg0 -> arg0.length() <= 128)
                     .sorted(String.CASE_INSENSITIVE_ORDER)
                     .limit(256L)
                     .toList();
               }

               ArrayList arraylist = new ArrayList<>(List.of("None", "Default"));
               arraylist.addAll(list);
               mc.execute(() -> this.p.oAsVoid(arraylist));
            } catch (Exception exception) {
               this.F = "Could not read skins folder";
               ClientLog.lAsVoid("SkinChanger", "Library stage failed", exception);
            }
         }
      );
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(64) != 398840042) {
         throw new AuthorizationChangedException();
      } else {
         this.f = "";
         this.h = 0L;
         this.fAsVoid();
         this.KAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.T.incrementAndGet();
      this.tAsVoid();
      this.f = this.Q = "";
      this.F = "Original skin restored";
      ClientLog.GAsVoid("SkinChanger", "Disabled; local texture released");
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(65) == 825538850) {
         String s = this.U.getValue().strip();
         long i = System.nanoTime();
         if (RecoveredRuntimeOperations.m4(s.equals(this.i), 0, 411543553) == 0) {
            this.i = s;
            this.g = i;
         }

         if (RecoveredRuntimeOperations.m4(this.O, 0, 1888281602) == 0
            && (
               RecoveredRuntimeOperations.m4(this.L, 0, 1958351861) != 0
                  || !s.equals(this.f)
                  || RecoveredRuntimeOperations.m4(this.p.getValue().equals(this.Q), 0, 1265091476) == 0
            )
            && i - this.g >= 600000000L
            && i >= this.h) {
            this.KAsVoid();
         }
      }
   }

   public void KAsVoid() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(66) == 1635748135 && this.OAsBoolean()) {
         if (this.O) {
            this.T.incrementAndGet();
            this.L = true;
         } else {
            this.L = false;
            String s = this.U.getValue().strip();
            String s1 = this.p.getValue();
            if (!s.isEmpty() && !lAsBoolean(s)) {
               this.F = "Enter a Minecraft username (1 to 16 characters)";
            } else if (!s.isEmpty() || !s1.equals("None") && !s1.equals("Default")) {
               long i = this.T.incrementAndGet();
               this.O = true;
               this.F = s.isEmpty() ? "Loading " + s1 : "Looking up " + s + "...";
               Path path = this.vAsPath();
               C.execute(
                  () -> {
                     class_1011 class_1011 = null;

                     try {
                        byte b0 = 0;
                        byte[] abyte;
                        if (s.isEmpty()) {
                           Path path1 = path.resolve(s1).normalize();
                           if (!path1.getParent().equals(path.normalize()) || !s1.toLowerCase(Locale.ROOT).endsWith(".png")) {
                              throw new IllegalArgumentException("Choose a PNG from the skins folder");
                           }

                           try (InputStream inputstream = Files.newInputStream(path1)) {
                              abyte = inputstream.readNBytes(131073);
                           }
                        } else {
                           JsonObject jsonobject = HttpsJsonClient.rAsJsonObject("https://api.mojang.com/users/profiles/minecraft/" + s, 8192);
                           String s2 = jsonobject.get("id").getAsString();
                           if (!s2.matches("[a-fA-F0-9]{32}")) {
                              throw new IllegalArgumentException("Invalid player profile");
                           }

                           JsonObject jsonobject1 = HttpsJsonClient.rAsJsonObject("https://sessionserver.mojang.com/session/minecraft/profile/" + s2, 32768);
                           JsonObject jsonobject2 = null;

                           for (JsonElement jsonelement : jsonobject1.getAsJsonArray("properties")) {
                              JsonObject jsonobject3 = jsonelement.getAsJsonObject();
                              if (jsonobject3.get("name").getAsString().equals("textures")) {
                                 jsonobject2 = JsonParser.parseString(
                                       new String(Base64.getDecoder().decode(jsonobject3.get("value").getAsString()), StandardCharsets.UTF_8)
                                    )
                                    .getAsJsonObject()
                                    .getAsJsonObject("textures")
                                    .getAsJsonObject("SKIN");
                              }
                           }

                           if (jsonobject2 == null) {
                              throw new IllegalArgumentException("Player has no public skin");
                           }

                           String s3 = jsonobject2.get("url").getAsString().replace("http://", "https://");
                           if (!s3.matches("https://textures\\.minecraft\\.net/texture/[a-fA-F0-9]+")) {
                              throw new IllegalArgumentException("Unexpected texture URL");
                           }

                           b0 = (byte)(jsonobject2.has("metadata") && "slim".equals(jsonobject2.getAsJsonObject("metadata").get("model").getAsString()) ? 1 : 0);
                           abyte = HttpsJsonClient.LAsByteArray(s3, 131072);
                        }

                        SAsVoid(abyte);
                        class_1011 = class_1011.method_4309(new ByteArrayInputStream(abyte));
                        class_1011 = PlayerSkinTextureDownloaderInvoker.lunexProcessSkin(class_1011, "Skin Changer");
                        class_1011 class_1011x = class_1011;
                        class_1011 = null;
                        byte b1 = b0;
                        mc.execute(() -> {
                           if (i == this.T.get() && this.OAsBoolean()) {
                              try {
                                 class_2960 class_2960 = SkinImageValidation.JAsIdentifier("skin-changer-" + i, class_1011x);
                                 this.tAsVoid();
                                 this.a = class_2960;
                                 this.l = b1 != 0;
                                 this.f = s;
                                 this.Q = s1;
                                 this.F = s.isEmpty() ? s1 : "Copied " + s;
                                 ClientLog.GAsVoid("SkinChanger", "Skin applied: {}, model={}", this.F, this.I.getValue());
                              } catch (RuntimeException runtimeexception) {
                                 class_1011x.close();
                                 this.F = "Texture registration failed";
                                 ClientLog.lAsVoid("SkinChanger", "GPU registration failed; previous skin retained", runtimeexception);
                              }
                           } else {
                              class_1011x.close();
                           }
                        });
                     } catch (Exception exception) {
                        mc.execute(() -> {
                           if (i == this.T.get() && this.OAsBoolean()) {
                              this.F = "Skin failed: " + exception.getMessage();
                              this.h = System.nanoTime() + 30000000000L;
                              ClientLog.lAsVoid("SkinChanger", "Resolve/decode failed; original or previous skin retained", exception);
                           }
                        });
                     } finally {
                        if (class_1011 != null) {
                           class_1011.close();
                        }

                        mc.execute(() -> this.O = false);
                     }
                  }
               );
            } else {
               this.T.incrementAndGet();
               this.tAsVoid();
               this.f = s;
               this.Q = s1;
               this.F = s1.equals("Default") ? "Default Minecraft skin" : "Original skin";
            }
         }
      }
   }

   public static boolean eAsBoolean(String arg0) {
      return arg0 != null
         && arg0.length() <= 128
         && arg0.length() > 4
         && !arg0.contains("/")
         && !arg0.contains("\\")
         && arg0.codePoints().noneMatch(Character::isISOControl)
         && arg0.toLowerCase(Locale.ROOT).endsWith(".png");
   }

   public static boolean lAsBoolean(String arg0) {
      return arg0 != null && arg0.matches("[A-Za-z0-9_]{1,16}");
   }

   public static void SAsVoid(byte[] arg0) {
      if (arg0.length >= 33 && arg0.length <= 131072) {
         ByteBuffer bytebuffer = ByteBuffer.wrap(arg0);
         if (bytebuffer.getLong() == -8552249625308161526L && bytebuffer.getInt() == 13 && bytebuffer.getInt() == 1229472850) {
            int i = bytebuffer.getInt();
            int j = bytebuffer.getInt();
            if (i != 64 || j != 32 && j != 64) {
               throw new IllegalArgumentException("Skin must be 64x64 or legacy 64x32");
            }
         } else {
            throw new IllegalArgumentException("Expected PNG");
         }
      } else {
         throw new IllegalArgumentException("Skin must be a PNG of at most 128 KiB");
      }
   }

   private void tAsVoid() {
      SkinImageValidation.XAsVoid(this.a);
      this.a = null;
   }

   private boolean OAsBoolean() {
      return this.isRuntimeActive() || this.s && this.isOperational();
   }

   public class_8685 zAsSkinTextures(class_8685 arg1) {
      if (arg1 == null || this.isRuntimeActive()) {
         return this.ZAsSkinTextures(arg1);
      } else if (this.isOperational()) {
         if (!this.s) {
            this.s = true;
            this.f = this.Q = "";
            this.h = 0L;
            ClientLog.XAsVoid("SkinChanger", "Menu preview loading the saved selection without a world");
         }

         this.onTick();
         return this.ZAsSkinTextures(arg1);
      } else {
         if (this.s || this.a != null) {
            this.s = false;
            this.T.incrementAndGet();
            this.tAsVoid();
            this.f = this.Q = "";
            ClientLog.XAsVoid("SkinChanger", "Menu preview ended; local texture released");
         }

         return arg1;
      }
   }

   public class_8685 aAsSkinTextures(UUID arg1, class_8685 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(67) == 2044249746) {
         return this.isRuntimeActive() && arg2 != null && mc.field_1724 != null && arg1.equals(mc.field_1724.method_5667()) ? this.ZAsSkinTextures(arg2) : arg2;
      } else {
         return arg2;
      }
   }

   private class_8685 ZAsSkinTextures(class_8685 arg1) {
      if (arg1 == null) {
         return null;
      } else if (this.p.pAsBoolean("None") && this.U.getValue().isBlank() && this.a == null) {
         return arg1;
      } else {
         Object object = this.a == null
            ? (this.p.pAsBoolean("Default") ? class_1068.method_62620().comp_1626() : arg1.comp_1626())
            : new class_10726(this.a, this.a);
         class_7920 class_7920 = this.a == null
            ? (this.p.pAsBoolean("Default") ? class_1068.method_62620().comp_1629() : arg1.comp_1629())
            : (this.l ? net.minecraft.class_7920.field_41122 : net.minecraft.class_7920.field_41123);
         class_7920 class_7920x = this.I.pAsBoolean("Auto") ? class_7920 : (this.I.pAsBoolean("Slim") ? class_7920.field_41122 : class_7920.field_41123);
         return new class_8685((class_12081)object, arg1.comp_1627(), arg1.comp_1628(), class_7920x, arg1.comp_1630());
      }
   }
}
