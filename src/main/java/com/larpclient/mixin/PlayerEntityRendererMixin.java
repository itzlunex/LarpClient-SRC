package com.larpclient.mixin;

import com.larpclient.ClientLog;
import com.larpclient.PlayerCosmeticsFeature;
import com.larpclient.KorbloxData;
import com.larpclient.KorbloxRenderAccess;
import com.larpclient.EntityRenderHelper;
import com.larpclient.KeyInputHelper;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_5617.class_5618;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class PlayerEntityRendererMixin {
   @Inject(
      method = {"<init>(Lnet/minecraft/class_5617$class_5618;Z)V"},
      at = {@At("TAIL")}
   )
   private void A(class_5618 arg1, boolean arg2, CallbackInfo arg3) {
      class_1007 class_1007 = (class_1007)(Object)this;
      ((KeyInputHelper)class_1007.method_4038()).lunex$markSkin();
      ((LivingEntityRendererInvoker)this).lunex$addLayer(new PlayerCosmeticsFeature(class_1007));
   }

   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void J(class_11890 arg1, class_10055 arg2, float arg3, CallbackInfo arg4) {
      try {
         EntityRenderHelper.RAsVoid(arg1, arg2);
      } catch (RuntimeException runtimeexception) {
         EntityRenderHelper.OAsVoid(arg2);
         ClientLog.hAsVoid("Roblox", "Headless/Korblox extraction failed; native head and legs kept", runtimeexception);
      }
   }

   @Mixin({class_10055.class})
   public abstract static class q2a459f250e4cab16 implements KorbloxRenderAccess {
      @Unique
      private int X;
      @Unique
      private KorbloxData u;

      @Override
      public int lunex$headless() {
         return this.X;
      }

      @Override
      public KorbloxData lunex$korblox() {
         return this.u;
      }

      @Override
      public void lunex$roblox(int arg1, KorbloxData arg2) {
         this.X = arg1;
         this.u = arg2;
      }
   }
}
