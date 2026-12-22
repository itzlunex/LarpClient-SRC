package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.ChunkRegionHelper;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_4184;
import net.minecraft.class_5539;
import net.minecraft.class_638;
import net.minecraft.class_769;
import net.minecraft.class_8679;
import net.minecraft.class_846.class_851;
import net.minecraft.class_8679.class_762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8679.class})
public abstract class ChunkRenderingDataPreparerMixin {
   @Shadow
   private class_769 field_45623;
   @Unique
   private boolean Q;
   @Unique
   private volatile LongOpenHashSet E;
   @Unique
   private volatile class_2338 I;

   @Shadow
   public abstract void method_52817();

   @Inject(
      method = {"method_52834(ZLnet/minecraft/class_4184;Lnet/minecraft/class_4604;Ljava/util/List;Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void G(CallbackInfo arg1) {
      boolean flag = AuraCombatState.oAsBoolean();
      if (flag != this.Q) {
         this.method_52817();
      }

      this.Q = flag;
   }

   @Inject(
      method = {"method_52833(ZLnet/minecraft/class_4184;Lnet/minecraft/class_243;Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void q(boolean arg1, class_4184 arg2, class_243 arg3, LongOpenHashSet arg4, CallbackInfo arg5) {
      LongOpenHashSet longopenhashset = null;
      class_638 class_638 = class_310.method_1551().field_1687;
      if (this.Q && class_638 != null) {
         longopenhashset = new LongOpenHashSet();
         AtomicReferenceArray atomicreferencearray = class_638.method_2935().field_16246.field_16251;

         for (int i = 0; i < atomicreferencearray.length(); i++) {
            class_2818 class_2818 = (class_2818)atomicreferencearray.get(i);
            if (class_2818 != null) {
               class_1923 class_1923 = class_2818.method_12004();
               if (class_638.method_2935().method_2857(class_1923.field_9181, class_1923.field_9180, class_2806.field_12803, false) == class_2818) {
                  longopenhashset.add(class_1923.method_8324());
               }
            }
         }
      }

      this.I = arg2.method_19328().method_10062();
      this.E = longopenhashset;
   }

   @Inject(
      method = {"method_52821(Lnet/minecraft/class_4184;Ljava/util/Queue;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void w(class_4184 arg1, Queue<class_762> arg2, CallbackInfo arg3) {
      LongOpenHashSet longopenhashset = this.E;
      if (longopenhashset != null && this.field_45623 != null && this.I != null) {
         class_5539 class_5539 = this.field_45623.method_52840();
         ChunkRegionHelper.ChunkRegionHelper(longopenhashset, this.I, this.field_45623.method_52839(), class_5539.method_32891(), class_5539.method_31597(), var2xx -> {
            class_851 class_851 = this.field_45623.method_3323(class_4076.method_18677(var2xx).method_19767());
            if (class_851 != null) {
               arg2.add(ChunkInfoInvoker.createNode(class_851, null, 0));
            }
         });
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_52819(Lnet/minecraft/class_1923;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void s(CallbackInfo arg1) {
      if (this.Q) {
         this.method_52817();
      }
   }

   @Inject(
      method = {"method_52826(Lnet/minecraft/class_769;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void M(class_769 arg1, CallbackInfo arg2) {
      this.E = null;
      this.I = null;
      this.Q = false;
   }
}
