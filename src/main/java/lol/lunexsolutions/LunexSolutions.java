package lol.lunexsolutions;

import lol.lunexsolutions.account.MicrosoftAccounts;
import lol.lunexsolutions.module.AimAssist;
import lol.lunexsolutions.module.AttackRaycast;
import lol.lunexsolutions.module.AutoPearlCatch;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ClickPulse;
import lol.lunexsolutions.module.CustomCrosshair;
import lol.lunexsolutions.module.Freecam;
import lol.lunexsolutions.module.Freelook;
import lol.lunexsolutions.module.LungeSwap;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.ModuleManager;
import lol.lunexsolutions.module.RodSwap;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.SwordModels;
import lol.lunexsolutions.module.WTap;
import lol.lunexsolutions.module.WindChargeHop;
import lol.lunexsolutions.module.WorldMenu;
import lol.lunexsolutions.update.UpdateRuntime;
import lol.lunexsolutions.update.UpdateScreen;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_442;
import net.minecraft.class_634;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LunexSolutions implements ClientModInitializer {
   public static final String I = "lunexsolutions";
   public static final String C = BuildMetadata.I;
   public static final Logger L = LoggerFactory.getLogger("lunexsolutions");
   public static boolean F = false;
   private static LunexSolutions r;
   private ModuleManager E;
   private ProfileManager l;
   private DiscordRpcManager d;
   private HudRenderer T;
   private class_304 D;
   private class_304 z;
   private final ShortcutTracker<Module> Y = new ShortcutTracker<>(349);
   private final ShortcutTracker<SettingShortcuts.Type_x> w = new ShortcutTracker<>(349);
   private boolean e = false;
   private boolean R = false;
   private volatile boolean U;
   public static final class_11900 j = class_11900.method_74698(class_2960.method_60655("lunexsolutions", "main"));
   public static final class_11900 b = class_11900.method_74698(class_2960.method_60655("lunexsolutions", "editing"));

   public void onInitializeClient() {
      r = this;
      JumpFX.info("LunexSolutions v{} by LunexSolutions - loading...", C);
      SessionManager.HAsVoid();
      ActivityReporter.mAsVoid();
      this.E = new ModuleManager();
      this.E.aAsVoid();
      this.l = new ProfileManager();
      this.l.IAsVoid();
      MicrosoftAccounts.INSTANCE.start(class_310.method_1551());
      UpdateRuntime.start();
      this.d = new DiscordRpcManager(this.l.yAsN7().u);
      this.T = new HudRenderer();
      this.T.lAsVoid();
      NotificationHud.GAsW8().nAsVoid();
      AttackRaycast.kAsVoid();
      lol.lunexsolutions.module.ModuleGeneralRenderer.hAsVoid();
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)arg1 -> {
         this.d.close();
         ActivityReporter.lAsVoid();
         this.U = true;
         this.wAsVoid();
         this.l.hAsVoid();
         SessionManager.XVoidOps();
         MicrosoftAccounts.INSTANCE.stop();
         UpdateRuntime.stop();
      });
      WetReflectionEffect.xAsVoid();
      SharedRenderEffects.sAsVoid();
      this.D = KeyBindingHelper.registerKeyBinding(new class_304("key.lunexsolutions.open_gui", class_307.field_1668, 344, j));
      this.z = KeyBindingHelper.registerKeyBinding(new class_304("key.lunexsolutions.open_editor", class_307.field_1668, -1, b));
      ClientLog.GenericVoidOps("Input", "Module shortcuts use ClickGUI/profile keybinds only; legacy Minecraft module shortcuts are ignored");
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(arg1, arg2) -> {
         ActivityReporter.bAsVoid();
         if (!this.U) {
            arg2.execute(() -> {
               if (!this.U && (arg2.method_1562() == null || arg2.method_1562() == arg1)) {
                  this.wAsVoid();
               }
            });
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(this::yAsVoid);
      JumpFX.info("LunexSolutions v{} loaded! {} modules registered.", C, this.E.NAsList().size());
      JumpFX.info("Press RIGHT SHIFT to open the GUI.");
   }

   public void tAsVoid(boolean arg1) {
      if (this.d != null) {
         this.d.rAsVoid(arg1);
      }
   }

   private void wAsVoid() {
      this.Y.gAsVoid();
      this.w.gAsVoid();

      for (Module module : this.E.NAsList()) {
         module.suspendForDisconnect();
      }

      this.l.lAsVoid();
   }

   public void vAsVoid(int arg1) {
      KeystrokesHud.AAsVoid(arg1);
      CustomCrosshair.ChunkRegionHelper(arg1);
      ClickPulse.HAsVoid(arg1);
      int i = KeybindNames.ZAsInt(arg1);
      if (i != -1) {
         if (WorldMenu.FAsBoolean()) {
            this.Y.qAsVoid(i);
            this.w.qAsVoid(i);
         } else {
            this.PlayerActionHandler(i);
         }
      }
   }

   public void PlayerActionHandler(int arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!this.U
         && SessionManager.HAsBoolean()
         && class_310.field_1724 != null
         && class_310.field_1755 == null
         && class_310.method_18506() == null
         && class_310.method_1569()
         && !WorldMenu.IAsBoolean()) {
         this.Y.EmptyActionMarker(arg1);
         this.w.EmptyActionMarker(arg1);
         LungeSwap.TextStyleHelper(arg1);
         RodSwap.WAsVoid(arg1);
         AutoPearlCatch.JDoubleOps(arg1);
         WindChargeHop.qAsVoid(arg1);
         SwordModels swordmodels = SwordModels.vAsSwordModels();
         if (swordmodels != null) {
            swordmodels.oAsVoid(arg1);
         }
      } else {
         this.Y.qAsVoid(arg1);
         this.w.qAsVoid(arg1);
      }
   }

   private void yAsVoid(class_310 arg1) {
      SessionManager.GenericVoidOps();
      Freecam.XVoidOps();
      Freelook.lAsVoid();

      for (Module module : this.E.NAsList()) {
         module.validateHeldBind();
      }

      this.E.PlayerActionHandler();
      AimAssist.aAsVoid();
      WTap.EAsVoid();
      HudRenderer.EmptyActionMarker(arg1);
      ActivityReporter.HAsVoid(arg1);
      DisplayAliasManager.kAsVoid();
      if (SessionManager.HAsBoolean()) {
         PlatformService.x.WAsVoid();
      }

      if (arg1.field_1755 instanceof class_442) {
         F = true;
      }

      if (!this.R && arg1.field_1755 instanceof class_442) {
         this.R = true;
         if (!SessionManager.HAsBoolean()) {
            JumpFX.info("Not authenticated - redirecting to AuthScreen");
            arg1.method_1507(new ActivationScreen());
            return;
         }
      }

      if (this.R && arg1.field_1755 instanceof class_442 && !SessionManager.HAsBoolean()) {
         arg1.method_1507(new ActivationScreen());
      } else {
         this.Y.xAsVoid();
         long j = arg1.method_22683().method_4490();

         for (Module module1 : this.E.NAsList()) {
            int i = module1.getKeyBind();
            if (KeybindNames.hAsBoolean(i)) {
               this.Y.AAsVoid(module1, i, KeybindNames.sAsBoolean(j, i));
            }
         }

         List list = this.Y.BlockPosListUtils();
         this.w.xAsVoid();

         for (SettingShortcuts.Type_x settingshortcuts$type_x : this.l.yAsN7().k.oAsList(this.E.NAsList())) {
            this.w.AAsVoid(settingshortcuts$type_x, settingshortcuts$type_x.code(), KeybindNames.sAsBoolean(j, settingshortcuts$type_x.code()));
         }

         List list1 = this.w.BlockPosListUtils();
         int k = arg1.field_1755 == null && arg1.method_18506() == null && arg1.method_1569() && !WorldMenu.IAsBoolean() ? 1 : 0;
         boolean flag = this.D.method_1436();
         byte AuraEffectDispatcher = 0;

         while (this.z.method_1436()) {
            AuraEffectDispatcher = 1;
         }

         if (!SessionManager.HAsBoolean()) {
            if (!SessionManager.gAsBoolean() && !(arg1.field_1755 instanceof ActivationScreen) && !(arg1.field_1755 instanceof UpdateScreen)) {
               arg1.method_1507(new ActivationScreen());
               ClientLog.oAsVoid("Auth", "Authorization unavailable; modules suspended and preferences retained");
            }
         } else if (arg1.field_1724 != null) {
            if (AuraEffectDispatcher != 0 && k != 0 && !flag && arg1.field_1687 != null) {
               arg1.method_1507(new HudEditorScreen(null));
            } else {
               if (!this.e) {
                  this.e = true;
                  arg1.field_1690.method_42454().method_41748(0.0);
                  arg1.field_1690.method_42448().method_41748(false);
                  JumpFX.info("Applied AppearanceSync defaults: dynamic FOV off, view bobbing off");
               }

               if (flag) {
                  if (arg1.field_1755 instanceof ClickGuiScreen clickguiscreen) {
                     clickguiscreen.method_25419();
                  } else if (arg1.field_1755 instanceof ModuleSearchPanel modulesearchpanel) {
                     modulesearchpanel.method_25419();
                  } else if (!WorldMenu.nAsBoolean()) {
                     arg1.method_1507(ModuleSearchPanel.MAsScreen(null));
                  }
               }

               if (k != 0 && !flag && arg1.field_1755 == null) {
                  for (Object oMod : list) {
                     Module module2 = (Module)oMod;
                     if (module2 instanceof Freecam freecam && freecam.eAsBoolean()) {
                        if (!freecam.IAsBoolean()) {
                           continue;
                        }
                     } else if (module2 instanceof Freelook freelook && freelook.bAsBoolean()) {
                        if (!freelook.zAsBoolean()) {
                           continue;
                        }
                     } else if (module2.holdsKeybind()) {
                        if (!module2.activateHeldBind()) {
                           continue;
                        }
                     } else {
                        module2.toggle();
                     }

                     NotificationHud.GAsW8().RenderKStage(module2.getDisplayName(), module2.isEnabled());
                  }

                  for (Object oSc : list1) {
                     SettingShortcuts.Type_x settingshortcuts$type_x1 = (SettingShortcuts.Type_x)oSc;
                     rAsVoid(settingshortcuts$type_x1);
                  }
               }
            }
         }
      }
   }

   private static void rAsVoid(SettingShortcuts.Type_x arg0) {
      Setting setting = arg0.setting();
      String s = arg0.module().getDisplayName() + " " + setting.getDisplayName();
      if (!setting.isVisible()) {
         ClientLog.XVoidOps("Input", "Setting shortcut {} skipped while the setting is hidden", s);
      } else {
         try {
            if (setting instanceof BooleanSetting booleansetting) {
               booleansetting.toggle();
               NotificationHud.GAsW8().RenderKStage(s, booleansetting.getValue());
            } else if (setting instanceof ModeSetting modesetting) {
               modesetting.pAsVoid();
               NotificationHud.GAsW8().oAsVoid(modesetting.getModeLabel(modesetting.getValue()), s, NotificationHud.Type_u.INFO, 2000L);
            }

            ClientLog.XVoidOps("Input", "Setting shortcut changed {} to {}", s, setting.getValueAsString());
         } catch (RuntimeException runtimeexception) {
            ClientLog.oAsVoid("Input", "Setting shortcut for {} was rejected: {}", s, runtimeexception.toString());
         }
      }
   }

   public static LunexSolutions CAsLunexSolutions() {
      return r;
   }

   public ModuleManager mAsF() {
      return this.E;
   }

   public ProfileManager fAsBo() {
      return this.l;
   }

   public int kAsInt() {
      if (this.D == null) {
         return 344;
      } else {
         class_306 class_306 = KeyBindingHelper.getBoundKeyOf(this.D);

         return switch (class_306.method_1442()) {
            case field_1668 -> class_306.method_1444();
            case field_1672 -> KeybindNames.ZAsInt(class_306.method_1444());
            default -> -1;
         };
      }
   }

   public void sAsVoid(int arg1) {
      if (this.D != null && arg1 >= -1 && arg1 <= 348) {
         this.D
            .method_1422(KeybindNames.KAsBoolean(arg1) ? class_307.field_1672.method_1447(KeybindNames.hAsInt(arg1)) : class_307.field_1668.method_1447(arg1));
         this.D.method_23481(false);
         class_304.method_1426();

         while (this.D.method_1436()) {
         }

         class_310.method_1551().field_1690.method_1640();
         ClientLog.GenericVoidOps("Input", "ClickUI shortcut changed to {}", this.D.method_16007().getString());
      }
   }
}
