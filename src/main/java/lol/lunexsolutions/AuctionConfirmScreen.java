package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11909;
import net.minecraft.class_124;
import net.minecraft.class_1277;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3917;
import net.minecraft.class_476;
import net.minecraft.class_9290;
import net.minecraft.class_9334;
import net.minecraft.class_9930;

public final class AuctionConfirmScreen extends class_476 {
   private final class_2338 L;
   private final SpawnerEntityCatalog w;
   private final int h;
   private final int a;
   private final long X;
   private class_1799 E = class_1799.field_8037;
   private int H = -1;
   private long v;
   private boolean T;

   public AuctionConfirmScreen(class_2338 arg1, SpawnerEntityCatalog arg2, int arg3, int arg4) {
      super(iAsGenericContainerScreenHandler(arg2, arg3, arg4), class_310.method_1551().field_1724.method_31548(), class_2561.method_43470("Confirm Sell"));
      this.L = arg1 == null ? null : arg1.method_10062();
      this.w = arg2;
      this.h = arg3;
      this.a = arg4;
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      this.X = fakespawnercontroller.WAsLong(arg2.a, arg3) + fakespawnercontroller.WAsLong(arg2.o, arg4);
   }

   private static class_1707 iAsGenericContainerScreenHandler(SpawnerEntityCatalog arg0, int arg1, int arg2) {
      class_1277 class_1277 = new class_1277(27);
      class_1277.method_5447(
         11,
         NAsItemStack(
            new class_1799(class_1802.field_8879),
            class_2561.method_43470("Cancel").method_27692(class_124.field_1068),
            List.of(class_2561.method_43470("Click to cancel").method_27695(new class_124[]{class_124.field_1080, class_124.field_1056}))
         )
      );
      ArrayList arraylist = new ArrayList();
      if (arg2 > 0) {
         arraylist.add(XAsText(arg0.o, arg2));
      }

      if (arg1 > 0) {
         arraylist.add(XAsText(arg0.a, arg1));
      }

      class_1277.method_5447(13, NAsItemStack(arg0.AAsItemStack(), class_2561.method_43470("Loot").method_27692(class_124.field_1068), arraylist));
      long i = FakeSpawnerController.ZAsMa().WAsLong(arg0.a, arg1) + FakeSpawnerController.ZAsMa().WAsLong(arg0.o, arg2);
      class_1277.method_5447(
         15,
         NAsItemStack(
            new class_1799(class_1802.field_8581),
            FakeSpawnerController.ZAsMa().OAsText(i),
            List.of(class_2561.method_43470("Click to sell items").method_27695(new class_124[]{class_124.field_1080, class_124.field_1056}))
         )
      );
      return new class_1707(class_3917.field_17326, 0, class_310.method_1551().field_1724.method_31548(), class_1277, 3);
   }

   private static class_1799 NAsItemStack(class_1799 arg0, class_2561 arg1, List<class_2561> arg2) {
      arg0.method_57379(class_9334.field_49631, arg1.method_27661().method_27694(var0x -> var0x.method_10978(false)));
      if (!arg2.isEmpty()) {
         arg0.method_57379(class_9334.field_49632, new class_9290(arg2));
      }

      return arg0;
   }

   private static class_2561 XAsText(class_1792 arg0, int arg1) {
      String s = arg0 == class_1802.field_8511 ? "Rotten Flesh" : arg0.method_7864(new class_1799(arg0)).getString() + "s";
      return class_2561.method_43470(arg1 + " ")
         .method_27694(var0x -> var0x.method_36139(64648).method_10978(false))
         .method_10852(class_2561.method_43470(s).method_27692(class_124.field_1068));
   }

   protected void method_62000(class_9930 arg1) {
   }

   private void Obf_863015af() {
      ((class_1707)this.field_2797).method_34254(class_1799.field_8037);
      this.field_22787.method_1507(null);
      FakeSpawnerController.ZAsMa().lAsVoid(this.L);
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      if (!this.E.method_7960() && System.currentTimeMillis() >= this.v) {
         if (this.T) {
            this.Obf_863015af();
            return;
         }

         ((class_1707)this.field_2797).method_7611(this.H).method_7673(this.E);
         this.E = class_1799.field_8037;
      }

      ((class_1707)this.field_2797).method_34254(this.E.method_7960() ? this.field_22787.field_1724.field_7498.method_34255() : this.E);
      super.method_25394(arg1, arg2, arg3, arg4);
      this.method_2380(arg1, arg2, arg3);
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.E.method_7960() && (arg1.method_74245() == 0 || arg1.method_74245() == 1)) {
         for (int i : new int[]{11, 13, 15}) {
            class_1735 class_1735 = ((class_1707)this.field_2797).method_7611(i);
            int j = this.field_2776 + class_1735.field_7873;
            int k = this.field_2800 + class_1735.field_7872;
            if (!(arg1.comp_4798() < j) && !(arg1.comp_4798() >= j + 16) && !(arg1.comp_4799() < k) && !(arg1.comp_4799() >= k + 16)) {
               if (i == 11) {
                  this.Obf_863015af();
                  return true;
               }

               if (i == 15) {
                  if (this.X <= 0L) {
                     ChatMessages.RAsVoid(class_2561.method_43470("Spawner loot price unavailable").method_27692(class_124.field_1061), true);
                     return true;
                  }

                  FakeSpawnerController.ZAsMa().oAsVoid(this.L, this.w.a, this.h);
                  FakeSpawnerController.ZAsMa().oAsVoid(this.L, this.w.o, this.a);
                  o.qAsVoid(this.X);
                  this.T = true;
               }

               this.H = i;
               this.E = class_1735.method_7677().method_7972();
               class_1735.method_7673(class_1799.field_8037);
               ((class_1707)this.field_2797).method_34254(this.E);
               this.v = System.currentTimeMillis() + 200L;
               return true;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   protected void method_2383(class_1735 arg1, int arg2, int arg3, class_1713 arg4) {
   }

   public void method_25419() {
      this.Obf_863015af();
   }

   public void method_25432() {
      ((class_1707)this.field_2797).method_34254(class_1799.field_8037);
   }
}
