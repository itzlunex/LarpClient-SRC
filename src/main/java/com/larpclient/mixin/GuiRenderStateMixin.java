package com.larpclient.mixin;

import com.larpclient.ClientLog;
import com.larpclient.TextureBindHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_11246;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11246.class})
public abstract class GuiRenderStateMixin implements TextureBindHelper.Type_e {
   @Unique
   private static final int R = 4;
   @Shadow
   @Final
   private List<?> field_60043;
   @Unique
   private final int[] V = new int[4];
   @Unique
   private final int[] C = new int[4];
   @Unique
   private final TextureBindHelper.Type_s[] D = new TextureBindHelper.Type_s[4];
   @Unique
   private final boolean[] y = new boolean[4];
   @Unique
   private int S;
   @Unique
   private int K;
   @Unique
   private static boolean r;

   @Override
   public void lunexWarpBegin(TextureBindHelper.Type_s arg1, boolean arg2) {
      if (this.S == 4) {
         this.K++;
         if (!r) {
            r = true;
            ClientLog.oAsVoid("GUI", "More than {} projected GUI ranges in one frame; extra content stays flat", 4);
         }
      } else {
         int i = this.S++;
         this.V[i] = this.field_60043.size();
         this.C[i] = 2147483647;
         this.D[i] = arg1;
         this.y[i] = arg2;
      }
   }

   @Override
   public void lunexWarpEnd() {
      if (this.K > 0) {
         this.K--;
      } else if (this.S > 0) {
         this.C[this.S - 1] = this.field_60043.size();
      }
   }

   @Inject(
      method = {"method_70926()V"},
      at = {@At("HEAD")}
   )
   private void O(CallbackInfo arg1) {
      Arrays.fill(this.D, null);
      this.S = this.K = 0;
   }

   @WrapOperation(
      method = {"method_71074(Ljava/util/function/Consumer;Lnet/minecraft/class_11246$class_11325;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;get(I)Ljava/lang/Object;"
      )}
   )
   private Object w(List<?> arg1, int arg2, Operation<Object> arg3) {
      int i = -1;

      for (int j = 0; j < this.S; j++) {
         if (arg2 >= this.V[j] && arg2 < this.C[j]) {
            i = j;
            break;
         }
      }

      if (i < 0) {
         TextureBindHelper.ZAsVoid(-1, null, false);
      } else {
         TextureBindHelper.ZAsVoid(arg2 - this.V[i], this.D[i], this.y[i]);
      }

      return arg3.call(new Object[]{arg1, arg2});
   }

   @Inject(
      method = {"method_71074(Ljava/util/function/Consumer;Lnet/minecraft/class_11246$class_11325;)V"},
      at = {@At("RETURN")}
   )
   private void K(CallbackInfo arg1) {
      TextureBindHelper.ZAsVoid(-1, null, false);
   }
}
