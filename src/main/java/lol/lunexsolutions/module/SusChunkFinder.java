package lol.lunexsolutions.module;

import lol.lunexsolutions.ChunkLightCapture;
import lol.lunexsolutions.FindingZoneBounds;
import lol.lunexsolutions.GrowthClueSummary;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.Ae;
import lol.lunexsolutions.PetUniformBinder;
import lol.lunexsolutions.MapUtils;
import lol.lunexsolutions.BlockStateReachProbe;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;

public final class SusChunkFinder extends ModuleNumberSeting {
   private final NumberSetting u = this.addSetting(
      new NumberSetting("Max Scan Y", "Highest growth/light height to inspect, capped AtEStateHelper Y60", 48.0, -64.0, 60.0, 1.0)
   );
   private final NumberSetting s = this.addSetting(
      new NumberSetting("Min Mature Clusters", "Visible mature amethyst required per chunk; natural geodes can match", 8.0, 1.0, 128.0, 1.0)
   );
   private final NumberSetting H = this.addSetting(
      new NumberSetting("Min Mature Percent", "Mature clusters as a share of clusters plus buds", 80.0, 50.0, 100.0, 5.0)
   );
   private final NumberSetting G = this.addSetting(new NumberSetting("Sensitivity", "Higher requires more evidence: 5 points per step", 3.0, 1.0, 10.0, 1.0));
   private final NumberSetting l = this.addSetting(new NumberSetting("Min Scan Y", "Lowest growth/light height", -64.0, -64.0, 60.0, 1.0));
   private final BooleanSetting I = this.addSetting(
      new BooleanSetting("Amethyst Light", "Received amethyst light and low-light peaks, including hidden block clues", true)
   );
   private final BooleanSetting F = this.addSetting(new BooleanSetting("Kelp", "Tall or max-age kelp columns", true));
   private final BooleanSetting J = this.addSetting(new BooleanSetting("Bamboo", "Bamboo columns AtEStateHelper least 12 blocks tall", true));
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Berries", "Fully mature sweet berry bushes", true));
   private final BooleanSetting V = this.addSetting(new BooleanSetting("Vines", "Hanging vines AtEStateHelper least 7 blocks long", true));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("Dripstone", "Downward spikes AtEStateHelper least 5 blocks long", true));
   private final BooleanSetting L = this.addSetting(new BooleanSetting("Smart Mode", "Combine neighbouring clue chunks into scored zones", true));
   private final NumberSetting i = this.addSetting(new NumberSetting("Merge Radius", "Chunk distance linking clues into zones", 1.0, 1.0, 4.0, 1.0));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Centroid Marker", "Show the centre of qualifying zones", true));
   private GrowthClueSummary D = GrowthClueSummary.EMPTY;
   private List<FindingZoneBounds.Type_c> U = List.of();
   private final Set<Long> w = new HashSet<>();
   private lol.lunexsolutions.PetSparkleField P;
   private int Q;
   private class_2818 f;

   public SusChunkFinder() {
      super("SusChunkFinder", "Mark possible player activity from growth and light clues");
      ChunkLightCapture.EmptyActionMarker();

      for (Setting setting : this.detectionSettings()) {
         setting.onChanged(arg1 -> this.sAsVoid("detection changed"));
      }

      this.i.visibleWhen(this.L::getValue);
      this.W.visibleWhen(this.L::getValue);
   }

   @Override
   public List<Setting<?>> detectionSettings() {
      return List.of(this.u, this.s, this.H, this.G, this.l, this.I, this.F, this.J, this.E, this.V, this.c, this.L, this.i);
   }

   @Override
   public List<Setting<?>> markerSettings() {
      ArrayList arraylist = new ArrayList<>(super.markerSettings());
      arraylist.add(this.W);
      return List.copyOf(arraylist);
   }

   public static boolean pAsBoolean(class_2680 arg0) {
      return arg0.method_27852(class_2246.field_27161)
         || arg0.method_27852(class_2246.field_27164)
         || arg0.method_27852(class_2246.field_27163)
         || arg0.method_27852(class_2246.field_27162);
   }

   private boolean TAsBoolean(PetUniformBinder.Type_o arg1) {
      return switch (arg1) {
         case KELP -> this.F.getValue();
         case BAMBOO -> this.J.getValue();
         case BERRIES -> this.E.getValue();
         case VINES -> this.V.getValue();
         case DRIPSTONE -> this.c.getValue();
      };
   }

   @Override
   protected boolean candidate(class_2680 arg1) {
      return pAsBoolean(arg1) || lol.lunexsolutions.PetUniformBinder.gAsBoolean(arg1);
   }

   @Override
   protected int minimumY() {
      return Math.min(this.l.getValue().intValue(), this.u.getValue().intValue());
   }

   @Override
   protected int maximumY() {
      return Math.min(60, Math.max(this.l.getValue().intValue(), this.u.getValue().intValue()));
   }

   @Override
   protected void beginScan() {
      this.D = GrowthClueSummary.EMPTY;
      this.Q = -2147483648;
   }

   @Override
   protected void clearEvidence() {
      this.beginScan();
      this.U = List.of();
      this.w.clear();
      this.P = null;
      this.f = null;
   }

   @Override
   protected void beforeScan() {
      this.P = ChunkLightCapture.HAsS(getMc().field_1687);

      for (long i : this.P.qAsSet()) {
         this.qAsVoid(i);
      }
   }

   @Override
   protected boolean sectionCandidate(class_2818 arg1, int arg2) {
      class_1923 class_1923 = arg1.method_12004();
      return super.sectionCandidate(arg1, arg2)
         || this.I.getValue() && this.P != null && this.P.GAsBoolean(class_1923.field_9181, (arg1.method_31607() >> 4) + arg2, class_1923.field_9180);
   }

   @Override
   protected void beginChunk(class_2818 arg1) {
      this.f = arg1;
   }

   @Override
   protected void count(class_2680 arg1, int arg2) {
      if (arg2 >= this.minimumY() && arg2 <= this.maximumY()) {
         if (arg1.method_27852(class_2246.field_27161)) {
            this.PlayerActionHandler(arg2);
         } else if (pAsBoolean(arg1)) {
            this.gAsVoid();
         }
      }
   }

   private class_2680 nAsBlockState(class_2338 arg1) {
      if (arg1.method_10264() < this.minimumY() || arg1.method_10264() > this.maximumY()) {
         return class_2246.field_10124.method_9564();
      } else if (this.f != null && arg1.method_10263() >> 4 == this.f.method_12004().field_9181 && arg1.method_10260() >> 4 == this.f.method_12004().field_9180
         )
       {
         return this.f.method_8320(arg1);
      } else {
         class_2818 class_2818 = getMc().field_1687.method_2935().method_21730(arg1.method_10263() >> 4, arg1.method_10260() >> 4);
         return class_2818 == null ? class_2246.field_10124.method_9564() : class_2818.method_8320(arg1);
      }
   }

   @Override
   protected void scanBlock(class_2818 arg1, class_2680 arg2, int arg3, int arg4, int arg5) {
      if (arg4 >= this.minimumY() && arg4 <= this.maximumY()) {
         this.count(arg2, arg4);
         if (lol.lunexsolutions.PetUniformBinder.gAsBoolean(arg2) || this.I.getValue() && this.D.light() < 16) {
            class_2338 class_2338 = new class_2338(arg1.method_12004().method_8326() + arg3, arg4, arg1.method_12004().method_8328() + arg5);
            if (this.I.getValue()
               && this.D.light() < 16
               && this.P != null
               && (
                  lol.lunexsolutions.PetUniformBinder.DAsBoolean(arg2, this.P.OAsInt(class_2338.method_10263(), arg4, class_2338.method_10260()), class_2338, this::nAsBlockState)
                     || BlockStateReachProbe.qAsBoolean(class_2338, var1x -> this.P.OAsInt(var1x.method_10263(), var1x.method_10264(), var1x.method_10260()), this::nAsBlockState)
               )) {
               this.D = this.D.plus(new GrowthClueSummary(1, 0, 0, 0, 0, 0));
               this.Q = arg4;
            }

            if (lol.lunexsolutions.PetUniformBinder.gAsBoolean(arg2)) {
               PetUniformBinder.Type_o u$type_o = lol.lunexsolutions.PetUniformBinder.IAsU_Type_o(arg2, class_2338, this::nAsBlockState);
               if (u$type_o != null && this.TAsBoolean(u$type_o)) {
                  this.D = this.D.plus(switch (u$type_o) {
                     case KELP -> new GrowthClueSummary(0, 1, 0, 0, 0, 0);
                     case BAMBOO -> new GrowthClueSummary(0, 0, 1, 0, 0, 0);
                     case BERRIES -> new GrowthClueSummary(0, 0, 0, 1, 0, 0);
                     case VINES -> new GrowthClueSummary(0, 0, 0, 0, 1, 0);
                     case DRIPSTONE -> new GrowthClueSummary(0, 0, 0, 0, 0, 1);
                  });
                  this.Q = arg4;
               }
            }
         }
      }
   }

   @Override
   protected MapUtils.Type_v evidence() {
      MapUtils.Type_v MapUtils$type_v = super.evidence();
      return new MapUtils.Type_v(MapUtils$type_v.mature(), MapUtils$type_v.buds(), 0, this.Q == -2147483648 ? MapUtils$type_v.sampleY() : this.Q, Ae.EMPTY, this.D, List.of());
   }

   @Override
   protected boolean qualifies(MapUtils.Type_v arg1) {
      return arg1.matureAmethyst(this.s.getValue().intValue(), this.H.getValue().intValue()) || arg1.sus().score() >= this.rAsInt();
   }

   private int rAsInt() {
      return this.G.getValue().intValue() * 5;
   }

   @Override
   protected int zoneRadius() {
      return this.L.getValue() ? this.i.getValue().intValue() : 0;
   }

   @Override
   protected void afterScan() {
      Map<Long, MapUtils.Type_v> map = this.FAsWl().MapUtils();
      HashSet hashset = new HashSet();
      map.forEach((var2xx, var3x) -> {
         if (var3x.sus().score() > 0 || this.qualifies(var3x)) {
            hashset.add(var2xx);
         }
      });
      ArrayList arraylist = new ArrayList();

      for (Object _o : FindingZoneBounds.HAsList(hashset, this.zoneRadius())) {
         FindingZoneBounds.Type_c findingzonebounds$type_c = (FindingZoneBounds.Type_c)_o;
         GrowthClueSummary growthcluesummary = GrowthClueSummary.EMPTY;
         byte AuraEffectDispatcher = 0;

         for (long i : findingzonebounds$type_c.members()) {
            MapUtils.Type_v MapUtils$type_v = map.get(i);
            growthcluesummary = growthcluesummary.plus(MapUtils$type_v.sus());
            AuraEffectDispatcher |= (byte)(this.qualifies(MapUtils$type_v) ? 1 : 0);
         }

         int k = AuraEffectDispatcher == 0 && growthcluesummary.score() < this.rAsInt() ? 0 : 1;

         for (long j : findingzonebounds$type_c.members()) {
            this.jAsVoid(j, map.get(j), k != 0);
         }

         if (k != 0) {
            arraylist.add(findingzonebounds$type_c);
         }
      }

      this.U = List.copyOf(arraylist);
   }

   @Override
   protected void beginDraw() {
      this.w.clear();
   }

   @Override
   protected void drawEvidence(class_1923 arg1, MapUtils.Type_v arg2, ThemeSettings arg3, int arg4) {
      if (this.L.getValue() && this.W.getValue()) {
         for (FindingZoneBounds.Type_c findingzonebounds$type_c : this.U) {
            if (findingzonebounds$type_c.members().contains(arg1.method_8324())) {
               long i = findingzonebounds$type_c.members().stream().min(Long::compare).orElseThrow();
               if (this.w.size() < 24 && this.w.add(i)) {
                  arg3.NAsVoid(
                     new class_243(findingzonebounds$type_c.x(), arg2.sampleY() + 2, findingzonebounds$type_c.z()),
                     "Possible activity · " + findingzonebounds$type_c.members().size() + " chunks",
                     arg4
                  );
               }
               break;
            }
         }
      }
   }

   @Override
   protected String describe(MapUtils.Type_v arg1) {
      return arg1.sus().score() > 0 ? arg1.sus().describe() : arg1.mature() + " mature, " + arg1.buds() + " buds (" + arg1.maturePercent() + "% mature)";
   }

   @Override
   protected int tint() {
      return -3498764;
   }
}
