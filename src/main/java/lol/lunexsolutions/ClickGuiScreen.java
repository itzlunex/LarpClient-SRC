package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.WorldMenu;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_10799;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public final class ClickGuiScreen extends GuiPanel {
   private final class_437 n;
   private final List<ActionButton> D = new ArrayList<>();
   private final List<ActionButton> k = new ArrayList<>();
   private final Map<ActionButton, Module> X = new IdentityHashMap<>();
   private final Map<ActionButton, FavoriteModuleWidget> W = new IdentityHashMap<>();
   private boolean q;
   private boolean O;
   private long H;
   private final ModuleSettingsPanel P = new ModuleSettingsPanel();
   private final InterfaceSettingsPanel r = new InterfaceSettingsPanel();
   private ProfileSettingsPanel R;
   private SettingsPanel B;
   private Xm F;
   private y h;
   private GuiCategory V;
   private Module z;
   private String E = "Modules";
   private String d = "";
   private String f = "";
   private boolean m;
   private boolean a;
   private boolean w;
   private static ClickGuiScreen Y;
   private Object p;
   private ColoredGeometryPipeline L;
   private int U;
   private int x;
   private double K;
   private double v = 1.0;
   private boolean T;
   private boolean J;
   private boolean e;
   private final W2 C = new W2(0.0);
   private final W2 N = new W2(1.0);
   private TextInputWidget l;
   private ActionButton A;
   private ActionButton I;
   private ActionButton u;
   private ActionButton S;
   private final AccountSkinPreview i = new AccountSkinPreview();
   private static final DiscordAvatarRenderer j = new DiscordAvatarRenderer();
   private final W2 g = new W2(0.0);
   private final W2 y = new W2(0.0);
   private final W2 Z = new W2(0.0);
   private final W2 G = new W2(0.0);
   private boolean M;
   private AnimationStateTracker s;
   private final Matrix3x2f o = new Matrix3x2f();

   public ClickGuiScreen() {
      this(null);
   }

   public ClickGuiScreen(class_437 arg1) {
      super("lunex client");
      this.n = arg1;
      this.V = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().H ? GuiCategory.FAVORITES : GuiCategory.hAsAk(GuiWorkspace.I);
   }

   public void IAsVoid() {
      this.s = new AnimationStateTracker();
   }

   public static ClickGuiScreen cAsPn(class_437 arg0, String arg1, boolean arg2) {
      ClickGuiScreen clickguiscreen = new ClickGuiScreen(arg0);
      clickguiscreen.T = true;
      clickguiscreen.E = "Configs";
      clickguiscreen.R = new ProfileSettingsPanel(clickguiscreen);
      if (arg1 != null) {
         clickguiscreen.R.wI.S = arg1;
      }

      clickguiscreen.R.wf = arg2;
      return clickguiscreen;
   }

   public static ClickGuiScreen RAsPn(class_437 arg0) {
      ClickGuiScreen clickguiscreen = cAsPn(arg0, null, false);
      clickguiscreen.m = true;
      return clickguiscreen;
   }

   public static ClickGuiScreen uAsPn(class_437 arg0, String arg1) {
      ClickGuiScreen clickguiscreen = new ClickGuiScreen(arg0);
      clickguiscreen.T = true;
      clickguiscreen.E = "Settings";
      clickguiscreen.r.Obf_863015af(arg1);
      return clickguiscreen;
   }

   public static ClickGuiScreen HAsPn(class_437 arg0, HudRenderer.Type_m arg1) {
      ClickGuiScreen clickguiscreen = uAsPn(arg0, "HUD");
      clickguiscreen.r.EAsVoid(arg1);
      return clickguiscreen;
   }

   class_310 mAsMinecraftClient() {
      return this.field_22787;
   }

   boolean cAsBoolean(ProfileSettingsPanel arg1) {
      return this.B == arg1;
   }

   public void method_25419() {
      if (!this.J) {
         if (this.B != null) {
            this.B.suspend();
         }

         this.P.fAsVoid();
         GuiSounds.rAsVoid(GuiSounds.Type_o.CLOSE);
         this.J = true;
         this.g.bAsDouble(0.0, this.UAsInt());
         if (!WorldMenu.QAsBoolean(this)) {
            this.p = this.field_22787.field_1687;
            Y = this;
            this.L = this.CAsQ1();
            if (this.n instanceof ClientTitleScreen && !LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().l) {
               ClientLog.GenericVoidOps("GUI", "Custom main menu disabled; returning to the vanilla title screen");
               this.field_22787.method_1507(new class_442());
            } else {
               this.field_22787.method_1507(this.n);
            }
         }
      }
   }

   private int UAsInt() {
      return LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().n;
   }

   private ColoredGeometryPipeline CAsQ1() {
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      String s = clientpreferences.V;
      if (!s.equals("Reverse") && clientpreferences.Z) {
         ArrayList arraylist = new ArrayList();
         float f = this.o.m00();
         Vector2f vector2f = this.o.transformPosition(this.F.left(), this.F.top(), new Vector2f());
         arraylist.add(new ColoredGeometryPipeline.Type_i(vector2f.x, vector2f.y, this.F.width() * f, this.F.height() * f, AutoCloseableResource.q * f));
         if (this.z != null && this.B == null && this.F.detachedInspector() && this.jAsDouble() > 0.5) {
            Xm Xm = this.F.moduleInspector(this.K);
            Vector2f vector2f1 = this.o.transformPosition(Xm.inspectorX(), Xm.top(), new Vector2f());
            arraylist.add(new ColoredGeometryPipeline.Type_i(vector2f1.x, vector2f1.y, (Xm.right() - Xm.inspectorX()) * f, Xm.height() * f, AutoCloseableResource.q * f));
         }

         return ColoredGeometryPipeline.YAsQ1(s, arraylist, this.UAsInt());
      } else {
         return null;
      }
   }

   public static boolean MAsBoolean() {
      return Y != null;
   }

   public static void kAsVoid(class_332 arg0, float arg1) {
      ClickGuiScreen clickguiscreen = Y;
      if (clickguiscreen != null) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         ColoredGeometryPipeline coloredgeometrypipeline = clickguiscreen.L;
         if (class_310.field_1755 == clickguiscreen.n
            && class_310.field_1687 == clickguiscreen.p
            && class_310.method_18506() == null
            && clickguiscreen.field_22789 == arg0.method_51421()
            && clickguiscreen.field_22790 == arg0.method_51443()
            && clickguiscreen.h.equals(uAsY(class_310))
            && (coloredgeometrypipeline == null ? !(clickguiscreen.g.yAsDouble() <= 0.0) : !coloredgeometrypipeline.fAsBoolean())) {
            try {
               arg0.method_71048();
               if (coloredgeometrypipeline != null) {
                  ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();

                  try (AutoCloseableResource.Type_e AutoCloseableResource$type_e = AutoCloseableResource.VAsBd_Type_e(clientpreferences.M, clientpreferences.G, clientpreferences.b)) {
                     Obf_863015af(arg0, arg0.method_51421(), arg0.method_51443(), 1.0 - coloredgeometrypipeline.BowChargeMath(), clientpreferences);
                  }

                  coloredgeometrypipeline.kAsVoid(arg0);
               } else {
                  clickguiscreen.method_25394(arg0, -10000, -10000, arg1);
               }
            } catch (RuntimeException runtimeexception) {
               QAsVoid();
               ClientLog.lAsVoid("GUI", "Window exit rendering failed; input remains released", runtimeexception);
            }
         } else {
            if (coloredgeometrypipeline != null) {
               ClientLog.XVoidOps(
                  "GUI", "Close effect {}", coloredgeometrypipeline.fAsBoolean() ? "finished" : "stopped by a screen, world or window size change"
               );
            }

            QAsVoid();
         }
      }
   }

   private static void QAsVoid() {
      if (Y != null && Y.L != null) {
         Y.L = null;
         ColoredGeometryPipeline.IAsVoid();
      }

      Y = null;
   }

   private static y uAsY(class_310 arg0) {
      return lol.lunexsolutions.PetVertexBuffer.paired(arg0.method_22683(), LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().JD);
   }

   protected void method_25426() {
      this.h = uAsY(this.field_22787);
      this.o.set(this.h.transform());
      QAsVoid();
      if (!this.T) {
         GuiWorkspace.Type_e guiworkspace$type_e = GuiWorkspace.y;
         this.E = guiworkspace$type_e.page();
         this.d = guiworkspace$type_e.query();
         this.U = guiworkspace$type_e.moduleScroll();
         this.z = LunexSolutions.CAsLunexSolutions().mAsF().TAsModule(guiworkspace$type_e.module());
         this.z = ModuleNk.YAsModule(this.z, LunexSolutions.CAsLunexSolutions().mAsF().NAsList(), LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7());
         if (this.z == null && !guiworkspace$type_e.module().isEmpty()) {
            ClientLog.GenericVoidOps("GUI", "Restored unavailable module {} with no selection", guiworkspace$type_e.module());
         }

         if (this.z != null && this.d.isBlank() && this.V != GuiCategory.FAVORITES) {
            this.V = GuiCategory.SAsAk(this.z);
         }

         this.T = true;
      }

      this.F = this.E.equals("Modules")
         ? Xm.calculateModules(this.h.width(), this.h.height(), this.z == null ? 0.0 : 1.0)
         : Xm.calculate(this.h.width(), this.h.height());
      this.J = false;
      this.g.aAsVoid(this.s == null ? 0.0 : 1.0);
      this.g.bAsDouble(1.0, this.UAsInt());
      if (!this.a) {
         this.a = true;
         GuiSounds.rAsVoid(GuiSounds.Type_o.OPEN);
      }

      this.e = false;
      this.y.aAsVoid(this.z == null ? 0.0 : 1.0);
      this.C.aAsVoid(this.U);
      this.ChunkRegionHelper();
      this.C.aAsVoid(this.U);
      if (this.z != null) {
         int i = this.P.P == null ? GuiWorkspace.y.settingScroll() : this.P.s;
         this.P.AAsVoid(this, this.F);
         this.P.iAsVoid(this.z);
         this.P.s = i;
         this.y.aAsVoid(1.0);
      }

      this.sAsVoid();
      ClientLog.XVoidOps(
         "GUI",
         "ClickGUI opened, native {}x{} AtEStateHelper GUI scale {}, workspace {}x{} / factor {} / {}",
         this.field_22789,
         this.field_22790,
         this.field_22787.method_22683().method_4495(),
         this.h.width(),
         this.h.height(),
         this.h.scale(),
         this.E
      );
   }

   private void sAsVoid() {
      String sx = this.E;

      this.B = (SettingsPanel)(switch (sx) {
         case "Configs" -> {
            if (this.R == null) {
               this.R = new ProfileSettingsPanel(this);
            }

            yield this.R;
         }
         case "Settings" -> this.r;
         default -> null;
      });
      if (this.B != null) {
         this.B.AAsVoid(this, this.F);
      }

      if (this.m && this.B == this.R) {
         this.m = false;
         this.R.EAsVoid("Discover");
      }
   }

   private void fAsVoid(String arg1) {
      if (!this.E.equals(arg1)) {
         GuiSounds.rAsVoid(GuiSounds.Type_o.CATEGORY);
      }

      if (this.e) {
         this.z = null;
         this.e = false;
         this.y.aAsVoid(0.0);
      }

      if (this.B != null) {
         this.B.suspend();
      }

      this.P.suspend();
      this.E = arg1;
      this.ChunkRegionHelper();
      this.sAsVoid();
      if (this.B == null && this.z != null) {
         this.P.AAsVoid(this, this.F);
         this.P.iAsVoid(this.z);
      }

      this.HAsVoid();
      ClientLog.XVoidOps("GUI", "Destination switched to {}", arg1);
   }

   void LAsVoid() {
      this.r.Obf_863015af("HUD");
      this.r.EAsVoid(null);
      this.r.s = 0;
      this.fAsVoid("Settings");
   }

   void eAsVoid() {
      if (this.field_22787.field_1724 != null && this.field_22787.field_1687 != null) {
         this.HAsVoid();
         this.field_22787.method_1507(new HudEditorScreen(this));
      } else {
         this.f = "Join a world to edit the HUD.";
      }
   }

   void lAsVoid() {
      if (this.z != null && !this.e) {
         GuiSounds.rAsVoid(GuiSounds.Type_o.SETTINGS_CLOSE);
         this.e = true;
         this.P.fAsVoid();
         this.y.bAsDouble(0.0, 270);
      }
   }

   private void NAsVoid() {
      if (this.e && this.y.yAsDouble() == 0.0) {
         this.z = null;
         this.e = false;
         this.P.suspend();
      }
   }

   private void kAsVoid(GuiCategory arg1) {
      boolean flag = arg1.LAsBoolean(this.V, () -> {
         if (this.E.equals("Modules")) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.CATEGORY);
         }

         this.N.PAsVoid(220);
         ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
         if (clientpreferences.H != (arg1 == GuiCategory.FAVORITES)) {
            clientpreferences.H = arg1 == GuiCategory.FAVORITES;
            this.O = true;
            this.qAsBoolean();
         }

         this.V = arg1;
         this.U = 0;
         this.C.aAsVoid(0.0);
         this.z = null;
         this.e = false;
         this.d = "";
         this.fAsVoid("Modules");
      });
      if (!flag && !this.E.equals("Modules")) {
         this.fAsVoid("Modules");
      }
   }

   private void ChunkRegionHelper() {
      this.yAsVoid();
      this.D.clear();
      this.k.clear();
      this.X.clear();
      this.W.clear();

      for (GuiCategory guicategory : GuiCategory.values()) {
         ActionButton actionbutton = new ActionButton(guicategory.J, () -> this.kAsVoid(guicategory));
         actionbutton.a = null;
         actionbutton.q = guicategory.n;
         actionbutton.e = true;
         actionbutton.W = true;
         this.D.add(actionbutton);
         this.Q.add(actionbutton);
      }

      for (String s : new String[]{"Editor", "Configs", "Settings"}) {
         ActionButton actionbutton1 = new ActionButton(s, () -> {
            if (s.equals("Editor")) {
               this.eAsVoid();
            } else {
               this.fAsVoid(s);
            }
         });
         actionbutton1.a = null;
         actionbutton1.q = s.equals("Editor") ? "panels-top-left" : (s.equals("Configs") ? "folder" : "settings");
         actionbutton1.e = true;
         actionbutton1.W = true;
         this.D.add(actionbutton1);
         this.Q.add(actionbutton1);
      }

      this.S = new ActionButton("Account", () -> {
         this.r.Obf_863015af("Account");
         this.fAsVoid("Settings");
      });
      this.Q.add(this.S);
      this.I = new ActionButton("Israel mode", this::UAsVoid);
      this.I.e = true;
      this.Q.add(this.I);
      this.u = new ActionButton("lunex Preset", this::GenericVoidOps);
      this.u.e = true;
      this.Q.add(this.u);
      this.l = new TextInputWidget("Search modules...", arg1 -> {
         this.d = arg1;
         this.U = 0;
         this.C.aAsVoid(0.0);
         this.PAsVoid();
      }, 256);
      this.l
         .AAsQq(arg0 -> SkyShaderSettings.EAsList(ModuleNk.sAsList(LunexSolutions.CAsLunexSolutions().mAsF().NAsList(), LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7()), arg0));
      this.l.W = this.d;
      this.l.b = "search";
      this.Q.add(this.l);
      this.A = new ActionButton("", this::lAsVoid);
      this.A.q = "x";
      this.A.e = true;
      this.Q.add(this.A);
      this.A.a = null;
      this.PAsVoid();
   }

   private void PAsVoid() {
      this.q = false;
      int i = -1;
      int j = this.b != null && this.b.Q ? 1 : 0;
      byte AuraEffectDispatcher = 0;
      Module module = null;

      for (int k = 0; k < this.k.size(); k++) {
         if (this.b == this.k.get(k) || this.b == this.W.get(this.k.get(k))) {
            i = k;
            module = this.X.get(this.k.get(k));
            AuraEffectDispatcher = (byte)(this.b == this.W.get(this.k.get(k)) ? 1 : 0);
         }
      }

      if (this.k.contains(this.b) || this.W.containsValue(this.b)) {
         this.b.hAsVoid();
         this.b = null;
      }

      this.Q.removeAll(this.k);
      this.Q.removeAll(this.W.values());
      this.k.clear();
      this.X.clear();
      this.W.clear();
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();

      for (Module module1 : this.V.nAsList(LunexSolutions.CAsLunexSolutions().mAsF().NAsList(), this.d, clientpreferences)) {
         ActionButton actionbutton = new ActionButton(module1.getDisplayName(), () -> {
            int l = this.z == null ? 1 : 0;
            int i1 = this.z != module1 ? 1 : 0;
            if (i1 != 0) {
               GuiSounds.rAsVoid(GuiSounds.Type_o.SETTINGS_OPEN);
            }

            this.e = false;
            this.z = module1;
            if (l != 0) {
               this.P.AAsVoid(this, this.F.moduleInspector(this.K));
            }

            if (i1 != 0) {
               this.P.iAsVoid(module1);
            }

            this.y.bAsDouble(1.0, 270);
            this.qAsVoid();
         });
         actionbutton.a = null;
         actionbutton.r = actionbutton.t = true;
         actionbutton.z = () -> {
            module1.toggle();
            GuiSounds.rAsVoid(module1.isEnabled() ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
         };
         actionbutton.g = module1.isEnabled();
         this.k.add(actionbutton);
         this.X.put(actionbutton, module1);
         FavoriteModuleWidget favoritemodulewidget = new FavoriteModuleWidget(() -> clientpreferences.yAsBoolean(module1.getName()), () -> {
            clientpreferences.sAsVoid(module1.getName(), !clientpreferences.yAsBoolean(module1.getName()));
            this.O = true;
            this.qAsBoolean();
            this.q = true;
            this.H = System.nanoTime() + 160000000L;
         });
         this.W.put(actionbutton, favoritemodulewidget);
         this.Q.add(favoritemodulewidget);
         this.Q.add(actionbutton);
      }

      this.qAsVoid();
      if (i >= 0 && j != 0 && !this.k.isEmpty()) {
         ActionButton actionbutton1 = this.k.get(Math.min(i, this.k.size() - 1));

         for (ActionButton actionbutton2 : this.k) {
            if (this.X.get(actionbutton2) == module) {
               actionbutton1 = actionbutton2;
               break;
            }
         }

         this.b = (GuiWidget)(AuraEffectDispatcher != 0 ? this.W.get(actionbutton1) : actionbutton1);
         this.b.y = this.b.Q = true;
         this.focusChanged(this.b);
      } else if (i >= 0 && j != 0) {
         this.b = this.l;
         this.b.y = this.b.Q = true;
      }
   }

   private boolean qAsBoolean() {
      LunexSolutions.CAsLunexSolutions().fAsBo().NAsVoid();
      this.O = false;
      return true;
   }

   private void UAsVoid() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      ProfileManager profilemanager = lunexsolutions.fAsBo();
      AppearanceRestoreJournal appearancerestorejournal = profilemanager.yAsN7().v;
      boolean flag = profilemanager.GAsBoolean(!appearancerestorejournal.uAsBoolean(), lunexsolutions.mAsF().NAsList());
      if (!flag) {
         this.f = "Israel mode could not be changed. Click to retry; see the client log.";
         ClientLog.oAsVoid("GUI", "Israel mode toggle failed; local restore state retained for recovery");
      } else if (this.f.startsWith("Israel mode")) {
         this.f = "";
      }

      if (this.z != null && this.B == null) {
         this.P.RAsVoid();
      }
   }

   private void GenericVoidOps() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      ProfileManager profilemanager = lunexsolutions.fAsBo();
      if (!profilemanager.CAsBoolean(!profilemanager.yAsN7().E.RAsBoolean(), lunexsolutions.mAsF().NAsList())) {
         this.f = "lunex Preset could not be changed. Click to retry; see the client log.";
         ClientLog.oAsVoid("GUI", "lunex Preset toggle failed; local restore state retained for recovery");
      } else if (this.f.startsWith("lunex Preset")) {
         this.f = "";
      }

      if (this.z != null && this.B == null) {
         this.P.RAsVoid();
      }
   }

   private Vector2f XAsVector2f(double arg1, double arg3) {
      return new Matrix3x2f(this.o).invert().transformPosition((float)arg1, (float)arg3, new Vector2f());
   }

   private class_11909 WAsClick(class_11909 arg1) {
      Vector2f vector2f = this.XAsVector2f(arg1.comp_4798(), arg1.comp_4799());
      return new class_11909(vector2f.x, vector2f.y, arg1.comp_4800());
   }

   private SettingsPanel CAsP2() {
      return (SettingsPanel)(this.B != null ? this.B : (this.z != null ? this.P : null));
   }

   private boolean lAsBoolean() {
      return this.B == null && this.z != null && !this.e && !this.F.columns();
   }

   private int tAsInt() {
      return this.F.moduleListRight(this.K);
   }

   private double jAsDouble() {
      return this.F.detachedInspector() ? Math.clamp(this.K * 2.0 - 1.0, 0.0, 1.0) : this.K;
   }

   private int ZAsInt() {
      return this.F.detachedInspector() ? this.F.top() : this.F.bodyTop();
   }

   private int kAsInt() {
      return this.F.detachedInspector() ? this.F.top() + this.F.height() : this.F.bottom();
   }

   private void qAsVoid() {
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      if (!this.w) {
         y y = uAsY(this.field_22787);
         if (!y.equals(this.h)) {
            this.h = y;
            ClientLog.XVoidOps(
               "GUI",
               "ClickGUI size {}%: workspace {}x{} / factor {}",
               Math.round(clientpreferences.JD * 100.0),
               this.h.width(),
               this.h.height(),
               this.h.scale()
            );
         }
      }

      double d0 = this.g.bAsDouble(this.J ? 0.0 : 1.0, clientpreferences.n);
      this.K = this.y.bAsDouble(this.E.equals("Modules") && this.z != null && !this.e ? 1.0 : 0.0, 270);
      this.F = (this.E.equals("Modules") ? Xm.calculateModules(this.h.width(), this.h.height(), this.K) : Xm.calculate(this.h.width(), this.h.height()))
         .offset(0, clientpreferences.A.equals("Slide") ? (int)Math.round((1.0 - d0) * 8.0) : 0);
      int i = this.F.navigationPitch(this.D.size());
      this.x = Math.clamp((long)this.x, 0, this.F.navigationScrollLimit(this.D.size()));
      int j = this.F.navigationTop() - this.x;

      for (int k = 0; k < this.D.size(); k++) {
         if (k == GuiCategory.values().length) {
            j += this.F.navigationGap();
         }

         ActionButton actionbutton = this.D.get(k);
         actionbutton.bounds(this.F.left() + 4, j, this.F.navigationRight() - this.F.left() - 4);
         actionbutton.H = 1.0;
         actionbutton.F = i - 1;
         j += i;
         actionbutton.i = this.E.equals("Modules") ? actionbutton.X.equals(this.V.J) : actionbutton.X.equals(this.E);
      }

      this.S.bounds(this.F.left() + 4, this.F.accountY(), this.F.navigationRight() - this.F.left() - 4);
      this.S.F = 30;
      this.I.bounds(this.F.presetLeft(), this.F.themeSwitchY(), this.F.presetWidth());
      this.I.F = this.F.themeSwitchHeight();
      this.I.g = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().v.uAsBoolean();
      this.u.bounds(this.F.presetLeft(), this.F.themeSwitchY(), this.F.presetWidth());
      this.u.F = this.F.themeSwitchHeight();
      this.u.g = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().E.RAsBoolean();
      this.l.Y = this.E.equals("Modules");
      this.l.bounds(this.F.contentX(), this.F.top() + 12, this.F.right() - this.F.contentX());
      this.l.F = 26;
      this.v = this.N.yAsDouble();
      int l = Math.max(1, this.F.bottom() - this.F.bodyTop());
      this.U = Math.clamp((long)this.U, 0, Math.max(0, this.F.moduleContentHeight(this.k.size()) - l));
      j = this.F.bodyTop() - (int)Math.round(this.C.bAsDouble(this.U, 150));

      for (int i1 = 0; i1 < this.k.size(); i1++) {
         ActionButton actionbutton1 = this.k.get(i1);
         actionbutton1.Y = this.E.equals("Modules") && !this.lAsBoolean();
         actionbutton1.bounds(this.F.moduleCardX(i1, this.v), j + i1 / this.F.moduleGridColumns() * 38, this.F.moduleCardWidth());
         actionbutton1.F = 34;
         this.W.get(actionbutton1).cAsVoid(actionbutton1);
      }

      this.A.Y = this.E.equals("Modules") && this.z != null;
      Xm Xm = this.F.moduleInspector(this.K);
      this.A.bounds(Xm.right() - 30, Xm.bodyTop() + 1, 22);
      this.A.F = 22;
      if (this.B != null) {
         this.B.hAsVoid(this.F);
      } else if (this.z != null) {
         Xm xmx = this.F.moduleInspector(this.K);
         this.P.uAsVoid(xmx, this.F.moduleInspectorClipLeft(this.K), xmx.right());
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      long i = Obf_258fd3b6.RAsLong();
      this.NAsVoid();
      this.qAsVoid();
      double d0 = this.g.yAsDouble();
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      boolean flag = WorldMenu.IAsBoolean(this);
      BloomQuality.iAsVoid(clientpreferences.o);
      if (!flag && this.field_22787.field_1687 != null && clientpreferences.s.equals("Everywhere")) {
         BloomQuality.nAsVoid();
      }

      if (!flag) {
         Obf_863015af(arg1, this.field_22789, this.field_22790, d0, clientpreferences);
      }

      this.o.set(this.h.transform()).mul(Xb.mAsMatrix3x2f(clientpreferences.A, d0, this.F.left() + this.F.width() / 2.0, this.F.top() + this.F.height() / 2.0));
      if (this.s != null) {
         Aq.Type_x Aq$type_x = this.J
            ? this.s.AAsAq_Type_x()
            : this.s.XAsAq_Type_x(System.nanoTime(), this.field_22787.method_18506() == null && this.field_22787.method_1569(), lol.lunexsolutions.PetTrailRenderer.CAsBoolean());
         this.o
            .set(this.h.transform())
            .mul(Aq$type_x.matrix(this.h.width() / 2.0, this.h.height() / 2.0))
            .mul(Xb.mAsMatrix3x2f(clientpreferences.A, d0, this.F.left() + this.F.width() / 2.0, this.F.top() + this.F.height() / 2.0));
      }

      Vector2f vector2f = this.XAsVector2f(arg2, arg3);
      arg2 = Math.round(vector2f.x);
      arg3 = Math.round(vector2f.y);
      arg1.method_51448().pushMatrix();
      arg1.method_51448().mul(this.o);

      try (
         AutoCloseableResource.Type_e AutoCloseableResource$type_e = AutoCloseableResource.jAsBd_Type_e(clientpreferences.M, flag ? 1.0 : clientpreferences.G, clientpreferences.b, clientpreferences.pAsBd_Type_p());
         TextDrawing.Type_l textdrawing$type_l = TextDrawing.XAsV_Type_l();
         AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(Xb.NAsDouble(clientpreferences.A, d0));
      ) {
         if (!flag && AutoCloseableResource.yAsBd_Type_p().accentGlow()) {
            GuiDrawing.fAsVoid(arg1, this.F.left(), this.F.top(), this.F.width(), this.F.height());
         }

         GuiDrawing.JDoubleOps(arg1, this.F.left(), this.F.top(), this.F.width(), this.F.height());
         GuiDrawing.DAsVoid(arg1, this.F.sunkenX(), this.F.sunkenY(), this.F.sunkenWidth(), this.F.sunkenHeight());
         this.gAsVoid(arg1, this.CAsP2() != null && this.CAsP2().TAsBoolean() ? -1 : arg2, arg3);
         GuiDrawing.PlayerActionHandler(arg1, this.F.left(), this.F.top(), this.F.width(), this.F.height());
         this.I.render(arg1, this.CAsP2() != null && this.CAsP2().TAsBoolean() ? -1 : arg2, arg3);
         this.u.render(arg1, this.CAsP2() != null && this.CAsP2().TAsBoolean() ? -1 : arg2, arg3);
         if (this.B != null) {
            this.B.method_25394(arg1, arg2, arg3, arg4);
         } else {
            this.l.render(arg1, arg2, arg3);
            arg1.method_44379(this.F.contentX(), this.F.bodyTop(), this.tAsInt(), this.F.bottom());

            try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg(0.35 + 0.65 * this.v)) {
               for (ActionButton actionbutton : this.k) {
                  Module module = this.X.get(actionbutton);
                  actionbutton.i = module == this.z;
                  actionbutton.g = module.isEnabled();
                  actionbutton.E = this.d.isBlank() ? module.getDescription() : GuiCategory.SAsAk(module).J + " · " + module.getDescription();
                  if (actionbutton.x + actionbutton.F > this.F.bodyTop() && actionbutton.x < this.F.bottom()) {
                     int j = arg3 >= this.F.bodyTop() && arg3 < this.F.bottom() && arg2 >= this.F.contentX() && arg2 < this.tAsInt() ? arg2 : -1;
                     actionbutton.render(arg1, j, arg3);
                     this.W.get(actionbutton).render(arg1, j, arg3);
                  }
               }

               if (this.k.isEmpty() && !this.lAsBoolean()) {
                  String s = this.V == GuiCategory.FAVORITES && this.d.isBlank() ? "Star a module to add it here." : "No matches";
                  TextDrawing.UAsVoid(
                     arg1, TextDrawing.HAsString(s, this.tAsInt() - this.F.contentX() - 16), this.F.moduleListLeft(this.v) + 8, this.F.bodyTop() + 12, AutoCloseableResource.e
                  );
               }
            } finally {
               arg1.method_44380();
            }

            if (!this.lAsBoolean()) {
               GuiDrawing.aAsVoid(
                  arg1,
                  this.F.moduleScrollbarX(this.K),
                  this.F.bodyTop(),
                  Math.max(1, this.F.bottom() - this.F.bodyTop()),
                  this.F.moduleContentHeight(this.k.size()),
                  (int)Math.round(this.C.yAsDouble())
               );
            }

            if (this.z != null) {
               Xm Xm = this.F.moduleInspector(this.K);
               int k = this.F.columns() ? Xm.inspectorX() : Xm.contentX();
               double d2 = this.jAsDouble();
               if (this.F.detachedInspector()) {
                  try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg(d2)) {
                     GuiDrawing.gAsVoid(arg1, k, Xm.top(), Xm.right() - k, Xm.height());
                  }
               }

               arg1.method_44379(this.F.moduleInspectorClipLeft(this.K), this.ZAsInt(), Xm.right(), this.kAsInt());

               try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg(d2)) {
                  if (!this.F.detachedInspector()) {
                     GuiDrawing.iAsVoid(arg1, k, this.F.bodyTop(), Xm.right() - k, this.F.bottom() - this.F.bodyTop());
                  }

                  this.P.method_25394(arg1, arg2, arg3, arg4);
                  this.A.render(arg1, arg2, arg3);
               } finally {
                  arg1.method_44380();
               }

               arg1.method_44379(this.F.moduleInspectorClipLeft(this.K), Xm.top() + 12, Xm.right(), this.kAsInt());

               try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg(d2)) {
                  this.P.ChunkRegionHelper(arg1, arg2, arg3);
               } finally {
                  arg1.method_44380();
               }
            }

            for (ActionButton actionbutton1 : this.k) {
               FavoriteModuleWidget favoritemodulewidget = this.W.get(actionbutton1);
               boolean flag1 = this.accepts(favoritemodulewidget, arg2, arg3);
               if ((this.CAsP2() == null || !this.CAsP2().TAsBoolean())
                  && favoritemodulewidget.Y
                  && (flag1 || favoritemodulewidget.y && favoritemodulewidget.Q)
                  && favoritemodulewidget.x >= this.F.bodyTop()
                  && favoritemodulewidget.x + favoritemodulewidget.F <= this.F.bottom()) {
                  favoritemodulewidget.cAsVoid(arg1, this.h.width(), this.h.height());
                  break;
               }
            }
         }

         SettingsPanel settingspanel = this.CAsP2();
         String s1 = UAsString(settingspanel, settingspanel == null ? "" : settingspanel.VAsString(arg2, arg3));
         String s2 = LunexSolutions.CAsLunexSolutions().fAsBo().dAsString();
         if (!s2.isBlank()) {
            s1 = s2;
         }

         if (!this.f.isBlank()) {
            s1 = this.f;
         }

         if (s1.isBlank() && (this.I.contains(arg2, arg3) || this.I.y && this.I.Q)) {
            s1 = "Temporary cosmetic preset. Off restores your previous choices.";
         }

         if (s1.isBlank() && (this.u.contains(arg2, arg3) || this.u.y && this.u.Q)) {
            s1 = "Purple cosmetic preset. Off restores your previous choices; your theme stays saved.";
         }

         if (s1.isBlank()) {
            s1 = "Enter opens settings · Space toggles · Tab navigates · Right click resets a setting";
         }

         int l = this.F.profileLeft();
         String s3 = "Profile: " + LunexSolutions.CAsLunexSolutions().fAsBo().ZAsString();
         TextDrawing.NAsVoid(
            arg1, TextDrawing.zAsString(s3, this.F.profileWidth(), TextDrawing.Type_s.HELP), l, this.F.profileY(), AutoCloseableResource.e, TextDrawing.Type_s.HELP
         );
         TextDrawing.NAsVoid(
            arg1,
            TextDrawing.zAsString(s1, this.F.helpWidth(), TextDrawing.Type_s.HELP),
            this.F.helpLeft(),
            this.F.helpY(),
            this.f.isBlank() ? AutoCloseableResource.e : -24915,
            TextDrawing.Type_s.HELP
         );
         double PDoubleOps = Xb.cAsDouble(clientpreferences.A, d0);
         if (PDoubleOps > 0.01) {
            RoundedShapePipeline.nAsVoid(arg1, this.F.left(), this.F.top(), this.F.width(), this.F.height(), AutoCloseableResource.q, Obf_fb0f88b2.Obf_fb0f88b2(-1, PDoubleOps));
         }

         if (flag) {
            WorldMenu.eAsVoid(arg1, this, this.F, arg2, arg3);
         }
      } finally {
         arg1.method_51448().popMatrix();
      }

      HudRenderer.drawBuildWatermark(arg1);
      Obf_258fd3b6.aAsVoid("ClickGUI", i);
   }

   public double[] TAsDoubleArray2() {
      float f = this.h.scale();
      return new double[]{this.F.left() * f, this.F.top() * f, (this.F.left() + this.F.width()) * f, (this.F.top() + this.F.height()) * f};
   }

   public class_437 QAsScreen() {
      return this.n;
   }

   public boolean pAsBoolean() {
      return this.J && this.g.yAsDouble() <= 0.0;
   }

   public boolean pAsBoolean(double arg1, double arg3) {
      Vector2f vector2f = this.XAsVector2f(arg1, arg3);
      if (vector2f.x >= this.F.left()
         && vector2f.x < this.F.left() + this.F.width()
         && vector2f.y >= this.F.top()
         && vector2f.y < this.F.top() + this.F.height()) {
         return true;
      } else {
         if (this.z != null && this.F.detachedInspector() && this.jAsDouble() > 0.2) {
            Xm Xm = this.F.moduleInspector(this.K);
            if (vector2f.x >= Xm.inspectorX() && vector2f.x < Xm.right() && vector2f.y >= Xm.top() && vector2f.y < Xm.top() + Xm.height()) {
               return true;
            }
         }

         return WorldMenu.IAsBoolean(this.F, vector2f.x, vector2f.y);
      }
   }

   public boolean rAsBoolean() {
      SettingsPanel settingspanel = this.CAsP2();
      return PAsBoolean(this.b) || settingspanel != null && PAsBoolean(settingspanel.YAsQb());
   }

   private static boolean PAsBoolean(GuiWidget arg0) {
      return arg0 instanceof TextInputWidget textinputwidget && textinputwidget.y || arg0 instanceof SettingWidget settingwidget && settingwidget.xAsBoolean();
   }

   public void iAsVoid() {
      SettingsPanel settingspanel = this.CAsP2();
      GuiWidget guiwidget = settingspanel == null ? null : settingspanel.YAsQb();
      if (guiwidget != null) {
         guiwidget.key(256);
      }

      if (this.b != null && this.b != guiwidget) {
         this.b.key(256);
      }

      this.bAsVoid();
   }

   public void bAsVoid() {
      SettingsPanel settingspanel = this.CAsP2();
      if (settingspanel != null) {
         settingspanel.fAsVoid();
      }

      if (this.b != null) {
         this.b.hAsVoid();
      }

      this.b = this.t = null;
   }

   private static void Obf_863015af(class_332 arg0, int arg1, int arg2, double arg3, ClientPreferences arg5) {
      int i = Obf_fb0f88b2.Obf_fb0f88b2(-16777216, arg5.JE);
      String sx = arg5.D;
      switch (sx) {
         case "None":
            break;
         case "Gradient":
            int j = Obf_fb0f88b2.pAsInt(i, arg3);
            int k = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(i, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.5), 0.35), arg3);
            GuiTextureDrawing.mAsVoid(arg0, 0, 0, arg1, arg2, j, k);
            break;
         case "Aurora":
         case "Nebula":
         case "Waves":
            GuiAuroraRenderer.Type_d guiaurorarenderer$type_d = GuiAuroraRenderer.Type_d.valueOf(arg5.D.toUpperCase(Locale.ROOT));
            if (!GuiAuroraRenderer.AAsBoolean(arg0, arg1, arg2, arg3, AutoCloseableResource.w, AutoCloseableResource.Q, arg5.M, arg5.Z, guiaurorarenderer$type_d, arg5.JE)) {
               GuiTextureDrawing.EmptyActionMarker(arg0, 0, 0, arg1, arg2, Obf_fb0f88b2.pAsInt(i, arg3));
            }
            break;
         default:
            GuiTextureDrawing.EmptyActionMarker(arg0, 0, 0, arg1, arg2, Obf_fb0f88b2.pAsInt(i, arg3));
      }
   }

   static String UAsString(SettingsPanel arg0, String arg1) {
      return arg0 instanceof ProfileSettingsPanel profilesettingspanel && !profilesettingspanel.Z.isBlank() ? profilesettingspanel.Z : arg1;
   }

   private void gAsVoid(class_332 arg1, int arg2, int arg3) {
      int i = this.F.contentX() - this.F.left() - 10;
      arg1.method_44379(this.F.left(), this.F.top(), this.F.contentX() - 10, this.F.navigationTop());

      try {
         arg1.method_25293(
            class_10799.field_56883, MenuLogoAssets.oAsIdentifier(), this.F.left() + 7, this.F.top() + 10, 0.0F, 0.0F, 22, 22, 64, 64, 64, 64, AutoCloseableQg.iAsInt(-1)
         );

         try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(1.0)) {
            int j = this.F.left() + 35;
            int k = i - 39;
            TextDrawing.NAsVoid(arg1, TextDrawing.zAsString("LunexSolutions", k, TextDrawing.Type_s.BRAND), j, this.F.top() + 10, AutoCloseableResource.u, TextDrawing.Type_s.BRAND);
            String s = "Version ";
            int l = j + TextDrawing.jAsInt(s, TextDrawing.Type_s.HELP);
            TextDrawing.NAsVoid(arg1, s, j, this.F.top() + 24, AutoCloseableResource.W, TextDrawing.Type_s.HELP);
            TextDrawing.NAsVoid(
               arg1,
               TextDrawing.zAsString(LunexSolutions.C, Math.max(1, j + k - l), TextDrawing.Type_s.HELP),
               l,
               this.F.top() + 24,
               AutoCloseableResource.WAsInt(l, AutoCloseableResource.m),
               TextDrawing.Type_s.HELP
            );
            WAsVoid(arg1, "FEATURES", this.F.left() + 12, this.F.navigationTop() - 12, this.F.navigationRight());
         }
      } finally {
         arg1.method_44380();
      }

      arg1.method_44379(this.F.left(), this.F.navigationTop(), this.F.contentX() - 10, this.F.navigationBottom());

      try {
         try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(1.0)) {
            WAsVoid(arg1, "OTHERS", this.F.left() + 12, this.D.get(GuiCategory.values().length).x - 12, this.F.navigationRight());
         }

         this.JDoubleOps(arg1);

         for (ActionButton actionbutton : this.D) {
            actionbutton.render(arg1, arg3 >= this.F.navigationTop() && arg3 < this.F.navigationBottom() ? arg2 : -1, arg3);
         }
      } finally {
         arg1.method_44380();
      }

      if (this.F.navigationScrollLimit(this.D.size()) > 0) {
         GuiDrawing.aAsVoid(
            arg1,
            this.F.contentX() - 12,
            this.F.navigationTop(),
            this.F.navigationBottom() - this.F.navigationTop(),
            this.D.size() * this.F.navigationPitch(this.D.size()) + this.F.navigationGap(),
            this.x
         );
      }

      arg1.method_44379(this.F.left(), this.F.accountY(), this.F.contentX() - 10, this.F.accountY() + this.S.F);

      try {
         double d0 = this.S.bAsDouble(arg2, arg3);
         if (d0 > 0.001) {
            GuiTextureDrawing.AAsVoid(arg1, this.S.k, this.S.x, this.S.V, this.S.F, AutoCloseableResource.l, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, d0 * 0.045));
         }

         DiscordPresenceStatus discordpresencestatus = DiscordPresenceStatus.current();
         if (!PetMaterialCache.CAsBoolean(arg1, this.F.left() + 8, this.S.x + 5, 20)) {
            this.i.fAsVoid(arg1, this.F.left() + 8, this.S.x + 5, 20);
         }

         GuiTextureDrawing.RAsVoid(arg1, this.F.left() + 25, this.S.x + 24, 4, AutoCloseableResource.m);
         GuiTextureDrawing.RAsVoid(arg1, this.F.left() + 25, this.S.x + 24, 3, discordpresencestatus.state().WAsInt());

         try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(1.0)) {
            int i1 = Math.max(1, i - 40);
            String s1 = discordpresencestatus.account() != null ? discordpresencestatus.account().name() : this.field_22787.method_1548().method_1676();
            TextDrawing.Obf_863015af(
               arg1, TextDrawing.mAsString(s1, i1, TextDrawing.Type_x.MEDIUM), this.F.left() + 34, this.S.x + 6, AutoCloseableResource.u, TextDrawing.Type_x.MEDIUM
            );
            TextDrawing.NAsVoid(
               arg1,
               TextDrawing.zAsString(discordpresencestatus.state().TAsString(), i1, TextDrawing.Type_s.HELP),
               this.F.left() + 34,
               this.S.x + 18,
               AutoCloseableResource.e,
               TextDrawing.Type_s.HELP
            );
         }

         if (this.S.y && this.S.Q) {
            GuiDrawing.dAsVoid(arg1, this.S.k, this.S.x, this.S.V, this.S.F, AutoCloseableResource.l);
         }
      } finally {
         arg1.method_44380();
      }
   }

   private static void WAsVoid(class_332 arg0, String arg1, int arg2, int arg3, int arg4) {
      TextDrawing.NAsVoid(arg0, arg1, arg2, arg3, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.e, 0.8), TextDrawing.Type_s.EYEBROW);
   }

   private void JDoubleOps(class_332 arg1) {
      ActionButton actionbutton = null;

      for (ActionButton actionbutton1 : this.D) {
         if (actionbutton1.i) {
            actionbutton = actionbutton1;
            break;
         }
      }

      double d0 = this.G.bAsDouble(actionbutton != null ? 1.0 : 0.0, 180);
      if (actionbutton != null) {
         int i = actionbutton.x - this.F.navigationTop() + this.x;
         if (!this.M) {
            this.Z.aAsVoid(i);
            this.M = true;
         }

         this.Z.bAsDouble(i, 200);
      }

      if (this.M && !(d0 < 0.01)) {
         ActionButton actionbutton2 = this.D.getFirst();
         float f = this.F.navigationTop() - this.x + (float)this.Z.yAsDouble();
         int j = AutoCloseableResource.WAsInt(actionbutton2.k, AutoCloseableResource.m);
         int k = AutoCloseableResource.l;
         GuiDrawing.HAsVoid(arg1, actionbutton2.k, f, actionbutton2.V, actionbutton2.F, k, 9.0F, Obf_fb0f88b2.Obf_fb0f88b2(j, 0.22 * d0));
         RoundedShapePipeline.gAsVoid(arg1, actionbutton2.k, f, actionbutton2.V, actionbutton2.F, k, Obf_fb0f88b2.Obf_fb0f88b2(j, 0.26 * d0), Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.Q, 0.08 * d0));
         RoundedShapePipeline.TextStyleHelper(arg1, actionbutton2.k, f, actionbutton2.V, actionbutton2.F, k, Obf_fb0f88b2.Obf_fb0f88b2(j, 0.35 * d0), Obf_fb0f88b2.Obf_fb0f88b2(j, 0.35 * d0));
      }
   }

   @Override
   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      if (!super.accepts(arg1, arg2, arg4)) {
         return false;
      } else if (this.D.contains(arg1)) {
         return arg4 >= this.F.navigationTop() && arg4 < this.F.navigationBottom();
      } else {
         return !this.k.contains(arg1) && !this.W.containsValue(arg1)
            ? true
            : !this.lAsBoolean() && arg4 >= this.F.bodyTop() && arg4 < this.F.bottom() && arg2 >= this.F.contentX() && arg2 < this.tAsInt();
      }
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.J) {
         return true;
      } else {
         this.w = true;
         arg1 = this.WAsClick(arg1);
         this.qAsVoid();
         SettingsPanel settingspanel = this.CAsP2();
         GuiWidget guiwidget = settingspanel == null ? null : settingspanel.YAsQb();
         if (guiwidget != null && guiwidget.pAsBoolean(arg1.method_74245())) {
            return true;
         } else if (arg1.method_74245() > 1 && LunexSolutions.CAsLunexSolutions().kAsInt() == KeybindNames.ZAsInt(arg1.method_74245())) {
            this.method_25419();
            return true;
         } else if (settingspanel != null && settingspanel.TAsBoolean()) {
            return settingspanel.method_25402(arg1, arg2);
         } else if (WorldMenu.jAsBoolean(this, arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245(), this.F)) {
            if (settingspanel != null) {
               settingspanel.fAsVoid();
            }

            return true;
         } else {
            for (ActionButton actionbutton : this.D) {
               if (this.accepts(actionbutton, arg1.comp_4798(), arg1.comp_4799())) {
                  if (actionbutton.i && this.E.equals("Modules")) {
                     return actionbutton.click(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245());
                  }

                  return super.method_25402(arg1, arg2);
               }
            }

            if (this.jAsDouble() > 0.2 && this.A.contains(arg1.comp_4798(), arg1.comp_4799()) && arg1.comp_4798() < this.F.moduleInspector(this.K).right()) {
               return super.method_25402(arg1, arg2);
            } else {
               int i = this.B != null
                  ? (this.F.containsWorkspace(arg1.comp_4798(), arg1.comp_4799()) ? 1 : 0)
                  : (
                     this.jAsDouble() > 0.2
                           && (!this.e || this.F.columns())
                           && arg1.comp_4798() >= this.F.moduleInspectorClipLeft(this.K)
                           && arg1.comp_4798() < this.F.moduleInspector(this.K).right()
                           && arg1.comp_4799() >= this.ZAsInt()
                           && arg1.comp_4799() < this.kAsInt()
                        ? 1
                        : 0
                  );
               if (settingspanel != null && i != 0) {
                  if (this.b != null) {
                     this.b.hAsVoid();
                  }

                  this.b = this.t = null;
                  return this.e && this.B == null ? true : settingspanel.method_25402(arg1, arg2);
               } else {
                  if (settingspanel != null) {
                     settingspanel.fAsVoid();
                  }

                  return super.method_25402(arg1, arg2);
               }
            }
         }
      }
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (this.J) {
         return true;
      } else {
         Vector2f vector2f = this.XAsVector2f(arg1, arg3);
         arg1 = vector2f.x;
         arg3 = vector2f.y;
         this.qAsVoid();
         SettingsPanel settingspanel = this.CAsP2();
         if ((settingspanel == null || !settingspanel.TAsBoolean())
            && this.F.containsNavigation(arg1, arg3)
            && arg3 >= this.F.navigationTop()
            && arg3 < this.F.navigationBottom()) {
            this.x -= (int)(arg7 * 28.0);
            this.qAsVoid();
            return true;
         } else if (settingspanel != null
            && !this.e
            && (!this.F.detachedInspector() || this.jAsDouble() > 0.2)
            && settingspanel.method_25401(arg1, arg3, arg5, arg7)) {
            return true;
         } else if (this.E.equals("Modules")
            && !this.lAsBoolean()
            && arg1 >= this.F.contentX()
            && arg1 < this.tAsInt()
            && arg3 >= this.F.bodyTop()
            && arg3 < this.F.bottom()) {
            this.U -= (int)(arg7 * 27.0);
            this.qAsVoid();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   protected void focusChanged(GuiWidget arg1) {
      if (this.D.contains(arg1)) {
         if (arg1.x < this.F.navigationTop()) {
            this.x = this.x - (this.F.navigationTop() - arg1.x);
         } else if (arg1.x + arg1.F > this.F.navigationBottom()) {
            this.x = this.x + (arg1.x + arg1.F - this.F.navigationBottom());
         }

         this.qAsVoid();
      }

      if (this.k.contains(arg1) || this.W.containsValue(arg1)) {
         for (Entry entry : this.W.entrySet()) {
            if (entry.getValue() == arg1) {
               arg1 = (GuiWidget)entry.getKey();
               break;
            }
         }

         if (arg1.x < this.F.bodyTop()) {
            this.U = this.U - (this.F.bodyTop() - arg1.x);
         } else if (arg1.x + arg1.F > this.F.bottom()) {
            this.U = this.U + (arg1.x + arg1.F - this.F.bottom());
         }

         this.C.aAsVoid(this.U);
         this.qAsVoid();
      }
   }

   static boolean JAsBoolean(int arg0, GuiWidget arg1, GuiWidget arg2, Runnable arg3) {
      if (arg0 != 256) {
         return false;
      } else {
         if (arg1 != null) {
            arg1.key(arg0);
         }

         if (arg2 != null && arg2 != arg1) {
            arg2.key(arg0);
         }

         arg3.run();
         return true;
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (this.J) {
         return true;
      } else {
         SettingsPanel settingspanel = this.CAsP2();
         if (JAsBoolean(arg1.comp_4795(), settingspanel == null ? null : settingspanel.YAsQb(), this.b, this::method_25419)) {
            return true;
         } else if (this.l != null
            && this.E.equals("Modules")
            && this.b == this.l
            && (settingspanel == null || !settingspanel.TAsBoolean())
            && arg1.comp_4795() == 258
            && (arg1.comp_4797() & 1) == 0
            && this.l.yAsBoolean()) {
            return true;
         } else if (arg1.comp_4795() != 258 || settingspanel != null && settingspanel.TAsBoolean()) {
            return settingspanel != null && (settingspanel.YAsQb() != null || settingspanel.TAsBoolean())
               ? settingspanel.method_25404(arg1)
               : super.method_25404(arg1);
         } else {
            ArrayList arraylist = new ArrayList();
            this.Q.stream().filter(arg0 -> arg0.Y && arg0.B).forEach(arraylist::add);
            if (settingspanel != null && !this.e && (!this.F.detachedInspector() || this.jAsDouble() > 0.2)) {
               arraylist.addAll(settingspanel.qAsList());
            }

            GuiWidget guiwidget = settingspanel != null && settingspanel.YAsQb() != null ? settingspanel.YAsQb() : this.b;
            int i = (arg1.comp_4797() & 1) != 0 ? -1 : 1;
            int j = guiwidget == null ? (i > 0 ? -1 : 0) : arraylist.indexOf(guiwidget);
            if (this.b != null) {
               this.b.hAsVoid();
            }

            this.b = null;
            if (settingspanel != null) {
               settingspanel.fAsVoid();
            }

            if (!arraylist.isEmpty()) {
               GuiWidget guiwidget1 = (GuiWidget)arraylist.get(Math.floorMod(j + i, arraylist.size()));
               if (this.Q.contains(guiwidget1)) {
                  this.b = guiwidget1;
                  guiwidget1.y = guiwidget1.Q = true;
                  this.focusChanged(guiwidget1);
               } else {
                  settingspanel.ItemStackHelper(guiwidget1);
               }
            }

            return true;
         }
      }
   }

   @Override
   public boolean method_25400(class_11905 arg1) {
      if (this.J) {
         return true;
      } else {
         SettingsPanel settingspanel = this.CAsP2();
         return settingspanel != null && settingspanel.YAsQb() != null ? settingspanel.method_25400(arg1) : super.method_25400(arg1);
      }
   }

   @Override
   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      if (!this.J && !this.e) {
         Vector2f vector2f = this.XAsVector2f(arg1.comp_4798(), arg1.comp_4799());
         Vector2f vector2f1 = this.XAsVector2f(arg1.comp_4798() - arg2, arg1.comp_4799() - arg4);
         arg1 = this.WAsClick(arg1);
         arg2 = vector2f.x - vector2f1.x;
         arg4 = vector2f.y - vector2f1.y;
         SettingsPanel settingspanel = this.CAsP2();
         return settingspanel != null && settingspanel.method_25403(arg1, arg2, arg4) || super.method_25403(arg1, arg2, arg4);
      } else {
         return true;
      }
   }

   @Override
   public boolean method_25406(class_11909 arg1) {
      this.w = false;
      arg1 = this.WAsClick(arg1);
      if (this.CAsP2() != null) {
         this.CAsP2().method_25406(arg1);
      }

      return super.method_25406(arg1);
   }

   public void method_25393() {
      this.NAsVoid();
      if (this.q && System.nanoTime() >= this.H) {
         this.q = false;
         this.PAsVoid();
      }

      if (!this.J && this.CAsP2() != null) {
         this.CAsP2().method_25393();
      }
   }

   void HAsVoid() {
      if (this.V != GuiCategory.FAVORITES) {
         GuiWorkspace.I = this.V.name();
      }

      GuiWorkspace.y = new GuiWorkspace.Type_e(this.E, this.z == null ? "" : this.z.getName(), this.d, this.U, this.P.s);
   }

   public void method_25432() {
      if (this.s != null && !this.J) {
         this.s.PlayerActionHandler();
      }

      if (this.B != null) {
         this.B.suspend();
      }

      this.P.suspend();
      this.HAsVoid();
      ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
      if (this.O) {
         this.qAsBoolean();
      }

      profilemanager.QAsVoid();
      ClientLog.XVoidOps("GUI", "ClickGUI closed; atomic preference save queued without blocking input");
   }
}
