package lol.lunexsolutions.module;

import lol.lunexsolutions.BlockChangeEvidence;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.Ae;
import lol.lunexsolutions.BlockShulkerHelper;
import lol.lunexsolutions.MapUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_638;

public final class BaseFinder extends ModuleNumberSeting {
   private final ModeSetting i = this.addSetting(
      new ModeSetting(
         "Detection",
         "Conservative: dedicated blocks. Balanced: storage plus utilities. Broad: more possible structures",
         "Balanced",
         "Conservative",
         "Balanced",
         "Broad"
      )
   );
   private final NumberSetting T = this.addSetting(
      new NumberSetting("Min Storage", "Ordinary storage required in one 16-block height band; dedicated clues bypass this", 4.0, 1.0, 64.0, 1.0)
   );
   private final NumberSetting Q = this.addSetting(
      new NumberSetting("Min Utilities", "Crafting/workstation blocks supporting ordinary storage in Balanced detection", 2.0, 1.0, 32.0, 1.0)
   );
   private final NumberSetting D = this.addSetting(
      new NumberSetting("Min Ender Chests", "Ender chests needed in one 16-block height band outside the End", 1.0, 1.0, 64.0, 1.0)
   );
   private final NumberSetting F = this.addSetting(new NumberSetting("Min Scan Y", "Lowest received block height to inspect", -64.0, -64.0, 60.0, 1.0));
   private final NumberSetting M = this.addSetting(new NumberSetting("Max Scan Y", "Highest block height to inspect, capped AtEStateHelper Y60", 60.0, -64.0, 60.0, 1.0));
   private final BooleanSetting U = this.addSetting(
      new BooleanSetting("Terrain Clues", "Include deepslate placement evidence in Broad detection; never proof on its own", true)
   );
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Base Boxes", "Outline the detected building evidence as well as its chunk", true));
   private final ModeSetting w = this.addSetting(
      new ModeSetting("Base Style", "Box style for the detected building evidence", "Box", "Box", "Corners", "Filled")
   );
   private final BlockShulkerHelper.Type_s G = new BlockShulkerHelper.Type_s();
   private final BooleanSetting l = this.addSetting(
      new BooleanSetting("Visibility Diagnostic", "Experimental received-data observations in latest.log; does not recover hidden blocks", false)
   );
   private final BlockChangeEvidence e = new BlockChangeEvidence();
   private class_638 E;
   private long f;
   private boolean L;
   private static BaseFinder u;
   private boolean V;
   private final BooleanSetting J = this.addSetting(
      new BooleanSetting("Honey Clues", "Full hives or nests after 10 seconds loaded; natural bee activity can qualify", true)
   );
   private final Map<Long, Long> W = new HashMap<>();
   private boolean H;

