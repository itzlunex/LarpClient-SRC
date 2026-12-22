package lol.lunexsolutions;

import lol.lunexsolutions.module.AutoSell;
import lol.lunexsolutions.module.AutoTrap;
import lol.lunexsolutions.module.CustomCrosshair;
import lol.lunexsolutions.module.FakePay;
import lol.lunexsolutions.module.FakeSpawner;
import lol.lunexsolutions.module.HUD;
import lol.lunexsolutions.module.HitFX;
import lol.lunexsolutions.module.HitSounds;
import lol.lunexsolutions.module.KeybindSetting;
import lol.lunexsolutions.module.KillFX;
import lol.lunexsolutions.module.lunex;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.SkinChanger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_332;

final class ModuleSettingsPanel extends SettingsPanel {
   private Module p;
   private String w = "";
   private String A = "";
   private String y = "";
   private String G = "";
   private ActionButton U;
   private int o;
   private int Y;
   private final Set<String> j = new HashSet<>();
   private final Map<String, ActionButton> e = new HashMap<>();
   private final Map<GuiWidget, BooleanSupplier> Z = new IdentityHashMap<>();
   private String L;
   private ModuleToggleWidget f;

   ModuleSettingsPanel() {
      super("Module");
   }

   void iAsVoid(Module arg1) {
      if (this.p instanceof HitSounds hitsounds) {
         hitsounds.NAsVoid();
      }

      this.p = arg1;
      this.j.clear();
      this.s = 0;
      if (arg1 instanceof FakePay fakepay) {
         this.A = fakepay.TAsString();
      }

      this.y = "";
      this.G = "";
      this.build();
   }

   void uAsVoid(Xm arg1, int arg2, int arg3) {
      this.o = arg2;
      this.Y = arg3;
      this.hAsVoid(arg1);
   }

   @Override
   protected double revealAmount() {
      return 1.0;
   }

   @Override
   protected boolean renderPopupInline() {
      return false;
   }

   @Override
   protected boolean horizontalInput(double arg1) {
      return arg1 >= this.o && arg1 < this.Y;
   }

   void RAsVoid() {
      int i = this.s;
      this.build();
      this.layout();
      this.s = i;
      this.layout();
   }

