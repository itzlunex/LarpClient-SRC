package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.x_;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2818;
import net.minecraft.class_638;

public final class HolesESP extends Module {
   public static final int Q = 8192;
   public static final int y = 2048;
   public static final int o = 65536;
   private static final int O = 8192;
   private final NumberSetting W = this.addSetting(new NumberSetting("Opacity", "Fill alpha of passage boxes, from 0 to 255", 60.0, 0.0, 255.0, 1.0));
   private final ColorSetting G = this.addSetting(new ColorSetting("1x1 Color", "One-block-wide enclosed passages", -6283024));
   private final ColorSetting R = this.addSetting(new ColorSetting("3x1 Color", "Three-block-wide enclosed passages", -12058494));
   private final NumberSetting b = this.addSetting(new NumberSetting("Marker Limit", "Nearest boxes submitted in dense terrain", 4096.0, 256.0, 16384.0, 256.0));
   private final Map<Long, Map<class_2338, Integer>> Z = new HashMap<>();
   private final Set<Long> U = new HashSet<>();
   private final ArrayDeque<Long> d = new ArrayDeque<>();
   private final Map<Long, x_.Type_m> z = new HashMap<>();
   private final Set<Long> K = new HashSet<>();
   private Map<class_2338, Integer> X;
   private List<HolesESP.Type_t> s = List.of();
   private class_638 l;
   private class_2818 D;
   private long N;
   private int M;
   private int t;
   private int e;
   private int L;
   private boolean i;
   private static HolesESP u;

   public HolesESP() {
      super("Holes ESP", "Find enclosed vertical passages in received terrain", Category.RENDER, -1);
      u = this;
      this.b.onChanged(arg1 -> this.GAsVoid());
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.NAsVoid());
      ClientChunkEvents.CHUNK_LOAD.register((Load)(arg1, arg2) -> {
         if (this.isRuntimeActive() && this.l == arg1) {
            this.gAsVoid(arg2.method_12004());
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg1, arg2) -> {
         if (this.l == arg1) {
            if (!this.isInGame()) {
               this.FAsVoid();
               this.l = null;
            } else {
               long i = arg2.method_12004().method_8324();
               this.AAsVoid(i);
               this.U.remove(i);
               this.d.remove(i);
               if (this.D != null && this.N == i) {
                  this.ZAsVoid();
               }

               this.gAsVoid(arg2.method_12004());
               this.GAsVoid();
            }
         }
      });
   }

   public List<Setting<?>> BAsList() {
      return List.of(this.W, this.G, this.R);
   }

