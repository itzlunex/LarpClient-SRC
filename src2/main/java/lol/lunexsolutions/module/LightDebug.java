package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.bi;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_238;
import net.minecraft.class_2818;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

public final class LightDebug extends Module {
   private final NumberSetting b = this.addSetting(new NumberSetting("Max Y", "Highest layer to inspect, starting at Y -64", -50.0, -64.0, 16.0, 1.0));
   private final NumberSetting y = this.addSetting(new NumberSetting("Chunk Radius", "Loaded square radius around your current chunk", 8.0, 1.0, 12.0, 1.0));
   private final NumberSetting G = this.addSetting(new NumberSetting("Alpha", "Opacity of light-strength colored block volumes", 160.0, 0.0, 255.0, 1.0));
   private final NumberSetting Y = this.addSetting(
      new NumberSetting("Render Limit", "Nearest chunk light runs drawn per frame; all scan data is retained", 16384.0, 1024.0, 65536.0, 1024.0)
   );
   private final Map<Long, List<bi.Type_p>> r = new HashMap<>();
   private List<LightDebug.Type_s> u = List.of();
   private class_638 q;
   private class_1923 U;
   private int A;
   private int d;
   private int W;
   private List<class_1923> F = List.of();
   private byte[] Q;
   private int a;
   private int f;
   private boolean j;
   private final class_2339 N = new class_2339();
   private static final int I = 32768;

