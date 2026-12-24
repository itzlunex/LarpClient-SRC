package com.larpclient;

import com.larpclient.update.UpdateLayout;
import com.larpclient.update.UpdateRuntime;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_364;
import net.minecraft.class_3675;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_5481;
import net.minecraft.class_8015;

public final class ClientTitleScreen extends class_437 implements ScissorRectHelper {
   private static final NetworkHandlerHelper.Type_c W = new NetworkHandlerHelper.Type_c();
   private static final WalkAnimationState.Type_f N = new WalkAnimationState.Type_f();
   private static final String Z = "LarpClient";
   private final NetworkHandlerHelper D = W.cAsNc();
   private final List<AnimatedButton> k = new ArrayList<>();
   private final List<ClientTitleScreen.Type_c> r = new ArrayList<>();
   private RootMenuLayout b;
   private AnimatedButton o;
   private AnimatedButton Y;
   private AnimatedButton X;
   private AnimatedButton P;
   private AnimatedButton u;
   private UpdateLayout.Notice g;
   private boolean e;
   private boolean m;
   private NetworkHandlerHelper.Type_j G;
   private final AccountSkinPreview f = new AccountSkinPreview();
   private final AccountWalkOnAnimation S = new AccountWalkOnAnimation(N.GAsW9());
   private final AccountPopupController R = new AccountPopupController(this);

   public ClientTitleScreen() {
      super(class_2561.method_43470("LarpClient"));
   }

   public static boolean QAsBoolean() {
      LarpClient lunexsolutions = LarpClient.CAsLarpClient();
      return lunexsolutions == null || lunexsolutions.fAsBo() == null || lunexsolutions.fAsBo().yAsN7().l;
   }

