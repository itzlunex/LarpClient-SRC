package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class AuctionSaleConfirmation {
   public static Map<AuctionSaleConfirmation.Type_e, Integer> OAsMap(
      Map<AuctionSaleConfirmation.Type_e, Integer> arg0, AuctionSaleConfirmation.Type_e arg1, int arg2
   ) {
      HashMap<AuctionSaleConfirmation.Type_e, Integer> hashmap = new HashMap<>(arg0);
      int i = hashmap.getOrDefault(arg1, 0) + arg2;
      if (i < 0) {
         return Map.of();
      } else {
         if (i == 0) {
            hashmap.remove(arg1);
         } else {
            hashmap.put(arg1, i);
         }

         return Map.copyOf(hashmap);
      }
   }

   public static boolean WAsBoolean(
      int arg0,
      int arg1,
      Map<AuctionSaleConfirmation.Type_e, Integer> arg2,
      Map<AuctionSaleConfirmation.Type_e, Integer> arg3,
      Map<AuctionSaleConfirmation.Type_e, Integer> arg4
   ) {
      return arg0 != arg1 && arg2.isEmpty() && arg3.equals(arg4);
   }

   public static AuctionSaleConfirmation.Type_j dAsMp_Type_j(
      boolean arg0, int arg1, boolean arg2, Map<AuctionSaleConfirmation.Type_e, Integer> arg3, Map<AuctionSaleConfirmation.Type_e, Integer> arg4
   ) {
      if (arg0 && arg3.equals(arg4) && arg1 < 100) {
         return arg2 && arg1 >= 5 ? AuctionSaleConfirmation.Type_j.CONTINUE : AuctionSaleConfirmation.Type_j.WAIT;
      } else {
         return AuctionSaleConfirmation.Type_j.STOP;
      }
   }

   public static boolean aAsBoolean(boolean arg0, boolean arg1, boolean arg2, int arg3, int arg4) {
      return arg2 && arg4 > 0 && (arg0 || arg1 && arg3 < arg4);
   }

   public static boolean RAsBoolean(String arg0, String arg1, int arg2, int arg3) {
      if (arg2 >= arg3 - 9 && arg2 < arg3 && Set.of("minecraft:lime_stained_glass_pane", "minecraft:green_stained_glass_pane").contains(arg0)) {
         String s = arg1.strip().toLowerCase(Locale.ROOT);
         return s.equals("sell") || s.equals("confirm") || s.equals("confirm sale") || s.startsWith("sell ") || s.startsWith("confirm ");
      } else {
         return false;
      }
   }

   public static boolean ZAsBoolean(String arg0, String arg1, int arg2, int arg3) {
      if (arg2 >= arg3 - 9 && arg2 < arg3) {
         String s = arg1.strip().toLowerCase(Locale.ROOT);
         return Set.of("minecraft:black_stained_glass_pane", "minecraft:gray_stained_glass_pane").contains(arg0)
            ? s.isEmpty()
            : arg0.equals("minecraft:red_stained_glass_pane")
               && (s.equals("cancel") || s.equals("close") || s.equals("back") || s.startsWith("cancel ") || s.startsWith("close "));
      } else {
         return false;
      }
   }

   private AuctionSaleConfirmation() {
   }

   public record Type_e(String id, Object components) {
   }

   public record Type_g(
      int revision,
      AuctionSaleConfirmation.Type_e key,
      int sourceCount,
      Map<AuctionSaleConfirmation.Type_e, Integer> input,
      Map<AuctionSaleConfirmation.Type_e, Integer> inventory
   ) {
      public Type_g(
         int revision,
         AuctionSaleConfirmation.Type_e key,
         int sourceCount,
         Map<AuctionSaleConfirmation.Type_e, Integer> input,
         Map<AuctionSaleConfirmation.Type_e, Integer> inventory
      ) {
         input = Map.copyOf(input);
         inventory = Map.copyOf(inventory);
         this.revision = revision;
         this.key = key;
         this.sourceCount = sourceCount;
         this.input = input;
         this.inventory = inventory;
      }

      public int accepted(int arg1, int arg2, Map<AuctionSaleConfirmation.Type_e, Integer> arg3, Map<AuctionSaleConfirmation.Type_e, Integer> arg4) {
         if (this.revision != arg1 && arg2 >= 0 && arg2 < this.sourceCount) {
            int i = this.sourceCount - arg2;
            return AuctionSaleConfirmation.OAsMap(this.input, this.key, i).equals(arg3)
                  && AuctionSaleConfirmation.OAsMap(this.inventory, this.key, -i).equals(arg4)
               ? i
               : 0;
         } else {
            return 0;
         }
      }
   }

   public static enum Type_j {
      WAIT,
      CONTINUE,
      STOP;
   }
}
