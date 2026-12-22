package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.KnockbackVectorHelper;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.AutoAnchor;
import lol.lunexsolutions.module.AutoCrystal;
import lol.lunexsolutions.module.AutoTrap;
import lol.lunexsolutions.module.AutoWeb;
import lol.lunexsolutions.module.GrimSpeed;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.Scaffold;
import lol.lunexsolutions.module.TargetStrafe;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_1309.class})
public class LivingEntityApplyMovementInputMixin {
   @ModifyArg(
      method = {"method_26318(Lnet/minecraft/class_243;F)Lnet/minecraft/class_243;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V"
      )},
      index = 1
   )
   private class_243 t(class_243 arg1) {
      return ((Object)this) instanceof class_746 class_746 ? TargetStrafe.qAsVec3d(class_746, arg1) : arg1;
   }

   @Inject(
      method = {"method_6007()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_6070()V"
      )}
   )
   private void X(CallbackInfo arg1) {
      if (((Object)this) instanceof class_746 class_746) {
         GrimSpeed.yAsVoid(class_746);
      }
   }

   @ModifyVariable(
      method = {"method_6031(F)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true
   )
   private float l(float arg1) {
      if (((Object)this) != class_310.method_1551().field_1724) {
         return arg1;
      } else {
         Scaffold scaffold = Scaffold.FAsScaffold();
         if (scaffold != null) {
            arg1 = scaffold.UAsFloat(arg1);
         }

         AutoTrap autotrap = AutoTrap.oAsAutoTrap();
         if (autotrap != null) {
            arg1 = autotrap.KAsFloat(arg1);
         }

         AutoWeb autoweb = AutoWeb.PAsAutoWeb();
         if (autoweb != null) {
            arg1 = autoweb.zAsFloat(arg1);
         }

         AutoAnchor autoanchor = AutoAnchor.SAsAutoAnchor();
         if (autoanchor != null) {
            arg1 = autoanchor.IAsFloat(arg1);
         }

         AutoCrystal autocrystal = AutoCrystal.vAsAutoCrystal();
         return autocrystal == null ? arg1 : autocrystal.DAsFloat(arg1);
      }
   }

   @Inject(
      method = {"method_6043()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void C(CallbackInfo arg1) {
      if (((Object)this) == class_310.method_1551().field_1724) {
         Aura.bAsVoid((class_746)(Object)this, "jump-before");
         JumpFX jumpfx = JumpFX.JAsJumpFX();
         if (jumpfx != null) {
            jumpfx.PlayerActionHandler();
         }
      }
   }

   @Inject(
      method = {"method_6043()V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void v(CallbackInfo arg1) {
      if (((Object)this) == class_310.method_1551().field_1724) {
         Aura.bAsVoid((class_746)(Object)this, "jump-after");
      }
   }

   @Redirect(
      method = {"method_6043()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_36454()F"
      )}
   )
   private float V(class_1309 arg1) {
      return arg1 == class_310.method_1551().field_1724 && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.SCAFFOLD ? AuraCombatState.jAsFloat() : arg1.method_36454();
   }

   @ModifyArgs(
      method = {"method_6005(DDD)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_18800(DDD)V"
      )}
   )
   private void Q(Args arg1, double arg2, double arg4, double arg6) {
      if (((Object)this) == class_310.method_1551().field_1724) {
         class_243 class_243 = ((class_1309)(Object)this).method_18798();
         class_243 class_243x = new class_243((Double)arg1.get(0), (Double)arg1.get(1), (Double)arg1.get(2));
         class_243 class_243xx = class_243.method_1019(KnockbackVectorHelper.eAsVec3d(class_243x.method_1020(class_243), false));
         arg1.set(0, class_243xx.field_1352);
         arg1.set(1, class_243xx.field_1351);
         arg1.set(2, class_243xx.field_1350);
      }
   }
}
