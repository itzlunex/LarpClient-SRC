package lol.lunexsolutions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10538;
import net.minecraft.class_156;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_12079.class_12081;

public final class CapeTextureCache {
   private static final long G = 30000000000L;
   private static final Map<String, CompletableFuture<class_12081>> U = new HashMap<>();
   private static final Map<String, Long> P = new HashMap<>();
   private static class_10538 b;

   public static CompletableFuture<class_12081> xAsCompletableFuture(CapeCatalog.Type_r arg0) {
      CompletableFuture completablefuture = PetUniformBinder.get(arg0.hash());
      if (completablefuture == null || completablefuture.isCompletedExceptionally() && MAsBoolean(arg0)) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (b == null) {
            b = new class_10538(class_310.method_1487(), class_310.method_1531(), class_310);
         }

         class_2960 class_2960 = net.minecraft.class_2960.method_60655("lunexsolutions", "capes/" + arg0.hash());
         Path path = class_310.field_1697.toPath().resolve("config/lunexsolutions/capes").resolve(arg0.hash() + ".png");
         ClientLog.XVoidOps("Capes", "Loading {} from cache or {}", arg0.label(), arg0.url());
         CompletableFuture completablefuture1 = PetGeometryBuilder.method_65861(class_2960, path, arg0.url(), false).whenCompleteAsync((var2x, var3x) -> {
            if (var3x != null) {
               iAsVoid(arg0, path, var3x);
            }
         }, class_310);
         PetUniformBinder.put(arg0.hash(), completablefuture1);
         P.remove(arg0.hash());
         return completablefuture1;
      } else {
         return completablefuture;
      }
   }

   public static class_12081 KAsAssetInfo_TextureAsset(CapeCatalog.Type_r arg0) {
      CompletableFuture completablefuture = xAsCompletableFuture(arg0);
      return completablefuture.isDone() && !completablefuture.isCompletedExceptionally() ? (class_12081)completablefuture.join() : null;
   }

   private static boolean MAsBoolean(CapeCatalog.Type_r arg0) {
      Long olong = P.get(arg0.hash());
      return olong == null || System.nanoTime() - olong >= 30000000000L;
   }

   private static void iAsVoid(CapeCatalog.Type_r arg0, Path arg1, Throwable arg2) {
      P.put(arg0.hash(), System.nanoTime());
      CompletableFuture.runAsync(() -> {
         try {
            Files.deleteIfExists(arg1);
         } catch (Exception exception) {
         }
      }, class_156.method_55473().method_64116("capeCache"));
      ClientLog.hAsVoid("Capes", "Download or decode failed for " + arg0.label() + "; retrying", arg2);
   }

   private CapeTextureCache() {
   }
}
