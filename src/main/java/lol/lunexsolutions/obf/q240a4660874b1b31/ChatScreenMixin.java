package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ChatOverlayEditor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.HudEditorController;
import lol.lunexsolutions.HudRenderer;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_4717;
import net.minecraft.class_12225.class_12226;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_408.class})
public abstract class ChatScreenMixin extends class_437 {
   @Shadow
   protected class_342 field_2382;
   @Shadow
   private class_4717 field_21616;
   @Unique
   private final HudEditorController K = new HudEditorController();
   @Unique
   private final ChatOverlayEditor M = new ChatOverlayEditor();
   @Unique
   private Object j;

   protected ChatScreenMixin(class_2561 arg1) {
      super(arg1);
   }

   @Unique
   private boolean D() {
      return ((Object)this).getClass() == class_408.class && this.field_22787.field_1724 != null && this.field_22787.field_1687 != null;
   }

   @Unique
   private boolean z(double arg1, double arg3) {
      if (!(arg3 >= this.field_22790 - 14) && !this.field_2382.method_25405(arg1, arg3)) {
         if (this.field_21616.field_21612 != null && this.field_21616.field_21612.field_2771.method_3318((int)arg1, (int)arg3)) {
            return true;
         } else {
            class_12226 class_12226 = new class_12226(this.method_64506(), (int)arg1, (int)arg3).method_76756(true);
            this.field_22787.field_1705.method_1743().method_75803(class_12226, this.field_22790, this.field_22787.field_1705.method_1738(), true);
            return class_12226.method_75777() != null;
         }
      } else {
         return true;
      }
   }

   @Inject(
      method = {"method_25426()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void S(CallbackInfo arg1) {
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == null || this.j == this.field_22787.field_1687);
      this.K.xAsVoid();
      this.M.NAsVoid();
   }

   @Inject(
      method = {"method_25426()V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void Q(CallbackInfo arg1) {
      this.j = this.field_22787.field_1687;
      if (this.D()) {
         ClientLog.XVoidOps("HUD editor", "Chat mouse editing ready");
      }
   }

   @Inject(
      method = {"method_25402(Lnet/minecraft/class_11909;Z)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void H(class_11909 arg1, boolean arg2, CallbackInfoReturnable<Boolean> arg3) {
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == this.field_22787.field_1687);
      if (!this.D() || !this.K.eAsBoolean() && !this.M.SAsBoolean()) {
         if (this.D() && this.z(arg1.comp_4798(), arg1.comp_4799())) {
            this.K.WAsVoid();
            this.M.vAsVoid();
         }
      } else {
         arg3.setReturnValue(true);
      }
   }

   @Inject(
      method = {"method_25402(Lnet/minecraft/class_11909;Z)Z"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void a(class_11909 arg1, boolean arg2, CallbackInfoReturnable<Boolean> arg3) {
      if (!(Boolean)arg3.getReturnValue() && this.D() && this.field_22787.method_1569()) {
         List list = HudRenderer.pAsList();
         boolean flag = this.z(arg1.comp_4798(), arg1.comp_4799());
         if (!flag
            && !this.K.SAsBoolean(arg1.comp_4798(), arg1.comp_4799(), this.field_22789, this.field_22790, list)
            && this.M.uAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245())) {
            this.K.pAsVoid(null);
            arg3.setReturnValue(true);
         } else {
            this.M.vAsVoid();
            if (this.K.OAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245(), this.field_22789, this.field_22790, list, flag)) {
               arg3.setReturnValue(true);
            }
         }
      }
   }

   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == this.field_22787.field_1687);
      if (this.D() && this.M.OAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245())) {
         return true;
      } else {
         return this.D()
               && this.K
                  .QAsBoolean(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245(), this.field_22789, this.field_22790, this.field_22787.method_74189())
            ? true
            : super.method_25403(arg1, arg2, arg4);
      }
   }

   public boolean method_25406(class_11909 arg1) {
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == this.field_22787.field_1687);
      if (this.D() && this.M.sAsBoolean(arg1.method_74245())) {
         return true;
      } else {
         return this.D() && this.K.NAsBoolean(arg1.method_74245()) ? true : super.method_25406(arg1);
      }
   }

   @Inject(
      method = {"method_25401(DDDD)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void A(double arg1, double arg3, double arg5, double arg7, CallbackInfoReturnable<Boolean> arg9) {
      if (this.D() && this.field_22787.method_1569()) {
         boolean flag = this.z(arg1, arg3);
         if (this.K.GAsBoolean(arg1, arg3, arg7, flag)
            || !flag && !this.K.SAsBoolean(arg1, arg3, this.field_22789, this.field_22790, HudRenderer.pAsList()) && this.M.rAsBoolean(arg1, arg3, arg7)) {
            arg9.setReturnValue(true);
         }
      }
   }

   @Inject(
      method = {"method_25404(Lnet/minecraft/class_11908;)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void B(class_11908 arg1, CallbackInfoReturnable<Boolean> arg2) {
      if (this.D() && this.field_22787.method_1569() && this.K.GAsBoolean(arg1.comp_4795())) {
         arg2.setReturnValue(true);
      }
   }

   public boolean method_25400(class_11905 arg1) {
      return this.D() && this.field_22787.method_1569() && this.K.lAsBoolean(arg1.comp_4793()) ? true : super.method_25400(arg1);
   }

   public void method_25393() {
      super.method_25393();
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == this.field_22787.field_1687);
      this.M.rAsVoid(this.field_22787.method_1569());
   }

   @Inject(
      method = {"method_25394(Lnet/minecraft/class_332;IIF)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void t(class_332 arg1, int arg2, int arg3, float arg4, CallbackInfo arg5) {
      this.K.eAsVoid(this.field_22787.method_1569(), this.j == this.field_22787.field_1687);
      if (this.D() && this.field_22787.method_1569()) {
         arg1.method_71048();
         boolean flag = this.z(arg2, arg3);
         this.M.sAsVoid(arg1, arg2, arg3, flag || this.K.SAsBoolean(arg2, arg3, this.field_22789, this.field_22790, HudRenderer.pAsList()));
         this.K.mAsVoid(arg1, arg2, arg3, this.field_22789, this.field_22790, flag);
         arg1.method_71048();
      }
   }

   @Inject(
      method = {"method_25432()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void I(CallbackInfo arg1) {
      this.K.eAsVoid(true, true);
      this.K.xAsVoid();
      this.M.NAsVoid();
   }
}
