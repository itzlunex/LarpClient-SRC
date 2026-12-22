package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.MinecraftClientHttpException;
import com.mojang.authlib.yggdrasil.response.ErrorResponse;
import com.mojang.util.UndashedUuid;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.ssl.SslHandler;
import io.netty.resolver.NoopAddressResolverGroup;
import io.netty.util.concurrent.Future;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import net.minecraft.class_12239;

final class ProxySessionJoin {
   static final URI c = URI.create("https://sessionserver.mojang.com/session/minecraft/join");
   static final int d = 10000;
   static final int W = 15;
   static final int D = 65536;

   private ProxySessionJoin() {
   }

   static void HAsVoid(ProxyValidation.Type_y arg0, UUID arg1, String arg2, String arg3) throws AuthenticationException {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("accessToken", arg2);
      jsonobject.addProperty("selectedProfile", UndashedUuid.toString(arg1));
      jsonobject.addProperty("serverId", arg3);

      ProxySessionJoin.Type_x proxysessionjoin$type_x;
      try {
         proxysessionjoin$type_x = xAsOf_Type_x(arg0, c, jsonobject.toString());
      } catch (IOException ioexception) {
         ClientLog.oAsVoid(
            "Proxy",
            "Mojang join check through {} failed ({}); the server login stops instead of going direct",
            arg0.settings().label(),
            ioexception.getClass().getSimpleName()
         );
         throw new AuthenticationException(ioexception.getMessage());
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new AuthenticationException("Proxy " + arg0.settings().label() + ": the join check was interrupted");
      }

      if (proxysessionjoin$type_x.status() / 100 == 2) {
         ClientLog.GenericVoidOps("Proxy", "Mojang join check passed through {}", arg0.settings().label());
      } else {
         ClientLog.oAsVoid("Proxy", "Mojang join check through {} returned HTTP {}", arg0.settings().label(), proxysessionjoin$type_x.status());
         throw NAsAuthenticationException(proxysessionjoin$type_x.status(), proxysessionjoin$type_x.body());
      }
   }

   static AuthenticationException NAsAuthenticationException(int arg0, String arg1) {
      ErrorResponse errorresponse = xAsErrorResponse(arg1);
      return (errorresponse == null ? new MinecraftClientHttpException(arg0) : new MinecraftClientHttpException(arg0, errorresponse))
         .toAuthenticationException();
   }

   static long GAsLong(ProxyValidation.Type_y arg0) throws IOException, InterruptedException {
      long i = System.nanoTime();
      CompletableFuture completablefuture = new CompletableFuture();
      ChannelFuture channelfuture = JAsBootstrap(arg0, new ProxySessionJoin.Type_k(arg0, completablefuture)).connect(IAsInetSocketAddress(arg0, c.getHost()));
      channelfuture.addListener(var1x -> {
         if (!var1x.isSuccess()) {
            completablefuture.completeExceptionally(var1x.cause());
         }
      });

      long j;
      try {
         uAsObject(arg0, completablefuture);
         j = (System.nanoTime() - i) / 1000000L;
      } finally {
         channelfuture.channel().close();
      }

      return j;
   }

   static ProxySessionJoin.Type_x xAsOf_Type_x(ProxyValidation.Type_y arg0, URI arg1, String arg2) throws IOException, InterruptedException {
      if ("https".equals(arg1.getScheme()) && arg1.getPort() == -1) {
         byte[] abyte = arg2.getBytes(StandardCharsets.UTF_8);
         DefaultFullHttpRequest defaultfullhttprequest = new DefaultFullHttpRequest(
            HttpVersion.HTTP_1_1, HttpMethod.POST, arg1.getRawPath(), Unpooled.wrappedBuffer(abyte)
         );
         defaultfullhttprequest.headers()
            .set(HttpHeaderNames.HOST, arg1.getHost())
            .set(HttpHeaderNames.CONTENT_TYPE, "application/json; charset=utf-8")
            .set(HttpHeaderNames.CONTENT_LENGTH, abyte.length)
            .set(HttpHeaderNames.ACCEPT, "application/json")
            .set(HttpHeaderNames.USER_AGENT, "Java/" + System.getProperty("java.version"))
            .set(HttpHeaderNames.CONNECTION, HttpHeaderValues.CLOSE);
         CompletableFuture completablefuture = new CompletableFuture();

         ChannelFuture channelfuture;
         try {
            channelfuture = JAsBootstrap(arg0, new ProxySessionJoin.Type_w(arg0, arg1.getHost(), defaultfullhttprequest, completablefuture))
               .connect(IAsInetSocketAddress(arg0, arg1.getHost()));
         } catch (RuntimeException runtimeexception) {
            defaultfullhttprequest.release();
            throw runtimeexception;
         }

         channelfuture.addListener(var1x -> {
            if (!var1x.isSuccess()) {
               completablefuture.completeExceptionally(var1x.cause());
            }
         });

         ProxySessionJoin.Type_x arg12;
         try {
            arg12 = (ProxySessionJoin.Type_x)uAsObject(arg0, completablefuture);
         } finally {
            channelfuture.channel().close();
         }

         return arg12;
      } else {
         throw new IllegalArgumentException("Proxy requests use default HTTPS endpoints");
      }
   }

