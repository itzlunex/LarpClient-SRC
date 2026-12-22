package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;

abstract class SettingsPanel extends GuiPanel {
   protected ClickGuiScreen i;
   protected Xm P;
   protected final List<GuiWidget> l = new ArrayList<>();
   protected final List<ActionButton> E = new ArrayList<>();
   protected int s;
   protected int H;
   protected int k;
   protected int r;
   protected int S;
   protected int X;
   protected boolean O;
   protected String W;
   protected String C = "";
   protected String T = "";
   private final List<ActionButton> R = new ArrayList<>();
   private final List<ActionButton> N = new ArrayList<>();
   private final ActionButton n = new ActionButton("", this::dismissDialog);
   private List<String> J = List.of();
   private List<String> a = List.of();
   private int M;
   private int c;
   private int B;
   private int x;
   private final W2 d = new W2(1.0);
   private final W2 z = new W2(0.0);
   private final W2 q = new W2(0.0);
   private final W2 g = new W2(0.0);
   private boolean D;
   private boolean v;
   private boolean h;
   private static final int m = 300;
   private static final int V = 14;
   private static final int K = 20;

   protected final void sAsVoid() {
      this.d.aAsVoid(0.0);
      this.d.bAsDouble(1.0, 200);
   }

   protected double revealAmount() {
      return this.d.bAsDouble(1.0, 200);
   }

   SettingsPanel(String arg1) {
      super(arg1);
      this.W = arg1;
      this.n.e = true;
      this.n.q = "x";
      this.n.F = 18;
      this.n.Y = false;
   }

   final void AAsVoid(ClickGuiScreen arg1, Xm arg2) {
      this.i = arg1;
      this.P = arg2;
      this.method_25423(arg1.field_22789, arg1.field_22790);
      this.sAsVoid();
   }

   void hAsVoid(Xm arg1) {
      if (this.P == null || this.P.width() != arg1.width() || this.P.height() != arg1.height()) {
         this.D = false;
      }

      this.P = arg1;
      this.layout();
   }

   protected abstract void build();

   protected void method_25426() {
      this.build();
   }

   protected void JDoubleOps() {
      this.yAsVoid();
      this.l.clear();
      this.E.clear();
      this.R.clear();
      this.N.clear();
      this.C = this.T = "";
      this.AAsVoid(this.n);
   }

   protected void dismissDialog() {
   }

   protected ActionButton fAsQo(String arg1, Runnable arg2) {
      ActionButton actionbutton = new ActionButton(arg1, arg2);
      actionbutton.l = true;
      actionbutton.F = 20;
      this.R.add(actionbutton);
      this.AAsVoid(actionbutton);
      return actionbutton;
   }

   protected ActionButton tAsQo(String arg1, String arg2, Runnable arg3) {
      ActionButton actionbutton = this.MAsQo(arg1, arg3);
      actionbutton.e = true;
      actionbutton.p = false;
      actionbutton.E = arg2;
      actionbutton.F = 30;
      this.N.add(actionbutton);
      return actionbutton;
   }

   protected void PlayerActionHandler() {
      this.AAsVoid(new SettingsPanel.Type_q());
   }

   private boolean bAsBoolean(GuiWidget arg1) {
      return arg1 == this.n || arg1 instanceof ActionButton actionbutton && this.R.contains(actionbutton);
   }

   protected void AAsVoid(GuiWidget arg1) {
      this.l.add(arg1);
      this.Q.add(arg1);
   }

   protected void kAsVoid(String arg1) {
      this.AAsVoid(new SettingsPanel.Type_n(arg1));
   }

   protected void QAsVoid(Supplier<String> arg1) {
      this.AAsVoid(new SettingsPanel.Type_n(arg1));
   }

   protected ActionButton MAsQo(String arg1, Runnable arg2) {
      ActionButton actionbutton = new ActionButton(arg1, arg2);
      actionbutton.p = arg1.equals("Load") || arg1.startsWith("Save") || arg1.equals("Fetch preview");
      actionbutton.A = arg1.startsWith("Delete");
      this.AAsVoid(actionbutton);
      return actionbutton;
   }