   @Override
   protected void build() {
      this.JDoubleOps();
      this.e.clear();
      this.Z.clear();
      this.U = null;
      this.f = null;
      if (this.p != null) {
         Module module = this.p;
         this.L = module instanceof ModuleNk ModuleNk ? ModuleNk.wAsModeSetting().getValue() : null;
         this.W = module.getDisplayName();
         this.f = new ModuleToggleWidget("", module);
         this.Q.add(this.f);
         if (!module.getDescription().isBlank()) {
            this.kAsVoid(module.getDescription());
         }

         if (module instanceof AutoTrap autotrap) {
            this.QAsVoid(autotrap::getStatus);
         }

         if (module instanceof CustomCrosshair customcrosshair) {
            this.AAsVoid(new ModuleSettingsPanel.Type_v(customcrosshair));
            ActionButton actionbutton = this.MAsQo("Clear drawing", customcrosshair::Obf_863015af);
            actionbutton.u = true;
            this.Z.put(actionbutton, customcrosshair::YAsBoolean);
         }

         if (module instanceof AutoSell autosell) {
            this.QAsVoid(autosell::qAsString);
            this.MAsQo("Choose items to sell", () -> autosell.uAsVoid(this.i, false));
            this.MAsQo("Choose excluded items", () -> autosell.uAsVoid(this.i, true));
            this.MAsQo("Add held item to selection", () -> {
               try {
                  autosell.QuaternionDoubleMath(false);
                  this.G = "Held item added.";
               } catch (IllegalArgumentException illegalargumentexception) {
                  this.G = illegalargumentexception.getMessage();
               }
            });
            this.QAsVoid(() -> this.G);
         }

         Iterator iterator = ControlSettings.FAsList(module).iterator();

         while (true) {
            ControlSettings.Type_h controlsettings$type_h;
            do {
               if (!iterator.hasNext()) {
                  if (module instanceof HUD) {
                     this.MAsQo("Open HUD editor", () -> this.i.eAsVoid());
                  }

                  if (module instanceof SkinChanger skinchanger) {
                     this.MAsQo("Apply skin", skinchanger::RenderKStage);
                     this.MAsQo("Refresh skins", () -> {
                        skinchanger.fAsVoid();
                        this.build();
                        this.layout();
                     });
                     this.MAsQo("Open skins folder", skinchanger::Obf_5819aee9);
                     this.QAsVoid(() -> "Add a 64x64 or 64x32 PNG to the skins folder, then refresh.");
                  }

                  if (module instanceof HitSounds hitsounds) {
                     this.MAsQo("Preview sound", hitsounds::IAsVoid);
                  }

                  if (module instanceof AppearanceSync lunex) {
                     TextInputWidget textinputwidget = new TextInputWidget("Minecraft username", var1x -> this.w = var1x, 16);
                     textinputwidget.W = this.w;
                     this.AAsVoid(textinputwidget);
                     this.U = new ActionButton("Start lunex", () -> {
                        if (!this.w.trim().matches("[A-Za-z0-9_]{1,16}")) {
                           AppearanceAssets.O = "Enter a Minecraft username";
                        } else {
                           lunex.setEnabled(true);
                           AppearanceAssets.eAsVoid(this.w.trim());
                        }
                     });
                     this.AAsVoid(this.U);
                  }

                  if (!(module instanceof ModuleNk)) {
                     this.AAsVoid(new SectionHeaderWidget("Keybind"));
                     KeybindSetting keybindsetting = new KeybindSetting(
                        module instanceof HUD ? "Toggle HUD" : "Keybind",
                        "Press a key, or a middle or side mouse button. Escape/Delete clears the binding",
                        module.getKeyBind()
                     );
                     keybindsetting.onChanged(module::setKeyBind);
                     this.AAsVoid(new SettingWidget(keybindsetting));
                     if (module.keybindMode() != null) {
                        this.AAsVoid(new SettingWidget(module.keybindMode()));
                     }
                  }

                  ActionButton actionbutton2 = this.MAsQo("Reset module settings", () -> {
                     for (Setting setting1 : module.getSettings()) {
                        setting1.reset();
                     }

                     if (module instanceof FakeSpawner fakespawner) {
                        fakespawner.Obf_5819aee9();
                     }

                     if (module instanceof FakePay fakepay1) {
                        this.A = fakepay1.TAsString();
                     }

                     this.y = "";
                     this.build();
                  });
                  actionbutton2.u = true;
                  return;
               }

               final ControlSettings.Type_h section = (ControlSettings.Type_h)iterator.next();
               controlsettings$type_h = section;
               if (!section.collapsed()) {
                  break;
               }

               String s = (this.j.contains(section.title()) ? "Hide " : "Show ") + section.title().toLowerCase(Locale.ROOT);
               ActionButton actionbutton1 = this.MAsQo(s, () -> {
                  boolean flag = this.e.get(section.title()).Q;
                  if (!this.j.remove(section.title())) {
                     this.j.add(section.title());
                  }

                  this.build();
                  this.layout();
                  if (flag) {
                     this.ItemStackHelper(this.e.get(section.title()));
                  }
               });
               this.e.put(section.title(), actionbutton1);
               this.Z.put(actionbutton1, () -> section.settings().stream().anyMatch(Setting::isVisible));
            } while (!this.j.contains(controlsettings$type_h.title()));

            final ControlSettings.Type_h activeSection = controlsettings$type_h;
            this.AAsVoid(
               new SectionHeaderWidget(
                  activeSection.title(), () -> activeSection.settings().stream().anyMatch(Setting::isVisible), activeSection.chips()
               )
            );

            for (Setting setting : controlsettings$type_h.settings()) {
               if (module instanceof FakePay fakepay && setting == fakepay.wAsNumberSetting()) {
                  this.AAsVoid(new SectionHeaderWidget("Fake balance"));
                  TextInputWidget textinputwidget1 = new TextInputWidget("Amount, e.g. 10T, 1B or 61.4", var1x -> {
                     this.A = var1x;
                     this.y = "";
                  }, 40);
                  textinputwidget1.W = this.A;
                  Runnable runnable = () -> {
                     String s1 = fakepay.qAsString(this.A);
                     this.y = s1.isEmpty() ? "Balance submitted" : s1;
                  };
                  textinputwidget1.MAsQq(runnable);
                  this.AAsVoid(textinputwidget1);
                  this.MAsQo("Submit", runnable);
                  this.QAsVoid(() -> fakepay.mAsString() + (this.y.isEmpty() ? "" : "\n" + this.y));
               } else if (!(setting instanceof NumberSetting numbersetting && numbersetting.rAsBoolean())) {
                  if (controlsettings$type_h.chips()) {
                     this.AAsVoid(SettingWidget.LAsQf(setting));
                  } else {
                     this.AAsVoid(new SettingWidget(setting));
                  }

                  if (module instanceof HitFX hitfx && setting == hitfx.rAsSetting()) {
                     this.QAsVoid(hitfx::xAsString);
                  }

                  if (module instanceof KillFX killfx && setting == killfx.gAsSetting()) {
                     this.QAsVoid(killfx::FAsString);
                  }
               }
            }
         }
      }
   }

