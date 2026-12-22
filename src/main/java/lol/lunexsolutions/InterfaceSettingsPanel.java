package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ColorSetting;
import lol.lunexsolutions.module.KeybindSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.update.UpdateRuntime;
import lol.lunexsolutions.update.UpdateService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_11908;
import net.minecraft.class_332;

final class InterfaceSettingsPanel extends SettingsPanel {
   private String F = "Interface";
   private boolean y;
   private boolean p;
   private final List<InterfaceSettingsPanel.Type_x> A = new ArrayList<>();
   private final W2 f = new W2(0.0);
   private HudRenderer.Type_m U;
   private final Map<ActionButton, HudRenderer.Type_m> G = new LinkedHashMap<>();
   private NumberSetting o;
   private NumberSetting Y;
   private NumberSetting e;
   private BooleanSetting Z;
   private ModeSetting I;

   void EAsVoid(HudRenderer.Type_m arg1) {
      this.U = arg1;
   }

   InterfaceSettingsPanel() {
      super("Interface");
   }

   boolean xAsBoolean() {
      return this.F.equals("HUD");
   }

   void Obf_863015af(String arg1) {
      this.F = arg1;
   }

   @Override
   protected void build() {
      this.JDoubleOps();
      this.A.clear();
      this.G.clear();
      this.o = this.Y = this.e = null;
      this.Z = null;
      this.I = null;
      this.O = this.y;
      this.W = this.F.equals("Interface") ? "GUI Settings" : this.F;

      for (String s : new String[]{"Interface", "HUD", "Account", "Updates"}) {
         this.pAsVoid(s.equals("Interface") ? "GUI Settings" : s, this.F.equals(s), () -> {
            if (!this.F.equals(s)) {
               this.F = s;
               this.s = 0;
               this.sAsVoid();
               ClientLog.GenericVoidOps("GUI", "Settings switched to {}", s);
               this.build();
            }
         });
      }

      if (this.y) {
         this.C = "LunexSolutions";
         this.kAsVoid("Ready");
         this.fAsQo("Cancel", () -> {
            this.y = false;
            this.build();
         });
         this.fAsQo("Continue", () -> {
            this.y = false;
            SessionManager.Obf_863015af();
            this.i.mAsMinecraftClient().method_1507(new ActivationScreen(this.i));
         }).p = true;
      } else {
         String s1 = this.F;
         switch (s1) {
            case "Interface":
               this.IAsVoid();
               break;
            case "HUD":
               this.HAsVoid();
               break;
            case "Account":
               this.kAsVoid("Minecraft: " + this.i.mAsMinecraftClient().method_1548().method_1676());
               this.kAsVoid(SessionManager.pAsString());
               this.AAsVoid(new SectionHeaderWidget("Discord"));
               ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
               BooleanSetting booleansetting1 = new BooleanSetting("Discord activity", "Show Playing with lunexsolutions.com on Discord", profilemanager.yAsN7().u);
               booleansetting1.onChanged(arg2 -> {
                  if (!profilemanager.bAsBoolean(arg2)) {
                     booleansetting1.setValue(profilemanager.yAsN7().u);
                  }
               });
               this.AAsVoid(new SettingWidget(booleansetting1));
               this.kAsVoid("Requires the Discord desktop app and activity sharing enabled.");
               break;
            case "Updates":
               this.AAsVoid(new SectionHeaderWidget("Client updates"));
               ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
               BooleanSetting booleansetting = new BooleanSetting(
                  "Automatic checks", "Check signed public release information after startup", clientpreferences.S
               );
               booleansetting.onChanged(arg2 -> {
                  if (!UpdateRuntime.automatic(arg2)) {
                     booleansetting.setValue(clientpreferences.S);
                  }
               });
               this.AAsVoid(new SettingWidget(booleansetting));
               this.MAsQo("View updates / check now", () -> {
                  UpdateService updateservice = UpdateRuntime.service();
                  if (updateservice != null) {
                     updateservice.check();
                  }

                  UpdateRuntime.open(this.i);
               });
               this.kAsVoid("Press Update on a new release and it installs when you close Minecraft. No launcher setup is needed.");
               this.kAsVoid("On macOS, or when the client JAR is not directly in your mods folder, use the official downloads page.");
               break;
            default:
               throw new IllegalStateException("Unknown settings section");
         }
      }
   }

