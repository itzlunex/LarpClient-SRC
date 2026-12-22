package lol.lunexsolutions.module;

import lol.lunexsolutions.LunexSolutions;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class ModuleBlockHighlight {
   private class_1309 K;
   private Integer Q;

   public class_1309 HAsLivingEntity(ModuleBlockHighlight.Type_p arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null && class_310.field_1687 != null) {
         double d0 = class_310.field_1724.method_18798().method_1033() * 2.0;
         double PDoubleOps = arg1.searchRange() + Math.min(3.0, d0);
         if (arg1.focus() && this.Q != null) {
            if (class_310.field_1687.method_8469(this.Q) instanceof class_1309 class_1309
               && class_1309.method_5805()
               && this.MAsBoolean(class_1309, arg1)
               && pAsDouble(class_1309) <= PDoubleOps
               && HAsBoolean(class_1309, arg1.fov())
               && (arg1.ignoreWalls() || class_310.field_1724.method_6057(class_1309))) {
               this.K = class_1309;
               return this.K;
            }

            this.Q = null;
         }

         ArrayList arraylist = new ArrayList();

         for (class_1297 class_1297 : class_310.field_1687.method_18112()) {
            if (class_1297 instanceof class_1309 class_1309
               && this.MAsBoolean(class_1309, arg1)
               && pAsDouble(class_1309) <= PDoubleOps
               && HAsBoolean(class_1309, arg1.fov())
               && (arg1.ignoreWalls() || class_310.field_1724.method_6057(class_1309))) {
               arraylist.add(class_1309);
            }
         }

         if (arraylist.isEmpty()) {
            this.EmptyActionMarker();
            return null;
         } else {
            arraylist.sort(CAsComparator(arg1.sort()));
            this.K = (class_1309)arraylist.getFirst();
            if (arg1.focus()) {
               this.Q = this.K.method_5628();
            }

            return this.K;
         }
      } else {
         this.EmptyActionMarker();
         return null;
      }
   }

   public boolean MAsBoolean(class_1309 arg1, ModuleBlockHighlight.Type_p arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg1 == class_310.field_1724) {
         return false;
      } else if (!arg1.method_5805() || arg1.method_6032() <= 0.0F || arg1.method_31481()) {
         return false;
      } else if (arg1 == class_310.field_1724.method_49694()) {
         return false;
      } else if (arg1 instanceof class_1657 class_1657) {
         if (class_1657.method_7325()) {
            return false;
         } else if (AAsBoolean(class_1657)) {
            return false;
         } else if (!arg2.players()) {
            return false;
         } else {
            return !arg2.invisibles() && class_1657.method_5767() ? false : arg2.naked() || !YAsBoolean(class_1657);
         }
      } else if (arg1 instanceof class_1429) {
         return arg2.animals();
      } else {
         return arg1 instanceof class_1308 && !(arg1 instanceof class_1531) ? arg2.mobs() : false;
      }
   }

   private static boolean AAsBoolean(class_1657 arg0) {
      MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
      return mcfriend != null && mcfriend.SAsBoolean(arg0.method_5477().getString());
   }

   private static boolean YAsBoolean(class_1657 arg0) {
      for (class_1304 class_1304 : new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
         if (!arg0.method_6118(class_1304).method_7960()) {
            return false;
         }
      }

      return true;
   }

   private static double pAsDouble(class_1309 arg0) {
      return y.nAsVec3d(arg0).method_1020(class_310.method_1551().field_1724.method_33571()).method_1033();
   }

   private static double zAsDouble(class_1309 arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      class_243 class_243 = class_746.method_33571();
      class_243 class_243x = Aura.YAsVec3d();
      class_243 class_243xx = y.nAsVec3d(arg0).method_1020(class_243).method_1029();
      return Math.acos(class_3532.method_15350(class_243x.method_1026(class_243xx), -1.0, 1.0)) * 57.29577951308232;
   }

   private static boolean HAsBoolean(class_1309 arg0, double arg1) {
      return arg1 >= 360.0 || zAsDouble(arg0) <= Math.max(0.0, arg1) * 0.5;
   }

   private static Comparator<class_1309> CAsComparator(String arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      Comparator comparator = Comparator.comparingDouble(entity -> class_746.method_5858((class_1297)entity));

      return switch (arg0) {
         case "Health" -> Comparator.<class_1309>comparingDouble(var0x -> var0x.method_6032() + var0x.method_6067()).thenComparing(comparator);
         case "FOV" -> Comparator.comparingDouble(ModuleBlockHighlight::zAsDouble).thenComparing(comparator);
         case "Armor" -> Comparator.comparingDouble(class_1309::method_6096).thenComparingDouble(var0x -> var0x.method_6032() + var0x.method_6067());
         default -> comparator;
      };
   }

   public class_1309 kAsLivingEntity() {
      return this.K;
   }

   public void EmptyActionMarker() {
      this.K = null;
      this.Q = null;
   }

   public record Type_p(
      double searchRange,
      boolean players,
      boolean mobs,
      boolean animals,
      boolean invisibles,
      boolean naked,
      boolean focus,
      boolean ignoreWalls,
      String sort,
      double fov
   ) {
   }
}
