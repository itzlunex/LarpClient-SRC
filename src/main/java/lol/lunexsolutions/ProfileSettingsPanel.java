package lol.lunexsolutions;

import com.google.gson.JsonObject;
import lol.lunexsolutions.module.Module;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.class_11908;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class ProfileSettingsPanel extends SettingsPanel {
   final PlatformService PlayerInputHelper = PlatformService.x;
   final ProfileManager wv = LunexSolutions.CAsLunexSolutions().fAsBo();
   final ProfileImportPreview wI = new ProfileImportPreview(this);
   private final Bv p = new Bv(this);
   String Z = "";
   String Y = "";
   String G = "";
   boolean Wg;
   boolean wf;
   private boolean Ww;
   private boolean wU;
   private String wX = "";
   private String L = "";
   private Runnable o;
   private Runnable f;
   private String A = "";
   private String wo = "Confirm";
   private String AnimationStateTracker = "";
   private String U = "Cancel";
   private boolean wO;
   private final List<ActionButton> w = new ArrayList<>();
   private final List<ActionButton> e = new ArrayList<>();
   private final Map<ActionButton, List<ActionButton>> wT = new LinkedHashMap<>();
   private TextInputWidget wB;
   private TextInputWidget wA;
   private TextInputWidget wY;
   private int u;
   private int j;
   private int y = 62;
   private final W2 F = new W2(0.0);
   private final Dr<JsonObject> I = new Dr<>(var1x -> this.JAsMinecraftClient().execute(var1x), this::fAsBoolean);

   ProfileSettingsPanel(ClickGuiScreen arg1) {
      super("Configs");
      this.i = arg1;
   }

   private boolean fAsBoolean() {
      return this.JAsMinecraftClient().field_1755 == this.i && this.i.cAsBoolean(this);
   }

   List<Module> oAsList() {
      return LunexSolutions.CAsLunexSolutions().mAsF().NAsList();
   }

   class_310 JAsMinecraftClient() {
      return this.i.mAsMinecraftClient();
   }

   void nAsVoid(GuiWidget arg1) {
      this.Q.add(arg1);
   }

   protected void text(String arg1) {
      super.kAsVoid(arg1);
   }

   ActionButton OAsQo(String arg1, Runnable arg2) {
      return this.MAsQo(arg1, () -> {
         if (!this.Wg) {
            this.NAsVoid(arg2);
         }
      });
   }

   protected ActionButton option(String arg1, String arg2, Runnable arg3) {
      return super.tAsQo(arg1, arg2, () -> {
         if (!this.Wg) {
            this.NAsVoid(arg3);
         }
      });
   }

   ActionButton rAsQo(String arg1, Runnable arg2) {
      return this.fAsQo(arg1, () -> {
         if (!this.Wg) {
            this.NAsVoid(arg2);
         }
      });
   }

   void QAsVoid(String arg1, String arg2) {
      this.C = arg1;
      this.T = arg2;
   }

   TextInputWidget tAsQq(String arg1, String arg2, int arg3, Consumer<String> arg4) {
      TextInputWidget textinputwidget = new TextInputWidget(arg1, arg4, arg3);
      textinputwidget.W = arg2;
      this.AAsVoid(textinputwidget);
      return textinputwidget;
   }

   void ItemStackHelper(String arg1, String arg2, boolean arg3, Runnable arg4) {
      ActionButton actionbutton = new ActionButton(arg1, () -> {
         if (!this.Wg) {
            this.Y = "";
            this.sAsVoid();
            this.NAsVoid(arg4);
         }
      });
      actionbutton.e = true;
      actionbutton.K = true;
      actionbutton.E = arg2;
      actionbutton.i = arg2.equals("Active");
      this.w.add(actionbutton);
      this.Q.add(actionbutton);
   }

   void QAsVoid(String arg1, Runnable arg2) {
      if (!this.w.isEmpty()) {
         ActionButton actionbutton = this.w.getLast();
         ActionButton actionbutton1 = new ActionButton(arg1, () -> {
            if (!this.Wg) {
               this.NAsVoid(arg2);
            }
         });
         actionbutton1.p = arg1.equals("Load") || arg1.equals("Update");
         actionbutton1.A = arg1.equals("Delete");
         actionbutton1.l = true;
         this.wT.computeIfAbsent(actionbutton, arg0 -> new ArrayList<>()).add(actionbutton1);
         this.Q.add(actionbutton1);
      }
   }

   private void JDoubleOps(String arg1, Runnable arg2) {
      ActionButton actionbutton = new ActionButton(arg1, () -> {
         if (!this.Wg) {
            this.NAsVoid(arg2);
         }
      });
      actionbutton.e = true;
      this.e.add(actionbutton);
      this.Q.add(actionbutton);
   }

   private void NAsVoid(Runnable arg1) {
      try {
         arg1.run();
      } catch (IllegalArgumentException illegalargumentexception) {
         this.Z = illegalargumentexception.getMessage();
         ClientLog.oAsVoid("Config", "Config action rejected: {}", this.Z);
         this.build();
      } catch (RuntimeException runtimeexception) {
         this.Z = "The operation could not be completed. Try again.";
         ClientLog.lAsVoid("Config", "Config action failed", runtimeexception);
         this.build();
      }
   }

   @Override
   protected void build() {
      this.JDoubleOps();
      this.w.clear();
      this.e.clear();
      this.wT.clear();
      this.wA = this.wY = null;
      this.O = this.Ww || this.wf || this.wI.m != null || this.o != null || !this.wX.isEmpty() || this.WAsBoolean();
      this.pAsVoid("My Configs", !this.wU, () -> this.EAsVoid("My Configs"));
      this.pAsVoid("Discover", this.wU, () -> this.EAsVoid("Discover"));
      this.wB = new TextInputWidget(this.wU ? "Search this page of configs..." : "Search configs...", var1x -> {
         if (this.wU) {
            this.p.k = var1x;
            this.p.c = System.currentTimeMillis() + 180L;
         } else {
            this.G = var1x;
            this.VAsVoid();
         }
      }, 80);
      this.wB.W = this.wU ? this.p.k : this.G;
      this.Q.add(this.wB);
      if (!this.wU) {
         this.JDoubleOps("Save as new config", () -> this.WAsVoid("New", ""));
         this.JDoubleOps("Import config", () -> {
            this.wf = true;
            this.s = 0;
            this.build();
            if (this.wY != null) {
               this.Obf_863015af(this.wY);
            }
         });
         if (this.P != null && !this.P.columns()) {
            this.JDoubleOps("More", () -> {
               this.Ww = true;
               this.s = 0;
               this.build();
            });
         } else {
            this.JDoubleOps("Refresh shared", () -> this.wI.Obf_863015af(false));
            if (this.PlayerInputHelper.SAsBoolean()) {
               this.JDoubleOps(this.wI.W ? "Regular storage" : "Experimental storage", this::WAsVoid);
            }
         }

         if (!this.Y.isEmpty()) {
            this.JDoubleOps("Copy share code", () -> {
               this.JAsMinecraftClient().field_1774.method_1455(this.Y);
               this.Z = "Share code copied to clipboard.";
            });
         }
      } else {
         this.JDoubleOps("Refresh", this.p::ItemStackHelper);
         this.JDoubleOps("Previous", () -> {
            if (this.p.y > 0) {
               this.p.y = Math.max(0, this.p.y - 30);
               this.p.ItemStackHelper();
            }
         });
         this.JDoubleOps("Next", () -> {
            if (this.p.y + 30 < this.p.F) {
               this.p.y += 30;
               this.p.ItemStackHelper();
            }
         });
         this.e.get(1).B = this.p.y > 0;
         this.e.get(2).B = this.p.y + 30 < this.p.F;
      }

      if (this.wU) {
         this.p.vAsVoid();
      } else {
         this.wI.yAsVoid();
      }

      if (this.Ww) {
         this.QAsVoid("Shared configs", "");
         this.option("Refresh shared", "Add your uploaded configs to this list", () -> {
            this.Ww = false;
            this.wI.Obf_863015af(false);
         });
         if (this.PlayerInputHelper.SAsBoolean()) {
            this.option(
               this.wI.W ? "Regular storage" : "Experimental storage",
               this.wI.W ? "Show your regular shared configs" : "Show configs in experimental storage",
               () -> {
                  this.Ww = false;
                  this.WAsVoid();
               }
            );
         }
      } else if (this.o != null) {
         int i = this.A.indexOf(10);
         this.QAsVoid(i < 0 ? this.A : this.A.substring(0, i), "");
         if (i >= 0) {
            this.text(this.A.substring(i + 1));
         }

         this.rAsQo(this.U, () -> {
            this.o = this.f = null;
            this.build();
         });
         if (this.f != null) {
            this.rAsQo(this.AnimationStateTracker, () -> this.QuaternionDoubleMath(this.f));
         }

         ActionButton actionbutton = this.rAsQo(this.wo, () -> this.QuaternionDoubleMath(this.o));
         actionbutton.p = true;
         actionbutton.A = this.wO;
      } else if (this.wI.m != null) {
         this.wI.DAsVoid();
      } else if (this.wf) {
         this.QAsVoid("Import config", "Paste a share code. Nothing loads until you confirm.");
         this.wY = this.wI.cAsQq();
         this.rAsQo("Cancel", () -> {
            this.wf = false;
            this.build();
         });
         this.rAsQo("Fetch preview", () -> this.wI.oAsVoid(ProfileShareCodec.lAsString(this.wI.d))).p = true;
      } else if (!this.wX.isEmpty()) {
         String s = this.wX;
         switch (s) {
            case "New":
               this.QAsVoid("Save as new config", "Saves your current settings. Nothing is loaded.");
               break;
            case "Duplicate":
               this.QAsVoid("Duplicate “" + this.wI.S + "”", "Name the copy.");
               break;
            default:
               this.QAsVoid(this.wX + " “" + this.wI.S + "”", "");
         }

         this.wA = this.tAsQq("Config name", this.L, 32, var1x -> this.L = var1x);
         this.rAsQo("Cancel", () -> {
            this.wX = "";
            this.build();
         });
         this.rAsQo(this.wX.equals("Rename") ? "Rename" : "Save", this::QAsVoid).p = true;
      } else if (this.wU) {
         this.p.hAsVoid();
      } else {
         this.wI.jAsVoid();
      }

      this.W = this.wU ? "Discover" : "My Configs";

      for (GuiWidget guiwidget : this.Q) {
         if (!(guiwidget instanceof SectionHeaderWidget)) {
            guiwidget.B = guiwidget.B & !this.Wg;
         }
      }

      if (this.P != null) {
         this.layout();
      }
   }

   private void WAsVoid() {
      this.wI.W = !this.wI.W;
      this.wI.XVoidOps();
      this.wI.D = List.of();
      this.wI.Obf_863015af(false);
   }

   void EAsVoid() {
      this.VAsVoid();
   }

   private void VAsVoid() {
      int i = this.wB != null && this.wB.y ? 1 : 0;
      this.u = 0;
      this.build();
      if (i != 0) {
         this.Obf_863015af(this.wB);
      }
   }

   void WAsVoid(String arg1, String arg2) {
      this.wX = arg1;
      this.L = arg2;
      this.s = 0;
      this.build();
      if (this.wA != null) {
         this.Obf_863015af(this.wA);
      }
   }

   private void QAsVoid() {
      this.i.HAsVoid();
      String s = ProfileCodec.IAsString(this.L);

      try {
         if (this.wX.equals("Rename")) {
            this.wv.pAsVoid(this.wI.S, s);
         } else if (this.wX.equals("Duplicate")) {
            this.wv.DAsVoid(this.wI.S, s);
         } else {
            this.wv.uAsVoid(s, false);
         }

         this.wI.S = s;
         this.wX = "";
         this.Z = "Saved " + s;
         this.build();
      } catch (IOException ioexception) {
         this.Z = ioexception.getMessage();
         ClientLog.oAsVoid("Config", "Config {} failed: {}", this.wX, ioexception.toString());
         this.build();
      }
   }

   void EAsVoid(String arg1) {
      if (!this.Wg) {
         this.sAsVoid();
         this.wU = arg1.equals("Discover");
         this.wI.m = null;
         this.wf = false;
         this.Ww = false;
         this.wX = "";
         this.o = null;
         this.p.bAsVoid();
         this.s = this.u = 0;
         this.Y = "";
         this.Z = "";
         ClientLog.GenericVoidOps("GUI", "Configs switched to {}", this.wU ? "Discover" : "My Configs");
         if (this.wU && !this.p.n) {
            this.p.ItemStackHelper();
         } else {
            this.build();
         }
      }
   }

   boolean QAsBoolean() {
      return this.wU && !this.O;
   }

   void fAsVoid(String arg1, String arg2, Runnable arg3) {
      this.hAsVoid(arg1, arg2, arg3, "", null);
   }

   void RenderKStage(String arg1, String arg2, Runnable arg3) {
      this.hAsVoid(arg1, arg2, arg3, "", null);
      this.wO = true;
      this.build();
   }

   void hAsVoid(String arg1, String arg2, Runnable arg3, String arg4, Runnable arg5) {
      this.A = arg1;
      this.wo = arg2;
      this.o = arg3;
      this.wO = false;
      this.U = "Cancel";
      this.AnimationStateTracker = arg4;
      this.f = arg5;
      this.s = 0;
      this.build();
   }

   void wAsVoid(String arg1, String arg2, Runnable arg3, String arg4) {
      this.hAsVoid(arg1, arg2, arg3, "", null);
      this.U = arg4;
      this.build();
   }

   private void QuaternionDoubleMath(Runnable arg1) {
      this.o = this.f = null;
      this.wf = false;
      arg1.run();
   }

   void iAsVoid(String arg1, CompletableFuture<JsonObject> arg2, Consumer<JsonObject> arg3) {
      if (this.Wg) {
         arg2.cancel(true);
      } else {
         this.Wg = true;
         this.Z = arg1;
         this.build();
         NotificationCategory.EmptyActionMarker("API", NotificationCategory.Type_o.REQUEST_STARTED);
         this.I.BAsBoolean(arg2, (var3xx, arg4) -> {
            this.Wg = false;
            if (arg4 != null) {
               NotificationCategory.EmptyActionMarker("API", NotificationCategory.Type_o.REQUEST_FAILED);
               this.Z = this.PlayerInputHelper.SAsString(arg4);
               ClientLog.oAsVoid("API", "Config request failed: {}", this.Z);
               AuthException authexception = PlatformService.BAsAh(arg4);
               if (authexception.GAsString().equals("REVISION_CONFLICT") && !arg1.equals("Loading cloud items...")) {
                  this.wI.Obf_863015af(true);
                  return;
               }

               if (authexception.vAsInt() == 403 && this.wI.W) {
                  this.wI.JDoubleOps();
               }

               if (authexception.vAsInt() == 401 || authexception.vAsInt() == 503 || authexception.GAsString().equals("NETWORK")) {
                  this.PlayerInputHelper.YAsCompletableFuture();
               }
            } else {
               try {
                  arg3.accept(var3xx);
                  NotificationCategory.EmptyActionMarker("API", NotificationCategory.Type_o.REQUEST_SUCCEEDED);
               } catch (RuntimeException runtimeexception) {
                  this.Z = "Invalid server response. Nothing was loaded locally.";
                  ClientLog.oAsVoid("API", "Invalid config response: {}", runtimeexception.toString());
               }
            }

            this.build();
         });
      }
   }

   protected boolean showTitle() {
      return false;
   }

   protected boolean contentShown() {
      return this.O;
   }

   @Override
   protected int bodyTop() {
      return this.P.bodyTop() + this.y;
   }

   private int UAsInt() {
      return this.P.right();
   }

   private boolean WAsBoolean() {
      return this.wU ? this.p.s != null : this.wI.b != null || this.wI.S != null;
   }

   @Override
   protected void layout() {
      int i = this.P.contentX();
      int j = this.P.right() - i;
      int k = Math.min(68, Math.max(1, j - 60));
      int l = Math.min(180, Math.max(1, j - k));
      this.wB.bounds(i + k, this.P.bodyTop(), l);
      this.wB.F = 20;
      PetMaterialCache.Type_u j$type_u = lol.lunexsolutions.PetMaterialCache.LAsJ_Type_u(j, this.e.stream().map(arg0 -> TextDrawing.jAsInt(arg0.X, TextDrawing.Type_s.HELP) + 12).toList());
      this.y = 27 + j$type_u.height() + 8;

      for (int i1 = 0; i1 < this.e.size(); i1++) {
         ActionButton actionbutton = this.e.get(i1);
         PetMaterialCache.Type_m j$type_m = j$type_u.cells().get(i1);
         actionbutton.l = true;
         actionbutton.bounds(i + j$type_m.x(), this.P.bodyTop() + 27 + j$type_m.y(), j$type_m.width());
         actionbutton.F = 24;
      }

      super.layout();
      O1 O1 = lol.lunexsolutions.O1.calculate(j, this.w.size());
      int k1 = Math.max(1, this.P.bottom() - this.bodyTop());
      this.j = O1.height();
      this.u = Math.clamp((long)this.u, 0, Math.max(0, this.j - k1));
      int l1 = (int)Math.round(this.F.bAsDouble(this.u, 150));

      for (int j1 = 0; j1 < this.w.size(); j1++) {
         ActionButton actionbutton1 = this.w.get(j1);
         actionbutton1.bounds(i + O1.xAsInt(j1), this.bodyTop() + O1.yAsInt(j1) - l1, O1.cardWidth());
         actionbutton1.F = 48;
         List list = this.wT.getOrDefault(actionbutton1, List.of());
         rAsVoid(actionbutton1, list);
      }
   }

   static void rAsVoid(ActionButton arg0, List<ActionButton> arg1) {
      int i = arg1.stream().mapToInt(var0x -> var0x.A ? 36 : 46).sum();
      int j = Math.max(0, arg1.size() - 1) * 4;
      int k = arg0.V - ActionButton.rAsInt(arg0.V) - 6 - j;
      double d0 = Math.min(1.0, (double)Math.max(1, k) / Math.max(1, i));
      int l = arg1.stream().mapToInt(var2x -> Math.max(1, (int)((var2x.A ? 36 : 46) * d0))).sum() + j;
      int i1 = arg0.k + arg0.V - 6 - l;

      for (ActionButton actionbutton : arg1) {
         int j1 = Math.max(1, (int)((actionbutton.A ? 36 : 46) * d0));
         actionbutton.bounds(i1, arg0.x + 31, j1);
         actionbutton.F = 14;
         actionbutton.Y = arg0.Y;
         i1 += j1 + 4;
      }
   }

   @Override
   protected void renderExtra(class_332 arg1, int arg2, int arg3) {
      TextDrawing.NAsVoid(
         arg1,
         TextDrawing.zAsString("Configs", Math.max(1, this.wB.k - this.P.contentX() - 6), TextDrawing.Type_s.TITLE),
         this.P.contentX(),
         this.P.bodyTop() + 3,
         AutoCloseableResource.u,
         TextDrawing.Type_s.TITLE
      );
      this.wB.render(arg1, arg2, arg3);

      for (ActionButton actionbutton : this.e) {
         actionbutton.render(arg1, arg2, arg3);
      }

      arg1.method_44379(this.P.contentX(), this.bodyTop(), this.UAsInt(), this.P.bottom());

      try {
         int i = arg3 >= this.bodyTop() && arg3 < this.P.bottom() ? arg2 : -1;

         for (ActionButton actionbutton1 : this.w) {
            if (actionbutton1.x + actionbutton1.F > this.bodyTop() && actionbutton1.x < this.P.bottom()) {
               actionbutton1.render(arg1, i, arg3);

               for (ActionButton actionbutton2 : this.wT.getOrDefault(actionbutton1, List.of())) {
                  actionbutton2.render(arg1, i, arg3);
               }
            }
         }
      } finally {
         arg1.method_44380();
      }

      GuiDrawing.aAsVoid(arg1, this.UAsInt() - 3, this.bodyTop(), Math.max(1, this.P.bottom() - this.bodyTop()), this.j, (int)Math.round(this.F.yAsDouble()));
      if (this.w.isEmpty()) {
         TextDrawing.UAsVoid(arg1, this.Wg ? "Loading..." : "No configs found", this.P.contentX() + 8, this.bodyTop() + 8, AutoCloseableResource.e);
      }
   }

   @Override
   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      if (this.w.contains(arg1) && this.wT.getOrDefault(arg1, List.of()).stream().anyMatch(var4xx -> var4xx.contains(arg2, arg4))) {
         return false;
      } else {
         return !this.w.contains(arg1) && !this.wT.values().stream().anyMatch(var1xx -> var1xx.contains(arg1))
            ? super.accepts(arg1, arg2, arg4)
            : !this.O && arg1.contains(arg2, arg4) && arg4 >= this.bodyTop() && arg4 < this.P.bottom() && arg2 < this.UAsInt();
      }
   }

   @Override
   protected void focusChanged(GuiWidget arg1) {
      if (!this.w.contains(arg1) && !this.wT.values().stream().anyMatch(var1xx -> var1xx.contains(arg1))) {
         super.focusChanged(arg1);
      } else {
         if (arg1.x < this.bodyTop()) {
            this.u = this.u - (this.bodyTop() - arg1.x);
         } else if (arg1.x + arg1.F > this.P.bottom()) {
            this.u = this.u + (arg1.x + arg1.F - this.P.bottom());
         }

         this.F.aAsVoid(this.u);
         this.layout();
      }
   }

   @Override
   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (!this.TAsBoolean()
         && (this.P.columns() || !this.WAsBoolean())
         && arg1 >= this.P.contentX()
         && arg1 < this.UAsInt()
         && arg3 >= this.bodyTop()
         && arg3 < this.P.bottom()) {
         this.u -= (int)(arg7 * 27.0);
         this.layout();
         return true;
      } else {
         return super.method_25401(arg1, arg3, arg5, arg7);
      }
   }

   @Override
   protected void dismissDialog() {
      if (this.O && !this.Wg) {
         if (this.WAsBoolean() && !this.Ww && this.o == null && this.wI.m == null && !this.wf && this.wX.isEmpty()) {
            this.wI.b = null;
            this.wI.S = null;
            this.p.bAsVoid();
         } else if (this.Ww) {
            this.Ww = false;
         } else if (this.o != null) {
            this.o = this.f = null;
         } else if (this.wI.m != null) {
            this.wI.m = null;
         } else {
            this.wf = false;
            this.wX = "";
         }

         this.build();
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (arg1.comp_4795() == 256 && this.O && !this.Wg) {
         this.dismissDialog();
         return true;
      } else {
         return super.method_25404(arg1);
      }
   }

   public void method_25393() {
      this.p.EmptyActionMarker();
   }

   @Override
   void suspend() {
      this.Wg = false;
      this.I.dAsVoid();
      super.suspend();
   }
}