   private void RenderKStage(Runnable arg1) {
      arg1.run();
      LunexSolutions.CAsLunexSolutions().fAsBo().NAsVoid();
   }

   private void GenericVoidOps(String arg1, String arg2, GuiWidget... arg3) {
      GuiWidgetQ5 GuiWidgetQ5 = new GuiWidgetQ5(arg1, arg2);
      this.AAsVoid(GuiWidgetQ5);

      for (GuiWidget guiwidget : arg3) {
         this.AAsVoid(guiwidget);
      }

      this.A.add(new InterfaceSettingsPanel.Type_x(GuiWidgetQ5, List.of(arg3)));
   }

   private void IAsVoid() {
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      this.GenericVoidOps(
         "Main color",
         "Choose the main GUI theme.",
         new ThemePreviewWidget(() -> clientpreferences.M, var2x -> this.RenderKStage(() -> clientpreferences.M = var2x))
      );
      ColorSetting colorsetting = new ColorSetting("Primary", "Primary theme color", AutoCloseableResource.w);
      colorsetting.onChanged(arg0 -> AutoCloseableResource.w = arg0);
      ColorSetting colorsetting1 = new ColorSetting("Secondary", "Secondary theme color", AutoCloseableResource.Q);
      colorsetting1.onChanged(arg0 -> AutoCloseableResource.Q = arg0);
      ActionButton actionbutton = new ActionButton("Reset palette", () -> {
         AutoCloseableResource.w = -1381654;
         AutoCloseableResource.Q = -6250336;
         this.build();
      });
      actionbutton.u = true;
      BooleanSetting booleansetting = new BooleanSetting("Animation gradient", "Animate the GUI accent between primary and secondary", clientpreferences.b);
      booleansetting.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.b = var2x));
      this.GenericVoidOps("Accent color", "Accent colors of the GUI.", new GuiWidgetQj(var1x -> {
         AutoCloseableResource.w = var1x;
         colorsetting.setValue(var1x);
      }), new SettingWidget(colorsetting), new SettingWidget(colorsetting1), new SettingWidget(booleansetting), actionbutton);
      ModeSetting modesetting = new ModeSetting("Open", "How the GUI appears", clientpreferences.A, Xb.L.toArray(String[]::new));
      modesetting.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.A = var2x));
      ModeSetting modesetting1 = new ModeSetting(
         "Close",
         "How the GUI leaves. Reverse plays the opening backwards; the others break the window apart. Reduced motion always uses Reverse",
         clientpreferences.V,
         ClientPreferences.Y.toArray(String[]::new)
      );
      modesetting1.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.V = var2x));
      NumberSetting numbersetting = new NumberSetting(
         "Speed", "Opening and closing duration in milliseconds. Breaking effects take about twice as long", clientpreferences.n, 100.0, 1000.0, 10.0
      );
      numbersetting.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.n = var2x.intValue()));
      this.GenericVoidOps("Animation", "GUI open/close animations.", new SettingWidget(modesetting), new SettingWidget(modesetting1), new SettingWidget(numbersetting));
      NumberSetting numbersetting1 = new NumberSetting("Opacity", "Window and navigation opacity", clientpreferences.G * 100.0, 0.0, 100.0, 1.0);
      numbersetting1.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.G = var2x / 100.0));
      this.GenericVoidOps("Transparent", "Make your GUI transparent.", new SettingWidget(numbersetting1));
      ModeSetting modesetting2 = new ModeSetting(
         "Style", "What the GUI draws behind its window. Dim darkens the world without light", clientpreferences.D, ClientPreferences.Q.toArray(String[]::new)
      );
      modesetting2.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.D = var2x));
      NumberSetting numbersetting2 = new NumberSetting(
         "Dim", "How much the backdrop darkens the world, in percent. Not used with None", clientpreferences.JE * 100.0, 0.0, 90.0, 1.0
      );
      numbersetting2.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.JE = var2x / 100.0));
      NumberSetting numbersetting3 = new NumberSetting(
         "Blur",
         "Blur behind the glass while in a world: 0 is none, 2 the usual strength, 4 the heaviest. Needs Blur quality on in the Performance module",
         clientpreferences.o,
         0.0,
         4.0,
         1.0
      );
      numbersetting3.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.o = var2x.intValue()));
      ModeSetting modesetting3 = new ModeSetting(
         "Blur area", "Blur only behind the window, or the whole world while the GUI is open", clientpreferences.s, ClientPreferences.P.toArray(String[]::new)
      );
      modesetting3.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.s = var2x));
      this.GenericVoidOps(
         "Backdrop",
         "Shown behind the GUI.",
         new SettingWidget(modesetting2),
         new SettingWidget(numbersetting2),
         new SettingWidget(numbersetting3),
         new q_(modesetting3)
      );
      ModeSetting modesetting4 = new ModeSetting(
         "Cards", "Module cards: Filled, an Outline only, or Flat without a contour", clientpreferences.r, ClientPreferences.K.toArray(String[]::new)
      );
      modesetting4.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.r = var2x));
      ModeSetting modesetting5 = new ModeSetting(
         "Enabled cards",
         "How an enabled module stands out: a Glow with an accent wash, only the Tint, an accent Text title, or None",
         clientpreferences.T,
         ClientPreferences.h.toArray(String[]::new)
      );
      modesetting5.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.T = var2x));
      ModeSetting modesetting6 = new ModeSetting(
         "Switches", "Pill, Square or Minimal switches", clientpreferences.d, ClientPreferences.C.toArray(String[]::new)
      );
      modesetting6.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.d = var2x));
      ModeSetting modesetting7 = new ModeSetting("Sliders", "Pill, Minimal or Classic sliders", clientpreferences.R, ClientPreferences.F.toArray(String[]::new));
      modesetting7.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.R = var2x));
      NumberSetting numbersetting4 = new NumberSetting(
         "Rounding", "Corner rounding of the window, cards and controls, in percent. 0 gives square corners", clientpreferences.X * 100.0, 0.0, 200.0, 5.0
      );
      numbersetting4.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.X = var2x / 100.0));
      BooleanSetting booleansetting1 = new BooleanSetting("Accent glow", "A soft accent glow breathing around the window", clientpreferences.B);
      booleansetting1.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.B = var2x));
      BooleanSetting booleansetting2 = new BooleanSetting("Ripple", "A ripple spreads from the pointer when you click a module card", clientpreferences.z);
      booleansetting2.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.z = var2x));
      BooleanSetting booleansetting3 = new BooleanSetting("Hover lift", "Module cards rise a little under the pointer", clientpreferences.I);
      booleansetting3.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.I = var2x));
      this.GenericVoidOps(
         "Style",
         "Look of cards, controls and effects.",
         new SettingWidget(modesetting4),
         new SettingWidget(modesetting5),
         new SettingWidget(modesetting6),
         new SettingWidget(modesetting7),
         new SettingWidget(numbersetting4),
         new SettingWidget(booleansetting1),
         new SettingWidget(booleansetting2),
         new SettingWidget(booleansetting3)
      );
      NumberSetting numbersetting5 = new NumberSetting("Intensity", "Glow strength", BloomQuality.h, 0.0, 2.0, 0.05);
      numbersetting5.onChanged(arg0 -> BloomQuality.h = arg0.floatValue());
      NumberSetting numbersetting6 = new NumberSetting("Radius", "Halo spread", BloomQuality.X, 0.5, 3.0, 0.1);
      numbersetting6.onChanged(arg0 -> BloomQuality.X = arg0.floatValue());
      this.GenericVoidOps("Bloom", "Shared world glow.", new SettingWidget(numbersetting5), new SettingWidget(numbersetting6));
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      KeybindSetting keybindsetting = new KeybindSetting(
         "ClickUI keybind",
         "Open or close ClickUI with a key or a middle or side mouse button. Escape/Delete clears the binding; right click restores Right Shift.",
         344
      );
      keybindsetting.lAsVoid(lunexsolutions.kAsInt());
      keybindsetting.onChanged(lunexsolutions::sAsVoid);
      NumberSetting numbersetting7 = new NumberSetting(
         "Scale", "ClickUI size in percent. Larger sizes are limited by the window size.", clientpreferences.JD * 100.0, 50.0, 200.0, 5.0
      );
      numbersetting7.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.JD = var2x / 100.0));
      ActionButton actionbutton1 = new ActionButton("Reset scale", () -> numbersetting7.setClampedValue(100.0));
      actionbutton1.u = true;
      this.GenericVoidOps("ClickUI", "Shortcut and size of the client interface.", new SettingWidget(keybindsetting), new SettingWidget(numbersetting7), actionbutton1);
      BooleanSetting booleansetting4 = new BooleanSetting(
         "Custom main menu", "Use the client title screen and menu backgrounds instead of vanilla", clientpreferences.l
      );
      booleansetting4.onChanged(var2x -> {
         this.RenderKStage(() -> clientpreferences.l = var2x);
         ClientLog.GenericVoidOps("GUI", "Custom main menu {}", var2x ? "enabled" : "disabled");
      });
      this.GenericVoidOps("Main menu", "Client title screen outside worlds.", new SettingWidget(booleansetting4));
      BooleanSetting booleansetting5 = new BooleanSetting(
         "Legacy layout",
         "Floating category panels: left click toggles a module, right click drops down its settings. Applies the next time you open the GUI",
         clientpreferences.y.R
      );
      booleansetting5.onChanged(var2x -> {
         this.RenderKStage(() -> clientpreferences.y.R = var2x);
         ClientLog.GenericVoidOps("GUI", "Legacy ClickGUI {}", var2x ? "enabled" : "disabled");
      });
      ColorSetting colorsetting2 = new ColorSetting("Panel color", "Enabled module rows and the menu key outline in the legacy layout", clientpreferences.y.b);
      colorsetting2.onChanged(var2x -> this.RenderKStage(() -> clientpreferences.y.b = var2x));
      ActionButton actionbutton2 = new ActionButton("Reset panel layout", () -> this.RenderKStage(clientpreferences.y::TextStyleHelper));
      actionbutton2.u = true;
      this.GenericVoidOps(
         "Legacy ClickGUI", "Classic panels with drop-down settings.", new SettingWidget(booleansetting5), new SettingWidget(colorsetting2), actionbutton2
      );
   }

   private static int RAsInt(int arg0, int arg1) {
      if (arg1 != 3) {
         return arg0 % arg1;
      } else {
         return switch (arg0) {
            case 0, 5, 8 -> 0;
            case 1, 4, 6, 9 -> 1;
            default -> 2;
         };
      }
   }

   private static int fAsInt(int[] arg0) {
      int i = 0;

      for (int j = 1; j < arg0.length; j++) {
         if (arg0[j] < arg0[i]) {
            i = j;
         }
      }

      return i;
   }

   @Override
   protected boolean layoutCustomContent() {
      if (!this.O && this.F.equals("Interface") && !this.A.isEmpty()) {
         int i = this.r - this.H - 16;
         int j = i >= 470 ? 3 : (i >= 320 ? 2 : 1);
         int[] aint = new int[j];
         int[] aint1 = new int[j];
         if (j == 3) {
            aint1[0] = (i - 16) * 31 / 100;
            aint1[1] = (i - 16) * 38 / 100;
            aint1[2] = i - 16 - aint1[0] - aint1[1];
         } else {
            Arrays.fill(aint1, Math.max(1, (i - 8 * (j - 1)) / j));
         }

         this.X = 0;
         int[] aint2 = new int[this.A.size()];

         for (int k = 0; k < this.A.size(); k++) {
            InterfaceSettingsPanel.Type_x interfacesettingspanel$type_x = this.A.get(k);
            int l = j == 3 ? RAsInt(k, j) : fAsInt(aint);
            aint2[k] = l;
            interfacesettingspanel$type_x.panel.F = 40 + interfacesettingspanel$type_x.controls.stream().mapToInt(arg0 -> arg0.F + 4).sum();
            aint[l] += interfacesettingspanel$type_x.panel.F + 8;
            this.X = Math.max(this.X, aint[l] - 8);
         }

         this.s = Math.clamp((long)this.s, 0, Math.max(0, this.X - (this.S - this.k)));
         int i2 = (int)Math.round(this.f.bAsDouble(this.s, 150));
         Arrays.fill(aint, 0);

         for (int j2 = 0; j2 < this.A.size(); j2++) {
            InterfaceSettingsPanel.Type_x interfacesettingspanel$type_x1 = this.A.get(j2);
            int i1 = aint2[j2];
            int j1 = this.H + 8;

            for (int k1 = 0; k1 < i1; k1++) {
               j1 += aint1[k1] + 8;
            }

            int k2 = this.k + aint[i1] - i2;
            interfacesettingspanel$type_x1.panel.bounds(j1, k2, aint1[i1]);
            int l1 = k2 + 36;

            for (GuiWidget guiwidget : interfacesettingspanel$type_x1.controls) {
               guiwidget.bounds(j1 + 6, l1, Math.max(1, aint1[i1] - 12));
               if (guiwidget instanceof SettingWidget settingwidget) {
                  settingwidget.fAsVoid(this.P.top() + 12, this.S);
               }

               l1 += guiwidget.F + 4;
            }

            aint[i1] += interfacesettingspanel$type_x1.panel.F + 8;
         }

         return true;
      } else {
         return false;
      }
   }

   private void HAsVoid() {
      this.W = this.U == null ? "HUD overlays" : "HUD / " + HudRenderer.XAsString(this.U.a);
      if (this.U == null) {
         this.MAsQo("Open HUD editor", () -> this.i.eAsVoid());
         this.kAsVoid("Use Editor for placement and previews. Chat dragging remains available.");

         for (HudRenderer.Type_m hudrenderer$type_m : HudRenderer.S) {
            ActionButton actionbutton = this.MAsQo(HudRenderer.XAsString(hudrenderer$type_m.a), () -> {
               this.U = hudrenderer$type_m;
               this.s = 0;
               this.sAsVoid();
               this.build();
            });
            actionbutton.E = HudRenderer.hAsString(hudrenderer$type_m);
            actionbutton.r = true;
            actionbutton.F = 34;
            actionbutton.g = HudRenderer.HAsBoolean(hudrenderer$type_m);
            actionbutton.z = () -> {
               HudRenderer.IAsVoid(hudrenderer$type_m, !HudRenderer.HAsBoolean(hudrenderer$type_m));
               ClientLog.XVoidOps("HUD editor", "{} visibility={}", hudrenderer$type_m.a, HudRenderer.HAsBoolean(hudrenderer$type_m));
            };
            this.G.put(actionbutton, hudrenderer$type_m);
         }

         this.AAsVoid(new SectionHeaderWidget("Placement guides"));
         BooleanSetting booleansetting = new BooleanSetting("Snap", "Snap to viewport edges and center while dragging", GuiWorkspace.c.snapping());
         booleansetting.onChanged(
            arg0 -> GuiWorkspace.c = new GuiWorkspace.Type_a(GuiWorkspace.c.panel(), GuiWorkspace.c.collapsed(), arg0, GuiWorkspace.c.grid())
         );
         this.AAsVoid(new SettingWidget(booleansetting));
         BooleanSetting booleansetting1 = new BooleanSetting("8px Grid", "Optional grid; Alt bypasses grid and snapping", GuiWorkspace.c.grid());
         booleansetting1.onChanged(
            arg0 -> GuiWorkspace.c = new GuiWorkspace.Type_a(GuiWorkspace.c.panel(), GuiWorkspace.c.collapsed(), GuiWorkspace.c.snapping(), arg0)
         );
         this.AAsVoid(new SettingWidget(booleansetting1));
      } else {
         HudRenderer.Type_m hudrenderer$type_m1 = this.U;
         hudrenderer$type_m1.PAsVoid(this.field_22789, this.field_22790);
         this.MAsQo("All HUD overlays", () -> {
            this.U = null;
            this.s = 0;
            this.sAsVoid();
            this.build();
         });
         this.kAsVoid(HudRenderer.hAsString(hudrenderer$type_m1) + ". Visibility restores the required module and content toggle.");
         this.Z = new BooleanSetting("Visible", "Hide only this overlay; restoring enables its content", HudRenderer.HAsBoolean(hudrenderer$type_m1));
         this.Z.onChanged(var2x -> {
            if (!this.p) {
               HudRenderer.IAsVoid(hudrenderer$type_m1, var2x);
            }
         });
         this.o = new NumberSetting("X", "Layout origin in GUI pixels", hudrenderer$type_m1.PAsInt(this.field_22789), 0.0, this.field_22789, 1.0);
         this.Y = new NumberSetting("Y", "Layout origin in GUI pixels", hudrenderer$type_m1.ZAsInt(this.field_22790), 0.0, this.field_22790, 1.0);
         this.o.onChanged(var2x -> {
            if (!this.p) {
               hudrenderer$type_m1.TextStyleHelper(var2x.intValue(), hudrenderer$type_m1.ZAsInt(this.field_22790), this.field_22789, this.field_22790);
            }
         });
         this.Y.onChanged(var2x -> {
            if (!this.p) {
               hudrenderer$type_m1.TextStyleHelper(hudrenderer$type_m1.PAsInt(this.field_22789), var2x.intValue(), this.field_22789, this.field_22790);
            }
         });
         this.e = new NumberSetting("Scale", "Uniform content scale", hudrenderer$type_m1.BowChargeMath(), 0.5, 2.5, 0.05);
         this.e.onChanged(var2x -> {
            if (!this.p) {
               hudrenderer$type_m1.iAsVoid(var2x);
            }
         });
         this.I = new ModeSetting(
            "Alignment",
            "Normalized screen anchor",
            GAsString(hudrenderer$type_m1),
            "Free",
            "Top left",
            "Top center",
            "Top right",
            "Center left",
            "Center",
            "Center right",
            "Bottom left",
            "Bottom center",
            "Bottom right"
         );
         this.I.onChanged(var2x -> {
            if (!this.p && !var2x.equals("Free")) {
               int i = this.I.getModes().indexOf(var2x) - 1;
               GuiWorkspace.B.put(hudrenderer$type_m1.a, new GuiWorkspace.Type_g(i % 3 * 0.5, i / 3 * 0.5));
            }
         });
         this.AAsVoid(new SectionHeaderWidget("Placement"));

         for (Setting setting1 : List.of(this.Z, this.o, this.Y, this.e, this.I)) {
            this.AAsVoid(new SettingWidget(setting1));
         }

         List list = HudRenderer.HAsList(hudrenderer$type_m1);
         if (!list.isEmpty()) {
            this.AAsVoid(new SectionHeaderWidget("Appearance"));
         }

         for (Object _o : list) {
            Setting setting = (Setting)_o;
            this.AAsVoid(new SettingWidget(setting, true));
         }

         if (hudrenderer$type_m1.a.equals("crosshair")) {
            this.MAsQo("Center crosshair", () -> {
               hudrenderer$type_m1.DAsVoid();
               this.build();
            });
         }

         this.MAsQo("Reset placement", () -> {
            hudrenderer$type_m1.AAsVoid();
            this.build();
         });
      }
   }

   private static String GAsString(HudRenderer.Type_m arg0) {
      GuiWorkspace.Type_g guiworkspace$type_g = GuiWorkspace.B.get(arg0.a);
      if (guiworkspace$type_g == null) {
         return arg0.a.equals("crosshair") ? "Center" : "Free";
      } else {
         int i = (int)Math.round(guiworkspace$type_g.x() * 2.0);
         int j = (int)Math.round(guiworkspace$type_g.y() * 2.0);
         return Math.abs(guiworkspace$type_g.x() - i * 0.5) < 0.001 && Math.abs(guiworkspace$type_g.y() - j * 0.5) < 0.001
            ? List.of("Top left", "Top center", "Top right", "Center left", "Center", "Center right", "Bottom left", "Bottom center", "Bottom right")
               .get(j * 3 + i)
            : "Free";
      }
   }

   @Override
   protected void renderExtra(class_332 arg1, int arg2, int arg3) {
      for (Entry entry : this.G.entrySet()) {
         ((ActionButton)entry.getKey()).g = HudRenderer.HAsBoolean((HudRenderer.Type_m)entry.getValue());
         ((ActionButton)entry.getKey()).E = HudRenderer.hAsString((HudRenderer.Type_m)entry.getValue());
      }

      if (this.U != null && this.o != null) {
         this.p = true;

         try {
            this.o.setClampedValue((double)this.U.PAsInt(this.field_22789));
            this.Y.setClampedValue((double)this.U.ZAsInt(this.field_22790));
            this.e.setClampedValue(this.U.BowChargeMath());
            this.Z.setValue(HudRenderer.HAsBoolean(this.U));
            this.I.setValue(GAsString(this.U));
         } finally {
            this.p = false;
         }
      }
   }

   @Override
   protected void layout() {
      super.layout();
      if (!this.O) {
         this.r = this.F.equals("Interface") ? this.P.right() : Math.min(this.P.right(), this.H + 440);
         this.iAsVoid();
      }
   }

   @Override
   protected void dismissDialog() {
      if (this.y) {
         this.y = false;
         this.build();
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (this.y && arg1.comp_4795() == 256) {
         this.dismissDialog();
         return true;
      } else {
         return super.method_25404(arg1);
      }
   }

   private record Type_x(GuiWidgetQ5 panel, List<GuiWidget> controls) {
   }
}