   public void method_25426() {
      this.b = RootMenuLayout.calculate(this.field_22789, this.field_22790, TextDrawing.qAsInt("LarpClient", TextDrawing.Type_x.SEMIBOLD));
      this.aAsVoid();
      this.k.clear();
      if (!this.dAsN7().N) {
         this.D.pAsVoid();
      }

      this.o = (AnimatedButton)this.method_37063(
         new AnimatedButton(
            class_2561.method_43471("menu.singleplayer"), AnimatedButton.Type_u.PRIMARY, () -> this.zAsVoid(new class_526(this)), this.b.navigation(0)
         )
      );
      this.method_37063(
         new AnimatedButton(
            class_2561.method_43471("menu.multiplayer"), AnimatedButton.Type_u.PRIMARY, () -> this.zAsVoid(new class_500(this)), this.b.navigation(1)
         )
      );
      this.method_37063(
         new AnimatedButton(
            class_2561.method_43470("Minecraft Settings"),
            AnimatedButton.Type_u.SECONDARY,
            () -> this.zAsVoid(new class_429(this, this.field_22787.field_1690)),
            this.b.navigation(2)
         )
      );
      this.method_37063(
         new AnimatedButton(
            class_2561.method_43470("Client"), AnimatedButton.Type_u.SECONDARY, () -> this.zAsVoid(ModuleSearchPanel.MAsScreen(this)), this.b.navigation(3)
         )
      );
      this.method_37063(
         new AnimatedButton(class_2561.method_43471("menu.quit"), AnimatedButton.Type_u.QUIET, this.field_22787::method_1592, this.b.navigation(4))
      );
      WalkAnimationState.Type_i w9$type_i = WalkAnimationState.UAsW9_Type_i(this.b);
      this.X = (AnimatedButton)this.method_37063(
         new AnimatedButton(
            class_2561.method_43470("Switch Microsoft account: " + this.field_22787.method_1548().method_1676()),
            AnimatedButton.Type_u.SESSION,
            this.R::jAsVoid,
            w9$type_i.visible() ? w9$type_i.name() : this.b.account()
         )
      );
      this.R.fAsVoid(new MenuLayout.Type_c(this.X.method_46426(), this.X.method_46427(), this.X.method_25368(), this.X.method_25364()));
      this.X.C = var1x -> {
         String s = TextDrawing.sAsString(this.field_22787.method_1548().method_1676(), this.X.method_25368() - 32, TextDrawing.Type_x.SEMIBOLD);
         int i = TextDrawing.qAsInt(s, TextDrawing.Type_x.SEMIBOLD);
         int j = this.X.method_46426() + (this.X.method_25368() - i - 14) / 2;
         TextDrawing.oAsVoid(var1x, s, j, this.X.method_46427() + 4, ColorMath.pAsInt(-1513240, this.X.eAsDouble()), TextDrawing.Type_x.SEMIBOLD);
         GuiIcons.aAsVoid(
            var1x,
            GuiIcons.PAsIdentifier(this.R.yAsBoolean() ? "chevron-up" : "chevron-down"),
            j + i + 5,
            this.X.method_46427() + 4,
            9,
            ColorMath.pAsInt(-5592406, this.X.eAsDouble())
         );
         double d0 = this.X.HAsDouble();
         AnimatedButton.LAsVoid(
            var1x,
            this.X.method_46426() + this.X.method_25368() / 2.0F,
            this.X.method_46427() + 17,
            (float)(20.0 + (i + 14 - 20) * d0),
            ColorMath.pAsInt(ColorMath.xAsInt(-11447983, -4342339, d0), this.X.eAsDouble())
         );
      };

      for (class_364 class_364 : this.method_25396()) {
         if (class_364 instanceof AnimatedButton animatedbutton && animatedbutton != this.X) {
            this.k.add(animatedbutton);
         }
      }

      this.Y = (AnimatedButton)this.method_37063(
         new AnimatedButton(
            class_2561.method_43470("Press to enter"), AnimatedButton.Type_u.PRIMARY, this::oAsVoid, NetworkHandlerHelper.FAsD8_Type_c(this.field_22789, this.field_22790)
         )
      );
      this.g = UpdateLayout.notice(this.field_22789, this.field_22790);
      this.P = (AnimatedButton)this.method_37063(
         new AnimatedButton(class_2561.method_43470("View update"), AnimatedButton.Type_u.SECONDARY, () -> UpdateRuntime.open(this), this.g.open())
      );
      this.u = (AnimatedButton)this.method_37063(
         new AnimatedButton(class_2561.method_43470("Later"), AnimatedButton.Type_u.QUIET, UpdateRuntime::later, this.g.later())
      );
      this.WAsVoid();
      ClientLog.XAsVoid(
         "Menu",
         "Text navigation initialized at {}x{}; centered labels, subtle selection markers, direct Minecraft options",
         this.field_22789,
         this.field_22790
      );
   }

