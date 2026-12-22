package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.obf.RuntimeAdmission;
import lol.lunexsolutions.AuthorizationState;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.SessionManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.class_310;
import net.minecraft.class_746;

public abstract class Module {
   private final String name;
   private final String description;
   private final Category category;
   private int keyBind;
   private boolean enabled;
   private boolean pendingEnable;
   private boolean heldByBind;
   private ModeSetting keybindMode;
   private final List<Setting<?>> settings = new ArrayList<>();
   protected static class_310 mc = null;

   protected static class_310 getMc() {
      if (mc == null) {
         mc = class_310.method_1551();
      }

      return mc;
   }

   public Module(String arg1, String arg2, Category arg3, int arg4) {
      this.name = arg1;
      this.description = arg2;
      this.category = arg3;
      this.keyBind = arg4;
      this.enabled = false;
   }

   public void toggle() {
      if (this.enabled) {
         this.disable();
      } else {
         this.enable();
      }
   }

   public void enable() {
      if (!this.enabled) {
         this.enabled = true;
         this.pendingEnable = true;
         this.activatePending();
         if (this.enabled) {
            ClientLog.GAsVoid("Module", "Enabled {}", this.name);
         }
      }
   }

   public void activatePending() {
      if (this.enabled && this.pendingEnable) {
         boolean flag = this.isOperational();
         int i = flag && this.isInGame() ? 1 : 0;
         int j = i != 0 && (getMc().field_1724.method_5805() || this.canActivateWhileDead()) ? 1 : 0;
         int k = (this.enabled ? 1 : 0) | (this.pendingEnable ? 2 : 0) | (flag ? 4 : 0) | (i != 0 ? 8 : 0) | (j != 0 ? 16 : 0);
         if (RuntimeAdmission.m4(k)) {
            this.invokeActivation();
         }
      }
   }

   private void invokeActivation() {
      this.pendingEnable = false;

      try {
         this.onEnable();
      } catch (AuthorizationChangedException authorizationchangedexception) {
         this.pendingEnable = true;
         ClientLog.XAsVoid("Auth", "Deferred {} activation until authorization renews", this.name);
      } catch (RuntimeException runtimeexception1) {
         this.enabled = false;

         try {
            this.onDisable();
         } catch (RuntimeException runtimeexception) {
            runtimeexception1.addSuppressed(runtimeexception);
         }

         ClientLog.lAsVoid("Module", "Enable failed: " + this.name, runtimeexception1);
      }
   }

   public void disable() {
      this.heldByBind = false;
      if (this.enabled) {
         this.enabled = false;

         try {
            if (!this.pendingEnable) {
               this.onDisable();
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.lAsVoid("Module", "Disable failed: " + this.name, runtimeexception);
         }

         this.pendingEnable = false;
         ClientLog.GAsVoid("Module", "Disabled {}", this.name);
      }
   }

   public void suspendForDisconnect() {
      if (this.heldByBind) {
         this.disable();
      } else if (this.enabled && !this.pendingEnable) {
         try {
            this.onDisable();
         } catch (RuntimeException runtimeexception) {
            ClientLog.lAsVoid("Module", "Disconnect cleanup failed: " + this.name, runtimeexception);
         }

         this.pendingEnable = true;
      }
   }

   protected boolean canActivateWhileDead() {
      return false;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onTick() {
   }

   public boolean allowsScreenInteractions() {
      return false;
   }

   public Module.Type_s getTickPhase() {
      return Module.Type_s.SIMULATION;
   }

   protected <T extends Setting<?>> T addSetting(T arg1) {
      this.settings.add(arg1);
      return arg1;
   }

   public List<Setting<?>> getSettings() {
      return this.settings;
   }

   public boolean hasSettings() {
      return !this.settings.isEmpty();
   }

   protected class_746 getPlayer() {
      class_310 class_310 = getMc();
      return class_310 != null ? class_310.field_1724 : null;
   }

   protected boolean isInGame() {
      class_310 class_310 = getMc();
      return class_310 != null && class_310.field_1724 != null && class_310.field_1687 != null;
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.name;
   }

   public List<String> getSearchAliases() {
      return List.of();
   }

   public String getDescription() {
      return this.description;
   }

   public Category getCategory() {
      return this.category;
   }

   public int getKeyBind() {
      return this.keyBind;
   }

   public void setKeyBind(int arg1) {
      if (arg1 != this.keyBind) {
         this.endHeldBind("Keybind changed");
      }

      this.keyBind = arg1;
   }

   public final void offerHoldKeybind() {
      if (this.keybindMode() == null) {
         this.keybindMode = this.addSetting(
            new ModeSetting(
               "Keybind Mode", "Toggle switches the module with each press; Hold keeps it on only while the key is held", "Toggle", "Toggle", "Hold"
            )
         );
         this.keybindMode.onChanged(arg1 -> this.endHeldBind("Keybind Mode changed"));
      }
   }

   public ModeSetting keybindMode() {
      return this.keybindMode;
   }

   public boolean holdsKeybind() {
      return this.keybindMode != null && this.keybindMode.pAsBoolean("Hold");
   }

   public boolean activateHeldBind() {
      class_310 class_310 = getMc();
      if (this.holdsKeybind()
         && class_310 != null
         && class_310.method_22683() != null
         && KeybindNames.sAsBoolean(class_310.method_22683().method_4490(), this.keyBind)) {
         boolean flag = this.enabled;
         this.heldByBind = true;
         if (flag) {
            ClientLog.XAsVoid("Input", "{} shortcut now holds the enabled module", this.name);
            return false;
         } else {
            this.enable();
            if (!this.enabled) {
               this.heldByBind = false;
            }

            return this.enabled;
         }
      } else {
         return false;
      }
   }

   public void validateHeldBind() {
      if (this.heldByBind) {
         if (!this.enabled) {
            this.heldByBind = false;
         } else {
            class_310 class_310 = getMc();
            String s = null;
            if (!this.holdsKeybind()) {
               s = "Keybind Mode changed";
            } else if (class_310.field_1724 == null || class_310.field_1687 == null || !class_310.field_1724.method_5805()) {
               s = "no live player";
            } else if (class_310.field_1755 != null || class_310.method_18506() != null) {
               s = "screen opened";
            } else if (!class_310.method_1569()) {
               s = "window lost focus";
            } else if (!SessionManager.HAsBoolean()) {
               s = "authorization unavailable";
            } else if (!KeybindNames.sAsBoolean(class_310.method_22683().method_4490(), this.keyBind)) {
               s = "key released";
            }

            if (s != null) {
               this.endHeldBind(s);
            }
         }
      }
   }

   private void endHeldBind(String arg1) {
      if (this.heldByBind) {
         ClientLog.XAsVoid("Input", "{} hold ended: {}", this.name, arg1);
         this.disable();
      }
   }

   public boolean isEnabledPreference() {
      return this.enabled && !this.heldByBind;
   }

   public boolean isRuntimeActive() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(11) == 978411216 ? this.isOperational() && !this.pendingEnable : false;
   }

   public boolean isOperational() {
      return this.enabled && AuthorizationState.ZAsBoolean() && RuntimeAdmission.m1();
   }

   public String getStatus() {
      return "";
   }

   public Set<k> getCurrentNetworkImpacts() {
      return this.getNetworkImpacts();
   }

   public Set<k> getNetworkImpacts() {
      return Set.of();
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean arg1) {
      if (arg1) {
         this.enable();
      } else {
         this.disable();
      }
   }

   public static enum Type_s {
      CAMERA,
      INTENT,
      SIMULATION,
      CONSTRAINT;
   }
}
