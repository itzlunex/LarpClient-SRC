package lol.lunexsolutions.module;

import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.PlacementPreview;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.FloatArrayMath;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.BlockPosFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2353;

public final class AutoTrap extends BlockPlacementController.Type_k implements PlacementPreview.Type_e {
   private final PlacementPreview a = new PlacementPreview(this, arg1 -> this.addSetting(arg1), 0.75, 0.35);
   private static AutoTrap v;
   private final ModeSetting t = this.addSetting(
      new ModeSetting("Mode", "Legit aims smoothly; Blatant aims directly every tick. Both keep your view free", "Legit", "Legit", "Blatant")
   );
   private final ModeSetting G = this.addSetting(
      new ModeSetting("Blocks", "Hotbar trap building material", "Obsidian", "Obsidian", "Crying Obsidian", "Ender Chest", "Stone", "Oak Planks", "Held Block")
   );
   private final BooleanSetting i = this.UAsBooleanSetting("Only Standing", "Pause self trapping while standing on the ground", true);
   private final ModeSetting q = this.addSetting(
      new ModeSetting("Trap Mode", "Lower perimeter, upper perimeter or full enclosure", "Full", "Full", "Legs", "Head") {
         @Override
         public String getDisplayName() {
            return "Trap Pattern";
         }
      }
   );
   private final BooleanSetting l = this.UAsBooleanSetting("Trap Predict", "Predict opponent displacement before choosing the trap footprint", false);
   private final NumberSetting n = this.KAsNumberSetting("Predict Ticks", "Ticks of displacement prediction", 2.0, 0.0, 10.0, 0.5);
   private final BooleanSetting Y = this.UAsBooleanSetting("Predict Sort", "Build blocks closest to the predicted opponent first", true);
   private final NumberSetting L = this.KAsNumberSetting("Placement Preview", "Ticks to show the next block before placing", 6.0, 2.0, 40.0, 1.0);
   private final NumberSetting A = this.KAsNumberSetting("Turn Speed", "Maximum player aim turn speed in degrees per second", 180.0, 30.0, 360.0, 15.0);
   private final BlockPosFactory g = new BlockPosFactory();
   private final FloatArrayMath U = new FloatArrayMath();
   private class_1657 y;
   private Object x;
   private Object S;
   private class_2338 C;
   private int X;
   private class_243 r;

   @Override
   public PlacementPreview placementHighlight() {
      return this.a;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         super.onEnable();
         this.QAsVoid();
         this.a.TextStyleHelper();
         ClientLog.GenericVoidOps(
            this.getName(),
            "Placement mode={}; Legit preview={} ticks, delay={} ticks, turn cap={} degrees/s; Blatant uses direct turns and one native action per tick; mouse look stays free and movement stays manual",
            this.t.getValue(),
            this.L.getValue(),
            this.d.getValue(),
            this.A.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.QAsVoid();
      this.a.rAsVoid();
   }

   private void QAsVoid() {
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOTRAP);
      this.g.oAsVoid();
      this.U.aAsVoid();
      this.y = null;
      this.C = null;
      this.x = this.S = null;
      this.r = null;
   }