   public void method_56131() {
      if (!this.D.wAsBoolean()) {
         if (this.D.LAsBoolean()) {
            this.method_48265(this.Y);
         } else {
            this.method_48267();
         }
      } else if (this.field_22787.method_48186().method_48183()) {
         this.method_48265(this.o);
      } else {
         this.method_48267();
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      this.ZAsNc();
      NetworkHandlerHelper.Type_a nc$type_a = this.D.TAsNc_Type_a(this.b, this.VAsBoolean());
      if (this.dAsN7().O && this.VAsBoolean()) {
         this.RAsVoid(arg1);
      }

      arg1.method_71048();
      NetworkHandlerHelper.Type_h nc$type_h = this.D.WAsNc_Type_h(this.b, this.VAsBoolean());
      if (nc$type_h.alpha() > 0.0) {
         this.fAsVoid(arg1, nc$type_h);
         arg1.method_71048();
      }

      arg1.method_51448().pushMatrix();

      try {
         arg1.method_51448().translate((float)nc$type_a.x(), (float)nc$type_a.y());
         arg1.method_51448().rotate((float)nc$type_a.rotation());
         arg1.method_51448().scale((float)(nc$type_a.size() / 64.0), (float)(nc$type_a.size() / 64.0 * nc$type_a.stretch()));
         arg1.method_25293(class_10799.field_56883, MenuLogoAssets.oAsIdentifier(), -32, -32, 0.0F, 0.0F, 64, 64, 64, 64, 64, 64, -855310);
      } finally {
         arg1.method_51448().popMatrix();
      }

      NetworkHandlerHelper.Type_q arg7 = this.D.BAsNc_Type_q(this.VAsBoolean());
      if (!this.D.wAsBoolean() && arg7.alpha() > 0.0) {
         this.DAsVoid(
            arg1,
            this.field_22789 / 2.0F,
            (float)(this.field_22790 * 0.48 + Math.clamp(this.field_22790 * 0.16, 30.0, 86.0) / 2.0 + 14.0),
            Math.min(1.65F, this.b.brandScale() + 0.15F),
            arg7.alpha()
         );
      }

      this.S.lAsVoid(arg1, this.b, this.D, this.f, arg2, arg3, this.VAsBoolean(), this.dAsN7().N);
      this.RAsVoid();
      arg1.method_71048();
      this.VAsVoid(arg1);
      if (!this.R.yAsBoolean() && this.hAsBoolean() && this.ZAsBoolean(arg2, arg3)) {
         arg1.method_74037(class_11876.field_62455);
      }

      super.method_25394(
         arg1,
         !this.R.yAsBoolean() && (this.D.wAsBoolean() || this.D.LAsBoolean()) ? arg2 : -1,
         !this.R.yAsBoolean() && (this.D.wAsBoolean() || this.D.LAsBoolean()) ? arg3 : -1,
         arg4
      );
      this.R.WAsVoid(arg1, arg2, arg3);
   }

   private void VAsVoid(class_332 arg1) {
      if (this.P != null && this.P.field_22764) {
         UpdateRuntime.noticeShown();
         if (!this.g.compact()) {
            MenuLayout.Type_c menulayout$type_c = this.g.surface();
            RoundedShapePipeline.nAsVoid(
               arg1, menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width(), menulayout$type_c.height(), 5.0F, -451208421
            );
            TextDrawing.oAsVoid(
               arg1,
               TextDrawing.LAsString(UpdateRuntime.noticeTitle(), menulayout$type_c.width() - 16),
               menulayout$type_c.x() + 8,
               menulayout$type_c.y() + 9,
               -2171170,
               TextDrawing.Type_x.MEDIUM
            );
            String s = UpdateRuntime.noticeDetail();
            TextDrawing.CAsVoid(arg1, TextDrawing.LAsString(s, menulayout$type_c.width() - 16), menulayout$type_c.x() + 8, menulayout$type_c.y() + 25, -6513508);
         }
      }
   }

   private void DAsVoid(class_332 arg1, float arg2, float arg3, float arg4, double arg5) {
      arg1.method_51448().pushMatrix();

      try {
         arg1.method_51448().translate(arg2, arg3);
         arg1.method_51448().scale(arg4, arg4);
         TextDrawing.oAsVoid(
            arg1, "LarpClient", -TextDrawing.qAsInt("LarpClient", TextDrawing.Type_x.SEMIBOLD) / 2, 0, ColorMath.pAsInt(-1644826, arg5), TextDrawing.Type_x.SEMIBOLD
         );
      } finally {
         arg1.method_51448().popMatrix();
      }
   }

   private void fAsVoid(class_332 arg1, NetworkHandlerHelper.Type_h arg2) {
      MenuLayout.Type_c menulayout$type_c = this.b.title();
      float f = this.b.brandScale();
      float f1 = (float)(menulayout$type_c.y() + (menulayout$type_c.height() - 9.0F * f) / 2.0F + arg2.lift());
      int i = ColorMath.pAsInt(-1644826, arg2.alpha());
      if (!(arg2.clip() <= arg2.x()) && !this.r.isEmpty()) {
         for (ClientTitleScreen.Type_c clienttitlescreen$type_c : this.r) {
            double d0 = arg2.x() + clienttitlescreen$type_c.x() * f;
            double d1 = Math.max(1.0F, clienttitlescreen$type_c.width() * f);
            double d2 = Math.clamp((d0 + d1 - arg2.clip()) / d1, 0.0, 1.0);
            int j = AlphaScope.iAsInt(ColorMath.pAsInt(i, d2 * d2 * (3.0 - 2.0 * d2)));
            if (j >>> 24 >= 4) {
               arg1.method_51448().pushMatrix();

               try {
                  arg1.method_51448().translate((float)d0, f1);
                  arg1.method_51448().scale(f, f);
                  arg1.method_51430(this.field_22787.field_1772, clienttitlescreen$type_c.text(), 0, 0, j, false);
               } finally {
                  arg1.method_51448().popMatrix();
               }
            }
         }
      } else {
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate((float)arg2.x(), f1);
            arg1.method_51448().scale(f, f);
            TextDrawing.oAsVoid(arg1, "LarpClient", 0, 0, i, TextDrawing.Type_x.SEMIBOLD);
         } finally {
            arg1.method_51448().popMatrix();
         }
      }
   }

