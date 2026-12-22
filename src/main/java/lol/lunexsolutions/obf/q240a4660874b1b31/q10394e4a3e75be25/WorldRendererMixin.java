package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.XVoidOps;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Collection;
import net.minecraft.class_11658;
import net.minecraft.class_11954;
import net.minecraft.class_11973;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_761;
import net.minecraft.class_765;
import net.minecraft.class_824;
import net.minecraft.class_827;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_761.class})
public abstract class WorldRendererMixin {
   @Shadow
   private class_638 field_4085;
   @Shadow
   @Final
   private class_824 field_27741;

   @WrapMethod(
      method = {"method_74314(Lnet/minecraft/class_4184;FLnet/minecraft/class_11658;)V"}
   )
   private void q(class_4184 arg1, float arg2, class_11658 arg3, Operation<Void> arg4) {
      arg4.call(new Object[]{arg1, arg2, arg3});
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (this.field_4085 != null && fakespawnercontroller.XAsBoolean()) {
         Collection collection = fakespawnercontroller.jAsCollection(this.field_4085);
         if (!collection.isEmpty()) {
            class_827 class_827 = this.field_27741.method_3550((class_2636)collection.iterator().next());
            if (class_827 != null) {
               Collection collection1 = fakespawnercontroller.gAsCollection(this.field_4085, arg1.method_71156(), class_827.method_33893());
               LongOpenHashSet longopenhashset = new LongOpenHashSet();
               arg3.field_62646
                  .removeIf(
                     var2x -> fakespawnercontroller.vAsBoolean(var2x.field_62673)
                        && !class_827.method_3563()
                        && !XVoidOps.BAsFrustum().method_23093(new class_238(var2x.field_62673))
                  );

               for (class_11954 class_11954 : arg3.field_62646) {
                  if (fakespawnercontroller.vAsBoolean(class_11954.field_62673)) {
                     longopenhashset.add(class_11954.field_62673.method_10063());
                  }
               }

               int j = 0;

               for (Object obj2586 : collection1) {
                  class_2586 class_2586 = (class_2586)obj2586;
                  class_2338 class_2338 = class_2586.method_11016();
                  if (!class_2586.method_11015() && this.field_4085.method_22340(class_2338) && fakespawnercontroller.vAsBoolean(class_2338)) {
                     class_827 class_827x = this.field_27741.method_3550(class_2586);
                     if (class_827x != null
                        && class_827x.method_33892(class_2586, arg1.method_71156())
                        && (class_827x.method_3563() || XVoidOps.BAsFrustum().method_23093(new class_238(class_2338)))) {
                        if (longopenhashset.contains(class_2338.method_10063())) {
                           j++;
                        } else {
                           class_11954 class_11954x = this.field_27741.method_74348(class_2586, arg2, null);
                           if (class_11954x != null) {
                              arg3.field_62646.add(class_11954x);
                              j++;
                           }
                        }
                     }
                  }
               }

               fakespawnercontroller.dAsVoid(collection1.size(), j);

               for (class_11954 class_11954x : arg3.field_62646) {
                  if (class_11954x instanceof class_11973 class_11973
                     && class_11973.field_62750 != null
                     && fakespawnercontroller.vAsBoolean(class_11954x.field_62673)) {
                     int k = class_765.method_24186(class_11954x.field_62676);
                     int l = class_765.method_24187(class_11954x.field_62676);

                     for (class_2350 class_2350 : class_2350.values()) {
                        class_2338 class_2338 = class_11954x.field_62673.method_10093(class_2350);
                        if (this.field_4085.method_22340(class_2338)) {
                           int i = class_761.method_23794(this.field_4085, class_2338);
                           k = Math.max(k, class_765.method_24186(i));
                           l = Math.max(l, class_765.method_24187(i));
                        }
                     }

                     class_11954x.field_62676 = class_765.method_23687(k, l);
                     class_11973.field_62750.field_61820 = class_11954x.field_62676;
                  }
               }
            }
         }
      }
   }
}
