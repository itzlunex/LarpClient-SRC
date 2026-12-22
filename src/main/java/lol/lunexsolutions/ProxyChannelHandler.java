package lol.lunexsolutions;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ScheduledFuture;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

public final class ProxyChannelHandler extends ChannelDuplexHandler {
   public static final String Y = "lunex_proxy";
   static final int f = 10;
   static final int A = 8192;
   private final ProxyValidation.Type_y v;
   private InetSocketAddress g;
   private ChannelPromise r;
   private PendingWriteQueue q;
   private ByteBuf j = Unpooled.EMPTY_BUFFER;
   private ScheduledFuture<?> L;
   private boolean z;
   private boolean x;
   private boolean E;
   private int m;

   public ProxyChannelHandler(ProxyValidation.Type_y arg1) {
      this.v = arg1;
   }

   public void handlerAdded(ChannelHandlerContext arg1) {
      this.q = new PendingWriteQueue(arg1);
   }

   public void connect(ChannelHandlerContext arg1, SocketAddress arg2, SocketAddress arg3, ChannelPromise arg4) {
      if (this.g != null) {
         arg4.setFailure(new ProxyChannelHandler.Type_r("Proxy connection was already started"));
      } else if (arg2 instanceof InetSocketAddress inetsocketaddress) {
         this.g = inetsocketaddress;
         this.r = arg4;
         arg4.addListener(var1xx -> {
            if (var1xx.isCancelled()) {
               arg1.close();
            }
         });
         ChannelPromise channelpromise = arg1.newPromise();
         channelpromise.addListener(var2x -> {
            if (!var2x.isSuccess() && !var2x.isCancelled()) {
               this.RenderKStage(arg1, new ProxyChannelHandler.Type_r(this.MAsString() + "could not reach the proxy", var2x.cause()));
            }
         });
         arg1.connect(this.v.address(), arg3, channelpromise);
      } else {
         arg4.setFailure(new ProxyChannelHandler.Type_r("Proxy destinations must be network addresses"));
      }
   }

