package lol.lunexsolutions.module;

import lol.lunexsolutions.b_;
import lol.lunexsolutions.AttributeReader;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1132;
import net.minecraft.class_1297;
import net.minecraft.class_1324;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3222;
import net.minecraft.class_5134;
import net.minecraft.class_746;
import net.minecraft.server.MinecraftServer;

public class Reach extends Module {
   private final NumberSetting O = this.addSetting(new NumberSetting("Combat", "Combat interaction range", 3.5, 3.0, 6.0, 0.1));
   private final NumberSetting P = this.addSetting(new NumberSetting("Block", "Block interaction range", 4.5, 4.5, 8.0, 0.1));
   private final ModeSetting E = this.addSetting(new ModeSetting("Mode", "Fixed or nearby-target-limited range", "Normal", "Normal", "Dynamic"));
   private final BooleanSetting H = this.addSetting(
      new BooleanSetting("OnlySword", "Only while holding a supported weapon (includes axes, trident and mace)", false)
   );
   private static Reach i;
   private final AttributeReader k = new AttributeReader();
   private final AttributeReader t = new AttributeReader();
   private Reach.Type_u R;

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   public Reach() {
      super("Reach", "Adjust attack and block reach", Category.COMBAT, -1);
      i = this;
   }

   public static Reach nAsReach() {
      return i;
   }

   public static boolean dAsBoolean() {
      class_746 class_746 = getMc().field_1724;
      if (class_746 == null) {
         return false;
      } else {
         class_1799 class_1799 = class_746.method_6047();
         return class_1799.method_31574(class_1802.field_8091)
            || class_1799.method_31574(class_1802.field_8528)
            || class_1799.method_31574(class_1802.field_8371)
            || class_1799.method_31574(class_1802.field_8845)
            || class_1799.method_31574(class_1802.field_8802)
            || class_1799.method_31574(class_1802.field_22022)
            || class_1799.method_31574(class_1802.field_8406)
            || class_1799.method_31574(class_1802.field_8062)
            || class_1799.method_31574(class_1802.field_8475)
            || class_1799.method_31574(class_1802.field_8825)
            || class_1799.method_31574(class_1802.field_8556)
            || class_1799.method_31574(class_1802.field_22025)
            || class_1799.method_31574(class_1802.field_8547)
            || class_1799.method_31574(class_1802.field_49814);
      }
   }

   private boolean VAsBoolean() {
      return this.isInGame();
   }

   private boolean rAsBoolean() {
      return this.isRuntimeActive() && this.VAsBoolean() && (!this.H.getValue() || dAsBoolean());
   }

   @Override
   public String getStatus() {
      return this.rAsBoolean() ? "Configured range active" : "Waiting for player or weapon condition";
   }

   @Override
   public void onTick() {
      if (true) {
         if (((this.rAsBoolean()) != 0 ? 1 : 0) == 0) {
            this.onDisable();
         } else {
            double d0 = this.O.getValue();
            if (((this.E.pAsBoolean("Dynamic")) == 0 ? 1 : 0) == 0) {
               double PDoubleOps = d0;

               for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
                  if (class_1297 != Lunexheadles.field_1724 && class_1297.method_5805() && class_1297.method_5863()) {
                     PDoubleOps = Math.min(PDoubleOps, b_.HAsDouble(class_1297) + 0.5);
                  }
               }

               d0 = Math.max(3.0, PDoubleOps);
            }

            this.k.dAsVoid(Lunexheadles.field_1724.method_5996(class_5134.field_47759), d0);
            this.t.dAsVoid(Lunexheadles.field_1724.method_5996(class_5134.field_47758), this.P.getValue());
            class_1132 class_1132 = Lunexheadles.method_1576();
            if (class_1132 == null) {
               this.rAsVoid();
            } else {
               if (this.R == null || this.R.K != class_1132) {
                  this.rAsVoid();
                  this.R = new Reach.Type_u(class_1132);
               }

               Reach.Type_u reach$type_u = this.R;
               UUID uuid = Lunexheadles.field_1724.method_5667();
               double d3 = d0;
               double d2 = this.P.getValue();
               class_1132.execute(() -> {
                  class_3222 class_3222 = class_1132.method_3760().method_14602(uuid);
                  if (reach$type_u.z && class_3222 != null && class_3222.method_5805()) {
                     reach$type_u.Y.dAsVoid(class_3222.method_5996(class_5134.field_47759), d3);
                     reach$type_u.l.dAsVoid(class_3222.method_5996(class_5134.field_47758), d2);
                  } else {
                     reach$type_u.aAsVoid();
                  }
               });
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.k.Obf_863015af();
      this.t.Obf_863015af();
      this.rAsVoid();
   }

   private void rAsVoid() {
      Reach.Type_u reach$type_u = this.R;
      this.R = null;
      if (reach$type_u != null) {
         reach$type_u.z = false;
         reach$type_u.K.execute(reach$type_u::aAsVoid);
      }
   }

   public void bAsVoid(class_1324 arg1) {
      this.k.jAsVoid(arg1);
      this.t.jAsVoid(arg1);
   }

   public double bAsDouble() {
      return getMc().field_1724 == null ? 3.0 : getMc().field_1724.method_55755();
   }

   public double wAsDouble() {
      return this.bAsDouble();
   }

   public double xAsDouble() {
      return this.bAsDouble();
   }

   public double JAsDouble() {
      return getMc().field_1724 == null ? 4.5 : getMc().field_1724.method_55754();
   }

   public boolean NAsBoolean(class_1297 arg1) {
      return b_.nAsBoolean(arg1, this.bAsDouble());
   }

   private static final class Type_u {
      final MinecraftServer K;
      final AttributeReader Y = new AttributeReader();
      final AttributeReader l = new AttributeReader();
      volatile boolean z = true;

      Type_u(MinecraftServer arg1) {
         this.K = arg1;
      }

      void aAsVoid() {
         this.Y.Obf_863015af();
         this.l.Obf_863015af();
      }
   }
}