   @Override
   protected void aim(float arg1, float arg2) {
      if (this.isEnabled() && true && AuraCombatState.fAsBoolean(AuraCombatState.Type_u.AUTOTRAP)) {
         if (this.qAsBoolean()) {
            super.aim(arg1, arg2);
         } else {
            float[] afloat = this.U
               .DAsFloatArray(Lunexheadles.field_1724.field_6012, Lunexheadles.field_1724.method_36454(), Lunexheadles.field_1724.method_36455(), arg1, arg2, this.A.getValue());
            PlayerStateCheck.yAsVoid(PlayerStateCheck.Type_s.PLACEMENT, afloat[0], afloat[1], 1.0);
         }

         if (PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.PLACEMENT)) {
            AuraCombatState.jAsVoid(AuraCombatState.Type_u.AUTOTRAP);
         } else {
            AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOTRAP);
         }
      }
   }

   public AutoTrap() {
      super("AutoTrap", "Trap with smooth Legit or fast Blatant aim while looking freely", 6);
      this.t.onChanged(arg1 -> {
         BlockPlacementController.WAsVoid(this);
         this.QAsVoid();
         this.a.rAsVoid();
      });
      this.Z.visibleWhen(() -> !this.qAsBoolean());
      this.Z.onChanged(arg1 -> {
         BlockPlacementController.WAsVoid(this);
         this.QAsVoid();
      });
      this.d.visibleWhen(() -> !this.qAsBoolean());
      this.L.visibleWhen(() -> !this.qAsBoolean());
      this.A.visibleWhen(() -> !this.qAsBoolean() && this.Z.pAsBoolean("Visible"));
      v = this;
      this.n.visibleWhen(this.l::getValue);
      this.Y.visibleWhen(this.l::getValue);
      this.i.visibleWhen(() -> false);
   }

   public boolean qAsBoolean() {
      return this.t.pAsBoolean("Blatant");
   }

   private boolean RAsBoolean() {
      return this.qAsBoolean() || this.Z.pAsBoolean("Visible");
   }

   public boolean VAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive()
            && this.RAsBoolean()
            && Lunexheadles.field_1724 != null
            && this.x == Lunexheadles.field_1687
            && this.S == Lunexheadles.field_1724
            && this.oAsBoolean(this.y)
            && (this.g.BlockPosFactory() != null || this.C != null)
            && (!this.Q.getValue() || !Lunexheadles.field_1724.method_6115())
            && (!this.j.getValue() || !Lunexheadles.field_1690.field_1886.method_1434())
         : false;
   }

   public float KAsFloat(float arg1) {
      if (!this.isEnabled() || false) {
         return arg1;
      } else if (this.isRuntimeActive() && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.AUTOTRAP && PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.PLACEMENT)) {
         Lunexheadles.field_1724.method_5847(Lunexheadles.field_1724.method_36454());
         return Lunexheadles.field_1724.method_36454();
      } else {
         return arg1;
      }
   }

   public boolean SAsBoolean(int arg1, boolean arg2, boolean arg3) {
      return !this.isEnabled() || false
         ? false
         : this.qAsBoolean() || arg2 && this.g.LAsBoolean(arg1, this.L.getValue().intValue(), arg3);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.t, this.G, this.h, this.q);
   }

   public List<Setting<?>> UAsList() {
      return List.of(this.p, this.Z, this.J, this.Q, this.j, this.d, this.L, this.A, this.l, this.n, this.Y, this.i);
   }

   private boolean SAsBoolean(class_2338 arg1, class_1792 arg2) {
      return BlockPlacementController.uAsBlockHitResult(arg1, arg2, this.h.getValue(), this.RAsBoolean()) != null;
   }

   public static AutoTrap oAsAutoTrap() {
      return v;
   }

   public class_1792 HAsItem() {
      String s = this.G.getValue();

      return switch (s) {
         case "Crying Obsidian" -> class_1802.field_22421;
         case "Ender Chest" -> class_1802.field_8466;
         case "Stone" -> class_1802.field_20391;
         case "Oak Planks" -> class_1802.field_8118;
         case "Held Block" -> Lunexheadles.field_1724 != null && Lunexheadles.field_1724.method_6047().method_7909() instanceof class_1747
            ? Lunexheadles.field_1724.method_6047().method_7909()
            : class_1802.field_8162;
         default -> class_1802.field_8281;
      };
   }

   public List<class_2338> eAsList(class_1657 arg1) {
      if (arg1 == Lunexheadles.field_1724 && this.i.getValue() && arg1.method_24828()) {
         return List.of();
      } else {
         class_243 class_243 = cAsVec3d(arg1, this.l.getValue() ? this.n.getValue() : 0.0);
         ArrayList<class_2338> arraylist = new ArrayList<>(nAsList(rAsList(arg1, class_243), this.q.getValue()));
         arraylist.sort(
            Comparator.<class_2338>comparingInt(class_2382::method_10264)
               .thenComparing(Comparator.<class_2338>comparingDouble(arg0 -> class_243.method_24953(arg0).method_1025(Lunexheadles.field_1724.method_33571())).reversed())
         );
         if (this.l.getValue() && this.Y.getValue()) {
            arraylist.sort(Comparator.comparingInt(class_2382::method_10264).thenComparingDouble(var1x -> class_243.method_24953(var1x).method_1025(class_243)));
         }

         return arraylist;
      }
   }

   public static List<class_2338> nAsList(List<class_2338> arg0, String arg1) {
      LinkedHashSet linkedhashset = new LinkedHashSet();
      if (!arg1.equals("Head")) {
         for (class_2338 class_2338 : arg0) {
            linkedhashset.add(class_2338.method_10074());
         }
      }

      for (class_2338 class_2338 : arg0) {
         for (class_2350 class_2350 : class_2353.field_11062) {
            class_2338 class_2338x = class_2338.method_10093(class_2350);
            if (!arg0.contains(class_2338x)) {
               linkedhashset.add(class_2338x);
               if (!arg1.equals("Legs")) {
                  linkedhashset.add(class_2338x.method_10084());
               }
            }
         }
      }

      if (!arg1.equals("Legs")) {
         for (class_2338 class_2338 : arg0) {
            linkedhashset.add(class_2338.method_10086(2));
         }
      }

      return List.copyOf(linkedhashset);
   }

   public static List<class_2338> MAsList(List<class_2338> arg0) {
      if (arg0.isEmpty()) {
         return List.of();
      } else {
         int i = arg0.stream().mapToInt(class_2382::method_10264).max().orElse(0);
         LinkedHashSet linkedhashset = new LinkedHashSet();

         for (class_2338 class_2338 : arg0) {
            if (class_2338.method_10264() == i) {
               for (class_2350 class_2350 : class_2353.field_11062) {
                  class_2338 class_2338x = class_2338.method_10093(class_2350);
                  if (!arg0.contains(class_2338x) && arg0.contains(class_2338x.method_10074())) {
                     linkedhashset.add(class_2338x);
                  }
               }
            }
         }

         return List.copyOf(linkedhashset);
      }
   }

   public static List<class_2338> sAsList(List<class_2338> arg0, class_243 arg1) {
      return MAsList(arg0)
         .stream()
         .sorted(Comparator.<class_2338>comparingDouble(var1xx -> class_243.method_24953(var1xx).method_1025(arg1)).reversed())
         .toList();
   }

   static class_243 cAsVec3d(class_1657 arg0, double arg1) {
      class_243 class_243 = arg0.method_18798();
      if (class_243.method_37268() < 1.0E-8) {
         class_243 = new class_243(arg0.method_23317() - arg0.field_6014, arg0.method_23318() - arg0.field_6036, arg0.method_23321() - arg0.field_5969);
      }

      return arg0.method_73189().method_1019(class_243.method_1021(arg1));
   }

   static List<class_2338> rAsList(class_1657 arg0, class_243 arg1) {
      class_238 class_238 = arg0.method_5829().method_997(arg1.method_1020(arg0.method_73189()));
      int i = (int)Math.floor(arg1.field_1351 + 0.01);
      ArrayList arraylist = new ArrayList(4);

      for (int j = (int)Math.floor(class_238.field_1323 + 0.001); j <= (int)Math.floor(class_238.field_1320 - 0.001); j++) {
         for (int k = (int)Math.floor(class_238.field_1321 + 0.001); k <= (int)Math.floor(class_238.field_1324 - 0.001); k++) {
            arraylist.add(new class_2338(j, i, k));
         }
      }

      return arraylist;
   }

   private boolean vAsBoolean(List<class_2338> arg1) {
      int i = arg1.stream().mapToInt(class_2382::method_10264).max().orElse(0);
      return !this.q.pAsBoolean("Legs") && arg1.stream().anyMatch(var1x -> var1x.method_10264() == i && BlockPlacementController.jAsBoolean(var1x));
   }

   private boolean WAsBoolean(class_1657 arg1, class_2338 arg2) {
      List list = this.eAsList(arg1);
      return list.contains(arg2) || this.vAsBoolean(list) && MAsList(list).contains(arg2);
   }

   @Override
   public void onTick() {
      if (true) {
         this.a.mAsVoid(null);
         BlockPlacementController.WAsVoid(this);
         if (!this.cAsBoolean()) {
            this.g.oAsVoid();
            this.U.aAsVoid();
         } else if (this.RAsBoolean() && AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.NONE && AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.AUTOTRAP) {
            this.g.oAsVoid();
            this.U.aAsVoid();
            this.RenderKStage("Waiting for camera control");
         } else {
            if (this.x != Lunexheadles.field_1687 || this.S != Lunexheadles.field_1724 || this.r != null && this.r.method_1025(Lunexheadles.field_1724.method_73189()) > 64.0) {
               this.QAsVoid();
            }

            this.x = Lunexheadles.field_1687;
            this.S = Lunexheadles.field_1724;
            this.r = Lunexheadles.field_1724.method_73189();
            if (!this.oAsBoolean(this.y)) {
               this.y = this.qAsPlayerEntity();
               this.g.oAsVoid();
               this.U.aAsVoid();
            }

            if (this.y == null) {
               this.RenderKStage("Waiting for a target");
            } else {
               class_1792 class_1792 = this.HAsItem();
               if (class_1792 != class_1802.field_8162
                  && ((BlockPlacementController.qAsInt(class_1792, this.J.getValue())) != (-1) ? 1 : 0) != 0) {
                  if (this.C != null) {
                     if (!BlockPlacementController.jAsBoolean(this.C)) {
                        this.C = null;
                     } else {
                        if (((((Lunexheadles.field_1724.field_6012) - (this.X))) >= (10) ? 1 : 0) == 0) {
                           this.a.mAsVoid(this.C);
                           this.RenderKStage("Waiting for world update");
                           return;
                        }

                        this.C = null;
                        this.g.oAsVoid();
                        this.RenderKStage("Block update missing; previewing a retry");
                     }
                  }

                  List<class_2338> list = this.eAsList(this.y);
                  ArrayList arraylist = new ArrayList<>(list);
                  if (this.vAsBoolean(list)) {
                     arraylist.addAll(sAsList(list, Lunexheadles.field_1724.method_33571()));
                  }

                  class_2338 class_2338 = this.g.BlockPosFactory();
                  if (class_2338 == null
                     || !arraylist.contains(class_2338)
                     || ((this.SAsBoolean(class_2338, class_1792)) != 0 ? 1 : 0) == 0) {
                     class_2338 = null;

                     for (Object _o : arraylist) {
                        class_2338 class_2338x = (class_2338)_o;
                        if (this.SAsBoolean(class_2338x, class_1792)) {
                           class_2338 = class_2338x;
                           break;
                        }
                     }
                  }

                  if (class_2338 != null) {
                     class_2338 class_2338xx = class_2338;
                     class_1657 class_1657 = this.y;
                     this.g.aAsVoid(class_2338xx, class_1657, class_1792, Lunexheadles.field_1724.field_6012);
                     this.a.mAsVoid(class_2338xx);
                     class_3965 class_3965 = BlockPlacementController.uAsBlockHitResult(class_2338xx, class_1792, this.h.getValue(), this.RAsBoolean());
                     if (class_3965 == null) {
                        this.g.oAsVoid();
                     } else {
                        final class_2338 targetPos = class_2338;
                        boolean flag = BlockPlacementController.JAsBoolean(
                           this,
                           class_2338xx,
                           class_1792,
                           this.h.getValue(),
                           this.RAsBoolean(),
                           this.J.getValue(),
                           () -> this.cAsBoolean()
                              && this.y == class_1657
                              && this.oAsBoolean(class_1657)
                              && this.HAsItem() == class_1792
                              && this.WAsBoolean(class_1657, targetPos),
                           () -> {
                              float[] afloat = PlayerStateCheck.QAsFloatArray(Lunexheadles.field_1724.method_33571(), class_3965.method_17784());
                              int j = Math.abs(class_3532.method_15393(afloat[0] - Lunexheadles.field_1724.method_36454())) < 2.0F
                                    && Math.abs(afloat[1] - Lunexheadles.field_1724.method_36455()) < 2.0F
                                 ? 1
                                 : 0;
                              return (!this.RAsBoolean() || AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.AUTOTRAP)
                                 && this.SAsBoolean(Lunexheadles.field_1724.field_6012, this.rAsBoolean(), j != 0);
                           },
                           var2x -> {
                              this.WAsVoid(var2x);
                              if (var2x) {
                                 this.C = targetPos;
                                 this.X = Lunexheadles.field_1724.field_6012;
                              } else {
                                 this.g.oAsVoid();
                              }
                           }
                        );
                        if (flag) {
                           this.RenderKStage("Preparing trap placement");
                        }
                     }
                  } else {
                     this.g.oAsVoid();
                     this.U.aAsVoid();
                     boolean flag1 = list.stream().noneMatch(BlockPlacementController::jAsBoolean);
                     int i = !this.q.pAsBoolean("Legs")
                           && list.stream()
                              .filter(BlockPlacementController::jAsBoolean)
                              .allMatch(var1x -> var1x.method_10264() == list.stream().mapToInt(class_2382::method_10264).max().orElse(0))
                        ? 1
                        : 0;
                     this.RenderKStage(
                        flag1
                           ? "Trap enclosure filled"
                           : (
                              i != 0
                                 ? "Roof needs a higher view; jump or move to expose a supported face"
                                 : "Move closer or around the target to reach the remaining trap faces"
                           )
                     );
                  }
               } else {
                  this.g.oAsVoid();
                  this.U.aAsVoid();
                  this.RenderKStage("Trap blocks missing from hotbar");
               }
            }
         }
      }
   }
}
