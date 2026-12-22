package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.module.lunex;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_1011;
import net.minecraft.class_310;

public final class AppearanceAssets {
   private static final ExecutorService u = Executors.newSingleThreadExecutor(arg0 -> {
      Thread thread = new Thread(arg0, "lunex-Assets");
      thread.setDaemon(true);
      return thread;
   });
   private static final AtomicLong Z = new AtomicLong();
   private static volatile AppearanceCodec i = AppearanceCodec.EMPTY;
   public static volatile String y = "Local only";
   public static volatile String O = "";
   private static boolean r;
   private static final AtomicBoolean w = new AtomicBoolean();
   private static volatile long h;

   public static boolean lAsBoolean() {
      return StartupPresentation.get();
   }

   private static Path bAsPath() {
      return class_310.method_1551().field_1697.toPath().resolve("config/lunex-appearance.json");
   }

   public static AppearanceCodec IAsWh() {
      return i;
   }

   public static void GenericVoidOps() {
      ClientLog.GenericVoidOps("Appearance", "Local appearance enabled; multiplayer sharing is removed");
      long i = Z.incrementAndGet();
      PetUniformBinder.execute(() -> {
         try {
            AppearanceCodec appearancecodec = AppearanceAssets.i;
            if (!r) {
               Path path = bAsPath();
               if (Files.exists(path) && Files.size(path) <= 360000L) {
                  appearancecodec = AppearanceCodec.parse(JsonParser.parseString(Files.readString(path)).getAsJsonObject());
               }

               r = true;
            }

            lAsVoid(appearancecodec, i, false);
         } catch (Exception exception) {
            O = "Could not load appearance: " + exception.getMessage();
         }
      });
   }

   public static void hAsVoid() {
      Z.incrementAndGet();
      SkinTextureHelper.DAsVoid();
      ClientLog.XVoidOps("Appearance", "Local appearance disabled; original textures restored");
   }

   public static void oAsVoid(String arg0) {
      long i = Z.incrementAndGet();
      PetUniformBinder.execute(
         () -> {
            AppearanceCodec appearancecodec = AppearanceAssets.i;
            QuaternionDoubleMath(
               new AppearanceCodec(
                  !arg0.equals("skin") && !arg0.equals("all") ? appearancecodec.skin() : "",
                  !arg0.equals("cape") && !arg0.equals("all") ? appearancecodec.cape() : "",
                  appearancecodec.slim(),
                  !arg0.equals("cape") && !arg0.equals("all") ? appearancecodec.hideCape() : false,
                  !arg0.equals("name") && !arg0.equals("all") ? appearancecodec.name() : "",
                  new JsonObject()
               ),
               i
            );
         }
      );
   }

   public static void rAsVoid(boolean arg0) {
      long i = Z.incrementAndGet();
      PetUniformBinder.execute(
         () -> {
            AppearanceCodec appearancecodec = AppearanceAssets.i;
            QuaternionDoubleMath(
               new AppearanceCodec(appearancecodec.skin(), appearancecodec.cape(), arg0, appearancecodec.hideCape(), appearancecodec.name(), new JsonObject()),
               i
            );
         }
      );
   }

   public static void NAsVoid(String arg0, boolean arg1) {
      long i = Z.incrementAndGet();
      O = "Loading PNG...";
      PetUniformBinder.execute(
         () -> {
            try {
               Path path = Path.of(arg0);
               if (Files.size(path) > 131072L) {
                  throw new IllegalArgumentException("PNG exceeds 128 KiB");
               }

               byte[] abyte;
               try (InputStream inputstream = Files.newInputStream(path)) {
                  abyte = inputstream.readNBytes(131073);
               }

               SkinImageValidation.yAsVoid(abyte, arg1);
               String s = Base64.getEncoder().encodeToString(abyte);
               AppearanceCodec appearancecodec = AppearanceAssets.i;
               lAsVoid(
                  new AppearanceCodec(
                     arg1 ? s : appearancecodec.skin(),
                     arg1 ? appearancecodec.cape() : s,
                     appearancecodec.slim(),
                     arg1 && appearancecodec.hideCape(),
                     appearancecodec.name(),
                     new JsonObject()
                  ),
                  i,
                  true
               );
            } catch (Exception exception) {
               O = "Load failed: " + exception.getMessage();
            }
         }
      );
   }

