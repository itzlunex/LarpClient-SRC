package com.larpclient;

import com.larpclient.module.BooleanSetting;
import com.larpclient.module.ModeSetting;
import com.larpclient.module.ModuleManager;
import com.larpclient.module.NumberSetting;
import com.larpclient.module.Setting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class HudEditorScreen extends GuiPanel {
   private static final List<String> j = List.of(
      "Free", "Top left", "Top center", "Top right", "Center left", "Center", "Center right", "Bottom left", "Bottom center", "Bottom right"
   );
   private final class_437 D;
   private WorkspaceSaveStatus O;
   private WorkspaceSaveStatus.Type_f s;
   private WorkspaceSaveStatus.Type_d N = WorkspaceSaveStatus.Type_d.NONE;
   private final List<HudEditorScreen.Type_o> Y = new ArrayList<>();
   private final List<HudEditorScreen.Type_o> C = new ArrayList<>();
   private final List<GuiWidget> y = new ArrayList<>();
   private final Set<GuiWidget> a = Collections.newSetFromMap(new IdentityHashMap<>());
   private final SmoothValue K = new SmoothValue(1.0);
   private final Map<Setting<?>, Object> l = new IdentityHashMap<>();
   private TextInputWidget z;
   private HudEditorScreen.Type_o o;
   private HudEditorScreen.Type_o T;
   private HudEditorScreen.Type_o e;
   private HudEditorScreen.Type_o F;
   private NumberSetting d;
   private NumberSetting B;
   private NumberSetting i;
   private ModeSetting S;
   private BooleanSetting Z;
   private BooleanSetting x;
   private boolean P = true;
   private boolean X;
   private boolean h;
   private boolean L;
   private boolean w = true;
   private boolean u;
   private boolean R;
   private boolean q = true;
   private double n;
   private double m;
   private int c;
   private int W;
   private int M = -1;
   private int I = -1;
   private static boolean r;
   private String p = "";
   private Object g;

   public HudEditorScreen(class_437 arg1) {
      super("HUD Editor");
      this.D = arg1;
   }

   public boolean pAsBoolean() {
      return this.h;
   }

   private ProfileManager NAsBo() {
      return LarpClient.CAsLarpClient().fAsBo();
   }

   private boolean yAsBoolean(HudRenderer.Type_m arg1) {
      return this.NAsBo().yAsN7().VAsBoolean(arg1.a);
   }

   public void method_25426() {
      if (this.O == null) {
         ModuleManager modulemanager = LarpClient.CAsLarpClient().mAsF();
         List list = Stream.of(
               modulemanager.TAsModule("HUD"),
               modulemanager.TAsModule("TargetHUD"),
               modulemanager.TAsModule("Staff List"),
               modulemanager.TAsModule("CustomCrosshair")
            )
            .filter(Objects::nonNull)
            .toList();
         this.O = new WorkspaceSaveStatus(() -> this.NAsBo().kAsBoolean(this.NAsBo().ZAsString()), this::yAsBoolean, list);
         this.g = this.field_22787.field_1687;
         this.u = r;
         ClientLog.GAsVoid("HUD editor", "Opened canvas with floating dock, {}x{}; profile {}", this.field_22789, this.field_22790, this.NAsBo().ZAsString());
      } else {
         this.O.kAsVoid();
      }

      HudRenderer.CAsVoid();
      this.MAsVoid();
   }

   private HudEditorScreen.Type_o jAsPs_Type_o(String arg1, String arg2, Runnable arg3, BooleanSupplier arg4) {
      HudEditorScreen.Type_o hudeditorscreen$type_o = new HudEditorScreen.Type_o(arg1, arg2, arg3, arg4);
      this.Q.add(hudeditorscreen$type_o);
      return hudeditorscreen$type_o;
   }

   private void xAsVoid(Setting<?> arg1, boolean arg2) {
      SettingWidget settingwidget = new SettingWidget(arg1, true);
      this.y.add(settingwidget);
      this.Q.add(settingwidget);
      if (arg2) {
         this.a.add(settingwidget);
      }
   }

   private void wAsVoid(String arg1, Runnable arg2, boolean arg3, boolean arg4) {
      ActionButton actionbutton = new ActionButton(arg1, arg2);
      actionbutton.e = true;
      actionbutton.A = arg4;
      actionbutton.F = 28;
      this.y.add(actionbutton);
      this.Q.add(actionbutton);
      if (arg3) {
         this.a.add(actionbutton);
      }
   }

   private void fAsVoid(String arg1, String arg2, boolean arg3, Consumer<Boolean> arg4) {
      BooleanSetting booleansetting = new BooleanSetting(arg1, arg2, arg3);
      booleansetting.onChanged(arg4);
      this.xAsVoid(booleansetting, false);
   }

   private void MAsVoid() {
      this.yAsVoid();
      this.Y.clear();
      this.C.clear();
      this.y.clear();
      this.a.clear();
      this.z = null;
      this.d = this.B = this.i = null;
      this.S = null;
      this.Z = this.x = null;
      this.Y
         .add(
            this.jAsPs_Type_o(
               "Widgets", "panels-top-left", () -> this.gAsVoid(WorkspaceSaveStatus.Type_d.WIDGETS), () -> this.N == WorkspaceSaveStatus.Type_d.WIDGETS
            )
         );
      this.o = this.jAsPs_Type_o("Undo (Ctrl+Z)", "rotate-ccw", () -> {
         this.sAsVoid();
         this.O.xAsBoolean();
      }, () -> false);
      this.o.f = true;
      this.Y.add(this.o);
      this.T = this.jAsPs_Type_o("Redo (Ctrl+Shift+Z)", "rotate-ccw", () -> {
         this.sAsVoid();
         this.O.sAsBoolean();
      }, () -> false);
      this.T.f = this.T.P = true;
      this.Y.add(this.T);
      HudEditorScreen.Type_o hudeditorscreen$type_o = this.jAsPs_Type_o(
         "Editor options", "settings", () -> this.gAsVoid(WorkspaceSaveStatus.Type_d.OPTIONS), () -> this.N == WorkspaceSaveStatus.Type_d.OPTIONS
      );
      hudeditorscreen$type_o.f = true;
      this.Y.add(hudeditorscreen$type_o);
      this.e = this.jAsPs_Type_o("Edit", "paintbrush", () -> {
         if (this.O.aAsLp_Type_m() != null) {
            if (this.N != WorkspaceSaveStatus.Type_d.STYLE && this.N != WorkspaceSaveStatus.Type_d.POSITION) {
               this.cAsVoid(this.O.aAsLp_Type_m());
            } else {
               this.XAsVoid(WorkspaceSaveStatus.Type_d.NONE);
            }
         }
      }, () -> this.N == WorkspaceSaveStatus.Type_d.STYLE || this.N == WorkspaceSaveStatus.Type_d.POSITION);
      this.Y.add(this.e);
      HudEditorScreen.Type_o hudeditorscreen$type_o1 = this.jAsPs_Type_o("Done", "", this::method_25419, () -> false);
      hudeditorscreen$type_o1.X = true;
      this.Y.add(hudeditorscreen$type_o1);
      this.F = this.jAsPs_Type_o("Save failed. Retry", "rotate-ccw", () -> {
         this.O.EAsBoolean();
         this.PAsVoid();
      }, () -> false);
      if (this.N != WorkspaceSaveStatus.Type_d.NONE) {
         HudEditorScreen.Type_o hudeditorscreen$type_o2 = this.jAsPs_Type_o(
            "Close panel", "x", () -> this.XAsVoid(WorkspaceSaveStatus.Type_d.NONE), () -> false
         );
         hudeditorscreen$type_o2.f = true;
         this.C.add(hudeditorscreen$type_o2);
         if (this.N == WorkspaceSaveStatus.Type_d.WIDGETS) {
            this.z = new TextInputWidget("Search widgets", var1x -> {
               this.p = var1x;
               this.c = 0;
               this.qAsVoid();
            }, 80);
            this.z.W = this.p;
            this.Q.add(this.z);

            for (HudRenderer.Type_m hudrenderer$type_m : HudRenderer.S) {
               HudEditorScreen.Type_p hudeditorscreen$type_p = new HudEditorScreen.Type_p(hudrenderer$type_m);
               this.y.add(hudeditorscreen$type_p);
               this.Q.add(hudeditorscreen$type_p);
            }
         } else if (this.N == WorkspaceSaveStatus.Type_d.OPTIONS) {
            this.fAsVoid(
               "Snap to guides", "Align with screen edges and center", GuiWorkspace.c.snapping(), var1x -> this.O.JAsVoid(var1x, GuiWorkspace.c.grid())
            );
            this.fAsVoid("Show grid", "Show an eight-pixel placement grid", GuiWorkspace.c.grid(), var1x -> this.O.JAsVoid(GuiWorkspace.c.snapping(), var1x));
            BooleanSetting booleansetting = new BooleanSetting("Preview hidden widgets", "Preview without enabling widgets", this.X);
            booleansetting.visibleWhen(() -> !this.h);
            booleansetting.onChanged(var1x -> this.X = var1x);
            SettingWidget settingwidget = new SettingWidget(booleansetting);
            this.y.add(settingwidget);
            this.Q.add(settingwidget);
            this.fAsVoid("Use live content", "Show current gameplay content instead of samples", this.h, var1x -> {
               this.O.kAsVoid();
               this.h = var1x;
               HudRenderer.CAsVoid();
            });
            this.wAsVoid("Reset layout", () -> {
               this.sAsVoid();
               this.O.SAsVoid();
            }, false, true);
         } else if (this.O.aAsLp_Type_m() != null) {
            this.C
               .add(this.jAsPs_Type_o("Appearance", "", () -> this.XAsVoid(WorkspaceSaveStatus.Type_d.STYLE), () -> this.N == WorkspaceSaveStatus.Type_d.STYLE));
            this.C
               .add(
                  this.jAsPs_Type_o(
                     "Position", "", () -> this.XAsVoid(WorkspaceSaveStatus.Type_d.POSITION), () -> this.N == WorkspaceSaveStatus.Type_d.POSITION
                  )
               );
            HudRenderer.Type_m hudrenderer$type_m1 = this.O.aAsLp_Type_m();
            if (this.N == WorkspaceSaveStatus.Type_d.STYLE) {
               this.Z = new BooleanSetting("Show widget", "Keep this widget visible in gameplay", HudRenderer.HAsBoolean(hudrenderer$type_m1));
               this.Z.onChanged(var2x -> {
                  if (!this.L) {
                     HudRenderer.IAsVoid(hudrenderer$type_m1, var2x);
                     this.O.VAsVoid();
                  }
               });
               this.xAsVoid(this.Z, false);
               this.HAsVoid(hudrenderer$type_m1);

               for (Setting setting : HudRenderer.HAsList(hudrenderer$type_m1)) {
                  this.xAsVoid(setting, false);
               }
            } else {
               this.x = new BooleanSetting("Lock position", "Prevent moving and resizing this widget", this.yAsBoolean(hudrenderer$type_m1));
               this.x.onChanged(var2x -> {
                  if (!this.L) {
                     this.MAsVoid(hudrenderer$type_m1, var2x);
                  }
               });
               this.xAsVoid(this.x, false);
               this.d = new NumberSetting("X", "Horizontal position in GUI pixels", hudrenderer$type_m1.PAsInt(this.field_22789), 0.0, this.field_22789, 1.0);
               this.B = new NumberSetting("Y", "Vertical position in GUI pixels", hudrenderer$type_m1.ZAsInt(this.field_22790), 0.0, this.field_22790, 1.0);
               this.d.onChanged(var2x -> {
                  if (!this.L && !this.yAsBoolean(hudrenderer$type_m1)) {
                     hudrenderer$type_m1.SAsVoid(var2x.intValue(), hudrenderer$type_m1.ZAsInt(this.field_22790), this.field_22789, this.field_22790);
                  }
               });
               this.B.onChanged(var2x -> {
                  if (!this.L && !this.yAsBoolean(hudrenderer$type_m1)) {
                     hudrenderer$type_m1.SAsVoid(hudrenderer$type_m1.PAsInt(this.field_22789), var2x.intValue(), this.field_22789, this.field_22790);
                  }
               });
               this.xAsVoid(this.d, true);
               this.xAsVoid(this.B, true);
               this.HAsVoid(hudrenderer$type_m1);
               this.S = new ModeSetting("Align", "Align within the full game viewport", yAsString(hudrenderer$type_m1), j.toArray(String[]::new));
               this.S.onChanged(var2x -> {
                  if (!this.L && !this.yAsBoolean(hudrenderer$type_m1) && !var2x.equals("Free")) {
                     int i = j.indexOf(var2x) - 1;
                     GuiWorkspace.B.put(hudrenderer$type_m1.a, new GuiWorkspace.Type_g(i % 3 * 0.5, i / 3 * 0.5));
                  }
               });
               this.xAsVoid(this.S, true);
               this.wAsVoid("Reset placement", () -> {
                  this.sAsVoid();
                  if (!this.yAsBoolean(hudrenderer$type_m1)) {
                     this.O.WAsVoid(hudrenderer$type_m1::AAsVoid);
                  }
               }, true, false);
            }
         }
      }

      this.qAsVoid();
   }

   private void HAsVoid(HudRenderer.Type_m arg1) {
      this.i = new NumberSetting("Size", "Uniform widget scale", arg1.BAsDouble(), 0.5, 2.5, 0.01);
      this.i.onChanged(arg2 -> {
         if (!this.L && !this.yAsBoolean(arg1)) {
            arg1.iAsVoid(arg2);
         }
      });
      this.xAsVoid(this.i, true);
   }

   private void gAsVoid(WorkspaceSaveStatus.Type_d arg1) {
      this.XAsVoid(this.N == arg1 ? WorkspaceSaveStatus.Type_d.NONE : arg1);
   }

   private void XAsVoid(WorkspaceSaveStatus.Type_d arg1) {
      this.sAsVoid();
      this.O.kAsVoid();
      this.R = false;
      this.P = true;
      if (this.N == WorkspaceSaveStatus.Type_d.NONE || arg1 == WorkspaceSaveStatus.Type_d.WIDGETS || arg1 == WorkspaceSaveStatus.Type_d.OPTIONS) {
         this.M = this.I = -1;
      }

      this.N = arg1;
      this.c = 0;
      this.K.aAsVoid(this.q ? 0.0 : 1.0);
      this.K.bAsDouble(1.0, 160);
      this.MAsVoid();
   }

   private void cAsVoid(HudRenderer.Type_m arg1) {
      this.sAsVoid();
      this.O.eAsVoid(arg1);
      this.UAsVoid(arg1);
      HudBounds.Type_p d7$type_p = HudRenderer.qAsOptional(HudRenderer.NAsList(), arg1).orElse(arg1.mAsD7_Type_p(this.field_22789, this.field_22790));
      this.M = d7$type_p.x() + d7$type_p.width() + 14;
      this.I = d7$type_p.y();
      if (this.M + 260 > this.field_22789 - 12) {
         this.M = Math.max(12, d7$type_p.x() - 274);
      }

      this.N = WorkspaceSaveStatus.Type_d.STYLE;
      this.P = true;
      this.c = 0;
      this.K.aAsVoid(this.q ? 0.0 : 1.0);
      this.K.bAsDouble(1.0, 160);
      this.MAsVoid();
   }

   private void TAsVoid(HudRenderer.Type_m arg1) {
      this.sAsVoid();
      this.O.eAsVoid(arg1);
      this.UAsVoid(arg1);
      this.N = WorkspaceSaveStatus.Type_d.NONE;
      this.c = 0;
      this.MAsVoid();
   }

   private void UAsVoid(HudRenderer.Type_m arg1) {
      if (this.h && HudRenderer.qAsOptional(HudRenderer.NAsList(), arg1).isEmpty()) {
         this.h = false;
      }
   }

   private void MAsVoid(HudRenderer.Type_m arg1, boolean arg2) {
      this.O.kAsVoid();
      this.NAsBo().yAsN7().dAsVoid(arg1.a, arg2);
      this.PAsVoid();
   }

   private void PAsVoid() {
      this.u = r = !this.NAsBo().jAsBoolean();
   }

   private boolean XAsBoolean(HudRenderer.Type_m arg1) {
      return this.p.isBlank() || (HudRenderer.XAsString(arg1.a) + " " + arg1.a).toLowerCase(Locale.ROOT).contains(this.p.toLowerCase(Locale.ROOT));
   }

   private boolean rAsBoolean(GuiWidget arg1) {
      return !(arg1 instanceof HudEditorScreen.Type_p hudeditorscreen$type_p && !this.XAsBoolean(hudeditorscreen$type_p.T));
   }

   private boolean JAsBoolean(GuiWidget arg1) {
      return !(arg1 instanceof SettingWidget settingwidget && !settingwidget.vAsBoolean());
   }

   private void qAsVoid() {
      this.q = this.NAsBo().yAsN7().Z;
      this.W = this.y.stream().filter(this::rAsBoolean).filter(this::JAsBoolean).mapToInt(arg0 -> arg0.F + 4).sum();
      this.s = WorkspaceSaveStatus.Type_f.calculate(this.field_22789, this.field_22790, this.N, this.W, this.M, this.I, this.P, this.O.jAsBoolean() || this.u);

      for (int i = 0; i < this.Y.size(); i++) {
         HudEditorScreen.Type_o hudeditorscreen$type_o = this.Y.get(i);
         hudeditorscreen$type_o.Y = this.s.dock() != null;
         if (hudeditorscreen$type_o.Y) {
            lAsVoid(hudeditorscreen$type_o, this.s.tools().get(i));
         }
      }

      this.o.B = this.O.CAsBoolean();
      this.T.B = this.O.yAsBoolean();
      this.e.B = this.O.aAsLp_Type_m() != null;
      this.F.Y = this.s.retry() != null;
      if (this.F.Y) {
         lAsVoid(this.F, this.s.retry());
      }

      HudBounds.Type_p d7$type_p = this.s.panel();
      HudBounds.Type_p d7$type_px = this.s.body();

      for (HudEditorScreen.Type_o hudeditorscreen$type_o1 : this.C) {
         hudeditorscreen$type_o1.Y = d7$type_p != null;
      }

      if (d7$type_p != null && !this.C.isEmpty()) {
         this.C.getFirst().bounds(d7$type_p.x() + d7$type_p.width() - 36, d7$type_p.y() + 9, 26);
         this.C.getFirst().F = 26;
         if (this.C.size() == 3) {
            int k = (d7$type_p.width() - 24) / 2;

            for (int i1 = 1; i1 < 3; i1++) {
               this.C.get(i1).bounds(d7$type_p.x() + 10 + (i1 - 1) * (k + 4), d7$type_p.y() + 43, k);
               this.C.get(i1).F = 26;
            }
         }
      }

      if (this.z != null) {
         this.z.Y = d7$type_p != null;
         if (d7$type_p != null) {
            this.z.bounds(d7$type_p.x() + 10, d7$type_p.y() + 43, d7$type_p.width() - 20);
            this.z.F = 25;
         }
      }

      int l = d7$type_px == null ? 0 : d7$type_px.height();
      this.c = Math.clamp((long)this.c, 0, Math.max(0, this.W - l));
      int j1 = d7$type_px == null ? 0 : d7$type_px.y() - this.c;

      for (GuiWidget guiwidget : this.y) {
         int j = this.rAsBoolean(guiwidget) && this.JAsBoolean(guiwidget) ? 1 : 0;
         guiwidget.Y = d7$type_px != null && j != 0 && j1 + guiwidget.F > d7$type_px.y() && j1 < d7$type_px.y() + d7$type_px.height();
         guiwidget.B = !this.a.contains(guiwidget) || this.O.aAsLp_Type_m() == null || !this.yAsBoolean(this.O.aAsLp_Type_m());
         if (d7$type_px != null && j != 0) {
            guiwidget.bounds(d7$type_px.x(), j1, d7$type_px.width());
            if (guiwidget instanceof SettingWidget settingwidget) {
               settingwidget.fAsVoid(d7$type_px.y(), d7$type_px.y() + d7$type_px.height());
            }

            j1 += guiwidget.F + 4;
         }
      }

      if (this.b != null && (!this.b.Y || !this.b.B)) {
         this.b.hAsVoid();
         this.b = this.t = null;
         this.QAsVoid();
      }
   }

   private static void lAsVoid(GuiWidget arg0, HudBounds.Type_p arg1) {
      arg0.bounds(arg1.x(), arg1.y(), arg1.width());
      arg0.F = arg1.height();
   }

   @Override
   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      return this.y.contains(arg1)
         ? arg1.contains(arg2, arg4) && this.s.controlContains(new HudBounds.Type_p(arg1.k, arg1.x, arg1.V, arg1.F), arg2, arg4)
         : arg1.contains(arg2, arg4);
   }

   @Override
   protected void focusChanged(GuiWidget arg1) {
      if (this.y.contains(arg1) && this.s.body() != null) {
         HudBounds.Type_p d7$type_p = this.s.body();
         if (arg1.x < d7$type_p.y()) {
            this.c = this.c - (d7$type_p.y() - arg1.x);
         }

         if (arg1.x + arg1.F > d7$type_p.y() + d7$type_p.height()) {
            this.c = this.c + (arg1.x + arg1.F - d7$type_p.y() - d7$type_p.height());
         }

         this.qAsVoid();
      }
   }

   private static String yAsString(HudRenderer.Type_m arg0) {
      GuiWorkspace.Type_g guiworkspace$type_g = GuiWorkspace.B.get(arg0.a);
      if (guiworkspace$type_g == null) {
         return arg0.a.equals("crosshair") ? "Center" : "Free";
      } else {
         int i = (int)Math.round(guiworkspace$type_g.x() * 2.0);
         int j = (int)Math.round(guiworkspace$type_g.y() * 2.0);
         return i >= 0
               && i <= 2
               && j >= 0
               && j <= 2
               && Math.abs(guiworkspace$type_g.x() - i * 0.5) < 0.001
               && Math.abs(guiworkspace$type_g.y() - j * 0.5) < 0.001
            ? HudEditorScreen.j.get(j * 3 + i + 1)
            : "Free";
      }
   }

   private void uAsVoid() {
      HudRenderer.Type_m hudrenderer$type_m = this.O.aAsLp_Type_m();
      if (hudrenderer$type_m != null) {
         this.L = true;

         try {
            if (this.d != null) {
               this.d.setClampedValue((double)hudrenderer$type_m.PAsInt(this.field_22789));
            }

            if (this.B != null) {
               this.B.setClampedValue((double)hudrenderer$type_m.ZAsInt(this.field_22790));
            }

            if (this.i != null) {
               this.i.setClampedValue(hudrenderer$type_m.BAsDouble());
            }

            if (this.S != null) {
               this.S.setValue(yAsString(hudrenderer$type_m));
            }

            if (this.Z != null) {
               this.Z.setValue(HudRenderer.HAsBoolean(hudrenderer$type_m));
            }

            if (this.x != null) {
               this.x.setValue(this.yAsBoolean(hudrenderer$type_m));
            }
         } finally {
            this.L = false;
         }
      }
   }

   private void GAsVoid() {
      this.O.rAsVoid();
      if (this.l.isEmpty() && this.O.aAsLp_Type_m() != null) {
         for (Setting setting : HudRenderer.HAsList(this.O.aAsLp_Type_m())) {
            this.l.put(setting, setting.getValue());
         }
      }
   }

   private void QAsVoid() {
      if (this.l.entrySet().stream().anyMatch(arg0 -> !Objects.equals(arg0.getValue(), arg0.getKey().getValue()))) {
         this.O.VAsVoid();
      }

      this.l.clear();
      this.O.bAsBoolean();
   }

   private void JAsVoid() {
      this.b = this.t = null;
      this.Q.clear();
      this.l.clear();
      HudRenderer.CAsVoid();
      this.N = WorkspaceSaveStatus.Type_d.NONE;
      this.R = false;
      this.c = 0;
   }

   private void sAsVoid() {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
      } else {
         if (this.b != null) {
            this.b.hAsVoid();
         }

         this.b = this.t = null;
         this.QAsVoid();
      }
   }

   private boolean SAsBoolean() {
      return this.b instanceof TextInputWidget || this.b instanceof SettingWidget settingwidget && settingwidget.xAsBoolean();
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.field_22787.field_1724 != null && this.field_22787.field_1687 != null) {
         if (this.O.KAsBoolean()) {
            this.JAsVoid();
            this.MAsVoid();
         }

         if (this.O.gAsOz().eAsBoolean()) {
            return true;
         } else {
            this.qAsVoid();

            for (GuiWidget guiwidget : this.Q) {
               if (guiwidget instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
                  if (settingwidget.uAsBoolean(arg1.comp_4798(), arg1.comp_4799())) {
                     this.GAsVoid();
                     settingwidget.oAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245());
                     this.t = settingwidget;
                     return true;
                  }

                  settingwidget.BAsVoid();
               }
            }

            GuiWidget guiwidget1 = this.Q.stream().filter(var2x -> this.accepts(var2x, arg1.comp_4798(), arg1.comp_4799())).findFirst().orElse(null);
            if (guiwidget1 != this.b) {
               this.sAsVoid();
            }

            if (guiwidget1 != null) {
               this.GAsVoid();
               this.b = guiwidget1;
               guiwidget1.y = true;
               guiwidget1.Q = false;
               if (guiwidget1.click(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245())) {
                  if (this.Q.contains(guiwidget1)) {
                     this.t = guiwidget1;
                  } else {
                     this.b = this.t = null;
                  }
               }

               if (!(this.t instanceof SettingWidget) && !this.SAsBoolean()) {
                  this.QAsVoid();
               }

               return true;
            } else if (this.s.panelContains(arg1.comp_4798(), arg1.comp_4799())) {
               if (arg1.method_74245() == 0 && arg1.comp_4799() < this.s.panel().y() + 39) {
                  this.R = true;
                  this.n = arg1.comp_4798() - this.s.panel().x();
                  this.m = arg1.comp_4799() - this.s.panel().y();
               }

               return true;
            } else if (this.s.dock() != null && this.s.dock().contains(arg1.comp_4798(), arg1.comp_4799(), 0)) {
               return true;
            } else {
               if (this.N != WorkspaceSaveStatus.Type_d.NONE) {
                  this.XAsVoid(WorkspaceSaveStatus.Type_d.NONE);
               }

               if (this.s.canvasContains(arg1.comp_4798(), arg1.comp_4799())) {
                  HudRenderer.Type_p hudrenderer$type_p = HudBounds.lAsObject(
                     HudRenderer.NAsList(), arg0 -> true, HudRenderer.Type_p::bounds, arg1.comp_4798(), arg1.comp_4799()
                  );
                  if (arg1.method_74245() == 1) {
                     if (hudrenderer$type_p == null) {
                        this.XAsVoid(WorkspaceSaveStatus.Type_d.WIDGETS);
                     } else {
                        this.cAsVoid(hudrenderer$type_p.element());
                     }
                  } else if (arg1.method_74245() == 0) {
                     this.GAsVoid();
                     this.O.gAsOz().OAsBoolean(arg1.comp_4798(), arg1.comp_4799(), 0, this.field_22789, this.field_22790, HudRenderer.NAsList(), false);
                  }
               }

               if (!this.O.gAsOz().eAsBoolean()) {
                  this.QAsVoid();
               }

               return true;
            }
         }
      } else {
         return true;
      }
   }

   @Override
   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
         return true;
      } else if (!this.field_22787.method_1569()) {
         this.IAsVoid();
         return true;
      } else if (this.R && this.s.panel() != null) {
         this.M = Math.max(0, (int)Math.round(arg1.comp_4798() - this.n));
         this.I = Math.max(0, (int)Math.round(arg1.comp_4799() - this.m));
         this.qAsVoid();
         return true;
      } else {
         return this.O.gAsOz().eAsBoolean()
            ? this.O
               .gAsOz()
               .UAsBoolean(
                  arg1.comp_4798(),
                  arg1.comp_4799(),
                  arg1.method_74245(),
                  this.field_22789,
                  this.field_22790,
                  this.field_22787.method_74189(),
                  this.field_22787.method_74187()
               )
            : super.method_25403(arg1, arg2, arg4);
      }
   }

   @Override
   public boolean method_25406(class_11909 arg1) {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
         return true;
      } else {
         this.R = false;
         this.O.gAsOz().NAsBoolean(arg1.method_74245());
         super.method_25406(arg1);
         if (!this.SAsBoolean()) {
            this.QAsVoid();
         }

         return true;
      }
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
         return true;
      } else {
         for (GuiWidget guiwidget : this.Q) {
            if (guiwidget instanceof SettingWidget settingwidget && settingwidget.uAsBoolean(arg1, arg3)) {
               settingwidget.OAsVoid(arg7);
               return true;
            }
         }

         if (this.s.panelContains(arg1, arg3)) {
            this.sAsVoid();
            this.c = this.c - (int)Math.round(arg7 * 28.0);
            this.qAsVoid();
         }

         return true;
      }
   }

   @Override
   public boolean method_25400(class_11905 arg1) {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
         return true;
      } else {
         return super.method_25400(arg1);
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
      }

      int i = arg1.comp_4795();
      int j = (arg1.comp_4797() & 2) != 0 ? 1 : 0;
      int k = (arg1.comp_4797() & 1) != 0 ? 1 : 0;
      if (this.SAsBoolean()) {
         if (i == 258) {
            this.sAsVoid();
            return super.method_25404(arg1);
         } else {
            this.GAsVoid();
            boolean flag1 = super.method_25404(arg1);
            if (!this.SAsBoolean()) {
               this.QAsVoid();
            }

            return flag1;
         }
      } else if (i == 256) {
         for (GuiWidget guiwidget : this.y) {
            if (guiwidget instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
               settingwidget.BAsVoid();
               return true;
            }
         }

         if (this.N != WorkspaceSaveStatus.Type_d.NONE) {
            this.XAsVoid(WorkspaceSaveStatus.Type_d.NONE);
         } else {
            this.method_25419();
         }

         return true;
      } else if (i == 290) {
         this.sAsVoid();
         this.O.kAsVoid();
         this.N = WorkspaceSaveStatus.Type_d.NONE;
         this.R = false;
         this.P = !this.P;
         this.MAsVoid();
         return true;
      } else if (j == 0 || i != 90 && i != 89) {
         if (i == 87 && j == 0) {
            this.gAsVoid(WorkspaceSaveStatus.Type_d.WIDGETS);
            return true;
         } else {
            HudRenderer.Type_m hudrenderer$type_m = this.O.aAsLp_Type_m();
            if (i == 69 && j == 0 && hudrenderer$type_m != null) {
               this.cAsVoid(hudrenderer$type_m);
               return true;
            } else if (this.b == null && hudrenderer$type_m != null && !this.yAsBoolean(hudrenderer$type_m) && i >= 262 && i <= 265) {
               int l = k != 0 ? 10 : 1;
               this.O.dAsVoid(i == 262 ? l : (i == 263 ? -l : 0), i == 264 ? l : (i == 265 ? -l : 0), this.field_22789, this.field_22790);
               return true;
            } else if (this.b == null && (i == 261 || i == 259) && hudrenderer$type_m != null) {
               this.sAsVoid();
               this.O.WAsVoid(() -> hudrenderer$type_m.xAsVoid(true));
               return true;
            } else {
               this.GAsVoid();
               boolean flag = super.method_25404(arg1);
               if (!this.SAsBoolean()) {
                  this.QAsVoid();
               }

               return flag;
            }
         }
      } else {
         this.sAsVoid();
         if (i != 89 && k == 0) {
            this.O.xAsBoolean();
         } else {
            this.O.sAsBoolean();
         }

         return true;
      }
   }

   private void IAsVoid() {
      this.R = false;
      this.sAsVoid();
      this.O.kAsVoid();
   }

   public void method_25393() {
      if (this.O.KAsBoolean()) {
         this.JAsVoid();
         this.MAsVoid();
      }

      if (this.field_22787.field_1687 == this.g && this.field_22787.field_1724 != null) {
         boolean flag = this.field_22787.method_1569();
         if (!flag && this.w) {
            this.IAsVoid();
         }

         this.w = flag;
      } else {
         this.method_25419();
      }
   }

   public void method_25410(int arg1, int arg2) {
      if (this.O != null) {
         this.IAsVoid();
      }

      super.method_25410(arg1, arg2);
   }

   public void method_25419() {
      if (this.O != null) {
         this.sAsVoid();
         this.O.LAsVoid();
      }

      if (this.u) {
         this.PAsVoid();
      }

      if (this.O != null && this.O.jAsBoolean() || this.u) {
         NotificationHud.GAsW8().oAsVoid("HUD save failed", "Edits remain in memory. Reopen the editor to retry.", NotificationHud.Type_u.WARNING, 6000L);
      }

      this.field_22787.method_1507(this.field_22787.field_1687 == this.g ? this.D : null);
   }

   public void method_25432() {
      if (this.O != null) {
         this.sAsVoid();
         this.O.LAsVoid();
      }

      ClientLog.XAsVoid("HUD editor", "Released canvas input");
   }

   public void method_25420(class_332 arg1, int arg2, int arg3, float arg4) {
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      if (this.O != null && this.field_22787.field_1724 != null && this.field_22787.field_1687 != null) {
         if (this.O.KAsBoolean()) {
            this.JAsVoid();
            this.MAsVoid();
         }

         this.qAsVoid();
         if (GuiWorkspace.c.grid() && !this.h) {
            for (int i = 0; i < this.field_22789; i += 8) {
               GuiTextureDrawing.CAsVoid(arg1, i, 0, 1, this.field_22790, i % 40 == 0 ? 318767103 : 117440511);
            }

            for (int k1 = 0; k1 < this.field_22790; k1 += 8) {
               GuiTextureDrawing.CAsVoid(arg1, 0, k1, this.field_22789, 1, k1 % 40 == 0 ? 318767103 : 117440511);
            }
         }

         HudRenderer.MAsVoid(arg1, this.O.aAsLp_Type_m(), this.X, this.h);
         this.XAsVoid(arg1, arg2, arg3);
         this.uAsVoid();
         ClientPreferences clientpreferences = this.NAsBo().yAsN7();

         try (ShaderOverlayStyle.Type_e bd$type_e = ShaderOverlayStyle.jAsBd_Type_e(clientpreferences.M, clientpreferences.G, clientpreferences.b, clientpreferences.pAsBd_Type_p())) {
            arg1.method_71048();
            if (this.s.dock() != null) {
               dAsVoid(arg1, this.s.dock());

               for (HudEditorScreen.Type_o hudeditorscreen$type_o : this.Y) {
                  hudeditorscreen$type_o.render(arg1, arg2, arg3);
               }

               if (this.F.Y) {
                  this.F.render(arg1, arg2, arg3);
               }

               if (this.s.panel() == null && !this.O.gAsOz().eAsBoolean() && !this.F.Y) {
                  String s = this.O.aAsLp_Type_m() == null ? "HUD editor" : HudRenderer.XAsString(this.O.aAsLp_Type_m().a);
                  String s1 = this.O.aAsLp_Type_m() == null ? "Drag to move  /  Right-click to edit" : "Right-click to edit  /  Arrows to nudge";
                  int j = TextDrawing.jAsInt(s, TextDrawing.Type_s.MODULE);
                  int k = TextDrawing.jAsInt(s1, TextDrawing.Type_s.HELP);
                  int l = Math.min(this.field_22789 - 24, j + k + 28);
                  int i1 = (this.field_22789 - l) / 2;
                  int j1 = this.s.dock().y() - 28;
                  GuiDrawing.CAsVoid(arg1, i1, j1, l, 21, 8, ShaderOverlayStyle.MAsInt());
                  TextDrawing.NAsVoid(arg1, s, i1 + 9, j1 + 6, ShaderOverlayStyle.u, TextDrawing.Type_s.MODULE);
                  if (j + k + 28 <= l) {
                     TextDrawing.NAsVoid(arg1, s1, i1 + j + 19, j1 + 7, ShaderOverlayStyle.e, TextDrawing.Type_s.HELP);
                  }
               }
            }

            this.hAsVoid(arg1, arg2, arg3);

            for (GuiWidget guiwidget : this.y) {
               if (guiwidget instanceof SettingWidget settingwidget && settingwidget.yAsBoolean() && guiwidget.Y) {
                  settingwidget.oAsVoid(arg1, arg2, arg3);
               }
            }

            if (this.Q.stream().noneMatch(arg0 -> arg0 instanceof SettingWidget settingwidget1 && settingwidget1.yAsBoolean())) {
               for (HudEditorScreen.Type_o hudeditorscreen$type_o1 : this.Y) {
                  if (hudeditorscreen$type_o1.Y && (hudeditorscreen$type_o1.contains(arg2, arg3) || hudeditorscreen$type_o1.y && hudeditorscreen$type_o1.Q)) {
                     hudeditorscreen$type_o1.TAsVoid(arg1);
                  }
               }
            }
         }
      }
   }

   private static void dAsVoid(class_332 arg0, HudBounds.Type_p arg1) {
      GuiDrawing.uAsVoid(arg0, arg1.x(), arg1.y(), arg1.width(), arg1.height(), 10);
      GuiDrawing.OAsVoid(arg0, arg1.x(), arg1.y(), arg1.width(), arg1.height(), 10, ShaderOverlayStyle.MAsInt(), 0.75);
   }

   private void hAsVoid(class_332 arg1, int arg2, int arg3) {
      HudBounds.Type_p d7$type_p = this.s.panel();
      HudBounds.Type_p d7$type_px = this.s.body();
      if (d7$type_p != null) {
         if (!this.q) {
            this.K.aAsVoid(1.0);
         }

         try (AlphaScope qg = com.larpclient.AlphaScope.nAsQg(this.K.yAsDouble())) {
            dAsVoid(arg1, d7$type_p);
            String s = this.N == WorkspaceSaveStatus.Type_d.WIDGETS
               ? "Widgets"
               : (this.N == WorkspaceSaveStatus.Type_d.OPTIONS ? "Editor options" : HudRenderer.XAsString(this.O.aAsLp_Type_m().a));
            if (this.N == WorkspaceSaveStatus.Type_d.STYLE || this.N == WorkspaceSaveStatus.Type_d.POSITION) {
               GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(GuiIcons.XAsString(this.O.aAsLp_Type_m().a)), d7$type_p.x() + 13, d7$type_p.y() + 15, 13, ShaderOverlayStyle.e);
            }

            int i = d7$type_p.x() + (this.N != WorkspaceSaveStatus.Type_d.STYLE && this.N != WorkspaceSaveStatus.Type_d.POSITION ? 14 : 34);
            TextDrawing.NAsVoid(
               arg1, TextDrawing.HAsString(s, d7$type_p.x() + d7$type_p.width() - i - 42), i, d7$type_p.y() + 16, ShaderOverlayStyle.u, TextDrawing.Type_s.MODULE
            );

            for (HudEditorScreen.Type_o hudeditorscreen$type_o : this.C) {
               hudeditorscreen$type_o.render(arg1, arg2, arg3);
            }

            if (this.z != null) {
               this.z.render(arg1, arg2, arg3);
            }

            arg1.method_44379(d7$type_px.x(), d7$type_px.y(), d7$type_px.x() + d7$type_px.width(), d7$type_px.y() + d7$type_px.height());

            try {
               for (GuiWidget guiwidget : this.y) {
                  if (guiwidget.Y) {
                     guiwidget.render(arg1, d7$type_px.contains(arg2, arg3, 0) ? arg2 : -100, arg3);
                  }
               }

               if (this.N == WorkspaceSaveStatus.Type_d.WIDGETS && this.y.stream().noneMatch(this::rAsBoolean)) {
                  TextDrawing.NAsVoid(arg1, "No matching widgets", d7$type_px.x() + 6, d7$type_px.y() + 10, ShaderOverlayStyle.e, TextDrawing.Type_s.BODY);
               }
            } finally {
               arg1.method_44380();
            }

            GuiDrawing.aAsVoid(arg1, d7$type_p.x() + d7$type_p.width() - 5, d7$type_px.y(), d7$type_px.height(), this.W, this.c);
         }
      }
   }

   private void XAsVoid(class_332 arg1, int arg2, int arg3) {
      List<HudRenderer.Type_p> list = HudRenderer.NAsList();
      HudRenderer.Type_p hudrenderer$type_p = this.s.canvasContains(arg2, arg3)
         ? HudBounds.lAsObject(list, arg0 -> true, HudRenderer.Type_p::bounds, arg2, arg3)
         : null;
      if (hudrenderer$type_p != null && hudrenderer$type_p.element() != this.O.aAsLp_Type_m()) {
         hAsVoid(arg1, hudrenderer$type_p.bounds(), -2137614688);
      }

      HudRenderer.Type_m hudrenderer$type_m = this.O.aAsLp_Type_m();
      HudRenderer.qAsOptional(list, hudrenderer$type_m).ifPresent(var3x -> {
         hAsVoid(arg1, var3x, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.85));
         if (!this.yAsBoolean(hudrenderer$type_m)) {
            HudBounds.Type_p d7$type_p = HudBounds.XAsD7_Type_p(var3x, this.field_22789, this.field_22790);
            GuiDrawing.CAsVoid(arg1, d7$type_p.x() - 1, d7$type_p.y() - 1, d7$type_p.width() + 2, d7$type_p.height() + 2, 3, -1072096999);
            GuiDrawing.CAsVoid(arg1, d7$type_p.x() + 1, d7$type_p.y() + 1, d7$type_p.width() - 2, d7$type_p.height() - 2, 2, ShaderOverlayStyle.w);
         }

         if (this.O.gAsOz().eAsBoolean()) {
            String s = hudrenderer$type_m.PAsInt(this.field_22789) + ", " + hudrenderer$type_m.ZAsInt(this.field_22790);
            int k = TextDrawing.jAsInt(s, TextDrawing.Type_s.HELP) + 12;
            int l = HudBounds.LAsInt(var3x.x(), k, this.field_22789);
            int i1 = Math.max(2, var3x.y() - 20);
            GuiDrawing.CAsVoid(arg1, l, i1, k, 16, 5, -552003303);
            TextDrawing.NAsVoid(arg1, s, l + 6, i1 + 4, -1381654, TextDrawing.Type_s.HELP);
         }
      });
      if (this.O.gAsOz().eAsBoolean()) {
         int i = this.O.gAsOz().JAsInt();
         int j = this.O.gAsOz().fAsInt();
         if (i >= 0) {
            GuiTextureDrawing.CAsVoid(arg1, Math.min(this.field_22789 - 1, i), 0, 1, this.field_22790, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.45));
         }

         if (j >= 0) {
            GuiTextureDrawing.CAsVoid(arg1, 0, Math.min(this.field_22790 - 1, j), this.field_22789, 1, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.45));
         }
      }
   }

   private static void hAsVoid(class_332 arg0, HudBounds.Type_p arg1, int arg2) {
      GuiTextureDrawing.pAsVoid(arg0, arg1.x() - 1, arg1.y() - 1, arg1.width() + 2, arg1.height() + 2, arg2);
   }

   private final class Type_o extends GuiWidget {
      final String R;
      final String L;
      final Runnable r;
      final BooleanSupplier l;
      final SmoothValue J = new SmoothValue(0.0);
      boolean f;
      boolean P;
      boolean X;

      Type_o(String arg2, String arg3, Runnable arg4, BooleanSupplier arg5) {
         this.R = arg2;
         this.L = arg3;
         this.r = arg4;
         this.l = arg5;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         if (this.Y) {
            boolean flag = this.l.getAsBoolean();
            int i = this.contains(arg2, arg3) || this.y && this.Q ? 1 : 0;
            if (!HudEditorScreen.this.q) {
               this.J.aAsVoid(i != 0 ? 1.0 : 0.0);
            }

            double d0 = this.J.bAsDouble(i != 0 ? 1.0 : 0.0, 160);
            int j = this.X ? ShaderOverlayStyle.m : (this.B ? ShaderOverlayStyle.u : ShaderOverlayStyle.W);
            if (this.X || flag || d0 > 0.001) {
               GuiDrawing.CAsVoid(arg1, this.k, this.x, this.V, this.F, 7, this.X ? ColorMath.xAsInt(ShaderOverlayStyle.u, ShaderOverlayStyle.e, d0 * 0.12) : ColorMath.xAsInt(ShaderOverlayStyle.m, ShaderOverlayStyle.y, flag ? 1.0 : d0));
            }

            byte b0 = 13;
            int k = this.f ? 0 : TextDrawing.UAsInt(this.R);
            int l = k + (this.L.isEmpty() ? 0 : b0 + (k == 0 ? 0 : 6));
            int i1 = this.k + Math.max(5, (this.V - l) / 2);
            if (!this.L.isEmpty()) {
               arg1.method_51448().pushMatrix();

               try {
                  if (this.P) {
                     arg1.method_51448().translate(i1 * 2 + b0, 0.0F);
                     arg1.method_51448().scale(-1.0F, 1.0F);
                  }

                  GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(this.L), this.f ? this.k + (this.V - b0) / 2 : i1, this.x + (this.F - b0) / 2, b0, j);
               } finally {
                  arg1.method_51448().popMatrix();
               }
            }

            if (!this.f) {
               TextDrawing.UAsVoid(
                  arg1,
                  TextDrawing.HAsString(this.R, this.V - (this.L.isEmpty() ? 12 : 27)),
                  i1 + (this.L.isEmpty() ? 0 : b0 + 6),
                  this.x + (this.F - 9) / 2,
                  j
               );
            }

            if (this.y && this.Q) {
               GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, 7);
            }
         }
      }

      void TAsVoid(class_332 arg1) {
         if (this.f) {
            int i = TextDrawing.jAsInt(this.R, TextDrawing.Type_s.HELP) + 16;
            int j = HudBounds.LAsInt(this.k + (this.V - i) / 2, i, HudEditorScreen.this.field_22789);
            int k = Math.max(0, this.x - 27);
            GuiDrawing.CAsVoid(arg1, j, k, i, 20, 6, ShaderOverlayStyle.V);
            TextDrawing.NAsVoid(arg1, this.R, j + 8, k + 6, ShaderOverlayStyle.u, TextDrawing.Type_s.HELP);
         }
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (arg5 == 0 && this.contains(arg1, arg3)) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            this.r.run();
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean key(int arg1) {
         if (!this.B || arg1 != 257 && arg1 != 32) {
            return false;
         } else {
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            this.r.run();
            return true;
         }
      }
   }

   private final class Type_p extends GuiWidget {
      final HudRenderer.Type_m T;
      private final SmoothValue f = new SmoothValue(0.0);
      private final SmoothValue E = new SmoothValue(0.0);

      Type_p(HudRenderer.Type_m arg2) {
         this.T = arg2;
         this.F = 36;
         this.E.aAsVoid(HudRenderer.HAsBoolean(arg2) ? 1.0 : 0.0);
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         boolean flag = HudRenderer.HAsBoolean(this.T);
         int i = HudEditorScreen.this.O.aAsLp_Type_m() == this.T ? 1 : 0;
         if (!HudEditorScreen.this.q) {
            this.f.aAsVoid(this.contains(arg2, arg3) ? 1.0 : 0.0);
            this.E.aAsVoid(flag ? 1.0 : 0.0);
         }

         double d0 = this.f.bAsDouble(!this.contains(arg2, arg3) && !this.y ? 0.0 : 1.0, 160);
         if (i != 0 || d0 > 0.001) {
            GuiDrawing.CAsVoid(arg1, this.k, this.x, this.V, this.F, 7, ColorMath.xAsInt(ShaderOverlayStyle.m, ShaderOverlayStyle.y, i != 0 ? 0.8 : d0 * 0.65));
         }

         GuiDrawing.CAsVoid(arg1, this.k + 4, this.x + 6, 24, 24, 6, ShaderOverlayStyle._Z);
         GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier(GuiIcons.XAsString(this.T.a)), this.k + 10, this.x + 12, 12, flag ? ShaderOverlayStyle.u : ShaderOverlayStyle.e);
         TextDrawing.NAsVoid(
            arg1, TextDrawing.HAsString(HudRenderer.XAsString(this.T.a), this.V - 74), this.k + 36, this.x + 7, ShaderOverlayStyle.u, TextDrawing.Type_s.MODULE
         );
         TextDrawing.NAsVoid(arg1, flag ? "Visible" : "Hidden", this.k + 36, this.x + 21, ShaderOverlayStyle.e, TextDrawing.Type_s.HELP);
         GuiDrawing.uAsVoid(arg1, this.k + this.V - 30, this.x + 12, this.E.bAsDouble(flag ? 1.0 : 0.0, 180));
         if (this.y && this.Q) {
            GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, 7);
         }
      }

      private void LAsVoid() {
         HudEditorScreen.this.O.WAsVoid(() -> {
            HudRenderer.IAsVoid(this.T, !HudRenderer.HAsBoolean(this.T));
            HudEditorScreen.this.O.VAsVoid();
         });
         GuiSounds.rAsVoid(HudRenderer.HAsBoolean(this.T) ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (arg5 == 1) {
            HudEditorScreen.this.cAsVoid(this.T);
            return true;
         } else if (arg5 != 0) {
            return false;
         } else {
            if (arg1 >= this.k + this.V - 38) {
               this.LAsVoid();
            } else {
               HudEditorScreen.this.TAsVoid(this.T);
            }

            return true;
         }
      }

      @Override
      public boolean key(int arg1) {
         if (arg1 == 32) {
            this.LAsVoid();
            return true;
         } else if (arg1 == 257) {
            HudEditorScreen.this.TAsVoid(this.T);
            return true;
         } else {
            return false;
         }
      }
   }
}
