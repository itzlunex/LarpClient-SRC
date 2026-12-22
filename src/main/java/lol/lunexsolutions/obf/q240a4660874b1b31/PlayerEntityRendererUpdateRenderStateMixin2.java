package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EmotecraftJsonReader;
import lol.lunexsolutions.LunexemoteSample;
import lol.lunexsolutions.Rg;
import lol.lunexsolutions.module.Emotes;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public abstract class PlayerEntityRendererUpdateRenderStateMixin2 {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void R(class_11890 arg1, class_10055 arg2, float arg3, CallbackInfo arg4) {
      try {
         Emotes.gAsVoid(arg1, arg2, arg3);
      } catch (RuntimeException runtimeexception) {
         ((LunexemoteSample)arg2).lunex$setEmoteWeight(0.0F);
         ClientLog.hAsVoid("Emotes", "Emote sampling failed; native pose kept", runtimeexception);
      }
   }

   @Inject(
      method = {"method_4212(Lnet/minecraft/class_10055;Lnet/minecraft/class_4587;FF)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void W(class_10055 arg1, class_4587 arg2, float arg3, float arg4, CallbackInfo arg5) {
      LunexemoteSample LunexemoteSample = (LunexemoteSample)arg1;
      if (LunexemoteSample.lunex$emoteWeight() > 0.0F) {
         Rg.IAsVoid(arg2, LunexemoteSample.lunex$emoteSample(), LunexemoteSample.lunex$emoteWeight());
      }
   }

   @Mixin({class_10055.class})
   public abstract static class q4644a4d563ac7edd implements LunexemoteSample {
      @Unique
      private final float[] W = new float[EmotecraftJsonReader.O];
      @Unique
      private float F;
      @Unique
      private float f;
      @Unique
      private String J;

      @Override
      public float[] lunex$emoteSample() {
         return this.W;
      }

      @Override
      public float lunex$emoteWeight() {
         return this.F;
      }

      @Override
      public void lunex$setEmoteWeight(float arg1) {
         this.F = arg1;
      }

      @Override
      public String lunex$emoteProp() {
         return this.J;
      }

      @Override
      public float lunex$emoteCycle() {
         return this.f;
      }

      @Override
      public void lunex$setEmoteProp(String arg1, float arg2) {
         this.J = arg1;
         this.f = arg2;
      }
   }
}
