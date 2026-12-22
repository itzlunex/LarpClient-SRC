package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.PlacementPreview;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.dq;
import lol.lunexsolutions.ds;
import lol.lunexsolutions.m1;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.r6;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_243;
import net.minecraft.class_2530;
import net.minecraft.class_2680;
import net.minecraft.class_746;

public final class Scaffold extends Module implements BlockPlacementController.Type_n, PlacementPreview.Type_e {
   private static Scaffold f;
   private final BooleanSetting b = this.addSetting(new BooleanSetting("Auto Switch", "Use suitable hotbar blocks and restore your selected slot", true));
   private final BooleanSetting i = this.addSetting(
      new BooleanSetting("Safe Walk", "Use vanilla ledge protection while grounded; jumping and sneak remain manual", true)
   );
   private final BooleanSetting C = this.addSetting(
      new BooleanSetting("Keep Height", "Build at the height captured when enabled or when this setting changes", false)
   );
   private final ModeSetting k = this.addSetting(
      new ModeSetting("Rotation", "Turn the actual player while keeping mouse look free", "Instant", "Instant", "Smooth")
   );
   private final NumberSetting T = this.addSetting(new NumberSetting("Turn Speed", "Maximum smooth aim speed in degrees per second", 360.0, 30.0, 360.0, 15.0));
   private final NumberSetting A = this.addSetting(
      new NumberSetting("Look Ahead", "Extra footprint prediction in your movement direction, in blocks", 0.35, 0.0, 0.6, 0.05)
   );
   private final NumberSetting H = this.addSetting(new NumberSetting("Range", "Placement reach capped by native block reach", 4.1, 1.0, 6.0, 0.1));
   private final NumberSetting t = this.addSetting(
      new NumberSetting("Delay", "Extra ticks between placement attempts; zero allows one per tick", 0.0, 0.0, 10.0, 1.0)
   );
   private final BooleanSetting L = this.addSetting(new BooleanSetting("Pause Using Item", "Pause while eating or using an item", true));
   private final BooleanSetting Q = this.addSetting(new BooleanSetting("Pause Mining", "Pause while the attack key is held", true));
   private final PlacementPreview G = new PlacementPreview(this, arg1 -> this.addSetting(arg1));
   private final m1 U = new m1();
   private Object J;
   private Object M;
   private class_2338 o;
   private int X;
   private int d;
   private int P;
   private boolean R;
   private String E = "Inactive";
   private String r = "";
   private long u;

   public Scaffold() {
      super("Scaffold", "Bridge beneath your feet with visible player aim and free mouse look", Category.MOVEMENT, -1);
      f = this;
      this.T.visibleWhen(() -> this.k.pAsBoolean("Smooth"));
      this.C.onChanged(arg1 -> {
         this.TAsVoid();
         if (this.isInGame()) {
            this.X = ds.vAsInt(mc.field_1724.method_23318());
         }
      });
      this.k.onChanged(arg1 -> this.TAsVoid());
      this.b.onChanged(arg1 -> this.TAsVoid());
   }

