package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.NotificationHud;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.we;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2231;
import net.minecraft.class_2246;
import net.minecraft.class_2269;
import net.minecraft.class_2312;
import net.minecraft.class_2315;
import net.minecraft.class_2338;
import net.minecraft.class_2377;
import net.minecraft.class_238;
import net.minecraft.class_2401;
import net.minecraft.class_2426;
import net.minecraft.class_243;
import net.minecraft.class_2457;
import net.minecraft.class_2459;
import net.minecraft.class_2561;
import net.minecraft.class_2665;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_6606;

public final class PrimeChunkFinder extends Module {
   private static PrimeChunkFinder t;
   private final NumberSetting Z = this.addSetting(new NumberSetting("Scan Radius", "Loaded chunk radius", 8.0, 1.0, 12.0, 1.0));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Tracers", "Draw lines to detected chunks", true));
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Labels", "Show the received activity signal", true));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Notifications", "Notify once per discovered chunk", true));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Chat Alerts", "Report discovery coordinates in local chat", true));
   private final ThemeSettings F = new ThemeSettings(arg1 -> this.addSetting(arg1));
   private final we a = new we();
   private final LinkedHashMap<Long, String> r = new LinkedHashMap<>();
   private final Set<Long> U = new HashSet<>();
   private final LinkedHashMap<Long, Long> f = new LinkedHashMap<>();
   private final ArrayDeque<class_1923> D = new ArrayDeque<>();
   private class_638 M;
   private long b;
   private long P = -20L;
   private final ArrayDeque<Long> A = new ArrayDeque<>();

   public PrimeChunkFinder() {
      super("Prime Chunk Finder", "Detect underground light and redstone activity", Category.RENDER, -1);
      t = this;
      this.Z.onChanged(arg1 -> {
         if (this.M != null) {
            this.xAsVoid(getMc().field_1687);
         }
      });
      this.S.visibleWhen(this.v::getValue);
      this.v.onChanged(arg1 -> this.A.clear());
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg1, arg2) -> {
         if (arg1 == this.M) {
            long i = arg2.method_12004().method_8324();
            this.a.SAsVoid(i);
            this.r.remove(i);
            this.U.remove(i);
            this.A.remove(i);
         }
      });
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.FAsVoid());
   }

   private void xAsVoid(class_638 arg1) {
      this.a.aAsVoid();
      this.r.clear();
      this.U.clear();
      this.f.clear();
      this.D.clear();
      this.A.clear();
      this.M = arg1;
      this.b = 0L;
      this.P = -20L;
      NotificationHud.GAsW8().HAsVoid(this.getName());
      if (arg1 != null && getMc().field_1724 != null) {
         class_1923 class_1923 = mc.field_1724.method_31476();
         int i = this.Z.getValue().intValue();
         ArrayList<class_1923> arraylist = new ArrayList<>();

         for (int j = -i; j <= i; j++) {
            for (int k = -i; k <= i; k++) {
               arraylist.add(new class_1923(class_1923.field_9181 + j, class_1923.field_9180 + k));
            }
         }

         arraylist.sort(
            Comparator.comparingLong(
               var1x -> (long)(var1x.field_9181 - class_1923.field_9181) * (var1x.field_9181 - class_1923.field_9181)
                  + (long)(var1x.field_9180 - class_1923.field_9180) * (var1x.field_9180 - class_1923.field_9180)
            )
         );
         this.D.addAll(arraylist);
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(107) != 1097031297) {
         throw new AuthorizationChangedException();
      } else {
         this.xAsVoid(getMc().field_1687);
         ClientLog.GAsVoid(
            "BaseFinding",
            "Prime Chunk Finder active: received light/redstone changes below Y0, loaded radius {}, initial light is baseline",
            this.Z.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("BaseFinding", "Prime Chunk Finder cleanup: {} light histories, {} findings", this.a.TAsInt(), this.r.size());
      this.xAsVoid(null);
   }

   private boolean OAsBoolean(int arg1, int arg2) {
      if (this.M != null && mc.field_1724 != null) {
         class_1923 class_1923 = mc.field_1724.method_31476();
         int i = this.Z.getValue().intValue();
         return Math.abs((long)arg1 - class_1923.field_9181) <= i
            && Math.abs((long)arg2 - class_1923.field_9180) <= i
            && this.M.method_2935().method_21730(arg1, arg2) != null;
      } else {
         return false;
      }
   }

   public static void mAsVoid(class_638 arg0, int arg1, int arg2, class_6606 arg3, boolean arg4) {
      if (t != null && t.isEnabled() && RecoveredRuntimeOperations.m2(108) == 774396008) {
         PrimeChunkFinder primechunkfinder = t;
         if (primechunkfinder != null
            && primechunkfinder.isRuntimeActive()
            && arg0 != null
            && arg0 == getMc().field_1687
            && mc.method_18854()
            && mc.field_1724 != null) {
            if (primechunkfinder.M != arg0) {
               primechunkfinder.xAsVoid(arg0);
            }

            if (primechunkfinder.OAsBoolean(arg1, arg2)) {
               try {
                  primechunkfinder.a
                     .MAsVoid(arg1, arg2, arg0.method_2935().method_12130().method_31929(), arg3.method_38608(), arg3.method_38609(), arg3.method_38610(), arg4);
               } catch (RuntimeException runtimeexception) {
                  ClientLog.hAsVoid("BaseFinding", "Prime light capture failed; later received packets can recover", runtimeexception);
               }
            }
         }
      }
   }

   public static boolean aAsBoolean(class_2680 arg0) {
      return arg0.method_26204() instanceof class_2457
         || arg0.method_26204() instanceof class_2312
         || arg0.method_26204() instanceof class_2665
         || arg0.method_26204() instanceof class_2426
         || arg0.method_26204() instanceof class_2401
         || arg0.method_26204() instanceof class_2269
         || arg0.method_26204() instanceof class_2231
         || arg0.method_26204() instanceof class_2377
         || arg0.method_26204() instanceof class_2315
         || arg0.method_26204() instanceof class_2459
         || arg0.method_27852(class_2246.field_10524)
         || arg0.method_27852(class_2246.field_10589)
         || arg0.method_27852(class_2246.field_10348);
   }

   public static void eAsVoid(class_638 arg0, class_2338 arg1, class_2680 arg2) {
      if (t != null && t.isEnabled() && RecoveredRuntimeOperations.m2(109) == 1418447648) {
         PrimeChunkFinder primechunkfinder = t;
         if (primechunkfinder != null
            && primechunkfinder.isRuntimeActive()
            && primechunkfinder.M == arg0
            && arg0 == getMc().field_1687
            && mc.method_18854()
            && arg1.method_10264() < 0
            && primechunkfinder.OAsBoolean(arg1.method_10263() >> 4, arg1.method_10260() >> 4)) {
            class_2680 class_2680 = arg0.method_8320(arg1);
            if (!class_2680.equals(arg2)) {
               if (class_2680.method_26213() > arg2.method_26213()) {
                  primechunkfinder.f.put(arg1.method_10063(), primechunkfinder.b + 100L);

                  while (primechunkfinder.f.size() > 256) {
                     primechunkfinder.f.remove(primechunkfinder.f.keySet().iterator().next());
                  }
               }

               if (aAsBoolean(class_2680) || aAsBoolean(arg2)) {
                  primechunkfinder.MAsVoid(arg1, "Redstone activity");
               }
            }
         }
      }
   }

   private boolean vAsBoolean(long arg1) {
      return this.U.contains(arg1) || mc.field_1724 != null && mc.field_1724.method_31476().method_8324() == arg1;
   }

   private void MAsVoid(class_2338 arg1, String arg2) {
      long i = class_1923.method_8331(arg1.method_10263() >> 4, arg1.method_10260() >> 4);
      if (!this.vAsBoolean(i) && !this.r.containsKey(i)) {
         this.r.put(i, arg2);

         while (this.r.size() > 256) {
            long j = this.r.keySet().iterator().next();
            this.r.remove(j);
            this.A.remove(j);
         }

         ClientLog.XAsVoid("BaseFinding", "Prime discovery: chunk [{}, {}], {}", arg1.method_10263() >> 4, arg1.method_10260() >> 4, arg2);
         if (this.v.getValue()) {
            this.A.add(i);
         }
      }
   }

   private class_2680 jAsBlockState(class_2338 arg1) {
      class_2818 class_2818 = this.M.method_2935().method_21730(arg1.method_10263() >> 4, arg1.method_10260() >> 4);
      return class_2818 == null ? class_2246.field_10124.method_9564() : class_2818.method_8320(arg1);
   }

   private boolean UAsBoolean(we.Type_i arg1) {
      int i = Math.max(arg1.before(), arg1.after());
      class_2338 class_2338 = arg1.pos();
      int j = Math.max(5, 15 - i);

      for (int k = -j; k <= j; k++) {
         for (int l = -j + Math.abs(k); l <= j - Math.abs(k); l++) {
            int i1 = j - Math.abs(k) - Math.abs(l);

            for (int j1 = -i1; j1 <= i1; j1++) {
               int k1 = Math.abs(k) + Math.abs(l) + Math.abs(j1);
               class_2680 class_2680 = this.jAsBlockState(class_2338.method_10069(k, l, j1));
               if (class_2680.method_26213() >= i + k1) {
                  return true;
               }

               if (i <= 5
                  && k1 <= 5
                  && (
                     class_2680.method_27852(class_2246.field_27159)
                        || class_2680.method_27852(class_2246.field_27160)
                        || class_2680.method_27852(class_2246.field_27161)
                        || class_2680.method_27852(class_2246.field_27164)
                        || class_2680.method_27852(class_2246.field_27163)
                        || class_2680.method_27852(class_2246.field_27162)
                  )) {
                  return true;
               }

               if (i <= 9 && k1 <= 9 - i && (class_2680.method_27852(class_2246.field_10080) || class_2680.method_27852(class_2246.field_29030))) {
                  return true;
               }
            }
         }
      }

      for (Entry entry : this.f.entrySet()) {
         if (class_2338.method_19455(class_2338.method_10092((Long)entry.getKey())) <= 15 - i) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(110) == 1698448518 && this.isInGame()) {
         if (this.M != mc.field_1687) {
            this.xAsVoid(mc.field_1687);
         }

         this.b++;
         class_1923 class_1923 = mc.field_1724.method_31476();
         double d0;
         if (RecoveredRuntimeOperations.m4((d0 = mc.field_1724.method_23318() - 0.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 458616307) == 0) {
            this.U.add(class_1923.method_8324());
            this.r.remove(class_1923.method_8324());
            this.A.remove(class_1923.method_8324());
         }

         if (this.b % 20L == 0L) {
            this.a.PAsVoid(var1x -> {
               class_1923 class_1923x = new class_1923(var1x);
               return this.OAsBoolean(class_1923x.field_9181, class_1923x.field_9180);
            });
            this.r.keySet().removeIf(var1x -> {
               class_1923 class_1923x = new class_1923(var1x);
               return !this.OAsBoolean(class_1923x.field_9181, class_1923x.field_9180);
            });
            this.U.removeIf(var1x -> {
               class_1923 class_1923x = new class_1923(var1x);
               return !this.OAsBoolean(class_1923x.field_9181, class_1923x.field_9180);
            });
            this.f.values().removeIf(var1x -> var1x < this.b);
         }

         for (int i = 0; i < 8 && !this.D.isEmpty(); i++) {
            class_1923 class_1923x = this.D.remove();
            if (this.OAsBoolean(class_1923x.field_9181, class_1923x.field_9180) && !this.a.hAsBoolean(class_1923x.method_8324())) {
               class_3568 class_3568 = this.M.method_2935().method_12130();
               BitSet bitset = new BitSet();
               ArrayList arraylist = new ArrayList();

               for (int j = Math.max(-4, this.M.method_32891()); j < 0; j++) {
                  class_2804 class_2804 = class_3568.method_15562(class_1944.field_9282)
                     .method_15544(class_4076.method_18676(class_1923x.field_9181, j, class_1923x.field_9180));
                  if (class_2804 != null) {
                     bitset.set(j - class_3568.method_31929());
                     arraylist.add(class_2804.method_12137());
                  }
               }

               this.a.MAsVoid(class_1923x.field_9181, class_1923x.field_9180, class_3568.method_31929(), bitset, new BitSet(), arraylist, true);
            }
         }

         for (we.Type_i we$type_i : this.a.cAsList(8)) {
            class_2338 class_2338 = we$type_i.pos();
            long i1 = class_1923.method_8331(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4);
            if (!this.vAsBoolean(i1)
               && !this.r.containsKey(i1)
               && this.OAsBoolean(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4)
               && !this.UAsBoolean(we$type_i)) {
               this.MAsVoid(class_2338, "Underground light changed");
            }
         }

         long k;
         if (RecoveredRuntimeOperations.m4((k = this.b - this.P - 20L) == 0L ? 0 : (k < 0L ? -1 : 1), 0, 1989924653) == 0 && !this.A.isEmpty()) {
            long l = this.A.remove();
            String s = this.r.get(l);
            if (s != null && this.v.getValue()) {
               class_1923 class_1923x = new class_1923(l);
               String s1 = s + ": " + RecoveredRuntimeOperations.m4(class_1923x.method_8326(), 8, 1326595746) + ", " + (class_1923x.method_8328() + 8);
               NotificationHud.GAsW8().MAsVoid(this.getName(), s1, NotificationHud.Type_u.INFO);
               if (RecoveredRuntimeOperations.m4(this.S.getValue(), 0, 2020722143) == 0) {
                  mc.method_44714().method_44736(class_2561.method_43470("(Prime Chunk Finder) " + s1), false);
               }

               this.P = this.b;
            }
         }
      }
   }

   private void FAsVoid() {
      if (this.isRuntimeActive() && this.isInGame() && this.M == mc.field_1687) {
         int i = 0;

         for (Entry entry : this.r.entrySet()) {
            class_1923 class_1923 = new class_1923((Long)entry.getKey());
            if (this.OAsBoolean(class_1923.field_9181, class_1923.field_9180)) {
               class_243 class_243 = new class_243(class_1923.method_8326() + 8, 63.0, class_1923.method_8328() + 8);
               int j = this.F
                  .iAsInt(-10101600, class_243.method_1022(mc.field_1724.method_73189()), (this.Z.getValue() + 1.0) * 16.0, 1.0, class_1923.hashCode());
               this.F
                  .AAsVoid(
                     new class_238(class_1923.method_8326(), 62.9, class_1923.method_8328(), class_1923.method_8326() + 16, 63.1, class_1923.method_8328() + 16),
                     "Filled",
                     j
                  );
               if (this.u.getValue()) {
                  this.F.IAsVoid(mc.field_1773.method_19418().method_71156(), class_243, j);
               }

               if (this.p.getValue() && i++ < 24) {
                  this.F.NAsVoid(class_243.method_1031(0.0, 1.0, 0.0), (String)entry.getValue(), j);
               }
            }
         }
      }
   }

   @Override
   public String getStatus() {
      return this.r.size() + " activity chunks";
   }
}
