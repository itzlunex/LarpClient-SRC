package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ProxyRoute;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import java.net.InetAddress;
import net.minecraft.class_2535;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_2535.class})
public abstract class ClientConnectionMixin {
   @Redirect(
      method = {"method_52271(Ljava/net/InetSocketAddress;Lnet/minecraft/class_12239;Lnet/minecraft/class_2535;)Lio/netty/channel/ChannelFuture;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lio/netty/bootstrap/Bootstrap;connect(Ljava/net/InetAddress;I)Lio/netty/channel/ChannelFuture;"
      )}
   )
   private static ChannelFuture v(Bootstrap arg0, InetAddress arg1, int arg2) {
      return ProxyRoute.sAsChannelFuture(arg0, arg1, arg2);
   }
}
