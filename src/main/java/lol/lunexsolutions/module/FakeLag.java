package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.DurationHistory;
import io.netty.channel.ChannelFutureListener;
import java.util.Set;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2827;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_2851;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_6374;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9836;

public final class FakeLag extends Module {
   private static FakeLag x;
   public static final int V = 256;
   private static final int T = 10;
   private static final double R = 1.0E-6;
   private static final long E = 150000000L;
   private final NumberSetting p = this.addSetting(
      new NumberSetting("Delay", "Delay native movement and its input state in milliseconds", 200.0, 0.0, 1000.0, 10.0)
   );
   private final BooleanSetting Z = this.addSetting(new BooleanSetting("Grim Compatibility", "Delay pong replies with movement", false));
   private final DurationHistory u = new DurationHistory(256);
   private class_634 h;
   private class_638 t;
   private class_746 M;
   private int s;
   private boolean o;
   private long K;
   private static class_746 j;
   private static class_638 U;
   private static class_634 P;
   private boolean W;
   private int e;
   private boolean f;
   private boolean g;
   private int Q;
   private int C;
   private long d;

   public FakeLag() {
      super("Fake Lag", "Delay native movement updates", Category.PLAYER, -1);
      x = this;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return !this.isRuntimeActive()
         ? "Inactive"
         : (
            this.p.getValue() == 0.0
               ? "No delay"
               : (this.g ? "Recovery: stand still" : (this.e < 2 ? "Settling" : (this.W ? "Resyncing" : this.u.yAsInt() + " held")))
         );
   }

   public static boolean JAsBoolean() {
      return x != null && x.isEnabled() && RecoveredRuntimeOperations.m2(494) == 64329509 ? x != null && x.isRuntimeActive() : false;
   }

   public static boolean HAsBoolean(class_2596<?> arg0) {
      return arg0 instanceof class_2828 || arg0 instanceof class_2851 || arg0 instanceof class_2848;
   }