   private void aAsVoid() {
      this.r.clear();
      class_327 class_327 = this.field_22787.field_1772;
      float[] afloat = new float[]{0.0F};
      TextDrawing.ZAsText("LarpClient", TextDrawing.Type_x.SEMIBOLD).method_30937().accept((arg3, arg4, arg5) -> {
         class_5481 class_5481 = net.minecraft.class_5481.method_30741(arg5, arg4);
         float f = class_327.method_27527().method_30875(class_5481);
         this.r.add(new ClientTitleScreen.Type_c(class_5481, afloat[0], f));
         afloat[0] += f;
         return true;
      });
   }

   private void RAsVoid(class_332 arg1) {
      for (int i = 0; i < 12; i++) {
         NetworkHandlerHelper.Type_l nc$type_l = this.D.oAsNc_Type_l(i, this.b);
         if (!(nc$type_l.alpha() <= 0.0)) {
            arg1.method_51448().pushMatrix();

            try {
               arg1.method_51448().translate((float)nc$type_l.x(), (float)nc$type_l.y());
               arg1.method_51448().rotate((float)nc$type_l.rotation());
               float f = (float)(nc$type_l.size() / 64.0);
               arg1.method_51448().scale(f, f);
               arg1.method_25293(
                  class_10799.field_56883, MenuLogoAssets.oAsIdentifier(), -32, -32, 0.0F, 0.0F, 64, 64, 64, 64, 64, 64, ColorMath.XAsInt(-1513240, nc$type_l.alpha())
               );
            } finally {
               arg1.method_51448().popMatrix();
            }
         }
      }
   }

   private ClientPreferences dAsN7() {
      return LarpClient.CAsLarpClient().fAsBo().yAsN7();
   }

   private void zAsVoid(class_437 arg1) {
      if (arg1 instanceof ClickGuiScreen clickguiscreen) {
         clickguiscreen.IAsVoid();
      } else if (arg1 instanceof MenuPopupHost f) {
         f.lunexOpenMenuPopup();
      } else {
         ClientLog.oAsVoid("Menu", "Popup hook unavailable for {}; opening destination directly", arg1.getClass().getSimpleName());
      }

      ClientLog.XAsVoid("Menu", "Opening {} with the shared {} ms popup", arg1.getClass().getSimpleName(), 240);
      this.field_22787.method_1507(arg1);
   }

   private boolean VAsBoolean() {
      return this.dAsN7().Z && this.dAsN7().L != WorldTimePreset.Type_b.STATIC && (Double)this.field_22787.field_1690.method_45581().method_41753() > 0.0;
   }