   protected void pAsVoid(String arg1, boolean arg2, Runnable arg3) {
      ActionButton actionbutton = new ActionButton(arg1, arg3);
      actionbutton.e = true;
      actionbutton.N = true;
      actionbutton.i = arg2;
      this.E.add(actionbutton);
      this.Q.add(actionbutton);
   }

   protected int bodyTop() {
      return this.P.bodyTop() + 28;
   }

   protected void layout() {
      int i = this.P.contentX();
      int j = Math.max(1, (this.P.right() - i) / Math.max(1, this.E.size()));

      for (ActionButton actionbutton : this.E) {
         int k = Math.min(j, Math.max(62, TextDrawing.UAsInt(actionbutton.X) + 20));
         actionbutton.bounds(i, this.P.top() + 12, k - 4);
         actionbutton.F = 24;
         i += k;
      }

      this.n.Y = this.O;
      if (this.O) {
         this.lAsVoid();
      } else {
         this.H = this.P.contentX();
         this.r = this.P.right();
         this.k = this.bodyTop();
         this.S = this.P.bottom();
         this.iAsVoid();
      }
   }

   private void lAsVoid() {
      int i = this.P.bodyTop() + 8;
      int j = Math.max(1, this.P.bottom() - 8 - i);
      int k = this.P.right() - this.P.contentX();
      this.B = Math.max(1, Math.min(300, k - 16));
      this.M = this.P.contentX() + (k - this.B) / 2;
      this.H = this.M + 14 - 8;
      this.r = this.M + this.B - 14 + 12;
      int l = Math.max(1, this.B - 28 - 22);
      this.J = this.C.isEmpty() ? List.of() : OAsList(this.C, l, arg0 -> TextDrawing.jAsInt(arg0, TextDrawing.Type_s.TITLE));
      this.a = this.T.isEmpty() ? List.of() : OAsList(this.T, l, arg0 -> TextDrawing.jAsInt(arg0, TextDrawing.Type_s.HELP));
      int i1 = 14
         + Math.max(
            14, this.J.size() * (TextDrawing.Type_s.TITLE.zAsInt() + 3) + (this.a.isEmpty() ? 0 : 1 + this.a.size() * (TextDrawing.Type_s.HELP.zAsInt() + 3))
         )
         + 8;
      this.QuaternionDoubleMath();
      int j1 = Math.max(0, this.X - 4);
      int k1 = this.R.isEmpty() ? 10 : 46;
      this.x = Math.min(j, i1 + j1 + k1);
      this.c = i + (j - this.x) * 2 / 5 + (int)Math.round((1.0 - this.revealAmount()) * 6.0);
      this.k = this.c + i1;
      this.S = Math.max(this.k, this.c + this.x - k1);
      this.nAsVoid(0);
      this.n.bounds(this.M + this.B - 14 - 18 + 4, this.c + 14 - 4, 18);
      int l1 = this.c + this.x - 14 - 20;
      List<Integer> list = this.R.stream().map(arg0 -> Math.max(64, TextDrawing.jAsInt(arg0.X, TextDrawing.Type_s.HELP) + 24)).toList();
      int i2 = Math.max(0, this.R.size() - 1) * 6;
      int j2 = list.stream().mapToInt(Integer::intValue).sum();
      double d0 = Math.min(1.0, (double)Math.max(1, this.B - 28 - i2) / Math.max(1, j2));
      int k2 = this.M + this.B - 14;

      for (int l2 = this.R.size() - 1; l2 >= 0; l2--) {
         int i3 = Math.max(1, (int)(list.get(l2).intValue() * d0));
         k2 -= i3;
         this.R.get(l2).bounds(k2, l1, i3);
         k2 -= 6;
      }
   }

   protected final void iAsVoid() {
      if (!this.layoutCustomContent()) {
         this.QuaternionDoubleMath();
         this.nAsVoid((int)Math.round((1.0 - this.revealAmount()) * 6.0));
      }
   }

