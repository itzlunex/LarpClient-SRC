package com.larpclient;

import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_12249;
import net.minecraft.class_572;
import net.minecraft.class_591;
import net.minecraft.class_630;

public final class CosmeticPlayerModel extends class_591 {
   private final class_572<class_10034> M;
   private final class_630 F;
   private final class_630 u;
   private final class_630 V;
   private final class_630 c;
   private final class_10055 C = new class_10055();
   private AccountCosmeticsRenderer.Type_b J;

   public CosmeticPlayerModel(class_630 arg1) {
      this(arg1, false);
   }

   public CosmeticPlayerModel(class_630 arg1, boolean arg2) {
      super(arg1, arg2);
      this.M = new class_572<>(arg1, var1x -> class_12249.method_76000(var1x));
      this.F = arg1.method_32086("head");
      this.u = arg1.method_32086("body");
      this.V = arg1.method_32086("right_leg");
      this.c = arg1.method_32086("left_leg");
   }

   public void jAsVoid(WalkAnimationState.Type_w arg1) {
      this.C.field_53328 = arg1.ageInTicks();
      this.C.field_53450 = arg1.walkPosition();
      this.C.field_53451 = arg1.walkSpeed();
      this.C.field_53447 = (float)Math.toDegrees(arg1.headYaw());
      this.C.field_53448 = (float)Math.toDegrees(arg1.headPitch());
      AccountCosmeticsRenderer.DAsVoid(this.C, arg1);
      this.M.method_17087(this.C);
   }

   class_10055 QAsPlayerEntityRenderState() {
      return this.C;
   }

   class_630 XAsModelPart() {
      return this.F;
   }

   class_630 vAsModelPart() {
      return this.u;
   }

   class_630 tAsModelPart() {
      return this.V;
   }

   class_630 PAsModelPart() {
      return this.c;
   }

   void mAsVoid(AccountCosmeticsRenderer.Type_b arg1) {
      this.J = arg1;
      KorbloxData la = arg1 == null ? null : arg1.korblox();
      this.F.field_3665 = arg1 == null || !arg1.headless();
      this.V.field_3665 = la == null || !la.right();
      this.c.field_3665 = la == null || !la.left();
   }

   AccountCosmeticsRenderer.Type_b HAsB1_Type_b() {
      return this.J;
   }
}
