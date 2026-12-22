package lol.lunexsolutions;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.stream.Collectors;
import net.minecraft.class_1799;
import net.minecraft.class_9334;
import net.minecraft.class_9336;

public final class Sha256Digest {
   public static void RAsVoid(class_1799 arg0, boolean arg1) {
      if (!arg0.method_7960() && (Object)arg0 instanceof Sha256Digest.Type_c sha256digest$type_c) {
         sha256digest$type_c.fakeElytra$setRealPurchase(arg1);
      }
   }

   private Sha256Digest() {
   }

   public static class_1799 fAsItemStack(class_1799 arg0) {
      if (!arg0.method_7960() && (Object)arg0 instanceof Sha256Digest.Type_c sha256digest$type_c) {
         sha256digest$type_c.fakeSpawner$setPreview(true);
      }

      return arg0;
   }

   public static boolean oAsBoolean(class_1799 arg0) {
      return arg0 != null && !arg0.method_7960() && (Object)arg0 instanceof Sha256Digest.Type_c sha256digest$type_c && sha256digest$type_c.fakeSpawner$isPreview();
   }

   public static String DAsString(class_1799 arg0) {
      String s = arg0.method_57353()
         .method_57833()
         .filter(
            var0x -> var0x.comp_2443() != class_9334.field_49632
               && var0x.comp_2443() != class_9334.field_49631
               && var0x.comp_2443() != class_9334.field_50239
               && var0x.comp_2443() != class_9334.field_49629
               && var0x.comp_2443() != class_9334.field_49639
         )
         .map(Object::toString)
         .sorted()
         .collect(Collectors.joining("\n"));
      return EAsString(arg0.method_7909().method_40131().method_40237().method_29177() + "\n" + s);
   }

   public static String EAsString(String arg0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(arg0.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IllegalStateException(nosuchalgorithmexception);
      }
   }

   public static boolean RAsBoolean(class_1799 arg0) {
      return arg0 != null && !arg0.method_7960() && (Object)arg0 instanceof Sha256Digest.Type_c sha256digest$type_c && sha256digest$type_c.fakeElytra$isRealPurchase();
   }

   public interface Type_c {
      boolean fakeElytra$isRealPurchase();

      void fakeElytra$setRealPurchase(boolean arg1);

      boolean fakeSpawner$isPreview();

      void fakeSpawner$setPreview(boolean arg1);
   }
}
