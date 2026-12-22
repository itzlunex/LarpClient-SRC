package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import java.util.List;
import net.minecraft.class_338;
import net.minecraft.class_303.class_7590;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_338.class})
public abstract class ChatHudMixin {
   @Shadow
   private int field_2066;
   @Shadow
   private boolean field_2067;
   @Shadow
   @Final
   private List<class_7590> field_2064;
   @Unique
   private long o = -1L;

   @Shadow
   private void method_44813() {
      throw new AssertionError();
   }

   @Shadow
   public abstract int method_1813();

   @Inject(
      method = {"method_45584()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void S(CallbackInfo arg1) {
      if (this.o != DisplayAliasManager.CAsLong()) {
         this.o = DisplayAliasManager.CAsLong();
         int i = this.field_2066;
         boolean flag = this.field_2067;
         this.method_44813();
         this.field_2066 = Math.max(0, Math.min(i, this.field_2064.size() - this.method_1813()));
         this.field_2067 = flag;
      }
   }
}
