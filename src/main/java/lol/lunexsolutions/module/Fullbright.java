package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import net.minecraft.class_1293;
import net.minecraft.class_1294;

public class Fullbright extends Module {
   private final ModeSetting x = this.addSetting(new ModeSetting("Mode", "Brightness method", "Gamma", "Gamma", "NightVision"));
   private static boolean a = false;
   private double G = 1.0;
   private String i = null;

   public Fullbright() {
      super("Fullbright", "Brighten dark areas", Category.RENDER, -1);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(313) != 2106384541) {
         throw new AuthorizationChangedException();
      } else {
         a = true;
         this.i = null;
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(314) == 130562454 && this.isInGame()) {
         String s = this.x.getValue();
         if (RecoveredRuntimeOperations.m4(s.equals(this.i), 0, 837362948) == 0) {
            this.oAsVoid(this.i);
            this.pAsVoid(s);
            this.i = s;
         }

         if (RecoveredRuntimeOperations.m4("NightVision".equals(this.i), 0, 1898502242) == 0) {
            mc.field_1724.method_6092(new class_1293(class_1294.field_5925, 400, 0, false, false, false));
         } else if (RecoveredRuntimeOperations.m4("Gamma".equals(this.i), 0, 191872480) == 0) {
            this.DAsVoid(16.0);
         }
      }
   }

   @Override
   public void onDisable() {
      a = false;
      if ("Gamma".equals(this.i)) {
         this.DAsVoid(this.G);
      } else if (this.isInGame()) {
         this.oAsVoid(this.i);
      }

      this.i = null;
   }

   private void pAsVoid(String arg1) {
      if ("Gamma".equals(arg1)) {
         this.G = (Double)mc.field_1690.method_42473().method_41753();
         this.DAsVoid(16.0);
      }
   }

   private void oAsVoid(String arg1) {
      if (arg1 != null) {
         if ("Gamma".equals(arg1)) {
            this.DAsVoid(this.G);
         } else if ("NightVision".equals(arg1)) {
            mc.field_1724.method_6016(class_1294.field_5925);
         }
      }
   }

   private void DAsVoid(double arg1) {
      mc.field_1690.method_42473().field_37868 = arg1;
   }

   public static boolean UAsBoolean() {
      return RecoveredRuntimeOperations.m2(315) != 1480924700 ? false : a;
   }
}
