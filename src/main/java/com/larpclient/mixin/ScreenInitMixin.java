package com.larpclient.mixin;

import com.larpclient.ContainerScaleAccess;
import com.larpclient.MenuPopupLayout;
import com.larpclient.MenuPopupHost;
import com.larpclient.WorldZoneHelper;
import com.larpclient.TextureBindHelper;
import com.larpclient.module.GUIAnimation;
import com.larpclient.module.Module3DUI;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public abstract class ScreenInitMixin implements ContainerScaleAccess, MenuPopupHost {
   @Shadow
   public int field_22789;
   @Shadow
   public int field_22790;
   @Unique
   private long d;
   @Unique
   private float J = 1.0F;
   @Unique
   private boolean e;
   @Unique
   private boolean t;
   @Unique
   private WorldZoneHelper W;
   @Unique
   private boolean L;

   @Override
   public void lunexOpenMenuPopup() {
      this.W = new WorldZoneHelper();
   }

   @Override
   public WorldZoneHelper lunexMenuPopup() {
      return this.W;
   }

   @Override
   public boolean lunexDrawingMenuPopup() {
      return this.L;
   }

   @Inject(
      method = {"method_25423(II)V"},
      at = {@At("TAIL")}
   )
   private void s(int arg1, int arg2, CallbackInfo arg3) {
      this.d = System.nanoTime();
      this.J = 1.0F;
   }

   @Override
   public float lunexContainerScale() {
      return this.J;
   }

   @WrapMethod(
      method = {"method_47413(Lnet/minecraft/class_332;IIF)V"}
   )
   private void U(class_332 arg1, int arg2, int arg3, float arg4, Operation<Void> arg5) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.W != null && class_310.field_1687 == null) {
         MenuPopupLayout.Type_x aq$type_x = this.W.XAsAq_Type_x(System.nanoTime(), class_310.method_18506() == null && class_310.method_1569(), MenuPopupHost.CAsBoolean());
         if (!this.W.LAsBoolean()) {
            arg1.method_51448().pushMatrix();
            arg1.method_51448().mul(aq$type_x.matrix(this.field_22789 / 2.0, this.field_22790 / 2.0));
            this.L = true;

            try {
               arg5.call(
                  new Object[]{
                     arg1,
                     (int)Math.round(aq$type_x.localX(arg2, this.field_22789 / 2.0)),
                     (int)Math.round(aq$type_x.localY(arg3, this.field_22790 / 2.0)),
                     arg4
                  }
               );
            } finally {
               this.L = false;
               arg1.method_51448().popMatrix();
            }

            return;
         }
      }

      TextureBindHelper.Type_n xt$type_n = Module3DUI.jAsXt_Type_n((class_437)(Object)this);
      if (xt$type_n == null) {
         this.A(arg1, arg2, arg3, arg4, arg5);
      } else {
         arg1.method_71048();
         Module3DUI.BAsVoid(arg1, this.field_22789, this.field_22790);
         class_310.method_1551().field_1705.method_72738();
         double[] adouble = xt$type_n.inverse(arg2, arg3);

         try {
            TextureBindHelper.oAsVoid(arg1, xt$type_n, true, () -> this.A(arg1, (int)Math.floor(adouble[0]), (int)Math.floor(adouble[1]), arg4, arg5));
         } finally {
            arg1.method_71048();
            TextureBindHelper.cAsVoid(this.J, this.field_22789 / 2.0, this.field_22790 / 2.0);
         }
      }
   }

   @Unique
   private void A(class_332 arg1, int arg2, int arg3, float arg4, Operation<Void> arg5) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      this.e = ((Object)this) instanceof class_465 && guianimation != null && guianimation.XAsBoolean();
      this.J = this.e ? guianimation.wAsFloat(this.d) : 1.0F;
      if (!this.e) {
         arg5.call(new Object[]{arg1, arg2, arg3, arg4});
      } else {
         arg1.method_51448().pushMatrix();
         this.V(arg1, this.J);
         int i = (int)Math.round(guianimation.uAsDouble(arg2, this.field_22789 / 2.0, this.J));
         int j = (int)Math.round(guianimation.uAsDouble(arg3, this.field_22790 / 2.0, this.J));

         try {
            arg5.call(new Object[]{arg1, i, j, arg4});
         } finally {
            arg1.method_51448().popMatrix();
            this.e = false;
            this.t = false;
         }
      }
   }

   @Unique
   private void V(class_332 arg1, float arg2) {
      arg1.method_51448().translate(this.field_22789 / 2.0F, this.field_22790 / 2.0F);
      arg1.method_51448().scale(arg2, arg2);
      arg1.method_51448().translate(-this.field_22789 / 2.0F, -this.field_22790 / 2.0F);
   }

   @Inject(
      method = {"method_52752(Lnet/minecraft/class_332;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void h(class_332 arg1, CallbackInfo arg2) {
      if (TextureBindHelper.JAsXt_Type_s(this) != null) {
         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_25420(Lnet/minecraft/class_332;IIF)V"},
      at = {@At("HEAD")}
   )
   private void i(class_332 arg1, int arg2, int arg3, float arg4, CallbackInfo arg5) {
      this.t = this.e;
      if (this.t) {
         arg1.method_51448().pushMatrix();
         this.V(arg1, 1.0F / this.J);
      }
   }

   @Inject(
      method = {"method_25420(Lnet/minecraft/class_332;IIF)V"},
      at = {@At("RETURN")}
   )
   private void o(class_332 arg1, int arg2, int arg3, float arg4, CallbackInfo arg5) {
      if (this.t) {
         arg1.method_51448().popMatrix();
         this.t = false;
      }
   }
}
