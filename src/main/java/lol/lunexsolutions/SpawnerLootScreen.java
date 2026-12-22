package lol.lunexsolutions;

import net.minecraft.class_11909;
import net.minecraft.class_124;
import net.minecraft.class_1277;
import net.minecraft.class_1661;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_476;
import net.minecraft.class_9930;

public class SpawnerLootScreen extends class_476 {
   private final class_2338 c;
   private class_1799 I = class_1799.field_8037;
   private int P = -1;
   private long e;
   private long Z;
   private int n;
   private int H;
   private boolean w;
   private static final class_1277 h = new class_1277(1);

   private void dAsVoid() {
      if (!this.I.method_7960()) {
         if (this.P < 54) {
            ((class_1707)this.field_2797).method_7611(this.P).method_7673(this.I);
         }

         this.I = class_1799.field_8037;
         this.P = -1;
      }
   }

   private void LAsVoid(int arg1) {
      this.P = arg1;
      class_1735 class_1735 = ((class_1707)this.field_2797).method_7611(arg1);
      this.I = (arg1 < 54 ? class_1735 : VisualInventory.eAsSlot(this.field_2797, class_1735)).method_7677().method_7972();
      if (arg1 < 54) {
         class_1735.method_7673(class_1799.field_8037);
      }

      ((class_1707)this.field_2797).method_34254(this.I);
      this.e = System.currentTimeMillis() + 200L;
   }

   private int rAsInt(class_1792 arg1) {
      int i = 0;

      for (int j = 0; j < 45; j++) {
         if (((class_1707)this.field_2797).method_7611(j).method_7677().method_31574(arg1)) {
            i += ((class_1707)this.field_2797).method_7611(j).method_7677().method_7947();
         }
      }

      return i;
   }

   public SpawnerLootScreen(class_1707 arg1, class_1661 arg2, class_2561 arg3) {
      this(arg1, arg2, arg3, null);
   }

   public SpawnerLootScreen(class_1707 arg1, class_1661 arg2, class_2561 arg3, class_2338 arg4) {
      super(arg1, arg2, arg3);
      this.c = arg4 == null ? null : arg4.method_10062();
   }

   protected void method_62000(class_9930 arg1) {
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      if (!this.I.method_7960() && System.currentTimeMillis() >= this.e) {
         this.dAsVoid();
      }

      if (this.w && System.currentTimeMillis() >= this.Z) {
         this.w = false;
         this.field_22787.method_1507(new AuctionConfirmScreen(this.c, FakeSpawnerController.ZAsMa().QAsNa(this.c), this.n, this.H));
      } else {
         if (this.field_22787.field_1724 != null) {
            ((class_1707)this.field_2797).method_34254(this.I.method_7960() ? this.field_22787.field_1724.field_7498.method_34255() : this.I);
         }

         super.method_25394(arg1, arg2, arg3, arg4);
         this.method_2380(arg1, arg2, arg3);
      }
   }

   protected void method_2385(class_332 arg1, class_1735 arg2, int arg3, int arg4) {
      if (this.P >= 54 && arg2.field_7874 == this.P && !this.I.method_7960()) {
         class_1735 class_1735 = new class_1735(h, 0, arg2.field_7873, arg2.field_7872);
         class_1735.field_7874 = arg2.field_7874;
         super.method_2385(arg1, class_1735, arg3, arg4);
      } else {
         super.method_2385(arg1, arg2, arg3, arg4);
      }
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.I.method_7960() && !this.w) {
         if (arg1.method_74245() != 0 && arg1.method_74245() != 1) {
            return true;
         } else {
            for (int i = 0; i < ((class_1707)this.field_2797).field_7761.size(); i++) {
               class_1735 class_1735 = (class_1735)((class_1707)this.field_2797).field_7761.get(i);
               int j = this.field_2776 + class_1735.field_7873;
               int k = this.field_2800 + class_1735.field_7872;
               if (!(arg1.comp_4798() < j) && !(arg1.comp_4798() >= j + 16) && !(arg1.comp_4799() < k) && !(arg1.comp_4799() >= k + 16)) {
                  FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
                  if (i < 45 && SpawnerEntityCatalog.oAsBoolean(class_1735.method_7677().method_7909())) {
                     int j1 = !this.field_22787.field_1690.field_1832.method_1434() && !this.field_22787.field_1724.method_5715() ? 0 : 1;
                     int k1 = j1 != 0
                        ? fakespawnercontroller.yAsInt(class_1735.method_7677().method_7909(), class_1735.method_7677().method_7947())
                        : fakespawnercontroller.IntegerHelper(
                           class_1735.method_7677().method_7909(), arg1.method_74245() == 1 ? 1 : class_1735.method_7677().method_7947()
                        );
                     if (k1 > 0) {
                        class_1735.method_7677().method_7934(k1);
                     }
                  } else if ((i == 48 || i == 50) && this.field_22787.field_1724.field_7498.method_34255().method_7960()) {
                     SpawnerEntityCatalog spawnerentitycatalog = fakespawnercontroller.QAsNa(this.c);
                     int l = this.rAsInt(spawnerentitycatalog.a);
                     int i1 = this.rAsInt(spawnerentitycatalog.o);
                     if (l + i1 == 0) {
                        this.LAsVoid(i);
                        if (i == 48) {
                           ChatMessages.RAsVoid(class_2561.method_43470("Spawner has no loot").method_27692(class_124.field_1061), true);
                        }
                     } else if (i == 48) {
                        this.LAsVoid(i);
                        this.n = l;
                        this.H = i1;
                        this.Z = this.e + 50L;
                        this.w = true;
                     }
                  } else if (i == 49 && this.field_22787.field_1724.field_7498.method_34255().method_7960()) {
                     this.LAsVoid(i);
                  } else if (i < 54) {
                     fakespawnercontroller.dAsBoolean(i);
                  } else if (i >= 54
                     && !VisualInventory.eAsSlot(this.field_2797, class_1735).method_7677().method_7960()
                     && this.field_22787.field_1724.field_7498.method_34255().method_7960()) {
                     this.LAsVoid(i);
                  }

                  if (this.field_22787.field_1724 != null) {
                     ((class_1707)this.field_2797).method_34254(this.I.method_7960() ? this.field_22787.field_1724.field_7498.method_34255() : this.I);
                  }
                  break;
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   protected void method_2383(class_1735 arg1, int arg2, int arg3, class_1713 arg4) {
   }

   public void method_25419() {
      this.field_22787.method_1507(null);
      ShopPurchaseController.wAsVoid(this.c);
   }

   public void method_25432() {
      this.dAsVoid();
   }
}
