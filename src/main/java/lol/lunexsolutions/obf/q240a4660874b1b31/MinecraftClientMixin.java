package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClickGuiScreen;
import lol.lunexsolutions.PetTrailRenderer;
import lol.lunexsolutions.AnimationStateTracker;
import lol.lunexsolutions.module.WorldMenu;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class MinecraftClientMixin {
   @Inject(
      method = {"method_1507(Lnet/minecraft/class_437;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void U(class_437 arg1, CallbackInfo arg2) {
      class_437 class_437 = ((class_310)(Object)this).field_1755;
      if (class_437 != arg1) {
         AnimationStateTracker AnimationStateTracker = f.pAsWz(class_437);
         if (AnimationStateTracker != null) {
            AnimationStateTracker.PlayerActionHandler();
         }
      }
   }

   @Inject(
      method = {"method_1507(Lnet/minecraft/class_437;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void O(class_437 arg1, CallbackInfo arg2) {
      if (arg1 instanceof ClickGuiScreen clickguiscreen && WorldMenu.gAsBoolean(clickguiscreen)) {
         arg2.cancel();
         class_310 class_310 = (class_310)(Object)this;
         if (class_310.field_1755 != null) {
            class_310.method_1507(null);
         }
      }
   }

   @Mixin({class_757.class})
   public abstract static class GameRendererOverlayMixin {
      @Shadow
      @Final
      private class_310 field_4015;
      @Shadow
      @Final
      private class_11246 field_59966;

      @Inject(
         method = {"method_3192"},
         AtEStateHelper = {@At(
            value = "INVOKE",
            shift = Shift.AFTER,
            target = "Lnet/minecraft/class_11246;method_70926()V"
         )}
      )
      private void H(class_9779 arg1, boolean arg2, CallbackInfo arg3) {
         WorldMenu.WAsVoid(new class_332(this.field_4015, this.field_59966, -10000, -10000), arg1.method_60637(false));
      }

      @Inject(
         method = {"method_3192"},
         AtEStateHelper = {@At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
         )}
      )
      private void r(class_9779 arg1, boolean arg2, CallbackInfo arg3) {
         if (ClickGuiScreen.MAsBoolean()) {
            ClickGuiScreen.kAsVoid(new class_332(this.field_4015, this.field_59966, -10000, -10000), arg1.method_60637(false));
         }
      }
   }
}