   public static void eAsVoid(String arg0) {
      if (!arg0.matches("[A-Za-z0-9_]{1,16}")) {
         O = "Enter a Minecraft username";
      } else if (System.nanoTime() >= h && StartupPresentation.compareAndSet(false, true)) {
         h = System.nanoTime() + TimeUnit.SECONDS.toNanos(5L);
         long i = Z.incrementAndGet();
         O = "Looking up " + arg0 + "...";
         PetUniformBinder.execute(
            () -> {
               try {
                  JsonObject jsonobject = HttpsJsonClient.rAsJsonObject("https://api.mojang.com/users/profiles/minecraft/" + arg0, 8192);
                  String s = jsonobject.get("id").getAsString();
                  if (!s.matches("[0-9a-fA-F]{32}")) {
                     throw new IllegalArgumentException("Invalid profile");
                  }

                  JsonObject jsonobject1 = HttpsJsonClient.rAsJsonObject("https://sessionserver.mojang.com/session/minecraft/profile/" + s, 32768);
                  JsonObject jsonobject2 = null;

                  for (JsonElement jsonelement : jsonobject1.getAsJsonArray("properties")) {
                     JsonObject jsonobject3 = jsonelement.getAsJsonObject();
                     if (jsonobject3.get("name").getAsString().equals("textures")) {
                        jsonobject2 = JsonParser.parseString(
                              new String(Base64.getDecoder().decode(jsonobject3.get("value").getAsString()), StandardCharsets.UTF_8)
                           )
                           .getAsJsonObject()
                           .getAsJsonObject("textures");
                     }
                  }

                  if (jsonobject2 == null || !jsonobject2.has("SKIN")) {
                     throw new IllegalArgumentException("No public skin");
                  }

                  JsonObject jsonobject4 = jsonobject2.getAsJsonObject("SKIN");
                  int j = jsonobject4.has("metadata") && "slim".equals(jsonobject4.getAsJsonObject("metadata").get("model").getAsString()) ? 1 : 0;
                  lAsVoid(
                     new AppearanceCodec(
                        FAsString(jsonobject4, true),
                        jsonobject2.has("CAPE") ? FAsString(jsonobject2.getAsJsonObject("CAPE"), false) : "",
                        j != 0,
                        !jsonobject2.has("CAPE"),
                        jsonobject.get("name").getAsString(),
                        new JsonObject()
                     ),
                     i,
                     true
                  );
               } catch (Exception exception) {
                  O = "Import failed: " + exception.getMessage();
               } finally {
                  StartupPresentation.set(false);
               }
            }
         );
      } else {
         O = "Please wait before starting another lookup";
      }
   }

   private static String FAsString(JsonObject arg0, boolean arg1) throws Exception {
      String s = arg0.get("url").getAsString().replace("http://", "https://");
      if (!s.matches("https://textures\\.minecraft\\.net/texture/[a-fA-F0-9]+")) {
         throw new IllegalArgumentException("Untrusted texture URL");
      } else {
         byte[] abyte = HttpsJsonClient.LAsByteArray(s, 131072);
         SkinImageValidation.yAsVoid(abyte, arg1);
         return Base64.getEncoder().encodeToString(abyte);
      }
   }

   private static void QuaternionDoubleMath(AppearanceCodec arg0, long arg1) {
      try {
         lAsVoid(arg0, arg1, true);
      } catch (Exception exception) {
         O = "Appearance failed: " + exception.getMessage();
      }
   }

   private static void lAsVoid(AppearanceCodec arg0, long arg1, boolean arg3) throws Exception {
      class_1011 class_1011 = SkinImageValidation.FAsNativeImage(arg0.skin(), true);
      class_1011 class_1011x = null;

      try {
         class_1011x = SkinImageValidation.FAsNativeImage(arg0.cape(), false);
      } catch (Exception exception) {
         if (class_1011 != null) {
            class_1011.close();
         }

         throw exception;
      }

      if (arg1 != Z.get()) {
         if (class_1011 != null) {
            class_1011.close();
         }

         if (class_1011x != null) {
            class_1011x.close();
         }
      } else {
         try {
            if (arg3) {
               Path path = bAsPath();
               Files.createDirectories(path.getParent());
               Path path1 = path.resolveSibling(path.getFileName() + ".tmp");
               Files.writeString(path1, arg0.json().toString());
               Files.move(path1, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
         } catch (Exception exception1) {
            if (class_1011 != null) {
               class_1011.close();
            }

            if (class_1011x != null) {
               class_1011x.close();
            }

            throw exception1;
         }

         i = arg0;
         class_310.method_1551().execute(() -> {
            if (arg1 != Z.get()) {
               if (class_1011 != null) {
                  class_1011.close();
               }

               if (class_1011 != null) {
                  class_1011.close();
               }
            } else {
               SkinTextureHelper.DAsVoid();
               AppearanceSync lunex = lunex.BAsLUNEX();
               if (lunex != null && lunex.isOperational()) {
                  SkinTextureHelper.J = SkinTextureHelper.aAsNq_Type_i("own", arg0, class_1011, class_1011);
               } else {
                  if (class_1011 != null) {
                     class_1011.close();
                  }

                  if (class_1011 != null) {
                     class_1011.close();
                  }
               }

               O = "Appearance saved";
            }
         });
      }
   }
}