   private void QuaternionDoubleMath() {
      this.X = 0;

      for (GuiWidget guiwidget : this.l) {
         if (!this.bAsBoolean(guiwidget)) {
            guiwidget.Y = this.componentShown(guiwidget);
            if (!guiwidget.Y) {
               guiwidget.hAsVoid();
            } else {
               guiwidget.bounds(this.H + 8, 0, Math.max(1, this.r - this.H - 20));
               if (this.O && guiwidget instanceof ActionButton actionbutton && this.N.contains(actionbutton)) {
                  guiwidget.k -= 8;
                  guiwidget.V += 16;
               }

               if (guiwidget instanceof SettingsPanel.Type_n settingspanel$type_n) {
                  if (this.O) {
                     settingspanel$type_n.k -= 4;
                  }

                  settingspanel$type_n.AAsVoid();
               }
            }
         }
      }

      int i = 0;

      while (i < this.l.size()) {
         GuiWidget guiwidget1 = this.l.get(i);
         if (!guiwidget1.Y || this.bAsBoolean(guiwidget1)) {
            i++;
         } else if (guiwidget1 instanceof SettingWidget settingwidget1 && settingwidget1.LAsBoolean()) {
            ArrayList<SettingWidget> arraylist;
            for (arraylist = new ArrayList<>(); i < this.l.size(); i++) {
               if (!(this.l.get(i) instanceof SettingWidget settingwidget) || !settingwidget.LAsBoolean()) {
                  break;
               }

               if (settingwidget.Y) {
                  arraylist.add(settingwidget);
               }
            }

            PetMaterialCache.Type_u j$type_u = PetMaterialCache.LAsJ_Type_u(Math.max(1, this.r - this.H - 20), arraylist.stream().map(SettingWidget::GAsInt).toList());

            for (int j = 0; j < arraylist.size(); j++) {
               PetMaterialCache.Type_m j$type_m = j$type_u.cells().get(j);
               arraylist.get(j).bounds(this.H + 8 + j$type_m.x(), this.X + j$type_m.y(), j$type_m.width());
            }

            this.X = this.X + j$type_u.height() + 4;
         } else {
            guiwidget1.x = this.X;
            this.X = this.X + guiwidget1.F + 4;
            i++;
         }
      }
   }

   private void nAsVoid(int arg1) {
      int i = this.X - (this.O ? 4 : 0) - (this.S - this.k);
      this.s = Math.clamp((long)this.s, 0, Math.max(0, i));
      if (!this.D) {
         this.z.aAsVoid(this.s);
         this.D = true;
      }

      int j = (int)Math.round(this.z.bAsDouble(this.s, 150));
      int k = this.k - j + arg1;

      for (GuiWidget guiwidget : this.l) {
         if (guiwidget.Y && !this.bAsBoolean(guiwidget)) {
            guiwidget.x += k;
            if (guiwidget instanceof SettingWidget settingwidget) {
               settingwidget.fAsVoid(this.P.top() + 12, this.S);
            }
         }
      }
   }

   protected boolean componentShown(GuiWidget arg1) {
      return arg1 instanceof SettingWidget settingwidget
         ? settingwidget.vAsBoolean()
         : !(arg1 instanceof SectionHeaderWidget sectionheaderwidget && !sectionheaderwidget.nAsBoolean());
   }

   protected boolean layoutCustomContent() {
      return false;
   }

   protected boolean aAsBoolean() {
      return true;
   }

   protected boolean dAsBoolean() {
      return true;
   }

   protected int titleX() {
      return this.P.contentX() + 8;
   }

   protected int titleY() {
      return this.P.bodyTop() + 8;
   }

