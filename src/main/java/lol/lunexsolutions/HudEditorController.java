package lol.lunexsolutions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class HudEditorController {
   private final BooleanSupplier l;
   private final Consumer<HudRenderer.Type_m> M;
   private final Runnable p;
   private HudRenderer.Type_m s;
   private HudRenderer.Type_m w;
   private Obf_e9a65e8b.Type_z D;
   private Obf_e9a65e8b.Type_q O;
   private GuiWorkspace.Type_g m;
   private GuiWorkspace.Type_z e;
   private Obf_e9a65e8b.Type_p V;
   private int y = -1;
   private int v = -1;
   private long R = GuiWorkspace.m;
   private boolean c;
   private boolean k;
   private double L;
   private double z;
   private String W = "";
   private boolean u;
   private final HudWidgetSettings X = new HudWidgetSettings(() -> this.c = true, this::DAsVoid);
   private final d_ b = new d_();
   private double Z;
   private double d;
   private boolean P;
   private long q;
   private boolean r;
   private Predicate<HudRenderer.Type_m> B = arg0 -> false;
   private int F;
   private int S;
   private int C = -1;

   public HudEditorController() {
      this(
         () -> {
            ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
            return profilemanager.kAsBoolean(profilemanager.ZAsString());
         },
         arg0 -> {
            class_310 Lunexheadles = net.minecraft.class_310.method_1551();
            Lunexheadles.method_1507(ClickGuiScreen.HAsPn(Lunexheadles.field_1755, arg0));
         },
         () -> class_310.method_1551()
            .field_1705
            .method_1743()
            .method_1812(class_2561.method_43470("HUD save failed. Right-click an overlay and choose Retry save. See the client log."))
      );
      this.u = true;
      this.B = arg0 -> LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().VAsBoolean(arg0.a);
   }

   public HudEditorController(BooleanSupplier arg1, Consumer<HudRenderer.Type_m> arg2, Runnable arg3) {
      this.l = arg1;
      this.M = arg2;
      this.p = arg3;
   }

   public void NAsVoid(Predicate<HudRenderer.Type_m> arg1) {
      this.r = true;
      this.B = Objects.requireNonNull(arg1);
   }

   public void pAsVoid(HudRenderer.Type_m arg1) {
      if (this.eAsBoolean()) {
         this.EAsVoid();
      }

      this.s = arg1;
      this.V = null;
   }

   public int JAsInt() {
      return this.y;
   }

   public int fAsInt() {
      return this.v;
   }

   public HudRenderer.Type_m nAsLp_Type_m() {
      return this.s;
   }

   public void WAsVoid() {
      this.V = null;
      this.X.Obf_5819aee9();
   }

   public boolean eAsBoolean() {
      return this.w != null;
   }

   public boolean SAsBoolean(double arg1, double arg3, int arg5, int arg6, List<HudRenderer.Type_p> arg7) {
      if (!this.eAsBoolean() && (this.V == null || !this.V.contains(arg1, arg3, 0))) {
         if (this.u && this.X.rAsBoolean() && this.X.lAsD7_Type_p().contains(arg1, arg3, 0)) {
            return true;
         } else {
            List<HudRenderer.Type_p> list = arg7.stream().filter(var1x -> this.r || !var1x.element().EAsBoolean()).toList();
            return list.stream().anyMatch(arg4 -> arg4.bounds().contains(arg1, arg3, 0))
               ? true
               : this.u
                  && HudRenderer.S
                     .stream()
                     .filter(var1x -> !this.B.test(var1x))
                     .anyMatch(
                        var7x -> HudRenderer.qAsOptional(list, var7x).map(var6xx -> Obf_e9a65e8b.Obf_e9a65e8b(var6xx, arg5, arg6).contains(arg1, arg3, 0)).orElse(false)
                     );
         }
      } else {
         return true;
      }
   }

   public boolean OAsBoolean(double arg1, double arg3, int arg5, int arg6, int arg7, List<HudRenderer.Type_p> arg8, boolean arg9) {
      if (this.eAsBoolean()) {
         return true;
      } else if (arg9) {
         this.V = null;
         return false;
      } else if (this.u && this.X.iAsBoolean(arg1, arg3, arg5, arg6, arg7)) {
         return true;
      } else if (this.V != null && this.V.contains(arg1, arg3, 0) && arg5 == 0) {
         int j = (int)(arg3 - this.V.y()) / 20;
         this.V = null;
         switch (j) {
            case 0:
               this.s.xAsVoid(true);
               this.c = true;
               this.DAsVoid();
               this.s = null;
               break;
            case 1:
               this.DAsVoid();
               this.M.accept(this.s);
               break;
            case 2:
               this.s.AAsVoid();
               this.c = true;
               this.DAsVoid();
               break;
            case 3:
               this.DAsVoid();
         }

         return true;
      } else {
         this.V = null;
         if (arg5 != 0 && arg5 != 1) {
            return false;
         } else {
            List<HudRenderer.Type_p> list = arg8.stream().filter(var1x -> this.r || !var1x.element().EAsBoolean()).toList();
            Optional<Obf_e9a65e8b.Type_p> optional = HudRenderer.qAsOptional(list, this.s);
            HudRenderer.Type_m hudrenderer$type_m = this.u && arg5 == 0
               ? HudRenderer.S
                  .stream()
                  .filter(var1x -> !this.B.test(var1x))
                  .filter(
                     var7xx -> HudRenderer.qAsOptional(list, var7xx).map(var6xxx -> Obf_e9a65e8b.Obf_e9a65e8b(var6xxx, arg6, arg7).contains(arg1, arg3, 0)).orElse(false)
                  )
                  .reduce((arg0, var1x) -> var1x)
                  .orElse(null)
               : null;
            if (hudrenderer$type_m != null) {
               this.s = hudrenderer$type_m;
               optional = HudRenderer.qAsOptional(list, this.s);
            }

            if (arg5 == 0
               && this.s != null
               && !this.B.test(this.s)
               && optional.isPresent()
               && Obf_e9a65e8b.Obf_e9a65e8b(optional.get(), arg6, arg7).contains(arg1, arg3, 0)) {
               this.NAsVoid(this.s);
               this.F = this.s.PAsInt(arg6);
               this.S = this.s.ZAsInt(arg7);
               Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p = optional.get();
               this.O = new Obf_e9a65e8b.Type_q(Obf_e9a65e8b$type_p, arg1, arg3, this.s.vAsDouble());
               this.L = (Obf_e9a65e8b$type_p.x() - this.s.PAsInt(arg6)) / this.s.vAsDouble();
               this.z = (Obf_e9a65e8b$type_p.y() - this.s.ZAsInt(arg7)) / this.s.vAsDouble();
               return true;
            } else {
               HudRenderer.Type_p hudrenderer$type_p = Obf_e9a65e8b.lAsObject(list, arg0 -> true, HudRenderer.Type_p::bounds, arg1, arg3);
               if (hudrenderer$type_p == null) {
                  this.s = null;
                  if (this.u && arg5 == 1) {
                     this.X.EAsVoid((int)arg1, (int)arg3, arg6, arg7);
                     return true;
                  } else {
                     return false;
                  }
               } else {
                  this.s = hudrenderer$type_p.element();
                  ClientLog.XVoidOps("HUD editor", "Selected {} in {}", this.s.a, this.r ? "workspace" : "chat");
                  if (arg5 == 1) {
                     if (this.u) {
                        this.X.zAsVoid(this.s, (int)arg1, (int)arg3, arg6, arg7);
                        return true;
                     }

                     int i = this.W.isEmpty() ? 60 : 80;
                     this.V = new Obf_e9a65e8b.Type_p(Obf_e9a65e8b.LAsInt((int)arg1, 142, arg6), Obf_e9a65e8b.LAsInt((int)arg3, i, arg7), Math.min(142, arg6), Math.min(i, arg7));
                  } else {
                     if (this.B.test(this.s)) {
                        return true;
                     }

                     this.NAsVoid(this.s);
                     this.F = this.s.PAsInt(arg6);
                     this.S = this.s.ZAsInt(arg7);
                     this.D = new Obf_e9a65e8b.Type_z(arg1 - this.s.PAsInt(arg6), arg3 - this.s.ZAsInt(arg7));
                     this.b.oAsVoid(this.s.PAsInt(arg6), this.s.ZAsInt(arg7));
                     this.Z = arg1;
                     this.d = arg3;
                     this.P = false;
                     this.q = System.nanoTime();
                  }

                  return true;
               }
            }
         }
      }
   }

   private void NAsVoid(HudRenderer.Type_m arg1) {
      this.w = arg1;
      this.C = -1;
      this.m = GuiWorkspace.B.get(arg1.a);
      this.e = GuiWorkspace.v.get(arg1.a);
   }

   public boolean QAsBoolean(double arg1, double arg3, int arg5, int arg6, int arg7, boolean arg8) {
      return this.UAsBoolean(arg1, arg3, arg5, arg6, arg7, arg8, false);
   }

   public boolean UAsBoolean(double arg1, double arg3, int arg5, int arg6, int arg7, boolean arg8, boolean arg9) {
      if (this.u && arg5 == 0 && this.X.CAsBoolean(arg1, arg3, arg6, arg7)) {
         return true;
      } else if (this.eAsBoolean() && arg5 == 0) {
         if (this.O != null) {
            this.w.iAsVoid(this.u ? d_.YAsDouble(this.O, arg1, arg3) : this.O.scale(arg1, arg3));
            this.w
               .TextStyleHelper(
                  (int)Math.round(this.O.bounds().x() - this.L * this.w.vAsDouble()),
                  (int)Math.round(this.O.bounds().y() - this.z * this.w.vAsDouble()),
                  arg6,
                  arg7
               );
         } else {
            if (this.u) {
               this.Z = arg1;
               this.d = arg3;
               this.P = arg8;
               return true;
            }

            Obf_e9a65e8b.Type_d Obf_e9a65e8b$type_d = this.D
               .move(arg1, arg3, this.w.hAsD7_Type_p(arg6, arg7), arg6, arg7, GuiWorkspace.c.snapping(), GuiWorkspace.c.grid(), arg8, this.y, this.v);
            int i = Obf_e9a65e8b$type_d.x();
            int j = Obf_e9a65e8b$type_d.y();
            if (this.r && arg9) {
               int k = i - this.F;
               int l = j - this.S;
               if (this.C < 0 && Math.max(Math.abs(k), Math.abs(l)) >= 3) {
                  this.C = Math.abs(k) >= Math.abs(l) ? 0 : 1;
               }

               if (this.C == 0) {
                  j = this.S;
               } else if (this.C == 1) {
                  i = this.F;
               }
            } else {
               this.C = -1;
            }

            this.w.TextStyleHelper(i, j, arg6, arg7);
            this.y = arg9 && this.C == 1 ? -1 : Obf_e9a65e8b$type_d.guideX();
            this.v = arg9 && this.C == 0 ? -1 : Obf_e9a65e8b$type_d.guideY();
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean NAsBoolean(int arg1) {
      if (this.u && arg1 == 0 && this.X.cAsBoolean()) {
         return true;
      } else if (this.eAsBoolean() && arg1 == 0) {
         this.EAsVoid();
         return true;
      } else {
         return false;
      }
   }

   private void EAsVoid() {
      if (this.w != null) {
         this.c = this.c | (!Objects.equals(this.m, GuiWorkspace.B.get(this.w.a)) || !Objects.equals(this.e, GuiWorkspace.v.get(this.w.a)));
         ClientLog.XVoidOps("HUD editor", "Released {} gesture for {}", this.O == null ? "move" : "scale", this.w.a);
      }

      this.w = null;
      this.D = null;
      this.O = null;
      this.m = null;
      this.e = null;
      this.y = this.v = -1;
      this.DAsVoid();
   }

   private void DAsVoid() {
      if (this.c) {
         if (this.l.getAsBoolean()) {
            this.c = false;
            this.W = "";
            ClientLog.XVoidOps("HUD editor", "Committed {} edit to active profile", this.r ? "workspace" : "chat");
         } else {
            if (this.W.isEmpty()) {
               this.p.run();
            }

            this.W = "HUD save failed. Retry save in the menu.";
            ClientLog.oAsVoid("HUD editor", "HUD save failed; pending changes retained for retry/close");
         }
      }
   }

   public void eAsVoid(boolean arg1, boolean arg2) {
      if (this.R != GuiWorkspace.m) {
         this.X.RenderKStage();
         this.w = null;
         this.D = null;
         this.O = null;
         this.c = false;
         this.W = "";
         this.y = this.v = -1;
         this.s = null;
         this.V = null;
         this.R = GuiWorkspace.m;
         ClientLog.XVoidOps("HUD editor", "Released chat editing after profile replacement");
      }

      if (arg1 && arg2) {
         this.k = false;
      } else {
         if (!this.k) {
            this.xAsVoid();
         }

         this.k = true;
      }
   }

   public void xAsVoid() {
      this.X.Obf_5819aee9();
      this.EAsVoid();
      this.s = null;
      this.V = null;
   }

   public boolean GAsBoolean(int arg1) {
      return this.u && this.X.YAsBoolean(arg1);
   }

   public boolean lAsBoolean(int arg1) {
      return this.u && this.X.DAsBoolean(arg1);
   }

   public boolean GAsBoolean(double arg1, double arg3, double arg5, boolean arg7) {
      return this.u && !arg7 && this.X.fAsBoolean(arg1, arg3, arg5);
   }

   public void mAsVoid(class_332 arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
      if (this.u && this.w != null && this.D != null) {
         long i = System.nanoTime();
         Obf_e9a65e8b.Type_d Obf_e9a65e8b$type_d = this.D
            .move(this.Z, this.d, this.w.hAsD7_Type_p(arg4, arg5), arg4, arg5, GuiWorkspace.c.snapping(), GuiWorkspace.c.grid(), this.P, this.y, this.v);
         Obf_e9a65e8b.Type_d Obf_e9a65e8b$type_dx = this.b.LAsD7_Type_d(Obf_e9a65e8b$type_d.x(), Obf_e9a65e8b$type_d.y(), class_310.method_1551().method_74187(), (i - this.q) / 1.0E9);
         this.q = i;
         this.w.TextStyleHelper(Obf_e9a65e8b$type_dx.x(), Obf_e9a65e8b$type_dx.y(), arg4, arg5);
         this.y = Obf_e9a65e8b$type_d.guideX();
         this.v = Obf_e9a65e8b$type_d.guideY();
      }

      List<HudRenderer.Type_p> list = HudRenderer.pAsList();
      Optional<Obf_e9a65e8b.Type_p> optional = HudRenderer.qAsOptional(list, this.s);
      if (this.s != null && optional.isEmpty() && !this.eAsBoolean()) {
         this.s = null;
         this.V = null;
      }

      HudRenderer.Type_p hudrenderer$type_p = arg6 ? null : Obf_e9a65e8b.lAsObject(list, arg0 -> true, HudRenderer.Type_p::bounds, arg2, arg3);
      if (hudrenderer$type_p != null && hudrenderer$type_p.element() != this.s) {
         gAsVoid(arg1, hudrenderer$type_p.bounds(), 1620481696);
      }

      if (optional.isPresent()) {
         Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p = optional.get();
         gAsVoid(arg1, Obf_e9a65e8b$type_p, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.8));
         if (!this.B.test(this.s)) {
            Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_px = Obf_e9a65e8b.Obf_e9a65e8b(Obf_e9a65e8b$type_p, arg4, arg5);
            GuiTextureDrawing.AAsVoid(arg1, Obf_e9a65e8b$type_px.x(), Obf_e9a65e8b$type_px.y(), Obf_e9a65e8b$type_px.width(), Obf_e9a65e8b$type_px.height(), 2.0F, AutoCloseableResource.w);
         }
      }

      if (this.eAsBoolean()) {
         if (this.u) {
            for (int j = 0; j < arg4; j += 40) {
               GuiTextureDrawing.EmptyActionMarker(arg1, j, 0, 1, arg5, j % 200 == 0 ? 721420287 : 385875967);
            }

            for (int k = 0; k < arg5 - 14; k += 40) {
               GuiTextureDrawing.EmptyActionMarker(arg1, 0, k, arg4, 1, k % 200 == 0 ? 721420287 : 385875967);
            }

            Optional<Obf_e9a65e8b.Type_p> optional1 = HudRenderer.qAsOptional(list, this.w);
            if (optional1.isPresent()) {
               GuiTextureDrawing.EmptyActionMarker(arg1, optional1.get().x() + optional1.get().width() / 2, 0, 1, arg5, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.6));
               GuiTextureDrawing.EmptyActionMarker(arg1, 0, optional1.get().y() + optional1.get().height() / 2, arg4, 1, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.6));
            }
         }

         if (this.y >= 0) {
            GuiTextureDrawing.EmptyActionMarker(arg1, Math.min(arg4 - 1, this.y), 0, 1, arg5, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.3));
         }

         if (this.v >= 0) {
            GuiTextureDrawing.EmptyActionMarker(arg1, 0, Math.min(arg5 - 1, this.v), arg4, 1, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, 0.3));
         }
      }

      if (this.u) {
         for (HudRenderer.Type_m hudrenderer$type_m : HudRenderer.S) {
            if (!this.B.test(hudrenderer$type_m)) {
               HudRenderer.qAsOptional(list, hudrenderer$type_m)
                  .ifPresent(
                     var5xx -> {
                        Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_px = Obf_e9a65e8b.Obf_e9a65e8b(var5xx, arg4, arg5);
                        GuiTextureDrawing.AAsVoid(
                           arg1,
                           Obf_e9a65e8b$type_px.x(),
                           Obf_e9a65e8b$type_px.y(),
                           Obf_e9a65e8b$type_px.width(),
                           Obf_e9a65e8b$type_px.height(),
                           2.0F,
                           Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.w, Obf_e9a65e8b$type_px.contains(arg2, arg3, 0) ? 0.6 : 0.35)
                        );
                        GuiTextureDrawing.EmptyActionMarker(arg1, Obf_e9a65e8b$type_px.x() + 2, Obf_e9a65e8b$type_px.y() + Obf_e9a65e8b$type_px.height() - 2, Obf_e9a65e8b$type_px.width() - 4, 1, -1073741825);
                        GuiTextureDrawing.EmptyActionMarker(arg1, Obf_e9a65e8b$type_px.x() + Obf_e9a65e8b$type_px.width() - 2, Obf_e9a65e8b$type_px.y() + 2, 1, Obf_e9a65e8b$type_px.height() - 4, -1073741825);
                     }
                  );
            }
         }

         this.X.rAsVoid(arg1, arg2, arg3);
      }

      if (this.V != null) {
         GuiTextureDrawing.AAsVoid(arg1, this.V.x(), this.V.y(), this.V.width(), this.V.height(), 6.0F, -267645934);
         String[] astring = new String[]{"Hide", "Settings", "Reset placement", "Retry save"};

         for (int l = 0; l < this.V.height() / 20; l++) {
            if (!arg6 && this.V.contains(arg2, arg3, 0) && (arg3 - this.V.y()) / 20 == l) {
               GuiTextureDrawing.AAsVoid(arg1, this.V.x() + 2, this.V.y() + l * 20, this.V.width() - 4, 20.0F, 4.0F, 905969663);
            }

            GuiIcons.aAsVoid(
               arg1, GuiIcons.PAsIdentifier(new String[]{"eye", "settings", "rotate-ccw", "badge-check"}[l]), this.V.x() + 7, this.V.y() + l * 20 + 4, 12, AutoCloseableResource.w
            );
            HudRenderer.fAsVoid(arg1, astring[l], this.V.x() + 25, this.V.y() + l * 20 + 6, 11.0, -1);
         }
      }
   }

   private static void gAsVoid(class_332 arg0, Obf_e9a65e8b.Type_p arg1, int arg2) {
      GuiTextureDrawing.pAsVoid(arg0, arg1.x() - 1, arg1.y() - 1, arg1.width() + 2, arg1.height() + 2, arg2);
   }
}