   public NetworkHandlerHelper ZAsNc() {
      this.D.oAsVoid(var1x -> class_3675.method_15987(this.field_22787.method_22683(), var1x));
      long i = System.nanoTime();
      int j = this.field_22787.method_18506() == null && this.field_22787.method_1569() ? 1 : 0;
      this.D.xAsVoid(i, j != 0, this.VAsBoolean());
      this.WAsVoid();
      if (!this.m && this.field_22787.method_18506() == null) {
         this.m = true;
         ClientLog.GAsVoid("Menu", "Launch presentation: {}; Enter, Space or click to enter; another press skips motion", this.D.aAsNc_Type_j());
      }

      return this.D;
   }

   private void WAsVoid() {
      if (this.Y != null) {
         this.Y.field_22764 = !this.D.wAsBoolean() && this.D.RAsNc_Type_q(this.VAsBoolean()).alpha() > 0.0;
         this.Y.field_22763 = this.D.LAsBoolean();
         this.Y.rAsVoid(this.D.RAsNc_Type_q(this.VAsBoolean()));

         for (int i = 0; i < this.k.size(); i++) {
            AnimatedButton animatedbutton = this.k.get(i);
            NetworkHandlerHelper.Type_q nc$type_q = this.D.mAsNc_Type_q(i);
            animatedbutton.rAsVoid(nc$type_q);
            animatedbutton.field_22764 = nc$type_q.alpha() > 0.0;
            animatedbutton.field_22763 = this.D.wAsBoolean();
         }

         this.RAsVoid();
         if (this.P != null) {
            int j = this.D.wAsBoolean() && UpdateRuntime.notice() ? 1 : 0;
            this.P.field_22764 = this.P.field_22763 = j != 0;
            this.u.field_22764 = this.u.field_22763 = j != 0 && !this.g.compact();
            this.P.method_25355(class_2561.method_43470(this.g.compact() ? UpdateRuntime.noticeTitle() : UpdateRuntime.noticeAction()));
         }

         if (this.G != this.D.aAsNc_Type_j()) {
            NetworkHandlerHelper.Type_j nc$type_j = this.G;
            this.G = this.D.aAsNc_Type_j();
            this.method_56131();
            if (this.D.wAsBoolean()) {
               ClientLog.GAsVoid("Menu", "Launch reveal settled; native navigation active");
            } else if (this.D.LAsBoolean() && nc$type_j == NetworkHandlerHelper.Type_j.RETURN) {
               ClientLog.GAsVoid("Menu", "Entrance replay reached the welcome pose; waiting for entry");
            }
         }
      }
   }

   private void RAsVoid() {
      if (this.X != null) {
         int i = this.D.wAsBoolean() && (!WalkAnimationState.UAsW9_Type_i(this.b).visible() || this.S.AAsDouble() == 1.0) ? 1 : 0;
         this.X.field_22764 = this.X.field_22763 = i != 0;
         this.X.rAsVoid(NetworkHandlerHelper.Type_q.REST);
         this.X.method_25355(class_2561.method_43470("Switch Microsoft account: " + this.field_22787.method_1548().method_1676()));
      }
   }

   private void oAsVoid() {
      this.ZAsNc();
      if (this.D.RAsBoolean(this.VAsBoolean())) {
         this.method_48267();
         this.WAsVoid();
         ClientLog.GAsVoid(
            "Menu", "Entry accepted; logo anticipation and side arc into the lockup, then the wordmark slides out from behind it while the menu staggers in"
         );
      }
   }

   private boolean ZAsBoolean(double arg1, double arg3) {
      MenuLayout.Type_c menulayout$type_c = this.b.logo();
      MenuLayout.Type_c menulayout$type_c1 = this.b.title();
      int i = Math.min(menulayout$type_c.x(), menulayout$type_c1.x());
      int j = Math.min(menulayout$type_c.y(), menulayout$type_c1.y());
      int k = Math.max(menulayout$type_c.x() + menulayout$type_c.width(), menulayout$type_c1.x() + menulayout$type_c1.width());
      int l = Math.max(menulayout$type_c.y() + menulayout$type_c.height(), menulayout$type_c1.y() + menulayout$type_c1.height());
      return arg1 >= i && arg1 < k && arg3 >= j && arg3 < l;
   }

