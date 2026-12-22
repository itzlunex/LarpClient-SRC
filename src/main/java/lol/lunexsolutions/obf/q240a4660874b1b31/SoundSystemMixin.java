package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_4224;
import net.minecraft.class_1140.class_11518;
import net.minecraft.class_4235.class_4236;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1140.class})
public abstract class SoundSystemMixin {
   @Shadow
   @Final
   private Map<class_1113, class_4236> field_18950;
   @Unique
   private final Set<class_1113> e = new HashSet<>();

   @Shadow
   private float method_4853(class_1113 arg1) {
      throw new AssertionError("Mixin shadow");
   }

   @Inject(
      method = {"method_4857()V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void K(CallbackInfo arg1) {
      if (Removals.KAsRemovals() != null && (Removals.KAsRemovals().isRuntimeActive() || !this.e.isEmpty())) {
         this.e.retainAll(this.field_18950.keySet());

         for (Entry entry : this.field_18950.entrySet()) {
            class_1113 class_1113 = (class_1113)entry.getKey();
            if (Removals.uAsBoolean(class_1113.method_4775().toString())) {
               if (this.e.add(class_1113)) {
                  ((class_4236)entry.getValue()).method_19735(arg0 -> arg0.method_19647(0.0F));
               }
            } else if (this.e.remove(class_1113)) {
               float f = this.method_4853(class_1113);
               ((class_4236)entry.getValue()).method_19735(var1x -> var1x.method_19647(f));
            }
         }
      }
   }

   @Inject(
      method = {"method_4854(Lnet/minecraft/class_1113;)Lnet/minecraft/class_1140$class_11518;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void M(class_1113 arg1, CallbackInfoReturnable<class_11518> arg2) {
      if (Removals.uAsBoolean(arg1.method_4775().toString())) {
         arg2.setReturnValue(class_11518.field_60956);
      }
   }

   @Inject(
      method = {"method_4853(Lnet/minecraft/class_1113;)F"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void m(class_1113 arg1, CallbackInfoReturnable<Float> arg2) {
      if (Removals.uAsBoolean(arg1.method_4775().toString())) {
         arg2.setReturnValue(0.0F);
      }
   }
}