   public LightDebug() {
      super("Light Debug", "Show underground block light brighter than the sky", Category.RENDER, -1);
      this.b.onChanged(arg1 -> this.IAsVoid());
      this.y.onChanged(arg1 -> this.IAsVoid());
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.iAsVoid());
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg1, arg2) -> {
         if (arg1 == this.q) {
            this.r.remove(arg2.method_12004().method_8324());
            this.SAsVoid();
         }
      });
   }

   public List<Setting<?>> pAsList() {
      return List.of(this.b, this.y);
   }

   public List<Setting<?>> NAsList() {
      return List.of(this.G, this.Y);
   }

   private void IAsVoid() {
      this.r.clear();
      this.u = List.of();
      this.F = List.of();
      this.Q = null;
      this.U = null;
      this.d = this.W = this.A = 0;
      this.j = true;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(191) != 426802066) {
         throw new AuthorizationChangedException();
      } else {
         this.IAsVoid();
         this.q = getMc().field_1687;
         ClientLog.GAsVoid("BaseFinding", "Light Debug active: block light above sky, Y -64..{}, radius {}", this.b.getValue(), this.y.getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("BaseFinding", "Light Debug cleanup: {} lit chunks", this.r.size());
      this.IAsVoid();
      this.q = null;
   }

   private void ZAsVoid(class_1923 arg1) {
      this.U = arg1;
      this.a = Math.max(-64, this.q.method_31607());
      this.f = Math.min(this.b.getValue().intValue(), this.q.method_31600());
      int i = this.y.getValue().intValue();
      ArrayList<class_1923> arraylist = new ArrayList<>();
      this.r
         .keySet()
         .removeIf(
            var2xx -> {
               class_1923 class_1923 = new class_1923(var2xx);
               return Math.abs((long)class_1923.field_9181 - this.U.field_9181) > i
                  || Math.abs((long)class_1923.field_9180 - this.U.field_9180) > i
                  || this.q.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) == null;
            }
         );

      for (int j = -i; j <= i; j++) {
         for (int k = -i; k <= i; k++) {
            class_1923 class_1923 = new class_1923(arg1.field_9181 + j, arg1.field_9180 + k);
            if (this.q.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) != null) {
               arraylist.add(class_1923);
            }
         }
      }

      arraylist.sort(
         Comparator.comparingLong(
            var1xx -> (long)(var1xx.field_9181 - arg1.field_9181) * (var1xx.field_9181 - arg1.field_9181)
               + (long)(var1xx.field_9180 - arg1.field_9180) * (var1xx.field_9180 - arg1.field_9180)
         )
      );
      this.F = List.copyOf(arraylist);
      this.d = this.W = 0;
      this.Q = null;
      this.j = false;
      this.SAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(192) == 425456763 && this.isInGame()) {
         if (this.q != mc.field_1687) {
            this.IAsVoid();
            this.q = mc.field_1687;
         }

         class_1923 class_1923 = mc.field_1724.method_31476();
         if (RecoveredRuntimeOperations.m4(++this.A % 16, 0, 305984239) == 0) {
            this.j = true;
         }

         if (!class_1923.equals(this.U)) {
            this.F = List.of();
            this.Q = null;
            this.ZAsVoid(class_1923);
         } else if (RecoveredRuntimeOperations.m4(this.d, this.F.size(), 1708462506) == 0 && RecoveredRuntimeOperations.m4(this.j, 0, 1313874465) == 0) {
            this.ZAsVoid(class_1923);
         }

         byte b0 = 0;
         int i = 32768;

         while (i > 0 && this.d < this.F.size()) {
            class_1923 class_1923x = this.F.get(this.d);
            if (this.f >= this.a && this.q.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) != null) {
               if (this.Q == null) {
                  this.Q = new byte[(this.f - this.a + 1) * 256];
               }

               int j = Math.min(this.Q.length, this.W + i);

               for (i -= j - this.W; this.W < j; this.W++) {
                  this.N.method_10103(class_1923x.method_8326() + (this.W & 15), this.a + (this.W >> 8), class_1923x.method_8328() + (this.W >> 4 & 15));
                  int k = this.q.method_8314(class_1944.field_9282, this.N);
                  if (k > 0 && bi.tAsBoolean(k, this.q.method_8314(class_1944.field_9284, this.N))) {
                     this.Q[this.W] = (byte)k;
                  }
               }

               if (this.W == this.Q.length) {
                  List list = bi.lAsList(this.Q, class_1923x.field_9181, class_1923x.field_9180, this.a);
                  if (list.isEmpty()) {
                     this.r.remove(class_1923x.method_8324());
                  } else {
                     this.r.put(class_1923x.method_8324(), list);
                  }

                  this.d++;
                  this.W = 0;
                  this.Q = null;
                  b0 = 1;
               }
            } else {
               this.r.remove(class_1923x.method_8324());
               this.d++;
               this.W = 0;
               this.Q = null;
               b0 = 1;
            }
         }

         if (RecoveredRuntimeOperations.m4(b0, 0, 1703594243) == 0) {
            this.SAsVoid();
         }
      }
   }

   private void SAsVoid() {
      if (this.U == null) {
         this.u = List.of();
      } else {
         this.u = this.r.entrySet().stream().sorted(Comparator.<Entry<Long, List<bi.Type_p>>>comparingDouble(arg1 -> {
            class_1923 class_1923 = new class_1923(arg1.getKey());
            double d0 = (double)class_1923.field_9181 - this.U.field_9181;
            double d1 = (double)class_1923.field_9180 - this.U.field_9180;
            return d0 * d0 + d1 * d1;
         }).thenComparingLong(Entry::getKey)).map(arg0 -> new LightDebug.Type_s(arg0.getKey(), arg0.getValue())).toList();
      }
   }

   private void iAsVoid() {
      if (this.isRuntimeActive() && this.isInGame() && this.q == mc.field_1687 && !(this.G.getValue() <= 0.0)) {
         try {
            int i = 0;
            int j = this.Y.getValue().intValue();

            for (LightDebug.Type_s lightdebug$type_s : this.u) {
               class_1923 class_1923 = new class_1923(lightdebug$type_s.key());
               if (this.q.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) != null) {
                  for (bi.Type_p bi$type_p : lightdebug$type_s.runs()) {
                     if (i++ >= j) {
                        return;
                     }

                     int k = bi.bAsInt(bi$type_p.light(), this.G.getValue().intValue());
                     class_12180.method_75541(
                           new class_238(bi$type_p.x(), bi$type_p.y(), bi$type_p.z(), bi$type_p.x() + bi$type_p.length(), bi$type_p.y() + 1, bi$type_p.z() + 1),
                           class_12179.method_75539(k)
                        )
                        .method_75533();
                  }
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("BaseFinding", "Light Debug render failed; scan continues", runtimeexception);
         }
      }
   }

   @Override
   public String getStatus() {
      return this.u.size() + " lit chunks";
   }

   private record Type_s(long key, List<bi.Type_p> runs) {
   }
}