   public static Scaffold FAsScaffold() {
      return f;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.SERVER_STATE_MODIFYING);
   }

   @Override
   public PlacementPreview placementHighlight() {
      return this.G;
   }

   @Override
   public String getStatus() {
      return this.E;
   }

   public List<Setting<?>> sAsList() {
      return List.of(this.b, this.i, this.C, this.k);
   }

   public List<Setting<?>> pAsList() {
      return List.of(this.T, this.A, this.H, this.t, this.L, this.Q);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(488) != 585621942) {
         throw new AuthorizationChangedException();
      } else {
         getMc();
         this.TAsVoid();
         this.d = 0;
         this.J = mc.field_1687;
         this.M = mc.field_1724;
         this.X = ds.vAsInt(mc.field_1724.method_23318());
         this.E = "Ready";
         this.r = "";
         this.u = 0L;
         this.G.SAsVoid();
         ClientLog.GAsVoid(
            this.getName(),
            "Enabled: real {} player aim, free camera, native placement, safe walk={}, keep height={}; selected slot is restored",
            this.k.getValue(),
            this.i.getValue(),
            this.C.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.TAsVoid();
      this.J = this.M = null;
      this.d = 0;
      this.E = "Inactive";
      ClientLog.XAsVoid(this.getName(), "Released placement, independent camera and ledge protection");
   }

   private void TAsVoid() {
      this.o = null;
      this.R = false;
      this.U.aAsVoid();
      this.G.rAsVoid();
      BlockPlacementController.WAsVoid(this);
      p5.GAsVoid(p5.Type_u.SCAFFOLD);
   }

   private boolean pAsBoolean() {
      if (this.isRuntimeActive()
         && mc != null
         && mc.field_1724 != null
         && mc.field_1687 != null
         && this.J == mc.field_1687
         && this.M == mc.field_1724
         && mc.field_1724.method_5805()
         && !mc.field_1724.method_7325()
         && mc.field_1755 == null
         && mc.method_1569()) {
         class_746 class_746 = mc.field_1724;
         return !class_746.method_5765()
            && !class_746.method_6128()
            && !class_746.method_31549().field_7479
            && !class_746.field_5960
            && !class_746.method_6113()
            && !class_746.method_74025()
            && !class_746.method_6101()
            && !class_746.method_5799()
            && !class_746.method_5771()
            && class_746.field_6017 <= 3.0
            && (!this.L.getValue() || !class_746.method_6115())
            && (!this.Q.getValue() || !mc.field_1690.field_1886.method_1434());
      } else {
         return false;
      }
   }

   private boolean EAsBoolean() {
      if (!this.pAsBoolean() || !b_.jAsBoolean() || b_.MAsBoolean()) {
         return false;
      } else if (!p5.fAsBoolean(p5.Type_u.SCAFFOLD)) {
         return false;
      } else {
         Fly fly = Fly.bAsFly();
         AirStuck airstuck = AirStuck.zAsAirStuck();
         ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
         return (fly == null || !fly.vAsBoolean())
            && (airstuck == null || !airstuck.wAsBoolean())
            && (elytramotion == null || !elytramotion.ZAsBoolean())
            && !TargetStrafe.yAsBoolean();
      }
   }

   public boolean bAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(489) == 1262844411
         ? this.pAsBoolean() && (this.o != null || this.R && mc.field_1724.field_6012 - this.P >= 0 && mc.field_1724.field_6012 - this.P <= 3)
         : false;
   }

   @Override
   public void aimPlacement(float arg1, float arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(490) == 1752942167 && this.EAsBoolean() && b_.nAsBoolean(this)) {
         float[] afloat = this.k.pAsBoolean("Smooth")
            ? this.U.DAsFloatArray(mc.field_1724.field_6012, mc.field_1724.method_36454(), mc.field_1724.method_36455(), arg1, arg2, this.T.getValue())
            : new float[]{arg1, arg2};
         dq.RAsVoid(this, dq.Type_s.PLACEMENT, afloat[0], afloat[1], 1.0);
         if (!dq.CAsBoolean(dq.Type_s.PLACEMENT)) {
            this.R = false;
            p5.GAsVoid(p5.Type_u.SCAFFOLD);
         } else {
            p5.jAsVoid(p5.Type_u.SCAFFOLD);
            this.R = true;
            this.P = mc.field_1724.field_6012;
         }
      }
   }

   public float UAsFloat(float arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(491) != 371608510) {
         return arg1;
      } else if (this.isRuntimeActive() && p5.NAsP5_Type_u() == p5.Type_u.SCAFFOLD) {
         mc.field_1724.method_5847(mc.field_1724.method_36454());
         return mc.field_1724.method_36454();
      } else {
         return arg1;
      }
   }

   public static boolean yAsBoolean(class_1657 arg0) {
      if (f != null && f.isEnabled() && RecoveredRuntimeOperations.m2(492) == 1774519906) {
         Scaffold scaffold = f;
         return scaffold != null
            && arg0 == getMc().field_1724
            && scaffold.i.getValue()
            && scaffold.EAsBoolean()
            && arg0.method_24828()
            && !mc.field_1690.field_1832.method_1434();
      } else {
         return false;
      }
   }

   public static boolean nAsBoolean(class_1799 arg0, class_1922 arg1, class_2338 arg2) {
      if (!arg0.method_7960() && arg0.method_7909() instanceof class_1747 class_1747) {
         class_2248 class_2248 = class_1747.method_7711();
         class_2680 class_2680 = class_2248.method_9564();
         return !(class_2248 instanceof class_2346)
            && !(class_2248 instanceof class_2530)
            && class_2248 != class_2246.field_10092
            && class_2248 != class_2246.field_23152
            && class_2248 != class_2246.field_9980
            && class_2248 != class_2246.field_16329
            && class_2248 != class_2246.field_16331
            && class_2248 != class_2246.field_10179
            && !class_2680.method_31709()
            && class_2680.method_26234(arg1, arg2);
      } else {
         return false;
      }
   }

   private List<class_1792> AAsList() {
      LinkedHashSet linkedhashset = new LinkedHashSet();
      class_1661 class_1661 = mc.field_1724.method_31548();
      class_1799 class_1799 = mc.field_1724.method_6047();
      class_1799 class_1799x = mc.field_1724.method_6079();
      if (nAsBoolean(class_1799, mc.field_1687, mc.field_1724.method_24515())) {
         linkedhashset.add(class_1799.method_7909());
      }

      if (nAsBoolean(class_1799x, mc.field_1687, mc.field_1724.method_24515())) {
         linkedhashset.add(class_1799x.method_7909());
      }

      if (this.b.getValue()) {
         ArrayList<class_1799> arraylist = new ArrayList<>();

         for (int i = 0; i < 9; i++) {
            class_1799 class_1799xx = class_1661.method_5438(i);
            if (nAsBoolean(class_1799xx, mc.field_1687, mc.field_1724.method_24515())) {
               arraylist.add(class_1799xx);
            }
         }

         arraylist.sort(Comparator.<class_1799>comparingInt(st -> st.method_7947()).reversed());
         arraylist.forEach(var1xx -> linkedhashset.add(((class_1799)var1xx).method_7909()));
      }

      return List.copyOf(linkedhashset);
   }

   private List<class_2338> qAsList() {
      class_243 class_243 = r6.JAsVec3d().method_1021(this.A.getValue());
      class_243 class_243x = mc.field_1724.method_18798().method_18805(1.0, 0.0, 1.0);
      return ds.oAsList(
         mc.field_1724.method_73189(),
         mc.field_1724.method_5829(),
         class_243.method_1019(class_243x),
         this.C.getValue() ? this.X : ds.vAsInt(mc.field_1724.method_23318())
      );
   }

   private void cAsVoid(String arg1) {
      this.E = arg1;
      long i = System.nanoTime();
      if (!arg1.equals(this.r) && i - this.u >= 2000000000L) {
         this.r = arg1;
         this.u = i;
         ClientLog.XAsVoid(this.getName(), "{}; will retry when the current placement conditions permit", arg1);
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(493) == 297517146) {
         BlockPlacementController.WAsVoid(this);
         this.o = null;
         if (RecoveredRuntimeOperations.m4(this.EAsBoolean(), 0, 357568917) == 0) {
            this.TAsVoid();
            this.cAsVoid("Paused: screen, movement, item use or another camera owns control");
         } else {
            if (RecoveredRuntimeOperations.m4(this.bAsBoolean(), 0, 693177153) == 0) {
               p5.GAsVoid(p5.Type_u.SCAFFOLD);
            }

            if (RecoveredRuntimeOperations.m4(mc.field_1724.field_6012, this.d, 1530297760) == 0) {
               this.G.mAsVoid(null);
               this.E = "Placement delay";
            } else {
               List list = this.AAsList();
               if (RecoveredRuntimeOperations.m4(list.isEmpty(), 0, 1574668388) == 0) {
                  this.TAsVoid();
                  this.cAsVoid("No suitable blocks in held hands or hotbar");
               } else {
                  for (class_2338 class_2338 : this.qAsList()) {
                     if (BlockPlacementController.jAsBoolean(class_2338)) {
                        for (Object _o : list) {
                           class_1792 class_1792 = (class_1792)_o;
                           if (BlockPlacementController.HAsBlockHitResult(class_2338, class_1792, this.H.getValue(), true, this.b.getValue()) != null) {
                              this.o = class_2338;
                              boolean flag = BlockPlacementController.sAsBoolean(
                                 this,
                                 class_2338,
                                 class_1792,
                                 this.H.getValue(),
                                 true,
                                 this.b.getValue(),
                                 () -> this.EAsBoolean() && class_2338.equals(this.o) && this.qAsList().contains(class_2338),
                                 var1x -> {
                                    this.d = mc.field_1724.field_6012 + this.t.getValue().intValue() + 1;
                                    this.E = var1x ? "Bridging" : "Placement rejected; retrying";
                                 }
                              );
                              if (flag) {
                                 this.G.mAsVoid(class_2338);
                                 this.E = "Aiming at bridge block";
                                 return;
                              }

                              this.o = null;
                           }
                        }
                     }
                  }

                  this.G.mAsVoid(null);
                  this.cAsVoid("Waiting for a reachable support face beneath your path");
               }
            }
         }
      }
   }
}