   @Override
   protected boolean componentShown(GuiWidget arg1) {
      BooleanSupplier booleansupplier = this.Z.get(arg1);
      return super.componentShown(arg1) && (booleansupplier == null || booleansupplier.getAsBoolean());
   }

   @Override
   protected int titleX() {
      return this.H + 12;
   }

   @Override
   protected int titleY() {
      return this.P.bodyTop() + 6;
   }

   @Override
   protected int bodyTop() {
      return this.P.bodyTop() + 44;
   }

   @Override
   protected void renderExtra(class_332 arg1, int arg2, int arg3) {
      if (this.f != null) {
         this.f.render(arg1, arg2, arg3);
      }

      GuiTextureDrawing.oAsVoid(arg1, this.H + 12, this.k - 5, this.r - this.H - 24, false, AutoCloseableResource.I);
   }

   @Override
   protected void layout() {
      if (this.P != null) {
         this.H = this.P.columns() ? this.P.inspectorX() : this.P.contentX();
         this.r = this.P.right();
         this.k = this.bodyTop();
         this.S = this.P.bottom();
         if (this.f != null) {
            this.f.bounds(this.H + 8, this.P.bodyTop() + 21, Math.max(1, this.r - this.H - 20));
            this.f.F = 16;
         }

         this.iAsVoid();
      }
   }

   @Override
   void suspend() {
      if (this.p instanceof HitSounds hitsounds) {
         hitsounds.NAsVoid();
      }

      super.suspend();
   }

   @Override
   public void method_25419() {
      if (this.p instanceof HitSounds hitsounds) {
         hitsounds.NAsVoid();
      }

      this.i.lAsVoid();
   }

   public void method_25393() {
      if (this.p instanceof ModuleNk ModuleNk && !Objects.equals(this.L, ModuleNk.wAsModeSetting().getValue())) {
         int i = this.b != null && this.b.Q ? 1 : 0;
         this.RAsVoid();
         if (i != 0) {
            this.l.stream().filter(arg0 -> arg0 instanceof SettingWidget).findFirst().ifPresent(this::ItemStackHelper);
         }
      }

      if (this.U != null) {
         this.U.B = !AppearanceAssets.lAsBoolean();
         this.U.X = this.U.B ? "Start lunex" : "Starting...";
      }
   }

   private static final class Type_v extends GuiWidget {
      private static final int h = 88;
      private static final int o = 6;
      private static final int e = 14;
      private static final int T = 15;
      private static final int U = -14999514;
      private static final int l = -14275533;
      private static final int t = -13880517;
      private static final int O = -12958899;
      private final CustomCrosshair L;
      private boolean q;
      private boolean N;
      private int D;
      private int Z;

      Type_v(CustomCrosshair arg1) {
         this.L = arg1;
         this.F = 88;
      }

      @Override
      public void bounds(int arg1, int arg2, int arg3) {
         super.bounds(arg1, arg2, arg3);
         this.F = this.L.YAsBoolean() ? 12 + 15 * this.qAsInt() + 14 : 88;
         if (!this.L.YAsBoolean()) {
            this.release();
         }
      }

      private int aAsInt() {
         return Math.clamp((long)(this.V / 3), 56, 96);
      }

      private int dAsInt() {
         return this.V - this.aAsInt() - 4;
      }

      private int qAsInt() {
         return Math.clamp((long)((this.dAsInt() - 12) / 15), 3, 10);
      }

      private int MAsInt() {
         return this.k + (this.dAsInt() - 15 * this.qAsInt()) / 2;
      }

      private int KAsInt() {
         return this.x + 6;
      }

      private int KAsInt(double arg1) {
         return (int)Math.floor((arg1 - this.MAsInt()) / this.qAsInt());
      }

      private int IntegerHelper(double arg1) {
         return (int)Math.floor((arg1 - this.KAsInt()) / this.qAsInt());
      }

