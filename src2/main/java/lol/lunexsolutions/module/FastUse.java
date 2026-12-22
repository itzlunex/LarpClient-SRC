package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import java.util.Set;
import net.minecraft.class_1747;
import net.minecraft.class_1776;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_746;
import net.minecraft.class_9463;

public final class FastUse extends Module {
   public static final int Q = 4;
   private static FastUse G;
   private final NumberSetting x = this.addSetting(new NumberSetting("Use Interval", "Ticks between uses while Use is held. Vanilla is 4", 1.0, 1.0, 4.0, 1.0));
   private final BooleanSetting P = this.addSetting(new BooleanSetting("Blocks", "Place blocks faster", true));
   private final BooleanSetting a = this.addSetting(
      new BooleanSetting("Projectiles", "Throw experience bottles, pearls, snowballs, eggs, potions, wind charges and fireworks faster", true)
   );
   private final BooleanSetting z = this.addSetting(new BooleanSetting("Other Items", "Use every other item faster", true));

   public FastUse() {
      super("Fast Use", "Remove the delay between item uses", Category.PLAYER, -1);
      G = this;
   }

   public static int gAsInt(int arg0) {
      return Math.clamp((long)arg0, 1, 4);
   }

   public static boolean lAsBoolean(class_1799 arg0, boolean arg1, boolean arg2, boolean arg3) {
      if (arg0 != null && !arg0.method_7960()) {
         class_1792 class_1792 = arg0.method_7909();
         if (class_1792 instanceof class_1747) {
            return arg1;
         } else {
            return !(class_1792 instanceof class_9463) && !(class_1792 instanceof class_1776) ? arg3 : arg2;
         }
      } else {
         return false;
      }
   }

   public static int HAsInt(int arg0) {
      if (G != null && G.isEnabled() && RecoveredRuntimeOperations.m2(430) == 737504052) {
         FastUse fastuse = G;
         if (fastuse != null && fastuse.isRuntimeActive() && !b_.EAsBoolean()) {
            class_746 class_746 = getMc().field_1724;
            if (class_746 == null) {
               return arg0;
            } else {
               boolean flag = fastuse.P.getValue();
               boolean flag1 = fastuse.a.getValue();
               boolean flag2 = fastuse.z.getValue();
               return !lAsBoolean(class_746.method_6047(), flag, flag1, flag2) && !lAsBoolean(class_746.method_6079(), flag, flag1, flag2)
                  ? arg0
                  : Math.min(arg0, gAsInt(fastuse.x.getValue().intValue()));
            }
         } else {
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(431) != 12340680) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid(
            "FastUse",
            "Enabled; use interval {} ticks (blocks {}, projectiles {}, other items {})",
            this.x.getValue().intValue(),
            this.P.getValue(),
            this.a.getValue(),
            this.z.getValue()
         );
      }
   }

   @Override
   public String getStatus() {
      int i = gAsInt(this.x.getValue().intValue());
      return i == 1 ? "Every tick" : i + " ticks";
   }
}
