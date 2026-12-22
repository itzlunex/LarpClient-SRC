package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d;

import lol.lunexsolutions.CrystalId;
import net.minecraft.class_10014;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_10014.class})
public class EndCrystalEntityRenderStateMixin implements CrystalId {
   @Unique
   private int v = -2147483648;

   @Override
   public int crystalId() {
      return this.v;
   }

   @Override
   public void crystalId(int arg1) {
      this.v = arg1;
   }
}
