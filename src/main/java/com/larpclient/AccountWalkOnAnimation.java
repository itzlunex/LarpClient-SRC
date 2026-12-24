package com.larpclient;

import com.larpclient.module.ChinaHat;
import com.larpclient.module.Wings;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5599;
import net.minecraft.class_5602;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_9950;

public final class AccountWalkOnAnimation {
   private final WalkAnimationState f;
   private final AccountCosmeticsRenderer r = new AccountCosmeticsRenderer();
   private CosmeticPlayerModel d;
   private CosmeticPlayerModel q;
   private class_9950 C;
   private int w = -1;
   private int K = -1;
   private WalkAnimationState.Type_c s;
   private double D;

   public AccountWalkOnAnimation(WalkAnimationState arg1) {
      this.f = arg1;
   }

   public void lAsVoid(class_332 arg1, RootMenuLayout arg2, NetworkHandlerHelper arg3, AccountSkinPreview arg4, int arg5, int arg6, boolean arg7, boolean arg8) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ChinaHat.Type_a chinahat$type_a = AccountCosmeticsRenderer.AAsChinaHat_Type_a();
      Wings.Type_n wings$type_n = AccountCosmeticsRenderer.oAsWings_Type_n();
      WalkAnimationState.Type_i w9$type_i = WalkAnimationState.WAsW9_Type_i(arg2, AccountCosmeticsRenderer.jAsDouble(chinahat$type_a, wings$type_n));
      int i = w9$type_i.visible() && class_310.method_18506() == null && class_310.method_1569() ? 1 : 0;
      WalkAnimationState.Type_m w9$type_m = this.f.pAsW9_Type_m(System.nanoTime(), i != 0, arg7, arg8, arg3.wAsBoolean(), w9$type_i, arg2.width(), arg5, arg6);
      this.D = w9$type_m.nameOpacity();
      if (w9$type_m.stage() != this.s) {
         if (w9$type_m.stage() == WalkAnimationState.Type_c.WALKING && this.s == WalkAnimationState.Type_c.HIDDEN) {
            ClientLog.GAsVoid("Menu", "Account walk-on started after menu reveal; native left-facing stride");
         } else if (w9$type_m.stage() == WalkAnimationState.Type_c.IDLE && this.s == WalkAnimationState.Type_c.TURNING) {
            ClientLog.GAsVoid("Menu", "Account walk-on settled; native idle and pointer tracking active");
         }

         this.s = w9$type_m.stage();
         ClientLog.XAsVoid("Menu", "Account preview: {}; vanilla gait, visible-time walk-on and pointer turn", this.s);
      }

      if (w9$type_i.visible() && w9$type_m.stage() != WalkAnimationState.Type_c.HIDDEN) {
         MenuLayout.Type_c menulayout$type_c = w9$type_i.model();
         int j = Math.round(w9$type_i.centerX() + (float)w9$type_m.xOffset());
         int k = Math.max(w9$type_i.renderWidth(), (int)Math.ceil(2.0 * AccountCosmeticsRenderer.DAsDouble(chinahat$type_a, wings$type_n) * w9$type_i.scale()));
         int l = j - k / 2;
         arg1.method_44379(
            arg2.navigation(0).x() + arg2.menuWidth() + 8, menulayout$type_c.y(), arg2.width(), menulayout$type_c.y() + menulayout$type_c.height() + 8
         );

         try {
            pAsVoid(arg1, j, w9$type_i.floorY(), Math.min(menulayout$type_c.width() * 0.3F, w9$type_i.scale() * 0.62F), 1.0);
            if (this.SAsBoolean(class_310)) {
               class_8685 class_8685 = AccountCosmeticsRenderer.DAsSkinTextures(class_310.method_53462().id(), arg4.FAsSkinTextures());
               CosmeticPlayerModel cosmeticplayermodel = class_8685.comp_1629() == class_7920.field_41122 ? this.q : this.d;
               cosmeticplayermodel.jAsVoid(w9$type_m.pose());
               KorbloxData la = AccountCosmeticsRenderer.pAsLa();
               if (la != null && !KorbloxLegRenderer.DAsBoolean()) {
                  la = null;
               }

               cosmeticplayermodel.mAsVoid(
                  this.r
                     .OAsB1_Type_b(
                        AccountCosmeticsRenderer.TAsIdentifier(class_8685),
                        chinahat$type_a,
                        wings$type_n,
                        AccountCosmeticsRenderer.AAsBoolean(),
                        la,
                        w9$type_m.pose(),
                        this.C
                     )
               );
               arg1.method_70854(
                  cosmeticplayermodel,
                  class_8685.comp_1626().comp_3627(),
                  w9$type_i.scale(),
                  0.0F,
                  w9$type_m.pose().bodyYaw(),
                  -1.0625F,
                  l,
                  menulayout$type_c.y(),
                  l + k,
                  menulayout$type_c.y() + menulayout$type_c.height()
               );
            } else {
               int i1 = Math.min(48, menulayout$type_c.width() / 2);
               arg4.fAsVoid(arg1, j - i1 / 2, menulayout$type_c.y() + menulayout$type_c.height() / 3, i1);
            }
         } finally {
            arg1.method_44380();
         }
      }
   }

   public double AAsDouble() {
      return this.D;
   }

   private boolean SAsBoolean(class_310 arg1) {
      int i = BloomQuality.J;
      if (this.K == i) {
         return false;
      } else if (this.w == i && this.d != null) {
         return true;
      } else {
         try {
            class_5599 class_5599 = arg1.method_31974();
            this.d = new CosmeticPlayerModel(class_5599.method_32072(class_5602.field_27577));
            this.q = new CosmeticPlayerModel(class_5599.method_32072(class_5602.field_27581), true);
            this.C = new class_9950(class_5599.method_32072(class_5602.field_52980));
            this.w = i;
            ClientLog.GAsVoid("Menu", "Account skin preview ready; native wide/slim models and cape, resource generation {}", i);
            return true;
         } catch (RuntimeException runtimeexception) {
            this.d = this.q = null;
            this.C = null;
            this.K = i;
            ClientLog.lAsVoid("Menu", "Account model bake failed; showing the account portrait until reopen or resource reload", runtimeexception);
            return false;
         }
      }
   }

   private static void pAsVoid(class_332 arg0, float arg1, int arg2, float arg3, double arg4) {
      arg0.method_51448().pushMatrix();

      try {
         arg0.method_51448().translate(arg1, arg2);
         arg0.method_51448().scale(1.0F, 0.13F);

         for (int i = 8; i >= 1; i--) {
            GuiTextureDrawing.RAsVoid(arg0, 0, 0, Math.max(1, Math.round(arg3 * i / 8.0F)), ColorMath.pAsInt(110663832, arg4));
         }
      } finally {
         arg0.method_51448().popMatrix();
      }
   }

   public void KAsVoid() {
      this.f.lAsVoid();
   }

   public void hAsVoid(boolean arg1) {
      this.d = this.q = null;
      this.C = null;
      this.w = this.K = -1;
      this.f.NAsVoid(arg1);
   }
}
