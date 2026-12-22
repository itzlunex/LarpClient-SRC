package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ProxyRoute;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.util.UUID;
import net.minecraft.class_2535;
import net.minecraft.class_635;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_635.class})
public abstract class ClientLoginNetworkHandlerMixin {
   @Shadow
   @Final
   private class_2535 field_3707;

   @Redirect(
      method = {"method_2892(Ljava/lang/String;)Lnet/minecraft/class_2561;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/authlib/minecraft/MinecraftSessionService;joinServer(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;)V"
      )}
   )
   private void U(MinecraftSessionService arg1, UUID arg2, String arg3, String arg4) throws AuthenticationException {
      ProxyRoute.mAsVoid(arg1, ((ClientConnectionAccessor)this.field_3707).proxyChannel(), arg2, arg3, arg4);
   }
}