   private boolean hAsBoolean() {
      return this.D.wAsBoolean() && this.dAsN7().N;
   }

   private void zAsVoid() {
      this.ZAsNc();
      if (this.D.BAsBoolean(this.VAsBoolean())) {
         this.R.mAsVoid();
         this.method_48267();
         this.S.KAsVoid();
         this.WAsVoid();
         ClientLog.GAsVoid("Menu", "Logo clicked; rewinding the entrance to the welcome pose ({})", this.VAsBoolean() ? "animated" : "reduced motion");
      }
   }

   public boolean method_25400(class_11905 arg1) {
      return this.R.KAsBoolean(arg1) || super.method_25400(arg1);
   }

   public boolean method_25404(class_11908 arg1) {
      if (this.R.BAsBoolean(arg1)) {
         return true;
      } else {
         int i = arg1.comp_4795();
         if (this.D.ZAsBoolean(i)) {
            return true;
         } else {
            if (!this.D.wAsBoolean()) {
               if (i == 257 || i == 335 || i == 32) {
                  this.field_22787.method_48185(class_8015.field_41780);
                  this.D.LAsBoolean(i);
                  if (this.D.LAsBoolean()) {
                     this.Y.method_25354(this.field_22787.method_1483());
                     this.oAsVoid();
                  } else {
                     this.D.HAsVoid();
                     this.WAsVoid();
                  }

                  return true;
               }

               if (!this.D.LAsBoolean()) {
                  this.D.HAsVoid();
                  this.WAsVoid();
               }

               if (this.D.LAsBoolean()) {
                  return true;
               }
            }

            return super.method_25404(arg1);
         }
      }
   }

   public boolean method_16803(class_11908 arg1) {
      return this.D.WAsBoolean(arg1.comp_4795()) || super.method_16803(arg1);
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.R.zAsBoolean(arg1)) {
         return true;
      } else if (!this.D.wAsBoolean()) {
         if (arg1.method_74245() == 0) {
            this.e = true;
            if (this.D.LAsBoolean()) {
               this.Y.method_25354(this.field_22787.method_1483());
               this.oAsVoid();
            } else {
               this.D.HAsVoid();
               this.WAsVoid();
            }
         }

         return true;
      } else if (super.method_25402(arg1, arg2)) {
         return true;
      } else if (arg1.method_74245() == 0 && this.hAsBoolean() && this.ZAsBoolean(arg1.comp_4798(), arg1.comp_4799())) {
         this.e = true;
         this.Y.method_25354(this.field_22787.method_1483());
         this.zAsVoid();
         return true;
      } else {
         return false;
      }
   }

   public boolean method_25406(class_11909 arg1) {
      if (this.R.yAsBoolean()) {
         return true;
      } else if (this.e && arg1.method_74245() == 0) {
         this.e = false;
         return true;
      } else {
         return !this.D.wAsBoolean() || super.method_25406(arg1);
      }
   }

   public void method_49589() {
      super.method_49589();
      this.D.oAsVoid(arg1 -> class_3675.method_15987(this.field_22787.method_22683(), arg1));
      if (this.D.LAsBoolean()) {
         for (int i : new int[]{257, 335, 32}) {
            if (class_3675.method_15987(this.field_22787.method_22683(), i)) {
               this.D.LAsBoolean(i);
            }
         }
      }
   }

   public void method_25432() {
      this.R.mAsVoid();
      if (!this.D.LAsBoolean()) {
         this.D.HAsVoid();
      }

      this.S.hAsVoid(!this.D.LAsBoolean());
      super.method_25432();
   }

   public boolean method_25422() {
      return false;
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      return this.R.dAsBoolean(arg1, arg3, arg7) || super.method_25401(arg1, arg3, arg5, arg7);
   }

   public boolean method_25421() {
      return false;
   }

   private record Type_c(class_5481 text, float x, float width) {
   }
}
