package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import java.util.Set;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1496;
import net.minecraft.class_1531;
import net.minecraft.class_1533;
import net.minecraft.class_1534;
import net.minecraft.class_1540;
import net.minecraft.class_1646;
import net.minecraft.class_1688;
import net.minecraft.class_2185;
import net.minecraft.class_2478;
import net.minecraft.class_2680;

public final class AntiTrap extends Module {
   private static AntiTrap x;
   private final BooleanSetting J = this.yAsBooleanSetting("Paintings", true);
   private final BooleanSetting f = this.yAsBooleanSetting("Item Frames", true);
   private final BooleanSetting A = this.yAsBooleanSetting("Minecarts", true);
   private final BooleanSetting G = this.yAsBooleanSetting("Falling Blocks", false);
   private final BooleanSetting C = this.yAsBooleanSetting("Armor Stands", false);
   private final BooleanSetting B = this.yAsBooleanSetting("Banners", false);
   private final BooleanSetting n = this.yAsBooleanSetting("Villagers", false);
   private final BooleanSetting Q = this.yAsBooleanSetting("Horses", false);
   private final BooleanSetting T = this.yAsBooleanSetting("Signs", false);
   private final BooleanSetting L = this.yAsBooleanSetting("Boats", false);

   public AntiTrap() {
      super("AntiTrap", "Skip interactions with selected trap objects", Category.COMBAT, -1);
      x = this;
   }

   private BooleanSetting yAsBooleanSetting(String arg1, boolean arg2) {
      return this.addSetting(new BooleanSetting(arg1, "Ignore " + arg1.toLowerCase() + " when interacting", arg2));
   }

   public static boolean TAsBoolean(class_1297 arg0) {
      if (x != null && x.isEnabled() && RecoveredRuntimeOperations.m2(240) == 1330186442) {
         AntiTrap antitrap = x;
         return antitrap != null
            && antitrap.isRuntimeActive()
            && arg0 != null
            && (
               arg0 instanceof class_1534 && antitrap.J.getValue()
                  || arg0 instanceof class_1533 && antitrap.f.getValue()
                  || arg0 instanceof class_1688 && antitrap.A.getValue()
                  || arg0 instanceof class_1540 && antitrap.G.getValue()
                  || arg0 instanceof class_1531 && antitrap.C.getValue()
                  || arg0 instanceof class_1646 && antitrap.n.getValue()
                  || arg0 instanceof class_1496 && antitrap.Q.getValue()
                  || arg0 instanceof class_10255 && antitrap.L.getValue()
            );
      } else {
         return false;
      }
   }

   public static boolean YAsBoolean(class_2680 arg0) {
      if (x != null && x.isEnabled() && RecoveredRuntimeOperations.m2(241) == 247659559) {
         AntiTrap antitrap = x;
         return antitrap != null
            && antitrap.isRuntimeActive()
            && arg0 != null
            && (arg0.method_26204() instanceof class_2185 && antitrap.B.getValue() || arg0.method_26204() instanceof class_2478 && antitrap.T.getValue());
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(242) != 442068588) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("AntiTrap", "Interaction trap filters active");
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("AntiTrap", "Interaction trap filters released");
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT);
   }
}
