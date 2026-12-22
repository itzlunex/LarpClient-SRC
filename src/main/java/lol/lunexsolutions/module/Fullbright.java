package lol.lunexsolutions.module;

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
      if (false) {
         throw new IllegalStateException();
      } else {
         a = true;
         this.i = null;
      }
   }

   @Override
   public void onTick() {
      if (true && this.isInGame()) {
         String s = this.x.getValue();
         if (((s.equals(this.i)) != 0 ? 1 : 0) == 0) {
            this.oAsVoid(this.i);
            this.pAsVoid(s);
            this.i = s;
         }

         if ((("NightVision".equals(this.i)) == 0 ? 1 : 0) == 0) {
            Lunexheadles.field_1724.method_6092(new class_1293(class_1294.field_5925, 400, 0, false, false, false));
         } else if ((("Gamma".equals(this.i)) == 0 ? 1 : 0) == 0) {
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
         this.G = (Double)Lunexheadles.field_1690.method_42473().method_41753();
         this.DAsVoid(16.0);
      }
   }

   private void oAsVoid(String arg1) {
      if (arg1 != null) {
         if ("Gamma".equals(arg1)) {
            this.DAsVoid(this.G);
         } else if ("NightVision".equals(arg1)) {
            Lunexheadles.field_1724.method_6016(class_1294.field_5925);
         }
      }
   }

   private void DAsVoid(double arg1) {
      Lunexheadles.field_1690.method_42473().field_37868 = arg1;
   }

   public static boolean UAsBoolean() {
      return false ? false : a;
   }
}
