package lol.lunexsolutions;

import lol.lunexsolutions.module.FakeSpawner;
import lol.lunexsolutions.module.HUD;
import lol.lunexsolutions.module.KeybindSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public final class ModuleSearchPanel extends GuiPanel {
   static final int P = 8;
   static final int l = 6;
   static final int H = 20;
   static final int y = 14;
   static final int X = 36;
   static final int v = 46;
   static final int Y = 20;
   static final int p = 18;
   static final int s = 90;
   static final int E = 122;
   static final int J = 160;
   private static final int Z = -401337324;
   private static final int z = -16119286;
   private final class_437 I;
   private final List<ModuleSearchPanel.Type_z> o = new ArrayList<>();
   private final W2 q = new W2(0.0);
   private final Matrix3x2f r = new Matrix3x2f();
   private y S;
   private TextInputWidget A;
   private ModuleSearchPanel.Type_w U;
   private ModuleSearchPanel.Type_w k;
   private ModuleSearchPanel.Type_x w;
   private String m = "";
   private String K = "";
   private int N;
   private int a;
   private long V;
   private ModuleSearchPanel.Type_z O;
   private int n;
   private int i;
   private boolean L;
   private boolean T;
   private boolean j;

   public static class_437 MAsScreen(class_437 arg0) {
      return (class_437)(ZAsD2().R ? new ModuleSearchPanel(arg0) : new ClickGuiScreen(arg0));
   }

   public static boolean lAsBoolean(class_437 arg0) {
      return arg0 instanceof ClickGuiScreen || arg0 instanceof ModuleSearchPanel;
   }

   private static PanelLayoutCodec ZAsD2() {
      return LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().y;
   }

   public ModuleSearchPanel(class_437 arg1) {
      super("lunex client");
      this.I = arg1;
   }

   static int GAsInt(int arg0, int arg1) {
      int i = Math.max(1, arg1);
      return Math.clamp((long)((arg0 - 16 - (i - 1) * 6) / i), 90, 122);
   }

   static int[] lAsIntArray(int arg0, int arg1, int arg2) {
      int i = Math.max(1, (arg2 - 16 + 6) / (arg1 + 6));
      return new int[]{8 + arg0 % i * (arg1 + 6), 36 + arg0 / i * 160};
   }

   static int[] IAsIntArray(int arg0, int arg1, int arg2, int arg3, int arg4) {
      return new int[]{Math.clamp((long)arg0, 24 - arg2, Math.max(24 - arg2, arg3 - 24)), Math.clamp((long)arg1, 0, Math.max(0, arg4 - 20))};
   }

   protected void method_25426() {
      this.S = this.NAsY();
      this.r.set(this.S.transform());
      this.L = false;
      if (!this.T) {
         this.T = true;
         this.q.aAsVoid(0.0);
         GuiSounds.rAsVoid(GuiSounds.Type_o.OPEN);
      }

      this.q.bAsDouble(1.0, this.YAsInt());
      if (this.o.isEmpty()) {
         this.gAsVoid();
      }

      this.NAsVoid();
      String s = this.A == null ? null : this.A.W;
      this.A = new TextInputWidget("Search modules...", var1x -> {
         this.m = var1x;

         for (ModuleSearchPanel.Type_z modulesearchpanel$type_z : this.o) {
            modulesearchpanel$type_z.dAsVoid();
            modulesearchpanel$type_z.w = 0;
         }
      }, 64);
      this.A.b = "search";
      this.A.W = s == null ? this.m : s;
      this.U = new ModuleSearchPanel.Type_w(() -> "Settings", this::RAsVoid, true);
      this.k = new ModuleSearchPanel.Type_w(() -> "Reset layout", this::Obf_5819aee9, true);
      this.w = new ModuleSearchPanel.Type_x(this::jAsVoid);
      this.WAsVoid();
      ClientLog.XVoidOps("GUI", "Legacy ClickGUI opened, {} panels, workspace {}x{}", this.o.size(), this.S.width(), this.S.height());
   }

   private y NAsY() {
      return lol.lunexsolutions.PetVertexBuffer.from(this.field_22787.method_22683(), LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().JD);
   }

   private int YAsInt() {
      return LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().n;
   }

   private void gAsVoid() {
      this.o.clear();

      for (GuiCategory guicategory : GuiCategory.values()) {
         if (guicategory != GuiCategory.FAVORITES) {
            this.o.add(new ModuleSearchPanel.Type_z(guicategory));
         }
      }

      this.o.add(new ModuleSearchPanel.Type_z(GuiCategory.FAVORITES));
   }

   private void NAsVoid() {
      ArrayList<ModuleSearchPanel.Type_z> arraylist = new ArrayList<>(this.o);
      arraylist.sort(Comparator.comparingInt(arg0 -> arg0.I));
      int i = this.NAsY().width();
      int j = GAsInt(i, arraylist.size());

      for (int k = 0; k < arraylist.size(); k++) {
         ModuleSearchPanel.Type_z modulesearchpanel$type_z = arraylist.get(k);
         PanelLayoutCodec.Type_e panellayoutcodec$type_e = ZAsD2().TAsD2_Type_e(modulesearchpanel$type_z.e.name());
         int[] aint = panellayoutcodec$type_e == null ? lAsIntArray(k, j, i) : new int[]{panellayoutcodec$type_e.x(), panellayoutcodec$type_e.y()};
         modulesearchpanel$type_z.a = aint[0];
         modulesearchpanel$type_z.X = aint[1];
         modulesearchpanel$type_z.j = panellayoutcodec$type_e == null || panellayoutcodec$type_e.open();
         modulesearchpanel$type_z.dAsVoid();
      }
   }

   private void Obf_5819aee9() {
      ZAsD2().TextStyleHelper();
      this.NAsVoid();
      this.j = true;
      this.pAsVoid();
      GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
      ClientLog.GenericVoidOps("GUI", "Legacy ClickGUI panel layout reset to the default row");
   }

   private void jAsVoid() {
      if (ZAsD2().R) {
         ZAsD2().R = false;
         this.V = System.nanoTime();
         this.j = true;
         this.pAsVoid();
         GuiSounds.rAsVoid(GuiSounds.Type_o.OFF);
         ClientLog.GenericVoidOps("GUI", "Legacy ClickGUI disabled from the footer switch");
      }
   }

   private void RAsVoid() {
      this.sAsVoid();
      this.field_22787.method_1507(ClickGuiScreen.uAsPn(this, "Interface"));
   }

   private void TextStyleHelper(Module arg1) {
      this.sAsVoid();
      GuiWorkspace.I = GuiCategory.SAsAk(arg1).name();
      GuiWorkspace.y = new GuiWorkspace.Type_e("Modules", arg1.getName(), "", 0, 0);
      this.field_22787.method_1507(new ClickGuiScreen(this));
   }

   private void yAsVoid(ModuleSearchPanel.Type_z arg1) {
      try {
         ZAsD2().VAsVoid(arg1.e.name(), new PanelLayoutCodec.Type_e(arg1.a, arg1.X, arg1.j));
      } catch (IllegalArgumentException illegalargumentexception) {
         ClientLog.oAsVoid("GUI", "Legacy panel {} place not saved: {}", arg1.e.name(), illegalargumentexception.getMessage());
      }

      this.j = true;
   }

   private void pAsVoid() {
      if (this.j) {
         LunexSolutions.CAsLunexSolutions().fAsBo().NAsVoid();
         this.j = false;
      }
   }

   public void method_25419() {
      if (!this.L) {
         this.L = true;
         this.sAsVoid();
         GuiSounds.rAsVoid(GuiSounds.Type_o.CLOSE);
         this.field_22787.method_1507(this.I);
      }
   }

   public void method_25432() {
      this.sAsVoid();
      this.pAsVoid();
      LunexSolutions.CAsLunexSolutions().fAsBo().QAsVoid();
      ClientLog.XVoidOps("GUI", "Legacy ClickGUI closed; preference and profile saves queued");
   }

   public void method_25393() {
      int i = this.V != 0L && System.nanoTime() - this.V < 100000000L ? 1 : 0;
      if (!this.L && i == 0 && !ZAsD2().R) {
         this.L = true;
         ClientLog.GenericVoidOps("GUI", "Legacy ClickGUI turned off; opening the workspace ClickGUI");
         this.field_22787.method_1507(new ClickGuiScreen(this.I));
      } else {
         for (ModuleSearchPanel.Type_z modulesearchpanel$type_z : this.o) {
            for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : modulesearchpanel$type_z.Q) {
               modulesearchpanel$type_j.EAsVoid();
            }
         }
      }
   }

   private void sAsVoid() {
      if (this.b != null) {
         this.b.hAsVoid();
      }

      this.b = this.t = null;
   }

   private void WAsVoid() {
      y y = this.NAsY();
      if (!y.equals(this.S) && this.O == null && this.t == null) {
         this.S = y;
      }

      int i = GAsInt(this.S.width(), this.o.size());
      this.A.bounds(this.S.width() / 2 - 95, 8, 190);
      this.A.F = 20;
      this.U.bounds(this.A.k + this.A.V + 6, 8, 58);
      this.U.F = 20;
      this.k.bounds(this.U.k + this.U.V + 4, 8, 72);
      this.k.F = 20;
      this.K = KeybindNames.eAsString(LunexSolutions.CAsLunexSolutions().kAsInt());
      this.a = TextDrawing.mAsInt(this.K, TextDrawing.Type_x.SEMIBOLD) + TextDrawing.mAsInt(" = menu", TextDrawing.Type_x.SEMIBOLD) + 22;
      int j = this.w.dAsInt();
      this.N = (this.S.width() - this.a - 6 - j) / 2;
      this.w.bounds(this.N + this.a + 6, this.VAsInt(), j);
      this.w.F = 18;
      this.Q.clear();
      this.Q.add(this.A);
      this.Q.add(this.U);
      this.Q.add(this.k);
      this.Q.add(this.w);

      for (ModuleSearchPanel.Type_z modulesearchpanel$type_z : this.o) {
         int[] aint = IAsIntArray(modulesearchpanel$type_z.a, modulesearchpanel$type_z.X, modulesearchpanel$type_z.y, this.S.width(), this.S.height());
         if (modulesearchpanel$type_z != this.O) {
            modulesearchpanel$type_z.a = aint[0];
            modulesearchpanel$type_z.X = aint[1];
         }

         modulesearchpanel$type_z.Obf_5819aee9(i, this.S.height());
         if (modulesearchpanel$type_z.QAsBoolean()) {
            for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : modulesearchpanel$type_z.Q) {
               if (modulesearchpanel$type_j.M) {
                  for (GuiWidget guiwidget : modulesearchpanel$type_j.y) {
                     if (guiwidget.Y) {
                        this.Q.add(guiwidget);
                     }
                  }
               }
            }
         }
      }
   }

   private Vector2f PAsVector2f(double arg1, double arg3) {
      return new Matrix3x2f(this.r).invert().transformPosition((float)arg1, (float)arg3, new Vector2f());
   }

   public void method_25420(class_332 arg1, int arg2, int arg3, float arg4) {
      if (this.field_22787.field_1687 == null) {
         super.method_25420(arg1, arg2, arg3, arg4);
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      long i = Obf_258fd3b6.RAsLong();
      this.WAsVoid();
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      double d0 = this.q.bAsDouble(this.L ? 0.0 : 1.0, clientpreferences.n);
      this.r.set(this.S.transform()).mul(Xb.mAsMatrix3x2f(clientpreferences.A, d0, this.S.width() / 2.0, this.S.height() / 2.0));
      if (clientpreferences.A.equals("Slide")) {
         this.r.translate(0.0F, (float)((1.0 - d0) * 8.0));
      }

      Vector2f vector2f = this.PAsVector2f(arg2, arg3);
      arg2 = Math.round(vector2f.x);
      arg3 = Math.round(vector2f.y);
      arg1.method_51448().pushMatrix();
      arg1.method_51448().mul(this.r);

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(d0)) {
         int j = ZAsD2().b;
         this.A.render(arg1, arg2, arg3);
         this.U.render(arg1, arg2, arg3);
         this.k.render(arg1, arg2, arg3);
         ModuleSearchPanel.Type_z modulesearchpanel$type_z = this.SAsP4_Type_z(arg2, arg3);
         this.w.render(arg1, modulesearchpanel$type_z == null ? arg2 : -1, arg3);

         for (ModuleSearchPanel.Type_z modulesearchpanel$type_z1 : this.o) {
            if (modulesearchpanel$type_z1.QAsBoolean()) {
               modulesearchpanel$type_z1.PlayerActionHandler(arg1, modulesearchpanel$type_z1 == modulesearchpanel$type_z ? arg2 : -1, arg3, j);
            }
         }

         if (this.b instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
            settingwidget.oAsVoid(arg1, arg2, arg3);
         }

         String s = modulesearchpanel$type_z != null
            ? modulesearchpanel$type_z.aAsString(arg2, arg3)
            : (this.w.contains(arg2, arg3) ? "Turn off to switch back to the workspace ClickGUI" : null);
         this.bAsVoid(arg1, s, j);
      } finally {
         arg1.method_51448().popMatrix();
      }

      Obf_258fd3b6.aAsVoid("Legacy ClickGUI", i);
   }

   private int VAsInt() {
      return this.S.height() - 46 + 20;
   }

   private void bAsVoid(class_332 arg1, String arg2, int arg3) {
      String s = arg2 != null && !arg2.isBlank() ? arg2 : "Left click toggles · Right click opens settings · Middle click stars · Drag a title to move it";
      s = TextDrawing.HAsString(s, this.S.width() - 40);
      int i = TextDrawing.UAsInt(s);
      int j = this.VAsInt();
      TextDrawing.UAsVoid(arg1, s, (this.S.width() - i) / 2, j - 13, AutoCloseableResource.e);
      TextDrawing.Type_x textdrawing$type_x = TextDrawing.Type_x.SEMIBOLD;
      int k = this.N;
      int l = this.a;
      GuiTextureDrawing.AAsVoid(arg1, k - 1, j - 1, l + 2, 20.0F, 10.0F, arg3 | 0xFF000000);
      GuiTextureDrawing.AAsVoid(arg1, k, j, l, 18.0F, 9.0F, -268106488);
      TextDrawing.Obf_863015af(arg1, this.K, k + 11, j + 5, Mi.readableAccent(arg3, -16448248), textdrawing$type_x);
      TextDrawing.Obf_863015af(arg1, " = menu", k + 11 + TextDrawing.mAsInt(this.K, textdrawing$type_x), j + 5, -1, textdrawing$type_x);
   }

   private ModuleSearchPanel.Type_z SAsP4_Type_z(double arg1, double arg3) {
      for (int i = this.o.size() - 1; i >= 0; i--) {
         if (this.o.get(i).QAsBoolean() && this.o.get(i).nAsBoolean(arg1, arg3)) {
            return this.o.get(i);
         }
      }

      return null;
   }

   private void DAsVoid(ModuleSearchPanel.Type_z arg1) {
      this.o.remove(arg1);
      this.o.add(arg1);
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.L) {
         return true;
      } else {
         Vector2f vector2f = this.PAsVector2f(arg1.comp_4798(), arg1.comp_4799());
         double d0 = vector2f.x;
         double PDoubleOps = vector2f.y;
         int i = arg1.method_74245();
         this.WAsVoid();
         if (this.b != null && this.b.pAsBoolean(i)) {
            return true;
         } else if (i > 1 && LunexSolutions.CAsLunexSolutions().kAsInt() == KeybindNames.ZAsInt(i)) {
            this.method_25419();
            return true;
         } else if (this.b instanceof SettingWidget settingwidget && settingwidget.uAsBoolean(d0, PDoubleOps)) {
            if (settingwidget.oAsBoolean(d0, PDoubleOps, i)) {
               this.t = settingwidget;
            }

            return true;
         } else {
            ModuleSearchPanel.Type_z modulesearchpanel$type_z = this.SAsP4_Type_z(d0, PDoubleOps);
            if (modulesearchpanel$type_z != null) {
               this.DAsVoid(modulesearchpanel$type_z);
               return modulesearchpanel$type_z.tAsBoolean(d0, PDoubleOps, i);
            } else {
               for (GuiWidget guiwidget : List.of(this.A, this.U, this.k, this.w)) {
                  if (guiwidget.contains(d0, PDoubleOps)) {
                     this.mAsVoid(guiwidget);
                     guiwidget.click(d0, PDoubleOps, i);
                     return true;
                  }
               }

               this.sAsVoid();
               return false;
            }
         }
      }
   }

   private void mAsVoid(GuiWidget arg1) {
      if (this.b != null && this.b != arg1) {
         this.b.hAsVoid();
      }

      this.b = arg1;
      arg1.y = true;
      arg1.Q = false;
   }

   @Override
   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      if (this.L) {
         return true;
      } else {
         Vector2f vector2f = this.PAsVector2f(arg1.comp_4798(), arg1.comp_4799());
         if (this.O != null) {
            int[] aint = IAsIntArray(Math.round(vector2f.x) - this.n, Math.round(vector2f.y) - this.i, this.O.y, this.S.width(), this.S.height());
            this.O.a = aint[0];
            this.O.X = aint[1];
            return true;
         } else if (this.t != null) {
            this.t.drag(vector2f.x, vector2f.y);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean method_25406(class_11909 arg1) {
      if (this.O != null) {
         this.yAsVoid(this.O);
         this.pAsVoid();
         ClientLog.XVoidOps("GUI", "Legacy panel {} moved to {}, {}", this.O.e.J, this.O.a, this.O.X);
         this.O = null;
      }

      if (this.t != null) {
         this.t.release();
      }

      this.t = null;
      return true;
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (this.L) {
         return true;
      } else {
         Vector2f vector2f = this.PAsVector2f(arg1, arg3);
         if (this.b instanceof SettingWidget settingwidget && settingwidget.uAsBoolean(vector2f.x, vector2f.y)) {
            settingwidget.PlayerActionHandler(arg7);
            return true;
         } else {
            ModuleSearchPanel.Type_z modulesearchpanel$type_z = this.SAsP4_Type_z(vector2f.x, vector2f.y);
            if (modulesearchpanel$type_z == null) {
               return false;
            } else {
               modulesearchpanel$type_z.w = modulesearchpanel$type_z.w - (int)Math.round(arg7 * 20.0);
               this.WAsVoid();
               return true;
            }
         }
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (this.L) {
         return true;
      } else {
         return ClickGuiScreen.JAsBoolean(arg1.comp_4795(), this.b, null, this::method_25419) ? true : super.method_25404(arg1);
      }
   }

   @Override
   public boolean method_25400(class_11905 arg1) {
      if (this.L) {
         return true;
      } else if (super.method_25400(arg1)) {
         return true;
      } else if ((this.b == null || this.b == this.A) && Character.isLetterOrDigit(arg1.comp_4793())) {
         this.mAsVoid(this.A);
         return this.A.character(arg1.comp_4793());
      } else {
         return false;
      }
   }

   @Override
   protected void focusChanged(GuiWidget arg1) {
      for (ModuleSearchPanel.Type_z modulesearchpanel$type_z : this.o) {
         for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : modulesearchpanel$type_z.Q) {
            if (modulesearchpanel$type_j.M && modulesearchpanel$type_j.y.contains(arg1)) {
               if (arg1.x < modulesearchpanel$type_z.MAsInt()) {
                  modulesearchpanel$type_z.w = modulesearchpanel$type_z.w - (modulesearchpanel$type_z.MAsInt() - arg1.x);
               } else if (arg1.x + arg1.F > modulesearchpanel$type_z.S) {
                  modulesearchpanel$type_z.w = modulesearchpanel$type_z.w + (arg1.x + arg1.F - modulesearchpanel$type_z.S);
               }

               this.WAsVoid();
               return;
            }
         }
      }
   }

   private final class Type_j {
      final Module C;
      final List<GuiWidget> y = new ArrayList<>();
      final Map<GuiWidget, BooleanSupplier> Y = new IdentityHashMap<>();
      final Set<String> V = new HashSet<>();
      boolean M;
      int r;
      String A;

      Type_j(Module arg2) {
         this.C = arg2;
      }

      boolean PAsBoolean(GuiWidget arg1) {
         BooleanSupplier booleansupplier = this.Y.get(arg1);
         return booleansupplier == null || booleansupplier.getAsBoolean();
      }

      int rAsInt() {
         int i = 5;

         for (GuiWidget guiwidget : this.y) {
            if (guiwidget.Y) {
               i += guiwidget.F + 2;
            }
         }

         return i;
      }

      void qAsVoid(int arg1) {
         switch (arg1) {
            case 0:
               this.C.toggle();
               GuiSounds.rAsVoid(this.C.isEnabled() ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
               break;
            case 1:
               this.M = !this.M;
               if (this.M) {
                  this.rAsVoid();
               } else if (this.y.contains(ModuleSearchPanel.this.b)) {
                  ModuleSearchPanel.this.sAsVoid();
               }

               GuiSounds.rAsVoid(this.M ? GuiSounds.Type_o.SETTINGS_OPEN : GuiSounds.Type_o.SETTINGS_CLOSE);
               break;
            case 2:
               ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
               clientpreferences.sAsVoid(this.C.getName(), !clientpreferences.yAsBoolean(this.C.getName()));
               LunexSolutions.CAsLunexSolutions().fAsBo().NAsVoid();

               for (ModuleSearchPanel.Type_z modulesearchpanel$type_z : ModuleSearchPanel.this.o) {
                  modulesearchpanel$type_z.dAsVoid();
               }

               GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
         }
      }

      void EAsVoid() {
         if (this.M && this.C instanceof ModuleNk ModuleNk && !Objects.equals(this.A, ModuleNk.wAsModeSetting().getValue())) {
            this.rAsVoid();
         }
      }

      void rAsVoid() {
         if (this.y.contains(ModuleSearchPanel.this.b)) {
            ModuleSearchPanel.this.sAsVoid();
         }

         this.y.clear();
         this.Y.clear();
         this.A = this.C instanceof ModuleNk ModuleNk ? ModuleNk.wAsModeSetting().getValue() : null;
         List list = ControlSettings.FAsList(this.C);
         Iterator iterator = list.iterator();

         while (true) {
            ControlSettings.Type_h controlsettings$type_h;
            BooleanSupplier booleansupplier;
            do {
               if (!iterator.hasNext()) {
                  if (!(this.C instanceof ModuleNk)) {
                     KeybindSetting keybindsetting = new KeybindSetting(
                        this.C instanceof HUD ? "Toggle HUD" : "Bind",
                        "Press a key, or a middle or side mouse button. Escape/Delete clears the binding",
                        this.C.getKeyBind()
                     );
                     keybindsetting.onChanged(this.C::setKeyBind);
                     this.lAsVoid(new SettingWidget(keybindsetting), null);
                     if (this.C.keybindMode() != null) {
                        this.lAsVoid(new SettingWidget(this.C.keybindMode()), null);
                     }
                  }

                  this.lAsVoid(new ModuleSearchPanel.Type_w(() -> "Reset settings", () -> {
                     for (Setting setting1 : this.C.getSettings()) {
                        setting1.reset();
                     }

                     if (this.C instanceof FakeSpawner fakespawner) {
                        fakespawner.Obf_5819aee9();
                     }

                     this.rAsVoid();
                     GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
                  }, false), null);
                  this.lAsVoid(new ModuleSearchPanel.Type_w(() -> "Open full editor", () -> ModuleSearchPanel.this.TextStyleHelper(this.C), false), null);
                  return;
               }

               final ControlSettings.Type_h section = (ControlSettings.Type_h)iterator.next();
               controlsettings$type_h = section;
               booleansupplier = () -> section.settings().stream().anyMatch(Setting::isVisible);
               if (!section.collapsed()) {
                  break;
               }

               String s = section.title().toLowerCase(Locale.ROOT);
               ModuleSearchPanel.Type_w modulesearchpanel$type_w = new ModuleSearchPanel.Type_w(
                  () -> (this.V.contains(section.title()) ? "Hide " : "Show ") + s, () -> {
                     if (!this.V.remove(section.title())) {
                        this.V.add(section.title());
                     }

                     this.rAsVoid();
                  }, false
               );
               this.lAsVoid(modulesearchpanel$type_w, booleansupplier);
            } while (!this.V.contains(controlsettings$type_h.title()));

            if (list.size() > 1) {
               this.lAsVoid(new ModuleSearchPanel.Type_u(controlsettings$type_h.title()), booleansupplier);
            }

            for (Setting setting : controlsettings$type_h.settings()) {
               if (!(setting instanceof NumberSetting numbersetting && numbersetting.rAsBoolean())) {
                  SettingWidget settingwidget = new SettingWidget(setting);
                  this.lAsVoid(settingwidget, settingwidget::vAsBoolean);
               }
            }
         }
      }

      private void lAsVoid(GuiWidget arg1, BooleanSupplier arg2) {
         this.y.add(arg1);
         if (arg2 != null) {
            this.Y.put(arg1, arg2);
         }
      }
   }

   private static final class Type_u extends GuiWidget {
      private final String t;

      Type_u(String arg1) {
         this.t = arg1;
         this.F = 12;
      }

      @Override
      public boolean contains(double arg1, double arg3) {
         return false;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         if (this.Y) {
            TextDrawing.NAsVoid(
               arg1,
               TextDrawing.zAsString(this.t.toUpperCase(Locale.ROOT), this.V - 4, TextDrawing.Type_s.EYEBROW),
               this.k + 2,
               this.x + 2,
               AutoCloseableResource.W,
               TextDrawing.Type_s.EYEBROW
            );
         }
      }
   }

   private static final class Type_w extends GuiWidget {
      private final Supplier<String> W;
      private final Runnable H;
      private final boolean a;

      Type_w(Supplier<String> arg1, Runnable arg2, boolean arg3) {
         this.W = arg1;
         this.H = arg2;
         this.a = arg3;
         this.F = 14;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         if (this.Y) {
            boolean flag = this.contains(arg2, arg3);
            int i = this.y && this.Q ? 1 : 0;
            if (this.a) {
               GuiTextureDrawing.EmptyActionMarker(arg1, this.k - 1, this.x - 1, this.V + 2, this.F + 2, -16119286);
               GuiTextureDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, flag ? -266330076 : -401337324);
            } else if (flag) {
               GuiTextureDrawing.EmptyActionMarker(arg1, this.k, this.x, this.V, this.F, 419430399);
            }

            if (i != 0) {
               GuiTextureDrawing.pAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.u);
            }

            String s = TextDrawing.HAsString(this.W.get(), this.V - 8);
            TextDrawing.UAsVoid(arg1, s, this.k + (this.V - TextDrawing.UAsInt(s)) / 2, this.x + (this.F - 8) / 2, !flag && !this.a ? AutoCloseableResource.e : -1);
         }
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (arg5 == 0 && this.contains(arg1, arg3)) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            this.H.run();
            return false;
         } else {
            return false;
         }
      }

      @Override
      public boolean key(int arg1) {
         if (arg1 != 257 && arg1 != 335 && arg1 != 32) {
            return false;
         } else {
            this.H.run();
            return true;
         }
      }
   }

   private static final class Type_x extends GuiWidget {
      private static final String C = "Legacy";
      private static final int s = 18;
      private static final int q = 10;
      private final Runnable G;
      private final W2 p = new W2(1.0);

      Type_x(Runnable arg1) {
         this.G = arg1;
         this.F = 18;
      }

      int dAsInt() {
         return 11 + TextDrawing.mAsInt("Legacy", TextDrawing.Type_x.SEMIBOLD) + 6 + 18 + 8;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         boolean flag = this.contains(arg2, arg3);
         double d0 = this.p.bAsDouble(ModuleSearchPanel.ZAsD2().R ? 1.0 : 0.0, 100);
         GuiTextureDrawing.AAsVoid(arg1, this.k - 1, this.x - 1, this.V + 2, this.F + 2, this.F / 2 + 1, flag ? -12961216 : -14803422);
         GuiTextureDrawing.AAsVoid(arg1, this.k, this.x, this.V, this.F, this.F / 2, -268106488);
         if (this.y && this.Q) {
            GuiTextureDrawing.pAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.u);
         }

         TextDrawing.Obf_863015af(arg1, "Legacy", this.k + 11, this.x + 5, flag ? -1 : AutoCloseableResource.e, TextDrawing.Type_x.SEMIBOLD);
         int i = this.k + this.V - 8 - 18;
         int j = this.x + (this.F - 10) / 2;
         int k = ModuleSearchPanel.ZAsD2().b | 0xFF000000;
         GuiTextureDrawing.AAsVoid(arg1, i, j, 18.0F, 10.0F, 5.0F, Obf_fb0f88b2.xAsInt(-13420994, k, d0));
         int l = i + 5 + (int)Math.round(8.0 * d0);
         GuiTextureDrawing.RAsVoid(arg1, l, j + 5, 3, -1);
      }

      @Override
      public boolean click(double arg1, double arg3, int arg5) {
         if (arg5 == 0 && this.contains(arg1, arg3)) {
            this.G.run();
         }

         return false;
      }

      @Override
      public boolean key(int arg1) {
         if (arg1 != 257 && arg1 != 335 && arg1 != 32) {
            return false;
         } else {
            this.G.run();
            return true;
         }
      }
   }

   private final class Type_z {
      final GuiCategory e;
      final Map<Module, ModuleSearchPanel.Type_j> n = new IdentityHashMap<>();
      final List<ModuleSearchPanel.Type_j> Q = new ArrayList<>();
      final W2 z = new W2(-1.0);
      final W2 F = new W2(0.0);
      final W2 f = new W2(0.0);
      final int I;
      int a;
      int X;
      int y = 90;
      int w;
      int S;
      int Y;
      boolean j = true;

      Type_z(GuiCategory arg2) {
         this.e = arg2;
         this.I = ModuleSearchPanel.this.o.size();
      }

      void dAsVoid() {
         this.Q.clear();
         List list = LunexSolutions.CAsLunexSolutions().mAsF().NAsList();
         ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();

         for (Object _o : this.e.nAsList(list, "", clientpreferences)) {
            Module module = (Module)_o;
            if (ModuleSearchPanel.this.m.isBlank() || SkyShaderSettings.GAsInt(module, ModuleSearchPanel.this.m) != 2147483647) {
               this.Q.add(this.n.computeIfAbsent(module, var1x -> ModuleSearchPanel.this.new Type_j(var1x)));
            }
         }
      }

      boolean QAsBoolean() {
         return !this.Q.isEmpty();
      }

      int MAsInt() {
         return this.X + 20;
      }

      boolean nAsBoolean(double arg1, double arg3) {
         return GuiTextureDrawing.ZAsBoolean(arg1, arg3, this.a, this.X, this.y, 20 + (this.j ? this.S - this.MAsInt() : 0));
      }

      void Obf_5819aee9(int arg1, int arg2) {
         boolean flag = this.Q.stream().anyMatch(arg0 -> arg0.M);
         int i = flag ? Math.max(arg1, 160) : arg1;
         if (this.z.yAsDouble() < 0.0) {
            this.z.aAsVoid(i);
         }

         this.y = (int)Math.round(this.z.bAsDouble(i, 200));
         this.Y = 0;

         for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : this.Q) {
            for (GuiWidget guiwidget : modulesearchpanel$type_j.y) {
               guiwidget.Y = this.j && modulesearchpanel$type_j.M && modulesearchpanel$type_j.PAsBoolean(guiwidget);
            }

            this.Y = this.Y + 14 + (modulesearchpanel$type_j.M ? modulesearchpanel$type_j.rAsInt() : 0);
         }

         int j = Math.max(14, arg2 - 46 - this.MAsInt());
         this.S = this.MAsInt() + (this.j ? Math.min(this.Y, j) : 0);
         this.w = Math.clamp((long)this.w, 0, Math.max(0, this.Y - (this.S - this.MAsInt())));
         int k = this.MAsInt() - this.w;

         for (ModuleSearchPanel.Type_j modulesearchpanel$type_j1 : this.Q) {
            modulesearchpanel$type_j1.r = k;
            k += 14;
            if (modulesearchpanel$type_j1.M) {
               k += 2;

               for (GuiWidget guiwidget1 : modulesearchpanel$type_j1.y) {
                  if (guiwidget1.Y) {
                     guiwidget1.bounds(this.a + 4, k, this.y - 8);
                     if (guiwidget1 instanceof SettingWidget settingwidget) {
                        settingwidget.fAsVoid(6, ModuleSearchPanel.this.S.height() - 40);
                     }

                     k += guiwidget1.F + 2;
                  }
               }

               k += 3;
            }
         }
      }

      void PlayerActionHandler(class_332 arg1, int arg2, int arg3, int arg4) {
         int i = 20 + this.S - this.MAsInt();
         GuiTextureDrawing.EmptyActionMarker(arg1, this.a - 1, this.X - 1, this.y + 2, i + 2, -16119286);
         GuiTextureDrawing.EmptyActionMarker(arg1, this.a, this.X, this.y, i, -401337324);
         String s = TextDrawing.mAsString(this.e.J, (int)((this.y - 10) / 1.2F), TextDrawing.Type_x.MEDIUM);
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate(this.a + this.y / 2.0F, this.X + 5);
            arg1.method_51448().scale(1.2F, 1.2F);
            TextDrawing.Obf_863015af(arg1, s, -TextDrawing.mAsInt(s, TextDrawing.Type_x.MEDIUM) / 2, 0, -1, TextDrawing.Type_x.MEDIUM);
         } finally {
            arg1.method_51448().popMatrix();
         }

         if (this.j) {
            int j = arg3 >= this.MAsInt() && arg3 < this.S ? 1 : 0;
            ModuleSearchPanel.Type_j modulesearchpanel$type_j = null;
            if (j != 0) {
               for (ModuleSearchPanel.Type_j modulesearchpanel$type_j1 : this.Q) {
                  if (GuiTextureDrawing.ZAsBoolean(arg2, arg3, this.a, modulesearchpanel$type_j1.r, this.y, 14)) {
                     modulesearchpanel$type_j = modulesearchpanel$type_j1;
                     break;
                  }
               }
            }

            int j1 = this.MAsInt() - this.w;
            if (modulesearchpanel$type_j != null) {
               if (this.f.yAsDouble() < 0.05) {
                  this.F.aAsVoid(modulesearchpanel$type_j.r - j1);
               }

               this.F.bAsDouble(modulesearchpanel$type_j.r - j1, 160);
            }

            double d0 = this.f.bAsDouble(modulesearchpanel$type_j == null ? 0.0 : 1.0, 160);
            arg1.method_44379(this.a, this.MAsInt(), this.a + this.y, this.S);

            try {
               ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();

               for (ModuleSearchPanel.Type_j modulesearchpanel$type_j2 : this.Q) {
                  int k = modulesearchpanel$type_j2.r + 14 + (modulesearchpanel$type_j2.M ? modulesearchpanel$type_j2.rAsInt() : 0);
                  if (k >= this.MAsInt() && modulesearchpanel$type_j2.r <= this.S && modulesearchpanel$type_j2.C.isEnabled()) {
                     GuiTextureDrawing.EmptyActionMarker(arg1, this.a, modulesearchpanel$type_j2.r, this.y, 14, arg4 | 0xFF000000);
                  }
               }

               if (d0 > 0.01) {
                  GuiTextureDrawing.EmptyActionMarker(arg1, this.a, j1 + (int)Math.round(this.F.yAsDouble()), this.y, 14, Obf_fb0f88b2.pAsInt(419430399, d0));
               }

               for (ModuleSearchPanel.Type_j modulesearchpanel$type_j3 : this.Q) {
                  int j2 = modulesearchpanel$type_j3.r + 14 + (modulesearchpanel$type_j3.M ? modulesearchpanel$type_j3.rAsInt() : 0);
                  if (j2 >= this.MAsInt() && modulesearchpanel$type_j3.r <= this.S) {
                     boolean flag = modulesearchpanel$type_j3.C.isEnabled();
                     int l = flag ? Mi.controlInk(arg4 | 0xFF000000) : -1;
                     String s1 = TextDrawing.HAsString(modulesearchpanel$type_j3.C.getDisplayName(), this.y - 14);
                     TextDrawing.UAsVoid(arg1, s1, this.a + (this.y - TextDrawing.UAsInt(s1)) / 2, modulesearchpanel$type_j3.r + 3, l);
                     if (clientpreferences.yAsBoolean(modulesearchpanel$type_j3.C.getName()) && this.e != GuiCategory.FAVORITES) {
                        GuiTextureDrawing.EmptyActionMarker(arg1, this.a + 3, modulesearchpanel$type_j3.r + 5, 3, 3, flag ? l : Obf_fb0f88b2.Obf_fb0f88b2(arg4, 0.9));
                     }

                     if (modulesearchpanel$type_j3.M) {
                        int i1 = modulesearchpanel$type_j3.rAsInt();
                        GuiTextureDrawing.EmptyActionMarker(arg1, this.a, modulesearchpanel$type_j3.r + 14, this.y, i1, 1342177280);
                        GuiTextureDrawing.EmptyActionMarker(arg1, this.a, modulesearchpanel$type_j3.r + 14, 1, i1, arg4 | 0xFF000000);

                        for (GuiWidget guiwidget : modulesearchpanel$type_j3.y) {
                           if (guiwidget.Y) {
                              guiwidget.render(arg1, j != 0 ? arg2 : -1, arg3);
                           }
                        }
                     }
                  }
               }
            } finally {
               arg1.method_44380();
            }

            int k1 = this.S - this.MAsInt();
            if (this.Y > k1 && k1 > 0) {
               int l1 = Math.max(12, k1 * k1 / this.Y);
               int i2 = k1 - l1;
               int k2 = this.MAsInt() + (int)Math.round(i2 * ((double)this.w / (this.Y - k1)));
               GuiTextureDrawing.EmptyActionMarker(arg1, this.a + this.y - 2, k2, 2, l1, Obf_fb0f88b2.Obf_fb0f88b2(arg4, 0.8));
            }
         }
      }

      String aAsString(int arg1, int arg2) {
         if (arg2 < this.MAsInt()) {
            return "Drag to move · Right click folds " + this.e.J;
         } else {
            for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : this.Q) {
               if (GuiTextureDrawing.ZAsBoolean(arg1, arg2, this.a, modulesearchpanel$type_j.r, this.y, 14)) {
                  String s = modulesearchpanel$type_j.C.getDescription();
                  return s.isBlank() ? modulesearchpanel$type_j.C.getDisplayName() : s;
               }

               if (modulesearchpanel$type_j.M) {
                  for (GuiWidget guiwidget : modulesearchpanel$type_j.y) {
                     if (guiwidget.Y && guiwidget.contains(arg1, arg2)) {
                        return guiwidget instanceof SettingWidget settingwidget ? settingwidget.SAsString() : "";
                     }
                  }
               }
            }

            return "";
         }
      }

      boolean tAsBoolean(double arg1, double arg3, int arg5) {
         if (arg3 < this.MAsInt()) {
            if (arg5 == 0) {
               ModuleSearchPanel.this.sAsVoid();
               ModuleSearchPanel.this.O = this;
               ModuleSearchPanel.this.n = (int)Math.round(arg1) - this.a;
               ModuleSearchPanel.this.i = (int)Math.round(arg3) - this.X;
            } else if (arg5 == 1) {
               this.j = !this.j;
               ModuleSearchPanel.this.yAsVoid(this);
               ModuleSearchPanel.this.pAsVoid();
               GuiSounds.rAsVoid(this.j ? GuiSounds.Type_o.SETTINGS_OPEN : GuiSounds.Type_o.SETTINGS_CLOSE);
            }

            return true;
         } else if (this.j && !(arg3 >= this.S)) {
            for (ModuleSearchPanel.Type_j modulesearchpanel$type_j : this.Q) {
               if (GuiTextureDrawing.ZAsBoolean(arg1, arg3, this.a, modulesearchpanel$type_j.r, this.y, 14)) {
                  modulesearchpanel$type_j.qAsVoid(arg5);
                  return true;
               }

               if (modulesearchpanel$type_j.M) {
                  for (GuiWidget guiwidget : modulesearchpanel$type_j.y) {
                     if (guiwidget.Y && guiwidget.contains(arg1, arg3)) {
                        ModuleSearchPanel.this.mAsVoid(guiwidget);
                        if (guiwidget.click(arg1, arg3, arg5)) {
                           ModuleSearchPanel.this.t = guiwidget;
                        }

                        return true;
                     }
                  }
               }
            }

            ModuleSearchPanel.this.sAsVoid();
            return true;
         } else {
            return true;
         }
      }
   }
}