   protected void renderExtra(class_332 arg1, int arg2, int arg3) {
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      if (!this.horizontalInput(arg2)) {
         arg2 = -1;
      }

      if (this.O != this.h) {
         this.sAsVoid();
         this.h = this.O;
      }

      this.layout();

      for (ActionButton actionbutton : this.E) {
         if (actionbutton.i) {
            if (!this.v) {
               this.q.aAsVoid(actionbutton.k);
               this.g.aAsVoid(actionbutton.V);
               this.v = true;
            }

            int i = (int)Math.round(this.q.bAsDouble(actionbutton.k, 200));
            int j = (int)Math.round(this.g.bAsDouble(actionbutton.V, 200));
            int k = AutoCloseableResource.hAsBoolean() ? AutoCloseableResource.WAsInt(i, AutoCloseableResource.m) : Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.75);
            GuiDrawing.HAsVoid(arg1, i + 7, actionbutton.x + actionbutton.F, Math.max(1, j - 14), 2.0F, 1.0F, 4.0F, Obf_fb0f88b2.Obf_fb0f88b2(k, 0.45));
            GuiDrawing.EmptyActionMarker(arg1, i + 7, actionbutton.x + actionbutton.F, Math.max(1, j - 14), 2, 1, k);
         }
      }

      for (ActionButton actionbutton1 : this.E) {
         actionbutton1.render(arg1, this.O ? -1 : arg2, arg3);
      }

      if (this.dAsBoolean()) {
         TextDrawing.NAsVoid(
            arg1,
            TextDrawing.zAsString(this.W, Math.max(1, this.r - this.titleX() - 32), TextDrawing.Type_s.TITLE),
            this.titleX(),
            this.titleY(),
            AutoCloseableResource.u,
            TextDrawing.Type_s.TITLE
         );
      }

      this.renderExtra(arg1, this.O ? -1 : arg2, arg3);
      if (this.O) {
         this.qAsVoid(arg1, arg2, arg3);
      }

