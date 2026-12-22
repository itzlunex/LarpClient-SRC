package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d;

import lol.lunexsolutions.wj;
import net.minecraft.class_10014;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_10014.class})
public class EndCrystalEntityRenderStateMixin implements wj {
   @Unique
   private int v = -2147483648;

   @Override
   public int lunexCrystalId() {
      return this.v;
   }

   @Override
   public void lunexCrystalId(int arg1) {
      this.v = arg1;
   }
}
