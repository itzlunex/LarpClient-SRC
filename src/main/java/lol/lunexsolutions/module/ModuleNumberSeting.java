package lol.lunexsolutions.module;

import lol.lunexsolutions.ChunkScanBudget;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.FindingZoneBounds;
import lol.lunexsolutions.NotificationHud;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.MapUtils;
import java.util.ArrayDeque;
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
import net.minecraft.class_1923;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3417;
import net.minecraft.class_638;

public abstract class ModuleNumberSeting extends Module {
   private final NumberSetting K = this.addSetting(new NumberSetting("Scan Radius", "Loaded chunks around the player", 4.0, 1.0, 12.0, 1.0));
   private final NumberSetting g = this.addSetting(new NumberSetting("Sections Per Tick", "At most 4096 block reads per matching section", 2.0, 1.0, 8.0, 1.0));
   private final NumberSetting k = this.addSetting(
      new NumberSetting("Rescan Seconds", "Minimum interval between complete scans of a chunk", 2.0, 1.0, 30.0, 1.0)
   );
   private final NumberSetting o = this.addSetting(new NumberSetting("Marker Y", "Height of the thin chunk markers", 64.0, -64.0, 320.0, 1.0));
   private final NumberSetting Y = this.addSetting(new NumberSetting("Max Markers", "Nearest qualifying chunks drawn", 64.0, 1.0, 256.0, 1.0));
   private final ModeSetting X = this.addSetting(new ModeSetting("Marker Style", "Chunk outline or translucent slab", "Filled", "Box", "Corners", "Filled"));
   private final BooleanSetting A = this.addSetting(new BooleanSetting("Labels", "Evidence labels on the nearest 24 chunk markers", true));
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Tracers", "Lines from the camera to chunk markers", false));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Notifications", "Deduplicated discoveries, AtEStateHelper most one alert per second", true));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Chat Alerts", "Include coordinates and observed evidence in local chat", true));
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Alert Sound", "Play a local chime for each delivered discovery alert", false));
   private final ThemeSettings b = new ThemeSettings(var1x -> this.addSetting(var1x));
   private final ChunkScanBudget<class_2818> p = new ChunkScanBudget<>();
   private final MapUtils q = new MapUtils();
   private final ArrayDeque<ModuleNumberSeting.Type_t> z = new ArrayDeque<>();
   private List<Long> t = List.of();
   private final Map<Long, Long> S = new HashMap<>();
   private class_638 a;
   private long n;
   private int v;
   private int y;
   private int O;
   private int h;
   private int x;
   private final ChunkScanBudget.Type_v<class_2818> j = new ChunkScanBudget.Type_v<class_2818>() {
      public class_2818 loaded(int arg1, int arg2) {
         return ModuleNumberSeting.this.a.method_2935().method_21730(arg1, arg2);
      }

      @Override
      public boolean due(int arg1, int arg2) {
         return ModuleNumberSeting.this.q.iAsBoolean(class_1923.method_8331(arg1, arg2), ModuleNumberSeting.this.n, ModuleNumberSeting.this.k.getValue().longValue() * 20L);
      }

      public int sections(class_2818 arg1) {
         return arg1.method_12006().length;
      }

      @Override
      public void begin() {
         ModuleNumberSeting.this.v = ModuleNumberSeting.this.y = ModuleNumberSeting.this.O = 0;
         ModuleNumberSeting.this.h = -2147483648;
         ModuleNumberSeting.this.beginScan();
      }

      public void begin(class_2818 arg1) {
         this.begin();
         ModuleNumberSeting.this.beginChunk(arg1);
      }

      public boolean candidate(class_2818 arg1, int arg2) {
         int i = arg1.method_31607() + arg2 * 16;
         return i + 15L >= ModuleNumberSeting.this.minimumY() && i <= ModuleNumberSeting.this.maximumY() && ModuleNumberSeting.this.sectionCandidate(arg1, arg2);
      }

      public void scan(class_2818 arg1, int arg2) {
         int i = arg1.method_31607() + arg2 * 16;
         class_2826 class_2826 = arg1.method_12006()[arg2];
         int j = (int)Math.min(15L, (long)ModuleNumberSeting.this.maximumY() - i);
         int k = (int)Math.max(0L, (long)ModuleNumberSeting.this.minimumY() - i);

         for (int l = k; l <= j; l++) {
            for (int i1 = 0; i1 < 16; i1++) {
               for (int j1 = 0; j1 < 16; j1++) {
                  ModuleNumberSeting.this.scanBlock(arg1, class_2826.method_12254(i1, l, j1), i1, i + l, j1);
               }
            }
         }
      }

      @Override
      public void finish(int arg1, int arg2) {
         MapUtils.Type_v MapUtils$type_v = ModuleNumberSeting.this.evidence();
         long i = class_1923.method_8331(arg1, arg2);
         if (ModuleNumberSeting.this.q.PAsBoolean(i, MapUtils$type_v, ModuleNumberSeting.this.qualifies(MapUtils$type_v), ModuleNumberSeting.this.n)) {
            ModuleNumberSeting.this.QAsVoid(i, MapUtils$type_v);
         }
      }
   };

   protected ModuleNumberSeting(String arg1, String arg2) {
      super(arg1, arg2, Category.RENDER, -1);
      this.b.DAsVoid(() -> true, () -> true, () -> true, () -> this.X.pAsBoolean("Filled"));
      this.K.onChanged(var1x -> this.sAsVoid("radius changed"));
      this.k.onChanged(var1x -> this.sAsVoid("rescan interval changed"));
      this.R.onChanged(var1x -> {
         this.z.clear();
         this.x = 0;
      });
      this.d.visibleWhen(this.R::getValue);
      this.B.visibleWhen(this.R::getValue);
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)var1x -> this.jAsVoid());
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var1x, var2x) -> {
         if (var1x == this.a) {
            class_1923 class_1923 = var2x.method_12004();
            this.q.rAsVoid(class_1923.method_8324());
            this.p.WAsVoid(class_1923.field_9181, class_1923.field_9180);
            this.z.removeIf(var1xx -> var1xx.key() == class_1923.method_8324());
         }
      });
   }

   protected abstract boolean candidate(class_2680 arg1);

   protected abstract boolean qualifies(MapUtils.Type_v arg1);

   protected abstract String describe(MapUtils.Type_v arg1);

   protected abstract int tint();

   protected int minimumY() {
      return -2147483648;
   }

   protected void beginScan() {
   }

   protected void beginChunk(class_2818 arg1) {
   }

   protected void beforeScan() {
   }

   protected void afterScan() {
   }

   protected void beginDraw() {
   }

   protected int zoneRadius() {
      return 0;
   }

   protected final MapUtils FAsWl() {
      return this.q;
   }

   protected final long UAsLong() {
      return this.n;
   }

   protected final void qAsVoid(long arg1) {
      class_1923 class_1923 = new class_1923(arg1);
      this.p.WAsVoid(class_1923.field_9181, class_1923.field_9180);
      this.q.GenericVoidOps(arg1);
   }

   protected final void jAsVoid(long arg1, MapUtils.Type_v arg3, boolean arg4) {
      if (this.q.jAsBoolean(arg1, arg3, arg4, this.n)) {
         this.QAsVoid(arg1, arg3);
      }
   }

   protected boolean sectionCandidate(class_2818 arg1, int arg2) {
      class_2826 class_2826 = arg1.method_12006()[arg2];
      return !class_2826.method_38292() && class_2826.method_19523(this::candidate);
   }

   protected void scanBlock(class_2818 arg1, class_2680 arg2, int arg3, int arg4, int arg5) {
      this.count(arg2, arg3, arg4, arg5);
   }

   protected void clearEvidence() {
   }

   protected MapUtils.Type_v evidence() {
      return new MapUtils.Type_v(this.v, this.y, this.O, this.h);
   }

   public List<Setting<?>> detectionSettings() {
      return List.of();
   }

   protected final int JAsInt() {
      return this.K.getValue().intValue();
   }

   public List<Setting<?>> AAsList() {
      return List.of(this.K, this.g, this.k);
   }

   public List<Setting<?>> markerSettings() {
      return List.of(this.o, this.Y, this.X, this.A, this.C);
   }

   public List<Setting<?>> tAsList() {
      return List.of(this.R, this.d, this.B);
   }

   protected int maximumY() {
      return 2147483647;
   }

   protected abstract void count(class_2680 arg1, int arg2);

   protected void count(class_2680 arg1, int arg2, int arg3, int arg4) {
      this.count(arg1, arg3);
   }

   protected void drawEvidence(class_1923 arg1, MapUtils.Type_v arg2, ThemeSettings arg3, int arg4) {
   }

   protected final void PlayerActionHandler(int arg1) {
      this.v++;
      if (this.h == -2147483648) {
         this.h = arg1;
      }
   }

   protected final void gAsVoid() {
      this.y++;
   }

   protected final void AAsVoid(int arg1) {
      this.O++;
      if (this.h == -2147483648) {
         this.h = arg1;
      }
   }

   protected final void sAsVoid(String arg1) {
      if (this.q.wAsInt() > 0 || !this.z.isEmpty()) {
         ClientLog.XVoidOps("BaseFinding", "{} cleanup: {} ({} flags)", this.getName(), arg1, this.q.lAsInt());
      }

      this.p.lAsVoid();
      this.clearEvidence();
      this.q.EAsVoid();
      this.z.clear();
      this.S.clear();
      NotificationHud.GAsW8().HAsVoid(this.getName());
      this.t = List.of();
      this.x = 0;
      this.n = 0L;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.sAsVoid("activation");
         this.a = getMc().field_1687;
         ClientLog.GenericVoidOps("BaseFinding", "{} active: received-data scan, radius {}", this.getName(), this.K.getValue().intValue());
      }
   }

   @Override
   public void onDisable() {
      this.sAsVoid("disable or world suspension");
      this.a = null;
      ClientLog.XVoidOps("BaseFinding", "{} released world scan state", this.getName());
   }

   private void QAsVoid(long arg1, MapUtils.Type_v arg3) {
      class_1923 class_1923 = new class_1923(arg1);
      ClientLog.XVoidOps("BaseFinding", "{} found chunk [{}, {}]: {}", this.getName(), class_1923.field_9181, class_1923.field_9180, this.describe(arg3));
      if (this.R.getValue()) {
         if (this.z.size() < 64) {
            this.z.addLast(new ModuleNumberSeting.Type_t(arg1, this.describe(arg3)));
         } else {
            this.x++;
         }
      }
   }

   @Override
   public void onTick() {
      if (true && this.isInGame()) {
         if (this.a != Lunexheadles.field_1687) {
            this.sAsVoid("world changed");
            this.a = Lunexheadles.field_1687;
         }

         this.n++;
         this.S.values().removeIf(var1x -> this.n - var1x >= 1200L);
         class_1923 class_1923 = Lunexheadles.field_1724.method_31476();
         int i = this.K.getValue().intValue();
         this.q
            .JDoubleOps(
               var3x -> {
                  class_1923 class_1923x = new class_1923(var3x);
                  return Math.abs((long)class_1923x.field_9181 - class_1923.field_9181) <= i
                     && Math.abs((long)class_1923x.field_9180 - class_1923.field_9180) <= i
                     && this.a.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) != null;
               },
               this.n
            );
         this.beforeScan();
         this.p.sAsVoid(this.j, class_1923.field_9181, class_1923.field_9180, i, this.g.getValue().intValue());
         this.afterScan();
         this.t = this.q.CAsMap().keySet().stream().sorted(Comparator.comparingDouble(this::sAsDouble)).limit(this.Y.getValue().intValue()).toList();
         long j;
         if ((((j = this.n % 20L - 0L) == 0L ? 0 : (j < 0L ? -1 : 1)) != 0 ? 1 : 0) == 0) {
            this.rAsVoid();
         }
      }
   }

   private double sAsDouble(long arg1) {
      class_1923 class_1923 = new class_1923(arg1);
      double d0 = class_1923.method_8326() + 8.0 - Lunexheadles.field_1724.method_23317();
      double PDoubleOps = class_1923.method_8328() + 8.0 - Lunexheadles.field_1724.method_23321();
      return d0 * d0 + PDoubleOps * PDoubleOps;
   }

   private void rAsVoid() {
      if (this.R.getValue()) {
         Map<Long, MapUtils.Type_v> map = this.q.CAsMap();

         while (!this.z.isEmpty()) {
            ModuleNumberSeting.Type_t ModuleNumberSeting$type_t = this.z.removeFirst();
            if (map.containsKey(ModuleNumberSeting$type_t.key())) {
               class_1923 class_1923 = new class_1923(ModuleNumberSeting$type_t.key());
               FindingZoneBounds.Type_c findingzonebounds$type_c = FindingZoneBounds.HAsList(map.keySet(), this.zoneRadius())
                  .stream()
                  .filter(var1x -> var1x.members().contains(ModuleNumberSeting$type_t.key()))
                  .findFirst()
                  .orElseThrow();
               this.z.removeIf(var1x -> findingzonebounds$type_c.members().contains(var1x.key()));
               boolean flag = findingzonebounds$type_c.members().stream().anyMatch(this.S::containsKey);
               if (this.S.size() + findingzonebounds$type_c.members().size() > 1024) {
                  this.S.entrySet().stream().min(Entry.comparingByValue()).ifPresent(var1x -> this.S.remove(var1x.getKey()));
               }

               for (long i : findingzonebounds$type_c.members()) {
                  if (this.S.size() < 1024) {
                     this.S.put(i, this.n);
                  }
               }

               if (!flag) {
                  String s = findingzonebounds$type_c.members().size() > 1
                     ? "Zone ("
                        + findingzonebounds$type_c.members().size()
                        + " chunks) AtEStateHelper X:"
                        + Math.round(findingzonebounds$type_c.x())
                        + " Z:"
                        + Math.round(findingzonebounds$type_c.z())
                        + " · "
                        + Math.round(
                           Math.hypot(findingzonebounds$type_c.x() - Lunexheadles.field_1724.method_23317(), findingzonebounds$type_c.z() - Lunexheadles.field_1724.method_23321())
                        )
                        + "m"
                     : "Chunk ["
                        + class_1923.field_9181
                        + ", "
                        + class_1923.field_9180
                        + "] AtEStateHelper X:"
                        + class_1923.method_8326()
                        + " Z:"
                        + class_1923.method_8328();
                  NotificationHud.GAsW8().ChunkRegionHelper(this.getName(), s, NotificationHud.Type_u.INFO);
                  if (this.d.getValue()) {
                     Lunexheadles.method_44714().method_44736(class_2561.method_43470("[lunex/" + this.getName() + "] " + s + ": " + ModuleNumberSeting$type_t.evidence()), false);
                  }

                  if (this.B.getValue()) {
                     Lunexheadles.field_1724.method_5783(class_3417.field_14627, 1.0F, 1.0F);
                  }

                  return;
               }
            }
         }

         if (this.x > 0) {
            NotificationHud.GAsW8().ChunkRegionHelper(this.getName(), this.x + " additional discoveries; see chunk markers", NotificationHud.Type_u.INFO);
            this.x = 0;
         }
      }
   }

   private void jAsVoid() {
      if (this.isRuntimeActive() && this.isInGame() && this.a == Lunexheadles.field_1687) {
         try {
            Map<Long, MapUtils.Type_v> map = this.q.CAsMap();
            double d0 = Math.clamp(this.o.getValue(), (double)this.a.method_31607(), (double)(this.a.method_31600() - 1));
            double PDoubleOps = Math.sqrt(2.0) * (this.K.getValue() + 1.0) * 16.0;
            class_243 class_243 = Lunexheadles.field_1773.method_19418().method_71156();
            int i = 0;
            this.beginDraw();

            for (long j : this.t) {
               MapUtils.Type_v MapUtils$type_v = map.get(j);
               class_1923 class_1923 = new class_1923(j);
               if (MapUtils$type_v != null && this.a.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) != null) {
                  double d2 = Math.sqrt(this.sAsDouble(j));
                  int k = this.b.iAsInt(this.tint(), d2, PDoubleOps, 1.0, class_1923.hashCode());
                  class_238 class_238 = new class_238(
                     class_1923.method_8326(), d0, class_1923.method_8328(), class_1923.method_8326() + 16, d0 + 0.35, class_1923.method_8328() + 16
                  );
                  this.drawEvidence(class_1923, MapUtils$type_v, this.b, k);
                  this.b.AAsVoid(class_238, this.X.getValue(), k);
                  class_243 class_243x = new class_243(class_1923.method_8326() + 8, d0 + 0.4, class_1923.method_8328() + 8);
                  if (this.C.getValue()) {
                     this.b.IAsVoid(class_243, class_243x, k);
                  }

                  if (this.A.getValue() && i++ < 24) {
                     this.b.NAsVoid(class_243x.method_1031(0.0, 0.8, 0.0), this.describe(MapUtils$type_v), k);
                  }
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("BaseFinding", this.getName() + " marker rendering failed; scan remains active", runtimeexception);
         }
      }
   }

   @Override
   public String getStatus() {
      return this.q.lAsInt() + " chunks";
   }

   private record Type_t(long key, String evidence) {
   }
}
