package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import net.minecraft.class_310;

public final class NoBlockRotation extends Module {
   private static volatile NoBlockRotation f;
   public static final long Y = 42L;
   private static volatile boolean M;

   public NoBlockRotation() {
      super("No Block Rotation", "Keep randomized block textures facing consistently", Category.RENDER, -1);
      f = this;
   }

   public static boolean EAsBoolean() {
      return f != null && f.isEnabled() && RecoveredRuntimeOperations.m2(320) == 178458259 ? M : false;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(321) != 343449446) {
         throw new AuthorizationChangedException();
      } else {
         M = true;
         this.lAsVoid();
      }
   }

   @Override
   public void onDisable() {
      M = false;
      this.lAsVoid();
   }

   private void lAsVoid() {
      class_310 class_310 = getMc();
      if (class_310 != null && class_310.field_1687 != null && class_310.field_1769 != null) {
         class_310.field_1769.method_3279();
         ClientLog.XAsVoid("Terrain", "No Block Rotation: {} uniform seed; rebuilding chunk models", M ? "enabled" : "disabled");
      }
   }
}