      private static boolean UAsBoolean(int arg0, int arg1) {
         return arg0 >= 0 && arg1 >= 0 && arg0 < 15 && arg1 < 15;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         if (!this.L.YAsBoolean()) {
            int i = this.V / 2;
            this.fAsVoid(arg1, this.k, this.x, i - 4, this.F, true);
            this.fAsVoid(arg1, this.k + i, this.x, i - 4, this.F, false);
         } else {
            int i3 = this.dAsInt();
            int j = this.qAsInt();
            int k = this.MAsInt();
            int l = this.KAsInt();
            int i1 = j >= 5 ? 1 : 0;
            GuiDrawing.EmptyActionMarker(arg1, this.k, this.x, i3, this.F, 5, -14999514);
            CrosshairDrawingCodec crosshairdrawingcodec = this.L.mAsXp();
            int j1 = this.L.yAsInt();
            byte AuraEffectDispatcher = 7;

            for (int k1 = 0; k1 < 15; k1++) {
               for (int l1 = 0; l1 < 15; l1++) {
                  int i2 = k + l1 * j;
                  int j2 = l + k1 * j;
                  if (crosshairdrawingcodec.jAsBoolean(l1, k1)) {
                     GuiTextureDrawing.EmptyActionMarker(arg1, i2, j2, j, j, j1);
                  } else {
                     GuiTextureDrawing.EmptyActionMarker(arg1, i2, j2, j - i1, j - i1, l1 == AuraEffectDispatcher && k1 == AuraEffectDispatcher ? -12958899 : (l1 != AuraEffectDispatcher && k1 != AuraEffectDispatcher ? -14275533 : -13880517));
                  }
               }
            }

            int j3 = this.KAsInt(arg2);
            int k3 = this.IntegerHelper(arg3);
            if (arg2 >= 0 && UAsBoolean(j3, k3)) {
               GuiTextureDrawing.pAsVoid(arg1, k + j3 * j - 1, l + k3 * j - 1, j + 1, j + 1, -1056964609);
            }

            String s = TextDrawing.zAsString("Left click draws, right click erases", Math.max(1, i3 - 12), TextDrawing.Type_s.HELP);
            TextDrawing.NAsVoid(arg1, s, this.k + 6, l + 15 * j + 4, -6643287, TextDrawing.Type_s.HELP);
            int l3 = this.k + i3 + 4;
            int k2 = this.aAsInt() - 4;
            int l2 = (this.F - 4) / 2;
            this.fAsVoid(arg1, l3, this.x, k2, l2, true);
            this.fAsVoid(arg1, l3, this.x + l2 + 4, k2, this.F - l2 - 4, false);
         }
      }

      private void fAsVoid(class_332 arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
         double d0 = Math.min((arg4 - 8) / 2.0, arg5 / 2.0 - 15.0);
         double PDoubleOps = Math.min(1.0, Math.max(1.0, d0) / CustomCrosshair.JAsInt());
         GuiDrawing.EmptyActionMarker(arg1, arg2, arg3, arg4, arg5, 5, arg6 ? -14999514 : -2762790);
         TextDrawing.UAsVoid(arg1, arg6 ? "Dark" : "Light", arg2 + 7, arg3 + 6, arg6 ? -4472376 : -12433328);
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate(arg2 + arg4 / 2.0F, arg3 + arg5 / 2.0F + 7.0F);
            arg1.method_51448().scale((float)PDoubleOps, (float)PDoubleOps);
            CustomCrosshair.yAsVoid(arg1, 0, 0);
         } finally {
            arg1.method_51448().popMatrix();
         }
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (this.L.YAsBoolean() && arg5 <= 1) {
            int i = this.KAsInt(arg1);
            int j = this.IntegerHelper(arg3);
            if (!UAsBoolean(i, j)) {
               return false;
            } else {
               this.N = arg5 == 0 && !this.L.mAsXp().jAsBoolean(i, j);
               this.q = true;
               this.D = i;
               this.Z = j;
               this.L.bAsVoid(i, j, this.N);
               return true;
            }
         } else {
            return false;
         }
      }

      @Override
      public void drag(double arg1, double arg3) {
         if (this.q && this.L.YAsBoolean()) {
            int i = this.KAsInt(arg1);
            int j = this.IntegerHelper(arg3);
            int k = i - this.D;
            int l = j - this.Z;
            int i1 = Math.max(Math.abs(k), Math.abs(l));

            for (int j1 = 1; j1 <= i1; j1++) {
               int k1 = this.D + (int)Math.round((double)k * j1 / i1);
               int l1 = this.Z + (int)Math.round((double)l * j1 / i1);
               if (UAsBoolean(k1, l1)) {
                  this.L.bAsVoid(k1, l1, this.N);
               }
            }

            this.D = i;
            this.Z = j;
         }
      }

      @Override
      public void release() {
         if (this.q) {
            this.q = false;
            ClientLog.GenericVoidOps("Crosshair", "Drawing edited: {} cells filled", this.L.mAsXp().jAsInt());
         }
      }
   }
}