   public void channelActive(ChannelHandlerContext arg1) {
      this.L = arg1.executor()
         .schedule(() -> this.RenderKStage(arg1, new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy did not answer in time")), 10L, TimeUnit.SECONDS);

      try {
         this.mAsVoid(arg1);
      } catch (ProxyChannelHandler.Type_r proxychannelhandler$type_r) {
         this.RenderKStage(arg1, proxychannelhandler$type_r);
      }
   }

   public void channelRead(ChannelHandlerContext arg1, Object arg2) {
      if (this.z) {
         arg1.fireChannelRead(arg2);
      } else if (arg2 instanceof ByteBuf bytebuf) {
         if (this.x) {
            bytebuf.release();
         } else {
            if (this.j.isReadable()) {
               this.j = Unpooled.wrappedBuffer(new ByteBuf[]{this.j, bytebuf});
            } else {
               this.j.release();
               this.j = bytebuf;
            }

            try {
               if (this.j.readableBytes() > 8192) {
                  throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy sent an oversized reply");
               }

               while (!this.z && !this.x && this.mAsBoolean(arg1)) {
               }
            } catch (ProxyChannelHandler.Type_r proxychannelhandler$type_r) {
               this.RenderKStage(arg1, proxychannelhandler$type_r);
            }
         }
      } else {
         ReferenceCountUtil.release(arg2);
      }
   }

   public void channelInactive(ChannelHandlerContext arg1) throws Exception {
      if (this.z) {
         super.channelInactive(arg1);
      } else {
         this.RenderKStage(arg1, new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy closed the connection"));
      }
   }

   public void exceptionCaught(ChannelHandlerContext arg1, Throwable arg2) {
      if (this.z) {
         arg1.fireExceptionCaught(arg2);
      } else {
         this.RenderKStage(
            arg1,
            arg2 instanceof ProxyChannelHandler.Type_r proxychannelhandler$type_r
               ? proxychannelhandler$type_r
               : new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy connection failed", arg2)
         );
      }
   }

   public void write(ChannelHandlerContext arg1, Object arg2, ChannelPromise arg3) {
      if (this.z) {
         arg1.write(arg2, arg3);
      } else if (this.x) {
         ReferenceCountUtil.release(arg2);
         arg3.setFailure(new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy connection failed"));
      } else {
         this.q.add(arg2, arg3);
      }
   }

   public void flush(ChannelHandlerContext arg1) {
      if (this.z) {
         arg1.flush();
      } else {
         this.E = true;
      }
   }

   public void handlerRemoved(ChannelHandlerContext arg1) {
      if (this.L != null) {
         this.L.cancel(false);
      }

      if (!this.z) {
         if (!this.q.isEmpty()) {
            this.q.removeAndFailAll(new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy connection closed"));
         }

         if (this.j.refCnt() > 0 && this.j != Unpooled.EMPTY_BUFFER) {
            this.j.release();
         }

         this.j = Unpooled.EMPTY_BUFFER;
      }
   }

   private void mAsVoid(ChannelHandlerContext arg1) throws ProxyChannelHandler.Type_r {
      ProxyValidation proxyvalidation = this.v.settings();
      ByteBuf bytebuf = arg1.alloc().buffer();
      switch (proxyvalidation.type()) {
         case SOCKS5:
            if (proxyvalidation.authenticated()) {
               bytebuf.writeBytes(new byte[]{5, 2, 0, 2});
            } else {
               bytebuf.writeBytes(new byte[]{5, 1, 0});
            }
            break;
         case SOCKS4:
            bytebuf.writeByte(4).writeByte(1).writeShort(this.g.getPort());
            byte[] abyte = proxyvalidation.username().getBytes(StandardCharsets.UTF_8);
            if (this.g.isUnresolved()) {
               byte[] abyte1 = OAsByteArray(this.g.getHostString());
               bytebuf.writeBytes(new byte[]{0, 0, 0, 1}).writeBytes(abyte).writeByte(0).writeBytes(abyte1).writeByte(0);
            } else {
               if (!(this.g.getAddress() instanceof Inet4Address inet4address)) {
                  bytebuf.release();
                  throw new ProxyChannelHandler.Type_r(this.MAsString() + "SOCKS4 proxies cannot reach IPv6 servers");
               }

               bytebuf.writeBytes(inet4address.getAddress()).writeBytes(abyte).writeByte(0);
            }
            break;
         case HTTP:
            String s = WAsString(this.g);
            StringBuilder stringbuilder = new StringBuilder("CONNECT ").append(s).append(" HTTP/1.1\r\nHost: ").append(s).append("\r\n");
            if (proxyvalidation.authenticated()) {
               stringbuilder.append("Proxy-Authorization: Basic ")
                  .append(Base64.getEncoder().encodeToString((proxyvalidation.username() + ":" + proxyvalidation.password()).getBytes(StandardCharsets.UTF_8)))
                  .append("\r\n");
            }

            bytebuf.writeBytes(stringbuilder.append("\r\n").toString().getBytes(StandardCharsets.ISO_8859_1));
      }

      arg1.writeAndFlush(bytebuf).addListener(var2x -> {
         if (!var2x.isSuccess()) {
            this.RenderKStage(arg1, new ProxyChannelHandler.Type_r(this.MAsString() + "could not talk to the proxy", var2x.cause()));
         }
      });
   }

   private boolean mAsBoolean(ChannelHandlerContext arg1) throws ProxyChannelHandler.Type_r {
      ProxyValidation proxyvalidation = this.v.settings();
      switch (proxyvalidation.type()) {
         case SOCKS5:
            return this.SAsBoolean(arg1, proxyvalidation);
         case SOCKS4:
            if (this.j.readableBytes() < 8) {
               return false;
            } else {
               short short1 = this.j.readUnsignedByte();
               short short2 = this.j.readUnsignedByte();
               this.j.skipBytes(6);
               if (short1 != 0) {
                  throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy does not speak SOCKS4");
               } else {
                  if (short2 == 90) {
                     this.tAsVoid(arg1);
                     return true;
                  }

                  throw new ProxyChannelHandler.Type_r(
                     this.MAsString() + (short2 != 92 && short2 != 93 ? "the proxy refused the connection" : "the proxy rejected the user ID")
                  );
               }
            }
         case HTTP:
            int i = this.PAsInt();
            if (i < 0) {
               return false;
            } else {
               String s = this.j.readCharSequence(i + 4 - this.j.readerIndex(), StandardCharsets.ISO_8859_1).toString();
               String s1 = s.substring(0, Math.max(0, s.indexOf("\r\n")));
               String[] astring = s1.split(" ", 3);
               if (astring.length >= 2 && astring[0].startsWith("HTTP/1.")) {
                  int j;
                  try {
                     j = Integer.parseInt(astring[1]);
                  } catch (NumberFormatException numberformatexception) {
                     throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy sent an invalid reply");
                  }

                  if (j == 407) {
                     throw new ProxyChannelHandler.Type_r(
                        this.MAsString()
                           + (proxyvalidation.authenticated() ? "the proxy rejected the username or password" : "the proxy needs a username and password")
                     );
                  }

                  if (j / 100 != 2) {
                     throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy refused the connection (HTTP " + j + ")");
                  }

                  this.tAsVoid(arg1);
                  return true;
               }

               throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy does not speak HTTP CONNECT");
            }
         default:
            return false;
      }
   }

   private boolean SAsBoolean(ChannelHandlerContext arg1, ProxyValidation arg2) throws ProxyChannelHandler.Type_r {
      if (this.m == 0) {
         if (this.j.readableBytes() < 2) {
            return false;
         } else {
            short short3 = this.j.readUnsignedByte();
            short short4 = this.j.readUnsignedByte();
            if (short3 != 5) {
               throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy does not speak SOCKS5");
            } else if (short4 == 2 && arg2.authenticated()) {
               byte[] abyte = arg2.username().getBytes(StandardCharsets.UTF_8);
               byte[] abyte1 = arg2.password().getBytes(StandardCharsets.UTF_8);
               arg1.writeAndFlush(arg1.alloc().buffer().writeByte(1).writeByte(abyte.length).writeBytes(abyte).writeByte(abyte1.length).writeBytes(abyte1));
               this.m = 1;
               return true;
            } else if (short4 != 0) {
               throw new ProxyChannelHandler.Type_r(
                  this.MAsString()
                     + (
                        short4 == 255
                           ? (arg2.authenticated() ? "the proxy refused these login methods" : "the proxy needs a username and password")
                           : "the proxy chose an unsupported login method"
                     )
               );
            } else {
               this.gAsVoid(arg1);
               this.m = 2;
               return true;
            }
         }
      } else if (this.m == 1) {
         if (this.j.readableBytes() < 2) {
            return false;
         } else {
            this.j.readUnsignedByte();
            if (this.j.readUnsignedByte() != 0) {
               throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy rejected the username or password");
            } else {
               this.gAsVoid(arg1);
               this.m = 2;
               return true;
            }
         }
      } else if (this.j.readableBytes() < 5) {
         return false;
      } else {
         int i = this.j.readerIndex();
         short short1 = this.j.getUnsignedByte(i + 3);

         int j = switch (short1) {
            case 1 -> 10;
            default -> -1;
            case 3 -> 7 + this.j.getUnsignedByte(i + 4);
            case 4 -> 22;
         };
         if (this.j.getUnsignedByte(i) != 5) {
            throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy does not speak SOCKS5");
         } else {
            short short2 = this.j.getUnsignedByte(i + 1);
            if (short2 != 0) {
               throw new ProxyChannelHandler.Type_r(this.MAsString() + aAsString(short2));
            } else if (j < 0) {
               throw new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy sent an invalid reply");
            } else if (this.j.readableBytes() < j) {
               return false;
            } else {
               this.j.skipBytes(j);
               this.tAsVoid(arg1);
               return true;
            }
         }
      }
   }

   private void gAsVoid(ChannelHandlerContext arg1) throws ProxyChannelHandler.Type_r {
      ByteBuf bytebuf = arg1.alloc().buffer().writeBytes(new byte[]{5, 1, 0});
      if (this.g.isUnresolved()) {
         byte[] abyte = OAsByteArray(this.g.getHostString());
         if (abyte.length > 255) {
            bytebuf.release();
            throw new ProxyChannelHandler.Type_r(this.MAsString() + "the server name is too long for SOCKS5");
         }

         bytebuf.writeByte(3).writeByte(abyte.length).writeBytes(abyte);
      } else if (this.g.getAddress() instanceof Inet6Address inet6address) {
         bytebuf.writeByte(4).writeBytes(inet6address.getAddress());
      } else {
         bytebuf.writeByte(1).writeBytes(this.g.getAddress().getAddress());
      }

      bytebuf.writeShort(this.g.getPort());
      arg1.writeAndFlush(bytebuf);
   }

   private void tAsVoid(ChannelHandlerContext arg1) {
      if (this.L != null) {
         this.L.cancel(false);
      }

      this.z = true;
      ByteBuf bytebuf = this.j;
      this.j = Unpooled.EMPTY_BUFFER;
      if (!this.r.trySuccess()) {
         bytebuf.release();
         arg1.close();
      } else {
         arg1.fireChannelActive();
         this.q.removeAndWriteAll();
         if (this.E) {
            arg1.flush();
         }

         if (bytebuf.isReadable()) {
            arg1.fireChannelRead(bytebuf);
         } else {
            bytebuf.release();
         }

         arg1.pipeline().remove(this);
      }
   }

   private void RenderKStage(ChannelHandlerContext arg1, Throwable arg2) {
      if (!this.z && !this.x) {
         this.x = true;
         if (this.L != null) {
            this.L.cancel(false);
         }

         ProxyChannelHandler.Type_r proxychannelhandler$type_r = arg2 instanceof ProxyChannelHandler.Type_r proxychannelhandler$type_r1
            ? proxychannelhandler$type_r1
            : new ProxyChannelHandler.Type_r(this.MAsString() + "the proxy connection failed", arg2);
         if (this.r != null) {
            this.r.tryFailure(proxychannelhandler$type_r);
         }

         if (!this.q.isEmpty()) {
            this.q.removeAndFailAll(proxychannelhandler$type_r);
         }

         arg1.close();
      }
   }

   private int PAsInt() {
      int i = this.j.readerIndex();
      int j = this.j.writerIndex() - 3;

      for (int k = i; k < j; k++) {
         if (this.j.getByte(k) == 13 && this.j.getByte(k + 1) == 10 && this.j.getByte(k + 2) == 13 && this.j.getByte(k + 3) == 10) {
            return k;
         }
      }

      return -1;
   }

   private String MAsString() {
      return "Proxy " + this.v.settings().label() + ": ";
   }

   private static byte[] OAsByteArray(String arg0) throws ProxyChannelHandler.Type_r {
      if (!arg0.matches("[A-Za-z0-9.-]{1,253}")) {
         throw new ProxyChannelHandler.Type_r("Proxy destinations must be ASCII host names");
      } else {
         return arg0.getBytes(StandardCharsets.US_ASCII);
      }
   }

   static String WAsString(InetSocketAddress arg0) {
      String s = arg0.isUnresolved() ? arg0.getHostString() : arg0.getAddress().getHostAddress();
      return (s.indexOf(58) >= 0 ? "[" + s + "]" : s) + ":" + arg0.getPort();
   }

   static String aAsString(int arg0) {
      return switch (arg0) {
         case 1 -> "the proxy failed";
         case 2 -> "the proxy does not allow this connection";
         case 3 -> "the proxy cannot reach that network";
         case 4 -> "the proxy cannot reach that server";
         case 5 -> "the server refused the connection through the proxy";
         case 6 -> "the proxy connection expired";
         case 7 -> "the proxy does not support connect requests";
         case 8 -> "the proxy does not support this address type";
         default -> "the proxy refused the connection (SOCKS5 reply " + arg0 + ")";
      };
   }

   public static final class Type_r extends IOException {
      public Type_r(String arg1) {
         super(arg1);
      }

      public Type_r(String arg1, Throwable arg2) {
         super(arg1, arg2);
      }
   }
}