   private static Bootstrap JAsBootstrap(ProxyValidation.Type_y arg0, ChannelHandler arg1) {
      class_12239 class_12239 = net.minecraft.class_12239.method_75867(false);
      return (Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(class_12239.method_75869())).channel(class_12239.method_75870()))
            .resolver(NoopAddressResolverGroup.INSTANCE)
            .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 10000))
         .handler(arg1);
   }

   private static InetSocketAddress IAsInetSocketAddress(ProxyValidation.Type_y arg0, String arg1) throws IOException {
      return arg0.settings().type() == ProxyValidation.Type_j.SOCKS4
         ? new InetSocketAddress(InetAddress.getByName(arg1), 443)
         : InetSocketAddress.createUnresolved(arg1, 443);
   }

   private static <T> T uAsObject(ProxyValidation.Type_y arg0, CompletableFuture<T> arg1) throws IOException, InterruptedException {
      try {
         return arg1.get(15L, TimeUnit.SECONDS);
      } catch (TimeoutException timeoutexception) {
         arg1.cancel(false);
         throw new ProxyChannelHandler.Type_r("Proxy " + arg0.settings().label() + ": the request did not finish in time");
      } catch (ExecutionException executionexception) {
         Throwable throwable = executionexception.getCause();
         if (throwable instanceof ProxyChannelHandler.Type_r proxychannelhandler$type_r) {
            throw proxychannelhandler$type_r;
         } else if (throwable instanceof SSLException) {
            throw new ProxyChannelHandler.Type_r("Proxy " + arg0.settings().label() + ": the secure connection through the proxy failed", throwable);
         } else {
            throw new ProxyChannelHandler.Type_r("Proxy " + arg0.settings().label() + ": the request failed", throwable);
         }
      }
   }

   private static ErrorResponse xAsErrorResponse(String arg0) {
      try {
         JsonObject jsonobject = JsonParser.parseString(arg0).getAsJsonObject();
         return new ErrorResponse(mAsString(jsonobject, "path"), mAsString(jsonobject, "error"), mAsString(jsonobject, "errorMessage"), null);
      } catch (RuntimeException runtimeexception) {
         return null;
      }
   }

   private static String mAsString(JsonObject arg0, String arg1) {
      return arg0.has(arg1) && arg0.get(arg1).isJsonPrimitive() ? arg0.get(arg1).getAsString() : null;
   }

   private static SslHandler OAsSslHandler(String arg0) throws NoSuchAlgorithmException {
      SSLEngine sslengine = SSLContext.getDefault().createSSLEngine(arg0, 443);
      sslengine.setUseClientMode(true);
      SSLParameters sslparameters = sslengine.getSSLParameters();
      sslparameters.setEndpointIdentificationAlgorithm("HTTPS");
      sslparameters.setServerNames(List.of(new SNIHostName(arg0)));
      sslengine.setSSLParameters(sslparameters);
      return new SslHandler(sslengine);
   }

   static final class Type_c extends SimpleChannelInboundHandler<FullHttpResponse> {
      private final FullHttpRequest l;
      private final CompletableFuture<ProxySessionJoin.Type_x> d;

      Type_c(FullHttpRequest arg1, CompletableFuture<ProxySessionJoin.Type_x> arg2) {
         this.l = arg1;
         this.d = arg2;
      }

      public void channelActive(ChannelHandlerContext arg1) {
         arg1.writeAndFlush(this.l.retain());
      }

      protected void channelRead0(ChannelHandlerContext arg1, FullHttpResponse arg2) {
         this.d.complete(new ProxySessionJoin.Type_x(arg2.status().code(), arg2.content().toString(StandardCharsets.UTF_8)));
         arg1.close();
      }

      public void exceptionCaught(ChannelHandlerContext arg1, Throwable arg2) {
         this.d.completeExceptionally(arg2);
         arg1.close();
      }

      public void channelInactive(ChannelHandlerContext arg1) {
         this.d.completeExceptionally(new IOException("The connection closed before a response"));
      }

      public void handlerRemoved(ChannelHandlerContext arg1) {
         if (this.l.refCnt() > 0) {
            this.l.release();
         }
      }
   }

   static final class Type_k extends ChannelInitializer<Channel> {
      private final ProxyValidation.Type_y a;
      private final CompletableFuture<Void> D;

      Type_k(ProxyValidation.Type_y arg1, CompletableFuture<Void> arg2) {
         this.a = arg1;
         this.D = arg2;
      }

      protected void initChannel(Channel arg1) {
         arg1.pipeline().addLast("lunex_proxy", new ProxyChannelHandler(this.a)).addLast("lunex_probe", new ProxySessionJoin.Type_u(this.D));
      }
   }

   static final class Type_u extends ChannelInboundHandlerAdapter {
      private final CompletableFuture<Void> L;

      Type_u(CompletableFuture<Void> arg1) {
         this.L = arg1;
      }

      public void channelActive(ChannelHandlerContext arg1) {
         this.L.complete(null);
         arg1.close();
      }
   }

   static final class Type_w extends ChannelInitializer<Channel> {
      private final ProxyValidation.Type_y M;
      private final String i;
      private final FullHttpRequest H;
      private final CompletableFuture<ProxySessionJoin.Type_x> L;

      Type_w(ProxyValidation.Type_y arg1, String arg2, FullHttpRequest arg3, CompletableFuture<ProxySessionJoin.Type_x> arg4) {
         this.M = arg1;
         this.i = arg2;
         this.H = arg3;
         this.L = arg4;
      }

      protected void initChannel(Channel arg1) throws Exception {
         arg1.pipeline()
            .addLast("lunex_proxy", new ProxyChannelHandler(this.M))
            .addLast("tls", ProxySessionJoin.OAsSslHandler(this.i))
            .addLast("http", new HttpClientCodec())
            .addLast("aggregate", new HttpObjectAggregator(65536))
            .addLast("lunex_response", new ProxySessionJoin.Type_c(this.H, this.L));
      }
   }

   record Type_x(int status, String body) {
   }
}