   public static boolean AAsBoolean(class_2596<?> arg0) {
      return !HAsBoolean(arg0) && !(arg0 instanceof class_9836) && !(arg0 instanceof class_2827) && !(arg0 instanceof class_6374);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(495) != 1077228440) {
         throw new AuthorizationChangedException();
      } else {
         this.u.gAsVoid();
         this.C = 0;
         this.f = false;
         this.g = false;
         this.Q = 0;
         this.h = mc.method_1562();
         this.t = mc.field_1687;
         this.M = mc.field_1724;
         this.s = this.p.getValue().intValue();
         this.o = this.Z.getValue();
         this.e = 2;
         this.W = j == this.M && U == this.t && P == this.h;
         this.d = System.nanoTime();
         ClientLog.GAsVoid(
            "FakeLag", "Enabled; outgoing delay={} ms, compatibility={}, capacity={}; native packet values and FIFO order retained", this.s, this.o, 256
         );
      }
   }

   private boolean eAsBoolean() {
      return this.h != null && mc != null && mc.method_1562() == this.h && this.h.method_48296().method_10758();
   }

   private boolean UAsBoolean() {
      return this.eAsBoolean() && mc.field_1687 == this.t && mc.field_1724 == this.M && this.M != null && this.M.method_5805();
   }

   @Override
   public void onDisable() {
      try {
         if (this.UAsBoolean()) {
            int i = this.u.yAsInt();
            int j = this.C;
            this.QAsVoid("Stopped; preserve live trajectory");
            if (i > 0) {
               ClientLog.GAsVoid("FakeLag", "Stopped; released {} queued packets including {} movement reports in FIFO order; no new position resend", i, j);
            }
         } else {
            this.nAsVoid("Stopped after session change");
         }
      } finally {
         if (!this.UAsBoolean() && j == this.M) {
            hAsVoid();
         }

         this.u.gAsVoid();
         this.C = 0;
         this.h = null;
         this.t = null;
         this.M = null;
         this.W = false;
         this.e = 0;
         this.g = false;
         this.Q = 0;
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(496) == 506363599) {
         if (!this.UAsBoolean()) {
            this.QAsVoid("Player or world changed; retain live pong replies");
         } else {
            this.NAsVoid();
            if (RecoveredRuntimeOperations.m4(this.g, 0, 529837941) == 0) {
               this.d = System.nanoTime();
               class_243 class_243 = this.M.method_18798();
               double d0;
               if (!this.M.method_24828()
                  || RecoveredRuntimeOperations.m4((d0 = class_243.method_37268() - 1.0E-6) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 1767511436) == 0) {
                  this.Q = 0;
                  return;
               }

               if (RecoveredRuntimeOperations.m4(++this.Q, 10, 1614657282) == 0) {
                  return;
               }

               this.g = false;
               this.e = 0;
               ClientLog.GAsVoid("FakeLag", "Correction recovery complete; resuming {} ms delay after grounded settling", this.s);
            }

            this.e = Math.min(2, RecoveredRuntimeOperations.m4(this.e, 1, 88913262));
            long i = System.nanoTime();
            this.mAsVoid(i);
            this.u.zAsVoid(i, false, this::eAsBoolean);
            if (this.u.yAsInt() == 0) {
               this.C = 0;
            }
         }
      }
   }

   private void NAsVoid() {
      int i = this.p.getValue().intValue();
      boolean flag = this.Z.getValue();
      if (i != this.s || flag != this.o) {
         this.nAsVoid("Settings changed");
         this.s = i;
         this.o = flag;
      }
   }

   private void QAsVoid(String arg1) {
      int i = this.u.yAsInt();
      this.u.zAsVoid(System.nanoTime(), true, this::eAsBoolean);
      this.C = 0;
      if (i > 0) {
         ClientLog.XAsVoid("FakeLag", "Released or discarded {} held packets: {}", i, arg1);
      }
   }

   private void nAsVoid(String arg1) {
      this.K++;
      if (this.C > 0 && this.UAsBoolean()) {
         j = this.M;
         U = this.t;
         P = this.h;
         this.W = true;
      }

      this.QAsVoid(arg1);
   }

   private void mAsVoid(long arg1) {
      if (arg1 - this.d > 150000000L) {
         this.nAsVoid("Client stalled; resume native movement");
      }

      this.d = arg1;
   }

   private static void hAsVoid() {
      j = null;
      U = null;
      P = null;
   }

   public static void AAsVoid() {
      hAsVoid();
   }

   public static boolean KAsBoolean(class_746 arg0) {
      if (j == null) {
         return false;
      } else if (j == arg0 && getMc() != null && getMc().field_1724 == arg0 && getMc().field_1687 == U && getMc().method_1562() == P) {
         hAsVoid();
         return true;
      } else {
         hAsVoid();
         return false;
      }
   }

   public static boolean FAsBoolean(class_2535 arg0, class_2596<?> arg1, ChannelFutureListener arg2, boolean arg3) {
      if (x != null && x.isEnabled() && RecoveredRuntimeOperations.m2(497) == 591253268) {
         FakeLag fakelag = x;
         class_310 class_310 = getMc();
         if (fakelag == null || class_310 == null || !class_310.method_18854() || !fakelag.isRuntimeActive() || fakelag.u.YAsBoolean()) {
            return false;
         } else if (!fakelag.UAsBoolean()) {
            fakelag.QAsVoid("Player or world changed; retain live pong replies");
            return false;
         } else if (arg0 != fakelag.h.method_48296()) {
            return false;
         } else {
            fakelag.NAsVoid();
            long i = System.nanoTime();
            fakelag.mAsVoid(i);
            if (fakelag.g && arg1 instanceof class_2828 class_2828 && !class_2828.method_12273()) {
               fakelag.Q = 0;
            }

            if (!fakelag.g && fakelag.e >= 2 && !fakelag.W) {
               fakelag.u.zAsVoid(i, false, fakelag::eAsBoolean);
               if (fakelag.u.yAsInt() == 0) {
                  fakelag.C = 0;
               }

               int k = arg1 instanceof class_9836 || fakelag.o && arg1 instanceof class_6374 ? 1 : 0;
               if (!HAsBoolean(arg1) && k == 0) {
                  if (AAsBoolean(arg1)) {
                     fakelag.nAsVoid("Interaction or state change");
                  }

                  return false;
               } else if (fakelag.s == 0) {
                  return false;
               } else {
                  long j = fakelag.K;
                  if (!fakelag.u.sAsBoolean(i, fakelag.s * 1000000L, () -> {
                     if (arg1 instanceof class_2828) {
                        fakelag.C = Math.max(0, fakelag.C - 1);
                     }

                     if (arg1 instanceof class_6374 || fakelag.UAsBoolean() && (!(arg1 instanceof class_2828) || j == fakelag.K)) {
                        arg0.method_52906(arg1, arg2, arg3);
                     }
                  })) {
                     fakelag.nAsVoid("Capacity reached; resume native movement");
                     return false;
                  } else {
                     if (arg1 instanceof class_2828) {
                        fakelag.C++;
                        if (!fakelag.f) {
                           fakelag.f = true;
                           ClientLog.GAsVoid(
                              "FakeLag", "Holding native movement at {} ms; input, sprint changes and airborne reports keep their original order", fakelag.s
                           );
                        }
                     }

                     return true;
                  }
               }
            } else {
               if (arg1 instanceof class_9836 && j == null) {
                  fakelag.W = false;
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static void QAsVoid(class_746 arg0) {
      FakeLag fakelag = x;
      if (fakelag != null && fakelag.isRuntimeActive() && arg0 == fakelag.M) {
         int i = !fakelag.g ? 1 : 0;
         fakelag.g = true;
         fakelag.Q = 0;
         fakelag.e = 0;
         fakelag.nAsVoid("Server position correction; discard rejected movement");
         fakelag.d = System.nanoTime();
         if (i != 0) {
            ClientLog.GAsVoid(
               "FakeLag",
               "Server position correction at {} ms delay; enabled preference retained, native packets pass until {} stationary grounded ticks",
               fakelag.s,
               10
            );
         }
      }
   }
}