   public List<Setting<?>> gAsList() {
      return List.of(this.b);
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.RENDER_ONLY);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(214) != 1009561116) {
         throw new AuthorizationChangedException();
      } else {
         this.FAsVoid();
         this.l = getMc().field_1687;
         ClientLog.GAsVoid("BaseFinding", "Holes ESP active: four-level collision passages, {} reads/tick", 8192);
      }
   }

   @Override
   public void onDisable() {
      this.FAsVoid();
      this.l = null;
      ClientLog.XAsVoid("BaseFinding", "Holes ESP released scan and marker state");
   }

   private void FAsVoid() {
      this.Z.clear();
      this.U.clear();
      this.d.clear();
      this.z.clear();
      this.K.clear();
      this.s = List.of();
      this.L = this.e = 0;
      this.i = false;
      this.ZAsVoid();
   }

   private void ZAsVoid() {
      this.D = null;
      this.X = null;
      this.M = 0;
   }

   private void AAsVoid(long arg1) {
      Map map = this.Z.remove(arg1);
      if (map != null) {
         this.L = this.L - map.size();
      }
   }

   private int xAsInt() {
      return Math.clamp((long)((Integer)getMc().field_1690.method_42503().method_41753()).intValue(), 1, 32);
   }

   private boolean AAsBoolean(class_1923 arg1) {
      class_1923 class_1923 = getMc().field_1724.method_31476();
      int i = this.xAsInt();
      return Math.abs((long)arg1.field_9181 - class_1923.field_9181) <= i && Math.abs((long)arg1.field_9180 - class_1923.field_9180) <= i;
   }

   private void JAsVoid(long arg1) {
      class_1923 class_1923 = new class_1923(Long.valueOf(arg1));
      if (this.AAsBoolean(class_1923) && this.l.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) != null && this.U.add(arg1)) {
         this.d.addLast(arg1);
      }
   }

   private void gAsVoid(class_1923 arg1) {
      for (int i = -1; i <= 1; i++) {
         for (int j = -1; j <= 1; j++) {
            long k = class_1923.method_8331(arg1.field_9181 + i, arg1.field_9180 + j);
            if (this.D != null && this.N == k) {
               this.ZAsVoid();
            }

            this.AAsVoid(k);
            this.JAsVoid(k);
         }
      }
   }

   public static void NAsVoid(class_638 arg0, class_2338 arg1) {
      if (u != null && u.isEnabled() && RecoveredRuntimeOperations.m2(215) == 1778832760) {
         HolesESP holesesp = u;
         if (holesesp != null && holesesp.isRuntimeActive() && holesesp.l == arg0 && getMc().method_18854()) {
            if (holesesp.K.size() < 4096) {
               holesesp.K.add(class_1923.method_8331(arg1.method_10263() >> 4, arg1.method_10260() >> 4));
            } else {
               holesesp.Z.clear();
               holesesp.L = 0;
               holesesp.e = 0;
            }
         }
      }
   }

   private x_.Type_m QAsX__Type_m(class_2338 arg1) {
      if (this.l.method_31606(arg1)) {
         return x_.Type_m.UNKNOWN;
      } else {
         x_.Type_m x_$type_m = this.z.get(arg1.method_10063());
         if (x_$type_m != null) {
            return x_$type_m;
         } else {
            class_2818 class_2818 = this.l.method_2935().method_21730(arg1.method_10263() >> 4, arg1.method_10260() >> 4);
            if (class_2818 == null) {
               return x_.Type_m.UNKNOWN;
            } else {
               this.t++;
               class_265 class_265 = class_2818.method_8320(arg1).method_26220(this.l, arg1);
               x_.Type_m x_$type_mx = class_265.equals(class_259.method_1077()) ? x_.Type_m.FULL : x_.Type_m.OPEN;
               this.z.put(arg1.method_10063(), x_$type_mx);
               return x_$type_mx;
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(216) == 1336078394 && this.isInGame()) {
         if (this.l != mc.field_1687) {
            this.FAsVoid();
            this.l = mc.field_1687;
         }

         int i = this.e;
         this.e = RecoveredRuntimeOperations.m4(this.e, 1, 1879816443);
         if (RecoveredRuntimeOperations.m4(i % 20, 0, 1964309814) == 0) {
            this.aAsVoid();
         }

         if (RecoveredRuntimeOperations.m4(this.K.isEmpty(), 0, 838719986) == 0) {
            for (long j : this.K) {
               this.gAsVoid(new class_1923(j));
            }

            this.K.clear();
            this.GAsVoid();
         }

         this.z.clear();
         this.t = 0;
         byte b0 = 0;

         for (int k1 = 0; k1 < 2048 && this.t < 8064; k1++) {
            if (this.D == null) {
               Long olong = this.d.pollFirst();
               if (olong == null) {
                  break;
               }

               this.U.remove(olong);
               class_1923 class_1923 = new class_1923(olong);
               this.D = this.l.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180);
               if (this.D == null || !this.AAsBoolean(class_1923)) {
                  this.D = null;
                  continue;
               }

               this.N = olong;
               this.X = new HashMap<>();
               this.M = 0;
            }

            int l1 = this.l.method_31605();
            if (this.M >= 256 * l1) {
               this.AAsVoid(this.N);
               this.Z.put(this.N, this.X);
               this.L = this.L + this.X.size();
               this.ZAsVoid();
               b0 = 1;
            } else {
               int i2 = this.M;
               int k = this.l.method_31607() + i2 % l1;
               int l = this.D.method_31602(k);
               if (this.D.method_12006()[l].method_38292()) {
                  this.M = this.M + Math.min(16 - (k & 15), l1 - i2 % l1);
               } else {
                  this.M++;
                  int i1 = i2 / l1;
                  class_2338 class_2338 = new class_2338(this.D.method_12004().method_8326() + i1 / 16, k, this.D.method_12004().method_8328() + i1 % 16);
                  int j1 = x_.LAsInt(class_2338, this.l.method_31600(), this::QAsX__Type_m);
                  if (j1 >= 0) {
                     if (this.X.size() < 8192 && this.L + this.X.size() < 65536) {
                        this.X.put(class_2338, j1);
                     } else if (!this.i) {
                        this.i = true;
                        ClientLog.GAsVoid("BaseFinding", "Holes ESP dense-result ceiling reached; nearest retained markers remain visible");
                     }
                  }
               }
            }
         }

         this.z.clear();
         if (b0 != 0 || RecoveredRuntimeOperations.m4(this.e % 20, 0, 720844007) == 0) {
            this.GAsVoid();
         }
      }
   }

   private void aAsVoid() {
      for (long i : new ArrayList<>(this.Z.keySet())) {
         class_1923 class_1923 = new class_1923(i);
         if (!this.AAsBoolean(class_1923) || this.l.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) == null) {
            this.AAsVoid(i);
         }
      }

      if (this.D != null
         && (
            !this.AAsBoolean(this.D.method_12004())
               || this.l.method_2935().method_21730(this.D.method_12004().field_9181, this.D.method_12004().field_9180) != this.D
         )) {
         this.ZAsVoid();
      }

      this.d.removeIf(arg1 -> {
         class_1923 class_1923x = new class_1923(arg1);
         int k1 = this.AAsBoolean(class_1923x) && this.l.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) != null ? 0 : 1;
         if (k1 != 0) {
            this.U.remove(arg1);
         }

         return k1 != 0;
      });
      class_1923 class_1923 = mc.field_1724.method_31476();
      int l = this.xAsInt();
      ArrayList arraylist = new ArrayList();

      for (int i1 = class_1923.field_9181 - l; i1 <= class_1923.field_9181 + l; i1++) {
         for (int j = class_1923.field_9180 - l; j <= class_1923.field_9180 + l; j++) {
            long k = class_1923.method_8331(i1, j);
            if (!this.Z.containsKey(k) && (this.D == null || this.N != k) && this.l.method_2935().method_21730(i1, j) != null && !this.U.contains(k)) {
               arraylist.add(k);
            }
         }
      }

      arraylist.sort(Comparator.comparingDouble(arg1 -> {
         class_1923 class_1923x = new class_1923((Long)arg1);
         return Math.pow(class_1923x.field_9181 - class_1923.field_9181, 2.0) + Math.pow(class_1923x.field_9180 - class_1923.field_9180, 2.0);
      }));

      for (Object _o : arraylist) {
         long j1 = (Long)_o;
         this.JAsVoid(j1);
      }
   }

   private void GAsVoid() {
      if (this.l != null && getMc().field_1724 != null) {
         class_243 class_243 = mc.field_1724.method_73189();
         this.s = this.Z
            .values()
            .stream()
            .flatMap(arg0 -> arg0.entrySet().stream())
            .map(arg0 -> new HolesESP.Type_t(arg0.getKey(), arg0.getValue()))
            .sorted(Comparator.comparingDouble(var1xx -> var1xx.pos().method_19770(class_243)))
            .limit(this.b.getValue().longValue())
            .toList();
      } else {
         this.s = List.of();
      }
   }

   private void NAsVoid() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(217) == 1458841313 && this.isRuntimeActive() && this.isInGame() && this.l == mc.field_1687) {
         int i = Math.clamp((long)this.W.getValue().intValue(), 0, 255);
         if (i != 0) {
            class_1923 class_1923 = mc.field_1724.method_31476();
            int j = this.xAsInt();

            for (HolesESP.Type_t holesesp$type_t : this.s) {
               if (Math.abs((long)(holesesp$type_t.pos().method_10263() >> 4) - class_1923.field_9181) <= j
                  && Math.abs((long)(holesesp$type_t.pos().method_10260() >> 4) - class_1923.field_9180) <= j) {
                  int k = holesesp$type_t.kind() == 0 ? this.G.getValue() : this.R.getValue();
                  class_12180.method_75541(x_.BAsBox(holesesp$type_t.pos(), holesesp$type_t.kind()), class_12179.method_75539(i << 24 | k & 16777215))
                     .method_75533();
               }
            }
         }
      }
   }

   @Override
   public String getStatus() {
      return this.L + " passages";
   }

   private record Type_t(class_2338 pos, int kind) {
   }
}
