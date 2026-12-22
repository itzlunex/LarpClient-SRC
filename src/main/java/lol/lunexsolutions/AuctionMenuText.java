package lol.lunexsolutions;

import java.util.Locale;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

public final class AuctionMenuText {
   private AuctionMenuText() {
   }

   public static class_1799 NAsItemStack(class_1799 arg0) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      return fakespawnercontroller.YAsBoolean(arg0) ? class_1799.field_8037 : fakespawnercontroller.XAsItemStack(arg0);
   }

   public static boolean BAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310 != null && class_310.field_1755 != null && class_310.field_1755.method_25440().getString().toLowerCase(Locale.ROOT).contains("auction");
   }

   public static boolean nAsBoolean(class_1799 arg0) {
      if (Sha256Digest.RAsBoolean(arg0)) {
         return true;
      } else if (!BAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = class_310.method_1551().field_1724;
         if (class_746 == null) {
            return false;
         } else {
            for (class_1735 class_1735 : class_746.field_7512.field_7761) {
               if (class_1735.field_7871 == class_746.method_31548()) {
                  break;
               }

               if (class_1735.method_7677() == arg0) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static boolean WAsBoolean(class_1799 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (FakeSpawnerController.ZAsMa().XAsBoolean()
         && class_310.field_1755 != null
         && class_310.field_1755.method_25440().getString().toLowerCase(Locale.ROOT).contains("sell")) {
         class_9290 class_9290 = (class_9290)arg0.method_58694(class_9334.field_49632);
         return class_9290 != null
            && class_9290.comp_2400().stream().anyMatch(var0x -> var0x.getString().toUpperCase(Locale.ROOT).contains("CLICK TO SELL ITEMS"));
      } else {
         return false;
      }
   }

   public static long yAsLong() {
      class_746 class_746 = class_310.method_1551().field_1724;
      return class_746 == null
         ? 0L
         : class_746.field_7512
            .field_7761
            .stream()
            .filter(arg1 -> arg1.field_7871 != class_746.method_31548())
            .mapToLong(var0x -> FakeSpawnerController.ZAsMa().QAsLong(var0x.method_7677()))
            .sum();
   }

   public static String mAsString(long arg0) {
      if (arg0 >= 1000000000L) {
         return uAsString(arg0 / 1.0E9) + "B";
      } else if (arg0 >= 1000000L) {
         return uAsString(arg0 / 1000000.0) + "M";
      } else {
         return arg0 >= 1000L ? uAsString(arg0 / 1000.0) + "K" : Long.toString(arg0);
      }
   }

   private static String uAsString(double arg0) {
      return String.format(Locale.ROOT, "%.1f", arg0).replaceAll("\\.0$", "");
   }
}