   public BaseFinder() {
      super("Base Finder", "Find base clues in loaded blocks");

      for (Setting setting : this.detectionSettings()) {
         setting.onChanged(arg1 -> this.sAsVoid("detection changed"));
      }

      this.T.visibleWhen(() -> !this.i.getValue().equals("Conservative"));
      this.Q.visibleWhen(() -> this.i.getValue().equals("Balanced"));
      this.U.visibleWhen(() -> this.i.getValue().equals("Broad"));
      this.w.visibleWhen(this.N::getValue);
      u = this;
      this.l.onChanged(arg1 -> {
         if (this.E != null) {
            this.EmptyActionMarker("setting changed");
         }

         this.DAsVoid();
      });
      ClientChunkEvents.CHUNK_LOAD.register((Load)(arg1, var2x) -> this.IAsVoid(arg1, var2x));
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg1, var2x) -> {
         if (arg1 == this.E) {
            this.e.NAsVoid(var2x.method_12004().method_8324());
         }

         if (getMc() != null && arg1 == getMc().field_1687) {
            this.W.remove(var2x.method_12004().method_8324());
         }
      });
   }

   @Override
   public List<Setting<?>> detectionSettings() {
      return List.of(this.i, this.T, this.Q, this.D, this.F, this.M, this.U, this.J);
   }

   @Override
   public List<Setting<?>> markerSettings() {
      ArrayList arraylist = new ArrayList<>(super.markerSettings());
      arraylist.add(this.N);
      arraylist.add(this.w);
      return List.copyOf(arraylist);
   }

   public static class_238 FAsBox(class_1923 arg0, MapUtils.Type_v arg1) {
      class_238 class_238 = arg1.base().bounds();
      return class_238 == null ? null : class_238.method_989(arg0.method_8326(), 0.0, arg0.method_8328()).method_1014(0.08);
   }

   @Override
   protected void drawEvidence(class_1923 arg1, MapUtils.Type_v arg2, ThemeSettings arg3, int arg4) {
      if (this.N.getValue()) {
         class_238 class_238 = FAsBox(arg1, arg2);
         if (class_238 != null) {
            arg3.AAsVoid(class_238, this.w.getValue(), arg4);
         }
      }
   }

   @Override
   protected boolean candidate(class_2680 arg1) {
      if (BlockShulkerHelper.GAsBoolean(arg1)) {
         return this.J.getValue();
      } else {
         BlockShulkerHelper.Type_k BlockShulkerHelper$type_k = BlockShulkerHelper.xAsQv_Type_k(arg1, 16, this.V);
         if (BlockShulkerHelper$type_k == BlockShulkerHelper.Type_k.DEDICATED) {
            return true;
         } else {
            return this.i.getValue().equals("Conservative")
               ? false
               : BlockShulkerHelper$type_k == BlockShulkerHelper.Type_k.STORAGE
                  || BlockShulkerHelper$type_k == BlockShulkerHelper.Type_k.UTILITY
                  || this.i.getValue().equals("Broad") && (BlockShulkerHelper$type_k == BlockShulkerHelper.Type_k.CRAFTED || BlockShulkerHelper$type_k == BlockShulkerHelper.Type_k.ALTERED && this.U.getValue());
         }
      }
   }

   @Override
   protected int minimumY() {
      return Math.min(this.F.getValue().intValue(), this.M.getValue().intValue());
   }

   @Override
   protected int maximumY() {
      return Math.min(60, Math.max(this.F.getValue().intValue(), this.M.getValue().intValue()));
   }

   @Override
   protected void beforeScan() {
      class_1923 class_1923 = getMc().field_1724.method_31476();
      this.W
         .keySet()
         .removeIf(
            arg2 -> {
               class_1923 class_1923x = new class_1923(arg2);
               return Math.abs((long)class_1923x.field_9181 - class_1923.field_9181) > this.JAsInt()
                  || Math.abs((long)class_1923x.field_9180 - class_1923.field_9180) > this.JAsInt()
                  || getMc().field_1687.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) == null;
            }
         );
   }

   @Override
   protected void beginChunk(class_2818 arg1) {
      long i = this.W.computeIfAbsent(arg1.method_12004().method_8324(), var1x -> this.UAsLong());
      this.H = this.UAsLong() - i >= 200L;
   }

   @Override
   protected void beginScan() {
      this.G.AAsVoid();
      this.H = false;
      this.V = getMc() != null && getMc().field_1687 != null && getMc().field_1687.method_27983().equals(class_1937.field_25181);
   }

   @Override
   protected void count(class_2680 arg1, int arg2) {
      this.count(arg1, 0, arg2, 0);
   }

   @Override
   protected void count(class_2680 arg1, int arg2, int arg3, int arg4) {
      if (arg3 >= this.minimumY() && arg3 <= this.maximumY() && (!BlockShulkerHelper.GAsBoolean(arg1) || this.J.getValue() && this.H)) {
         this.G.vAsVoid(arg1, arg2, arg3, arg4, this.V, this.i.getValue().equals("Broad") && this.U.getValue());
      }
   }

   @Override
   protected MapUtils.Type_v evidence() {
      Ae Ae = this.G.mAsAe(this.i.getValue(), this.T.getValue().intValue(), this.Q.getValue().intValue(), this.D.getValue().intValue());
      return new MapUtils.Type_v(0, 0, 0, Ae.sampleY(), Ae);
   }

   @Override
   protected boolean qualifies(MapUtils.Type_v arg1) {
      return arg1.base().qualifies(this.i.getValue(), this.T.getValue().intValue(), this.Q.getValue().intValue(), this.D.getValue().intValue());
   }

   @Override
   protected String describe(MapUtils.Type_v arg1) {
      return arg1.base().describe();
   }

   @Override
   protected int tint() {
      return -6629451;
   }

   @Override
   protected void clearEvidence() {
      this.G.AAsVoid();
      this.W.clear();
      this.H = false;
      if (this.E != null) {
         this.EmptyActionMarker("scan reset or lifecycle cleanup");
      }

      this.DAsVoid();
   }

   public List<Setting<?>> WAsList() {
      return List.of(this.l);
   }

   private void DAsVoid() {
      this.e.EAsVoid();
      this.E = null;
      this.f = 0L;
      this.L = false;
   }

   private boolean dAsBoolean(class_638 arg1) {
      if (this.l.getValue() && !this.L && this.isRuntimeActive() && this.isInGame() && getMc().field_1687 == arg1 && getMc().method_18854()) {
         if (this.E != arg1) {
            if (this.E != null) {
               this.EmptyActionMarker("world changed");
            }

            this.DAsVoid();
            this.E = arg1;
            ClientLog.GenericVoidOps(
               "BaseFinding", "Visibility diagnostic active: received block-entity chunk snapshots and server-verified updates only; no bypass assumed"
            );
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean tAsBoolean(class_2338 arg1) {
      if (arg1.method_10264() >= this.minimumY() && arg1.method_10264() <= this.maximumY()) {
         class_1923 class_1923 = getMc().field_1724.method_31476();
         return Math.abs((long)(arg1.method_10263() >> 4) - class_1923.field_9181) <= this.JAsInt()
            && Math.abs((long)(arg1.method_10260() >> 4) - class_1923.field_9180) <= this.JAsInt();
      } else {
         return false;
      }
   }

   public static boolean hAsBoolean(class_2680 arg0, int arg1, boolean arg2) {
      BlockShulkerHelper.Type_k BlockShulkerHelper$type_k = BlockShulkerHelper.xAsQv_Type_k(arg0, arg1, arg2);
      return BlockShulkerHelper$type_k != BlockShulkerHelper.Type_k.NONE && BlockShulkerHelper$type_k != BlockShulkerHelper.Type_k.ALTERED || arg0.method_27852(class_2246.field_10260);
   }

   public static boolean UAsBoolean(class_2680 arg0) {
      return arg0.method_27852(class_2246.field_28888)
         || arg0.method_27852(class_2246.field_10340)
         || arg0.method_27852(class_2246.field_10515)
         || arg0.method_27852(class_2246.field_10471);
   }

   private void wAsVoid(class_2338 arg1, class_2680 arg2, BlockChangeEvidence.Type_k arg3) {
      if (this.tAsBoolean(arg1)) {
         if (!this.e.jAsBoolean(this.f)) {
            this.e.qAsVoid(arg3, 1L);
         } else {
            this.e
               .ZAsVoid(
                  arg1.method_10063(),
                  class_1923.method_8331(arg1.method_10263() >> 4, arg1.method_10260() >> 4),
                  arg2.toString(),
                  hAsBoolean(arg2, arg1.method_10264(), this.E.method_27983().equals(class_1937.field_25181)),
                  UAsBoolean(arg2),
                  arg3,
                  this.f
               );
         }
      }
   }

   private void IAsVoid(class_638 arg1, class_2818 arg2) {
      try {
         if (!this.dAsBoolean(arg1)) {
            return;
         }

         class_1923 class_1923 = getMc().field_1724.method_31476();
         class_1923 class_1923x = arg2.method_12004();
         if (Math.abs((long)class_1923x.field_9181 - class_1923.field_9181) > this.JAsInt()
            || Math.abs((long)class_1923x.field_9180 - class_1923.field_9180) > this.JAsInt()) {
            return;
         }

         this.e.Obf_863015af();

         for (long i : this.e.gAsList(class_1923x.method_8324())) {
            class_2338 class_2338 = net.minecraft.class_2338.method_10092(i);
            this.wAsVoid(class_2338, arg2.method_8320(class_2338), BlockChangeEvidence.Type_k.CHUNK);
         }

         int j = 0;

         for (class_2586 class_2586 : arg2.method_12214().values()) {
            if (j == 256) {
               this.e.qAsVoid(BlockChangeEvidence.Type_k.CHUNK, arg2.method_12214().size() - j);
               break;
            }

            j++;
            if (!class_2586.method_11015()) {
               this.wAsVoid(class_2586.method_11016(), class_2586.method_11010(), BlockChangeEvidence.Type_k.CHUNK);
            }
         }
      } catch (RuntimeException runtimeexception) {
         this.xAsVoid(runtimeexception);
      }
   }

   public static void AAsVoid(class_638 arg0, class_2338 arg1, class_2680 arg2) {
      if (u != null && PetUniformBinder.isEnabled() && true) {
         BaseFinder basefinder = u;
         if (basefinder != null) {
            try {
               if (!basefinder.dAsBoolean(arg0)) {
                  return;
               }

               if (arg0.method_2935().method_21730(arg1.method_10263() >> 4, arg1.method_10260() >> 4) == null) {
                  return;
               }

               basefinder.wAsVoid(arg1, arg2, BlockChangeEvidence.Type_k.UPDATE);
            } catch (RuntimeException runtimeexception) {
               basefinder.xAsVoid(runtimeexception);
            }
         }
      }
   }

   private void xAsVoid(RuntimeException arg1) {
      this.L = true;
      ClientLog.hAsVoid("BaseFinding", "Visibility diagnostic failed; observations paused until reset, native updates and Base Finder remain active", arg1);
   }

   private void EmptyActionMarker(String arg1) {
      ClientLog.GenericVoidOps("BaseFinding", "Visibility diagnostic [{}]: {}", arg1, this.e.hAsXj_Type_y());

      for (BlockChangeEvidence.Type_i blockchangeevidence$type_i : this.e.jAsList(8)) {
         class_2338 class_2338 = net.minecraft.class_2338.method_10092(blockchangeevidence$type_i.position());
         ClientLog.GenericVoidOps(
            "BaseFinding",
            "Visibility observation [{}, {}, {}] {} tick {}: {} -> {} ({})",
            class_2338.method_10263(),
            class_2338.method_10264(),
            class_2338.method_10260(),
            blockchangeevidence$type_i.source(),
            blockchangeevidence$type_i.tick(),
            blockchangeevidence$type_i.before(),
            blockchangeevidence$type_i.after(),
            blockchangeevidence$type_i.transition()
         );
      }
   }

   @Override
   public void onTick() {
      if (true) {
         super.onTick();
         if (((this.dAsBoolean(getMc().field_1687)) != 0 ? 1 : 0) != 0) {
            this.f++;
            long i;
            if ((((i = this.f % 20L - 0L) == 0L ? 0 : (i < 0L ? -1 : 1)) != 0 ? 1 : 0) == 0) {
               this.e.kAsVoid(this.f);
            }

            long j;
            if ((((j = this.f % 200L - 0L) == 0L ? 0 : (j < 0L ? -1 : 1)) != 0 ? 1 : 0) == 0) {
               this.EmptyActionMarker("10 seconds");
            }
         }
      }
   }

   @Override
   public String getStatus() {
      return super.getStatus()
         + (!this.l.getValue() ? "" : (this.L ? " · diagnostic paused" : " · diagnostic: " + this.e.hAsXj_Type_y().tracked() + " observations"));
   }
}
