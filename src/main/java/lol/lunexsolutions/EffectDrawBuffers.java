package lol.lunexsolutions;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.function.UnaryOperator;
import net.minecraft.class_10799;
import net.minecraft.class_1921;
import net.minecraft.class_4588;

public final class EffectDrawBuffers implements AutoCloseable {
   private final AutoCloseableBk M = new AutoCloseableBk(() -> "lunex effects", 524288);
   private final LinkedHashMap<class_1921, AutoCloseableBk.Type_v> V = new LinkedHashMap<>();
   private class_1921 X;
   private class_4588 J;

   public class_4588 XAsVertexConsumer(class_1921 arg1) {
      if (arg1 == this.X && this.J != null) {
         return this.J;
      } else {
         this.X = arg1;
         return this.J = this.M
            .dAsVertexConsumer(
               this.V
                  .computeIfAbsent(
                     arg1,
                     var1x -> this.M
                        .LAsBk_Type_v(var1x.method_23031(), var1x.method_23033(), var1x.method_60894() ? RenderSystem.getProjectionType().method_65045() : null)
                  )
            );
      }
   }

   public void EmptyActionMarker() {
      this.NAsVoid(UnaryOperator.identity());
   }

   public void NAsVoid(UnaryOperator<ImmediateMaterialState> arg1) {
      if (!this.V.isEmpty()) {
         this.X = null;
         this.J = null;

         try {
            this.M.PlayerActionHandler();

            for (Entry entry : this.V.entrySet()) {
               if (!NAsBoolean((class_1921)entry.getKey())) {
                  AutoCloseableBk.Type_c AutoCloseableBk$type_c = this.M.UAsBk_Type_c((AutoCloseableBk.Type_v)entry.getValue());
                  if (AutoCloseableBk$type_c != null) {
                     ImmediateMaterialState immediatematerialstate = arg1.apply(ImmediateMaterialState.prepare((class_1921)entry.getKey()));
                     if (!JumpRingRenderer.QAsBoolean(immediatematerialstate, AutoCloseableBk$type_c) && !SoftParticlePipeline.FAsBoolean(immediatematerialstate, AutoCloseableBk$type_c)
                        )
                      {
                        immediatematerialstate.drawFromBuffer(AutoCloseableBk$type_c);
                     }

                     Obf_258fd3b6.ItemStackHelper("Effect draw groups", 1L);
                  }
               }
            }

            for (Entry entry1 : this.V.entrySet()) {
               if (NAsBoolean((class_1921)entry1.getKey())) {
                  AutoCloseableBk.Type_c AutoCloseableBk$type_c = this.M.UAsBk_Type_c((AutoCloseableBk.Type_v)entry1.getValue());
                  if (AutoCloseableBk$type_c != null) {
                     ImmediateMaterialState immediatematerialstate1 = arg1.apply(ImmediateMaterialState.prepare((class_1921)entry1.getKey()));
                     if (!JumpRingRenderer.QAsBoolean(immediatematerialstate1, AutoCloseableBk$type_c)
                        && !SoftParticlePipeline.FAsBoolean(immediatematerialstate1, AutoCloseableBk$type_c)) {
                        immediatematerialstate1.drawFromBuffer(AutoCloseableBk$type_c);
                     }

                     Obf_258fd3b6.ItemStackHelper("Effect draw groups", 1L);
                  }
               }
            }
         } finally {
            this.V.clear();
            this.M.bAsVoid();
         }
      }
   }

   static boolean NAsBoolean(class_1921 arg0) {
      return arg0.method_73243() == class_10799.field_56816;
   }

   public void ItemStackHelper() {
      this.X = null;
      this.J = null;
      this.V.clear();
      this.M.bAsVoid();
   }

   public void hAsVoid() {
      this.V.clear();
      this.X = null;
      this.J = null;
      this.M.vAsVoid();
   }

   @Override
   public void close() {
      this.M.close();
   }
}
