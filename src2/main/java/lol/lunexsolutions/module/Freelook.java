package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.SessionManager;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_310;

public class Freelook extends Module {
   private final NumberSetting n = this.addSetting(new NumberSetting("Distance", "Camera distance", 4.0, 1.0, 10.0, 0.5));
   private final ModeSetting c = this.addSetting(
      new ModeSetting("Activation", "Toggle the module key or keep it held to look around", "Toggle", "Toggle", "Hold")
   );
   private static Freelook k;
   private boolean W;

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.CAMERA;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.VANILLA_INPUT);
   }

   public Freelook() {
      super("Freelook", "Look around without turning your player", Category.RENDER, -1);
      k = this;
      this.c.onChanged(arg1 -> {
         if (this.bAsBoolean() || this.W) {
            this.setEnabled(false);
         }
      });
   }

   public boolean bAsBoolean() {
      return this.c.pAsBoolean("Hold");
   }

   private boolean EAsBoolean() {
      int i = this.getKeyBind();
      return KeybindNames.hAsBoolean(i) && KeybindNames.sAsBoolean(getMc().method_22683().method_4490(), i);
   }

   public static boolean HAsBoolean(boolean arg0, boolean arg1, boolean arg2, boolean arg3) {
      return arg0 && !arg1 && arg2 && arg3;
   }

   public boolean zAsBoolean() {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(316) != 1423451098) {
         return false;
      } else if (this.bAsBoolean() && this.EAsBoolean()) {
         this.W = true;
         this.enable();
         return this.isEnabled();
      } else {
         return false;
      }
   }

   @Override
   public void enable() {
      if (!this.bAsBoolean() || this.W) {
         super.enable();
      }
   }

   @Override
   public void disable() {
      this.W = false;
      super.disable();
   }

   @Override
   public void suspendForDisconnect() {
      if (this.bAsBoolean()) {
         this.disable();
      } else {
         super.suspendForDisconnect();
      }
   }

   public static void lAsVoid() {
      Freelook freelook = k;
      if (freelook != null && freelook.bAsBoolean() && freelook.isEnabled()) {
         class_310 class_310 = getMc();
         int i = class_310 != null && class_310.field_1724 != null && class_310.field_1687 != null && class_310.field_1724.method_5805() ? 1 : 0;
         int j = i != 0 && class_310.field_1755 == null && class_310.method_18506() == null && class_310.method_1569() ? 0 : 1;
         if (!HAsBoolean(i != 0, j != 0, SessionManager.HAsBoolean(), j == 0 && freelook.EAsBoolean())) {
            freelook.setEnabled(false);
            ClientLog.XAsVoid("Freelook", "Hold ended by release, screen, focus or world change; camera returned");
         }
      }
   }

   @Override
   public void setKeyBind(int arg1) {
      if (this.bAsBoolean() && arg1 != this.getKeyBind()) {
         this.setEnabled(false);
      }

      super.setKeyBind(arg1);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(317) != 388283668) {
         throw new AuthorizationChangedException();
      } else {
         this.OAsVoid();
         ClientLog.XAsVoid("Freelook", "Camera passes through blocks at the selected orbit distance; activation={}", this.c.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.W = false;
      p5.GAsVoid(p5.Type_u.FREELOOK);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(318) == 1418736384) {
         lAsVoid();
         if (this.isRuntimeActive()) {
            this.OAsVoid();
         }
      }
   }

   private void OAsVoid() {
      if (!r6.NAsBoolean("Freecam")) {
         p5.jAsVoid(p5.Type_u.FREELOOK);
      }
   }

   public static boolean HAsBoolean() {
      return k != null && k.isEnabled() && RecoveredRuntimeOperations.m2(319) == 1783371173 ? p5.NAsP5_Type_u() == p5.Type_u.FREELOOK : false;
   }

   public static float DAsFloat() {
      return p5.JAsFloat();
   }

   public static float LAsFloat() {
      return p5.mAsFloat();
   }

   public static float iAsFloat() {
      return k == null ? 4.0F : k.n.getValue().floatValue();
   }
}
