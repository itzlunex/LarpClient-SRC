package lol.lunexsolutions;

import lol.lunexsolutions.module.ChinaHat;
import lol.lunexsolutions.module.Wings;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5599;
import net.minecraft.class_5602;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_9950;

public final class AccountWalkOnAnimation {
   private final AccountWalkOnAnimation f;
   private final AccountCosmeticsRenderer r = new AccountCosmeticsRenderer();
   private CosmeticPlayerModel d;
   private CosmeticPlayerModel q;
   private class_9950 C;
   private int w = -1;
   private int K = -1;
   private W9.Type_c s;
   private double D;

   public AccountWalkOnAnimation(AccountWalkOnAnimation arg1) {
      this.f = arg1;
   }

   public void lAsVoid(class_332 arg1, RootMenuLayout arg2, ClientTitleScreen arg3, AccountSkinPreview arg4, int arg5, int arg6, boolean arg7, boolean arg8) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ChinaHat.Type_a chinahat$type_a = AccountCosmeticsRenderer.AAsChinaHat_Type_a();
      Wings.Type_n wings$type_n = AccountCosmeticsRenderer.oAsWings_Type_n();
      W9.Type_i W9$type_i = AccountWalkOnAnimation.WAsW9_Type_i(arg2, AccountCosmeticsRenderer.jAsDouble(chinahat$type_a, wings$type_n));
      int i = W9$type_i.visible() && class_310.method_18506() == null && class_310.method_1569() ? 1 : 0;
      W9.Type_m W9$type_m = this.f.pAsW9_Type_m(System.nanoTime(), i != 0, arg7, arg8, arg3.wAsBoolean(), W9$type_i, arg2.width(), arg5, arg6);
      this.D = W9$type_m.nameOpacity();
      if (W9$type_m.stage() != this.s) {
         if (W9$type_m.stage() == W9.Type_c.WALKING && this.s == W9.Type_c.HIDDEN) {
            ClientLog.GenericVoidOps("Menu", "Account walk-on started after menu reveal; native left-facing stride");
         } else if (W9$type_m.stage() == W9.Type_c.IDLE && this.s == W9.Type_c.TURNING) {
            ClientLog.GenericVoidOps("Menu", "Account walk-on settled; native idle and pointer tracking active");
         }

         this.s = W9$type_m.stage();
         ClientLog.XVoidOps("Menu", "Account preview: {}; vanilla gait, visible-time walk-on and pointer turn", this.s);
      }

      if (W9$type_i.visible() && W9$type_m.stage() != W9.Type_c.HIDDEN) {
         MenuLayout.Type_c menulayout$type_c = W9$type_i.model();
         int j = Math.round(W9$type_i.centerX() + (float)W9$type_m.xOffset());
         int k = Math.max(W9$type_i.renderWidth(), (int)Math.ceil(2.0 * AccountCosmeticsRenderer.DAsDouble(chinahat$type_a, wings$type_n) * W9$type_i.scale()));
         int l = j - k / 2;
         arg1.method_44379(
            arg2.navigation(0).x() + arg2.menuWidth() + 8, menulayout$type_c.y(), arg2.width(), menulayout$type_c.y() + menulayout$type_c.height() + 8
         );

         try {
            pAsVoid(arg1, j, W9$type_i.floorY(), Math.min(menulayout$type_c.width() * 0.3F, W9$type_i.scale() * 0.62F), 1.0);
            if (this.SAsBoolean(class_310)) {
               class_8685 class_8685 = AccountCosmeticsRenderer.DAsSkinTextures(class_310.method_53462().id(), arg4.FAsSkinTextures());
               CosmeticPlayerModel cosmeticplayermodel = class_8685.comp_1629() == class_7920.field_41122 ? this.q : this.d;
               cosmeticplayermodel.jAsVoid(W9$type_m.pose());
               La La = AccountCosmeticsRenderer.pAsLa();
               if (La != null && !KorbloxLegRenderer.DAsBoolean()) {
                  La = null;
               }

               cosmeticplayermodel.mAsVoid(
                  this.r
                     .OAsB1_Type_b(
                        AccountCosmeticsRenderer.TAsIdentifier(class_8685),
                        chinahat$type_a,
                        wings$type_n,
                        AccountCosmeticsRenderer.AAsBoolean(),
                        La,
                        W9$type_m.pose(),
                        this.C
                     )
               );
               arg1.method_70854(
                  cosmeticplayermodel,
                  class_8685.comp_1626().comp_3627(),
                  W9$type_i.scale(),
                  0.0F,
                  W9$type_m.pose().bodyYaw(),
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
            ClientLog.GenericVoidOps("Menu", "Account skin preview ready; native wide/slim models and cape, resource generation {}", i);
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
            GuiTextureDrawing.RAsVoid(arg0, 0, 0, Math.max(1, Math.round(arg3 * i / 8.0F)), Obf_fb0f88b2.pAsInt(110663832, arg4));
         }
      } finally {
         arg0.method_51448().popMatrix();
      }
   }

   public void RenderKStage() {
      this.f.lAsVoid();
   }

   public void hAsVoid(boolean arg1) {
      this.d = this.q = null;
      this.C = null;
      this.w = this.K = -1;
      this.f.NAsVoid(arg1);
   }
}
