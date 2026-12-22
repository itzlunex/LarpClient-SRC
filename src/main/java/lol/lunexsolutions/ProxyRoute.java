package lol.lunexsolutions;

import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.util.AttributeKey;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Objects;
import java.util.UUID;

public final class ProxyRoute {
   public static final AttributeKey<ProxyValidation.Type_y> Z = AttributeKey.valueOf("lunex_proxy_route");
   private static volatile ProxyRoute.Type_h O = new ProxyRoute.Type_h(null, null);

   private ProxyRoute() {
   }

   public static ProxyValidation.Type_y fAsPy_Type_y() {
      return O.active();
   }

   public static String jAsString() {
      return O.blocked();
   }

   public static void EAsVoid(ProxyValidation.Type_y arg0) {
      O = new ProxyRoute.Type_h(Objects.requireNonNull(arg0), null);
      ClientLog.GenericVoidOps("Proxy", "Server traffic now uses {} ({})", arg0.settings().label(), arg0.settings().authenticated() ? "with login" : "no login");
   }

   public static void IAsVoid() {
      if (O.active() != null || O.blocked() != null) {
         ClientLog.GenericVoidOps("Proxy", "Proxy off; server traffic connects directly");
      }

      O = new ProxyRoute.Type_h(null, null);
   }

   public static void iAsVoid(String arg0) {
      O = new ProxyRoute.Type_h(null, Objects.requireNonNull(arg0));
      ClientLog.oAsVoid("Proxy", "Server connections paused: {}", arg0);
   }

   public static ChannelFuture sAsChannelFuture(Bootstrap arg0, InetAddress arg1, int arg2) {
      ProxyRoute.Type_h proxyroute$type_h = O;
      if (!aAsBoolean(arg1)) {
         if (proxyroute$type_h.blocked() != null) {
            throw new UncheckedIOException(new ProxyChannelHandler.Type_r(proxyroute$type_h.blocked()));
         } else if (proxyroute$type_h.active() == null) {
            return arg0.connect(arg1, arg2);
         } else {
            arg0.handler(new ProxyRoute.Type_b(proxyroute$type_h.active(), arg0.config().handler()));
            ClientLog.XVoidOps("Proxy", "Opening a server connection through {}", proxyroute$type_h.active().settings().label());
            return arg0.connect(arg1, arg2);
         }
      } else {
         if (proxyroute$type_h.active() != null || proxyroute$type_h.blocked() != null) {
            ClientLog.XVoidOps("Proxy", "Local server address; connecting directly");
         }

         return arg0.connect(arg1, arg2);
      }
   }

   public static void mAsVoid(MinecraftSessionService arg0, Channel arg1, UUID arg2, String arg3, String arg4) throws AuthenticationException {
      ProxyValidation.Type_y proxyvalidation$type_y = arg1 == null ? null : (ProxyValidation.Type_y)arg1.attr(Z).get();
      if (proxyvalidation$type_y != null) {
         ProxySessionJoin.HAsVoid(proxyvalidation$type_y, arg2, arg3, arg4);
      } else {
         int i = arg1 != null
               && arg1.remoteAddress() instanceof InetSocketAddress inetsocketaddress
               && inetsocketaddress.getAddress() != null
               && aAsBoolean(inetsocketaddress.getAddress())
            ? 1
            : 0;
         if (i == 0 && (O.active() != null || O.blocked() != null)) {
            ClientLog.oAsVoid("Proxy", "A direct server connection is logging in while the proxy is on; it was opened before the proxy changed");
         }

         arg0.joinServer(arg2, arg3, arg4);
      }
   }

   public static boolean aAsBoolean(InetAddress arg0) {
      return arg0.isLoopbackAddress()
         || arg0.isAnyLocalAddress()
         || arg0.isLinkLocalAddress()
         || arg0.isSiteLocalAddress()
         || arg0 instanceof Inet6Address && (arg0.getAddress()[0] & 254) == 252;
   }

   public static long jAsLong(ProxyValidation.Type_y arg0) throws IOException, InterruptedException {
      return ProxySessionJoin.GAsLong(arg0);
   }

   static final class Type_b extends ChannelInitializer<Channel> {
      private final ProxyValidation.Type_y J;
      private final ChannelHandler r;

      Type_b(ProxyValidation.Type_y arg1, ChannelHandler arg2) {
         this.J = arg1;
         this.r = Objects.requireNonNull(arg2);
      }

      protected void initChannel(Channel arg1) {
         arg1.attr(ProxyRoute.Z).set(this.J);
         arg1.pipeline().addLast(new ChannelHandler[]{this.r}).addFirst("lunex_proxy", new ProxyChannelHandler(this.J));
      }
   }

   private record Type_h(ProxyValidation.Type_y active, String blocked) {
   }
}