      arg1.method_44379(this.H, this.k, this.r, this.S);

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(this.revealAmount())) {
         for (GuiWidget guiwidget : this.l) {
            if (this.aAsBoolean() && guiwidget.Y && !this.bAsBoolean(guiwidget) && guiwidget.x + guiwidget.F > this.k && guiwidget.x < this.S) {
               guiwidget.render(arg1, arg3 >= this.k && arg3 < this.S ? arg2 : -1, arg3);
            }
         }
      } finally {
         arg1.method_44380();
      }

      int lx = this.S - this.k;
      if (this.aAsBoolean()) {
         GuiDrawing.aAsVoid(arg1, this.r - 3, this.k, Math.max(1, lx), this.X - (this.O ? 4 : 0), (int)Math.round(this.z.yAsDouble()));
      }

      if (this.O) {
         try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(this.revealAmount())) {
            if (this.X - 4 > lx) {
               int i1 = Obf_fb0f88b2.pAsInt(AutoCloseableResource.I, 1.2);
               if (this.s > 0) {
                  GuiDrawing.EmptyActionMarker(arg1, this.M + 14, this.k - 1, this.B - 28, 1, 0, i1);
               }

               GuiDrawing.EmptyActionMarker(arg1, this.M + 14, this.S, this.B - 28, 1, 0, i1);
            }

            this.n.render(arg1, arg2, arg3);

            for (ActionButton actionbutton2 : this.R) {
               actionbutton2.render(arg1, arg2, arg3);
            }
         }
      }

      if (this.renderPopupInline()) {
         this.ChunkRegionHelper(arg1, arg2, arg3);
      }
   }

   private void qAsVoid(class_332 arg1, int arg2, int arg3) {
      double d0 = this.revealAmount();
      GuiDrawing.EmptyActionMarker(
         arg1, this.P.contentX(), this.P.bodyTop(), this.P.right() - this.P.contentX(), this.P.bottom() - this.P.bodyTop(), AutoCloseableResource.l, Obf_fb0f88b2.pAsInt(-1728053248, d0)
      );
      RoundedShapePipeline.EmptyActionMarker(arg1, this.M, this.c + 3, this.B, this.x, AutoCloseableResource.l, 16.0F, Obf_fb0f88b2.pAsInt(805306368, d0), Obf_fb0f88b2.pAsInt(1342177280, d0));
      GuiDrawing.PAsVoid(arg1, this.M, this.c, this.B, this.x, AutoCloseableResource.l, Obf_fb0f88b2.pAsInt(AutoCloseableResource.V, d0), 0.0);

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(d0)) {
         int i = this.c + 14;

         for (String s : this.J) {
            TextDrawing.NAsVoid(arg1, s, this.M + 14, i, AutoCloseableResource.u, TextDrawing.Type_s.TITLE);
            i += TextDrawing.Type_s.TITLE.zAsInt() + 3;
         }

         i++;

         for (String s1 : this.a) {
            TextDrawing.NAsVoid(arg1, s1, this.M + 14, i, AutoCloseableResource.e, TextDrawing.Type_s.HELP);
            i += TextDrawing.Type_s.HELP.zAsInt() + 3;
         }
      }
   }

   private boolean hAsBoolean(double arg1, double arg3) {
      return this.O
         && !GuiTextureDrawing.ZAsBoolean(arg1, arg3, this.M, this.c, this.B, this.x)
         && arg1 >= this.P.contentX()
         && arg1 < this.P.right()
         && arg3 >= this.P.top()
         && arg3 < this.P.bottom();
   }

   protected boolean renderPopupInline() {
      return true;
   }

   final void ChunkRegionHelper(class_332 arg1, int arg2, int arg3) {
      SettingWidget settingwidget = this.AAsQf();
      if (settingwidget != null) {
         settingwidget.oAsVoid(arg1, this.horizontalInput(arg2) ? arg2 : -1, arg3);
      }
   }

   private SettingWidget AAsQf() {
      for (GuiWidget guiwidget : this.l) {
         if (guiwidget instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
            return settingwidget;
         }
      }

      return null;
   }

   @Override
   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      if (!this.horizontalInput(arg2)) {
         return false;
      } else if (!super.accepts(arg1, arg2, arg4)) {
         return false;
      } else if (this.O && !this.l.contains(arg1)) {
         return false;
      } else {
         return this.bAsBoolean(arg1)
            ? this.O
            : !this.l.contains(arg1) || this.aAsBoolean() && arg4 >= this.k && arg4 < this.S && arg2 >= this.H && arg2 < this.r;
      }
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      this.layout();
      SettingWidget settingwidget = this.AAsQf();
      if (settingwidget == null) {
         if (arg1.method_74245() == 0
            && this.hAsBoolean(arg1.comp_4798(), arg1.comp_4799())
            && this.horizontalInput(arg1.comp_4798())
            && this.l.stream().noneMatch(arg0 -> arg0 instanceof TextInputWidget)) {
            this.dismissDialog();
            return true;
         } else {
            return super.method_25402(arg1, arg2);
         }
      } else {
         if (this.horizontalInput(arg1.comp_4798()) && settingwidget.uAsBoolean(arg1.comp_4798(), arg1.comp_4799())) {
            settingwidget.oAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245());
            this.t = settingwidget;
         } else {
            settingwidget.QuaternionDoubleMath();
         }

         return true;
      }
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      SettingWidget settingwidget = this.AAsQf();
      if (settingwidget != null) {
         if (this.horizontalInput(arg1) && settingwidget.uAsBoolean(arg1, arg3)) {
            settingwidget.PlayerActionHandler(arg7);
         }

         return true;
      } else if (this.horizontalInput(arg1) && this.aAsBoolean() && !(arg1 < this.H) && !(arg1 >= this.r) && !(arg3 < this.k) && !(arg3 >= this.S)) {
         this.s -= (int)(arg7 * 27.0);
         this.layout();
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void focusChanged(GuiWidget arg1) {
      if (this.l.contains(arg1)) {
         if (arg1.x < this.k) {
            this.s = this.s - (this.k - arg1.x);
         } else if (arg1.x + arg1.F > this.S) {
            this.s = this.s + (arg1.x + arg1.F - this.S);
         }

         this.z.aAsVoid(this.s);
         this.layout();
      }
   }

   protected void Obf_863015af(GuiWidget arg1) {
      this.b = arg1;
      arg1.y = arg1.Q = true;
   }

   protected boolean horizontalInput(double arg1) {
      return true;
   }

   List<GuiWidget> qAsList() {
      return this.Q.stream().filter(arg1 -> arg1.Y && arg1.B && (!this.l.contains(arg1) || this.aAsBoolean()) && (!this.O || this.l.contains(arg1))).toList();
   }

   GuiWidget YAsQb() {
      return this.b;
   }

   void fAsVoid() {
      if (this.b != null) {
         this.b.hAsVoid();
      }

      this.b = this.t = null;
   }

   void ItemStackHelper(GuiWidget arg1) {
      this.Obf_863015af(arg1);
      this.focusChanged(arg1);
   }

   void suspend() {
      this.yAsVoid();
   }

   String VAsString(int arg1, int arg2) {
      if (this.O) {
         return "";
      } else if (this.b instanceof SettingWidget settingwidget && this.b.Q) {
         return settingwidget.SAsString();
      } else if (this.horizontalInput(arg1) && arg2 >= this.k && arg2 < this.S) {
         for (GuiWidget guiwidget : this.l) {
            if (guiwidget instanceof SettingWidget settingwidget1 && settingwidget1.contains(arg1, arg2)) {
               return settingwidget1.SAsString();
            }
         }

         return "";
      } else {
         return "";
      }
   }

   boolean TAsBoolean() {
      return this.O || this.AAsQf() != null;
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      SettingWidget settingwidget = this.AAsQf();
      if (arg1.comp_4795() == 256 && settingwidget != null) {
         settingwidget.QuaternionDoubleMath();
         return true;
      } else if (arg1.comp_4795() == 258) {
         List list = this.qAsList();
         int i = (arg1.comp_4797() & 1) != 0 ? -1 : 1;
         int j = this.b == null ? (i > 0 ? -1 : 0) : list.indexOf(this.b);
         this.fAsVoid();
         if (!list.isEmpty()) {
            this.ItemStackHelper((GuiWidget)list.get(Math.floorMod(j + i, list.size())));
         }

         return true;
      } else {
         return super.method_25404(arg1);
      }
   }

   public void method_25419() {
      this.i.method_25419();
   }

   static List<String> OAsList(String arg0, int arg1, ToIntFunction<String> arg2) {
      ArrayList arraylist = new ArrayList();

      for (String s : arg0.split("\n", -1)) {
         String s1 = s;

         while (!s1.isEmpty() && arg2.applyAsInt(s1) > arg1) {
            int i = s1.length();

            while (i > Character.charCount(s1.codePointAt(0)) && arg2.applyAsInt(s1.substring(0, i)) > arg1) {
               i = s1.offsetByCodePoints(i, -1);
            }

            int j = s1.lastIndexOf(32, i - 1);
            if (j > 0) {
               i = j + 1;
            }

            arraylist.add(s1.substring(0, i));
            s1 = s1.substring(i);
         }

         arraylist.add(s1);
      }

      return arraylist;
   }

   private static final class Type_n extends GuiWidget {
      private final Supplier<String> S;
      private List<String> c = List.of();
      private int D = -1;
      private String X;

      Type_n(String arg1) {
         this(() -> arg1);
      }

      Type_n(Supplier<String> arg1) {
         this.S = arg1;
         this.B = false;
      }

      void AAsVoid() {
         String s = this.S.get();
         if (this.D != this.V || !s.equals(this.X)) {
            this.D = this.V;
            this.X = s;
            this.c = SettingsPanel.OAsList(s, this.V - 8, TextDrawing::UAsInt);
            this.F = Math.max(22, this.c.size() * 12 + 6);
         }
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         for (int i = 0; i < this.c.size(); i++) {
            TextDrawing.UAsVoid(arg1, this.c.get(i), this.k + 4, this.x + 4 + i * 12, AutoCloseableResource.e);
         }
      }
   }

   private static final class Type_q extends GuiWidget {
      Type_q() {
         this.B = false;
         this.F = 5;
      }

      @Override
      public void render(class_332 arg1, int arg2, int arg3) {
         GuiDrawing.EmptyActionMarker(arg1, this.k, this.x + 2, Math.max(1, this.V), 1, 0, Obf_fb0f88b2.pAsInt(AutoCloseableResource.I, 1.2));
      }
   }
}
