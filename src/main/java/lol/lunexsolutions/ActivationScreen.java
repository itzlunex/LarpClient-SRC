package lol.lunexsolutions;

import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_638;

public class ActivationScreen extends class_437 {
   private static final class_2960 u = class_2960.method_60655("lunexsolutions", "textures/gui/logo.png");
   private final class_437 b;
   private final class_638 j;
   private String T = "";
   private String X = "";
   private boolean m;
   private class_342 n;
   private class_4185 h;
   private class_4185 v;
   private class_4185 P;
   private final AccountPopupController o = new AccountPopupController(this);
   private int t;
   private int z;
   private int s;
   private int Z;
   private int p;
   private int I;

   public ActivationScreen() {
      this(null);
   }

   public ActivationScreen(class_437 arg1) {
      super(class_2561.method_43470("LunexSolutions"));
      this.b = arg1;
      this.j = class_310.method_1551().field_1687;
      this.X = SessionManager.pAsString();
      String s = SessionManager.fAsString();
      if (s != null) {
         this.T = s;
      }
   }

   protected void method_25426() {
      this.TextStyleHelper();
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
   }

   public boolean method_25404(class_11908 arg1) {
      return false;
   }

   private void dAsVoid() {
   }

   public void method_25393() {
      this.TextStyleHelper();
   }

   static ActivationScreen.Type_k LAsPu_Type_k(Object arg0, Object arg1, boolean arg2) {
      if (arg2 && arg0 == arg1) {
         return ActivationScreen.Type_k.WORKSPACE;
      } else {
         return arg1 != null ? ActivationScreen.Type_k.GAMEPLAY : ActivationScreen.Type_k.TITLE;
      }
   }

   private void TextStyleHelper() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (SessionManager.HAsBoolean() && class_310.field_1755 == this) {
         ActivationScreen.Type_k activationscreen$type_k = LAsPu_Type_k(this.j, class_310.field_1687, this.b != null);
         ClientLog.GenericVoidOps("Auth", "Authentication complete; returning to {}", activationscreen$type_k);

         class_310.method_1507((class_437)(switch (activationscreen$type_k) {
            case WORKSPACE -> this.b;
            case GAMEPLAY -> null;
            case TITLE -> new class_442();
         }));
      }
   }

   public boolean method_25421() {
      return false;
   }

   public boolean method_25422() {
      return false;
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      return this.o.zAsBoolean(arg1) || super.method_25402(arg1, arg2);
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      return this.o.dAsBoolean(arg1, arg3, arg7) || super.method_25401(arg1, arg3, arg5, arg7);
   }

   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      return this.o.yAsBoolean() || super.method_25403(arg1, arg2, arg4);
   }

   public boolean method_25406(class_11909 arg1) {
      return this.o.yAsBoolean() || super.method_25406(arg1);
   }

   public boolean method_25400(class_11905 arg1) {
      return this.o.KAsBoolean(arg1) || super.method_25400(arg1);
   }

   public void method_25432() {
      this.o.mAsVoid();
      super.method_25432();
   }

   public static enum Type_k {
      WORKSPACE,
      GAMEPLAY,
      TITLE;
   }
}
