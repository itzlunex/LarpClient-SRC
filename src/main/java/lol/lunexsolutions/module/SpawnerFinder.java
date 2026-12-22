package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.GrowthClueSummary;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.Ae;
import lol.lunexsolutions.MapUtils;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_8961;
import net.minecraft.class_8963;

public final class SpawnerFinder extends ModuleNumberSeting {
   public static final int F = 64;
   public static final int T = 256;
   public static final int s = 24;
   public static final int l = 16;
   private final BooleanSetting i = this.addSetting(new BooleanSetting("Trial Spawners", "Also find received trial spawners", false));
   private final BooleanSetting D = this.addSetting(new BooleanSetting("Spawner Boxes", "Outline exact received spawner positions", true));
   private final BooleanSetting e = this.addSetting(new BooleanSetting("Spawner Labels", "Received mob type, coordinates and distance", true));
   private final BooleanSetting V = this.addSetting(new BooleanSetting("Range Rings", "16-block reference ring; server activation ranges can differ", true));
   private final BooleanSetting J = this.addSetting(new BooleanSetting("Spawner Tracers", "Lines from the camera to exact spawner positions", false));
   private final List<MapUtils.Type_g> Z = new ArrayList<>();
   private int m;
   private int L;
   private int W;

   public SpawnerFinder() {
      super("SpawnerFinder", "Highlight loaded spawners and their mob types");
      this.i.onChanged(arg1 -> this.sAsVoid("spawner types changed"));
   }

   @Override
   public List<Setting<?>> detectionSettings() {
      return List.of(this.i);
   }

   @Override
   public List<Setting<?>> markerSettings() {
      ArrayList arraylist = new ArrayList<>(super.markerSettings());
      arraylist.addAll(List.of(this.D, this.e, this.V, this.J));
      return List.copyOf(arraylist);
   }

   public static boolean FAsBoolean(class_2680 arg0) {
      return arg0.method_27852(class_2246.field_10260);
   }

   @Override
   protected boolean candidate(class_2680 arg1) {
      return FAsBoolean(arg1) || this.i.getValue() && arg1.method_27852(class_2246.field_47336);
   }

   @Override
   protected void beginScan() {
      this.Z.clear();
   }

   @Override
   protected void clearEvidence() {
      this.Z.clear();
   }

   @Override
   protected void count(class_2680 arg1, int arg2) {
      if (this.candidate(arg1)) {
         this.AAsVoid(arg2);
      }
   }

   @Override
   protected void scanBlock(class_2818 arg1, class_2680 arg2, int arg3, int arg4, int arg5) {
      if (this.candidate(arg2)) {
         this.AAsVoid(arg4);
         if (this.Z.size() < 64) {
            class_2338 class_2338 = new class_2338(arg1.method_12004().method_8326() + arg3, arg4, arg1.method_12004().method_8328() + arg5);
            boolean flag = arg2.method_27852(class_2246.field_47336);
            String s = flag ? "Trial Spawner" : "Spawner";

            try {
               class_2586 class_2586 = arg1.method_8321(class_2338);
               class_1297 class_1297 = null;
               if (class_2586 instanceof class_2636 class_2636) {
                  class_1297 = class_2636.method_11390().method_8283(getMc().field_1687, class_2338);
               } else if (class_2586 instanceof class_8961 class_8961) {
                  class_8963 class_8963 = class_8961.method_55150();
                  class_1297 = class_8963.method_55174().method_55190(class_8963, getMc().field_1687, class_8961.method_55151());
               }

               if (class_1297 != null) {
                  s = class_1297.method_5864().method_5897().getString() + (flag ? " Trial Spawner" : " Spawner");
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.hAsVoid("BaseFinding", "Spawner mob label unavailable; retaining generic name and exact position", runtimeexception);
            }

            this.Z.add(new MapUtils.Type_g(arg3, arg4, arg5, flag, s));
         }
      }
   }

   @Override
   protected MapUtils.Type_v evidence() {
      MapUtils.Type_v MapUtils$type_v = super.evidence();
      return new MapUtils.Type_v(0, 0, MapUtils$type_v.spawners(), MapUtils$type_v.sampleY(), Ae.EMPTY, GrowthClueSummary.EMPTY, this.Z);
   }

   @Override
   protected boolean qualifies(MapUtils.Type_v arg1) {
      return arg1.spawners() > 0;
   }

   @Override
   protected String describe(MapUtils.Type_v arg1) {
      if (!arg1.hits().isEmpty()) {
         MapUtils.Type_g MapUtils$type_g = arg1.hits().getFirst();
         return MapUtils$type_g.name() + " · " + arg1.spawners() + " blocks · Y:" + MapUtils$type_g.y();
      } else {
         return arg1.spawners() + " spawner blocks; first AtEStateHelper Y:" + arg1.sampleY();
      }
   }

   @Override
   protected void beginDraw() {
      this.m = this.L = this.W = 0;
   }

   @Override
   protected void drawEvidence(class_1923 arg1, MapUtils.Type_v arg2, ThemeSettings arg3, int arg4) {
      for (MapUtils.Type_g MapUtils$type_g : arg2.hits()) {
         if (this.m >= 256) {
            break;
         }

         class_2338 class_2338 = new class_2338(arg1.method_8326() + MapUtils$type_g.x(), MapUtils$type_g.y(), arg1.method_8328() + MapUtils$type_g.z());
         class_2680 class_2680 = getMc().field_1687.method_8320(class_2338);
         if (MapUtils$type_g.trial() ? this.i.getValue() && class_2680.method_27852(class_2246.field_47336) : FAsBoolean(class_2680)) {
            this.m++;
            class_243 class_243 = net.minecraft.class_243.method_24953(class_2338);
            if (this.D.getValue()) {
               arg3.AAsVoid(new class_238(class_2338).method_1014(0.03), "Box", arg4);
            }

            if (this.e.getValue() && this.L++ < 24) {
               arg3.NAsVoid(
                  class_243.method_1031(0.0, 1.0, 0.0),
                  MapUtils$type_g.name()
                     + " · "
                     + Math.round(class_243.method_1022(getMc().field_1724.method_73189()))
                     + "m · "
                     + class_2338.method_10263()
                     + ", "
                     + class_2338.method_10264()
                     + ", "
                     + class_2338.method_10260(),
                  arg4
               );
            }

            if (this.J.getValue()) {
               arg3.IAsVoid(getMc().field_1773.method_19418().method_71156(), class_243, arg4);
            }

            if (this.V.getValue() && this.W++ < 16) {
               for (int i = 0; i < 48; i++) {
                  double d0 = i * 3.141592653589793 * 2.0 / 48.0;
                  double PDoubleOps = (i + 1) * 3.141592653589793 * 2.0 / 48.0;
                  arg3.IAsVoid(
                     class_243.method_1031(Math.cos(d0) * 16.0, 0.0, Math.sin(d0) * 16.0),
                     class_243.method_1031(Math.cos(PDoubleOps) * 16.0, 0.0, Math.sin(PDoubleOps) * 16.0),
                     arg4
                  );
               }
            }
         }
      }
   }

   @Override
   protected int tint() {
      return -943189;
   }
}
