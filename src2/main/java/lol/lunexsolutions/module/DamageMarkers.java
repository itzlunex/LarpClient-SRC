package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.WorldTextRenderer;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.mb;
import lol.lunexsolutions.w3;
import lol.lunexsolutions.xx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2616;
import net.minecraft.class_4587;
import net.minecraft.class_8143;
import org.joml.Vector3f;

public final class DamageMarkers extends Module {
   private static DamageMarkers q;
   private final NumberSetting K = this.addSetting(new NumberSetting("Size", "Damage text size", 1.0, 0.5, 2.5, 0.1));
   private final NumberSetting v = this.addSetting(new NumberSetting("Life Time", "Marker lifetime in milliseconds", 1000.0, 300.0, 2500.0, 100.0));
   private final BooleanSetting t = this.addSetting(new BooleanSetting("Self Damage", "Show your own health loss", true));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Friend Hits", "Show damage attributed to friends", true));
   private final ModeSetting D = this.addSetting(new ModeSetting("Color", "Color by damage or a chosen tint", "Damage", "Damage", "Custom"));
   private final ColorSetting I = this.addSetting(new ColorSetting("Custom Color", "Chosen damage marker tint", -48060));
   private final xx x = new xx(21463920019784013L);
   private final HashMap<class_1309, Double> X = new HashMap<>();
   private WorldTextRenderer l;
   private Object d;
   private Object w;
   private class_243 H;

   public DamageMarkers() {
      super("Damage Markers", "Show dealt damage and your own health loss as floating numbers", Category.VISUALS, -1);
      q = this;
      this.I.visibleWhen(() -> this.D.pAsBoolean("Custom"));
   }

   public static DamageMarkers DAsDamageMarkers() {
      return q;
   }

   public List<Setting<?>> rAsList() {
      return List.of(this.t, this.R);
   }

   public List<Setting<?>> dAsList() {
      return List.of(this.K, this.v, this.D, this.I);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(270) != 408113314) {
         throw new AuthorizationChangedException();
      } else {
         this.gAsVoid();
         ClientLog.GAsVoid("DamageMarkers", "Enabled; observed health loss, 8-block trigger range, 256 marker budget");
      }
   }

   @Override
   public void onDisable() {
      this.gAsVoid();
   }

   public void gAsVoid() {
      this.x.aAsVoid();
      this.X.clear();
      this.d = this.w = null;
      this.H = null;
      if (this.l != null) {
         this.l.close();
         this.l = null;
      }
   }

   private boolean DAsBoolean(class_1297 arg1) {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (arg1 instanceof class_1657 && lunexsolutions != null) {
         MCFriend mcfriend = lunexsolutions.mAsF().EAsModule(MCFriend.class);
         return mcfriend != null && mcfriend.SAsBoolean(arg1.method_5477().getString());
      } else {
         return false;
      }
   }

   private boolean CAsBoolean() {
      if (this.isRuntimeActive() && this.isInGame()) {
         if (this.d != getMc().field_1687 || this.w != this.getPlayer()) {
            this.gAsVoid();
            this.d = getMc().field_1687;
            this.w = this.getPlayer();
         }

         return true;
      } else {
         return false;
      }
   }

   public void SAsVoid(class_1297 arg1) {
      if (this.isEnabled()
         && RecoveredRuntimeOperations.m2(271) == 422033333
         && this.CAsBoolean()
         && arg1 instanceof class_1309 class_1309
         && arg1 != this.getPlayer()) {
         this.x.gAsVoid(arg1.method_5628(), arg1, class_1309.method_6032(), mb.dAsDouble());
      }
   }

   public void qAsVoid(class_8143 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(272) == 2099684216 && this.CAsBoolean()) {
         class_1297 class_1297 = getMc().field_1687.method_8469(arg1.comp_1267());
         if (class_1297 instanceof class_1309 class_1309 && (class_1297 != this.getPlayer() || this.t.getValue())) {
            class_1297 class_1297x = arg1.method_49071(getMc().field_1687).method_5529();
            if (class_1297 == this.getPlayer() || class_1297x == this.getPlayer() || this.R.getValue() && this.DAsBoolean(class_1297x)) {
               this.x.gAsVoid(class_1297.method_5628(), class_1297, class_1309.method_6032(), mb.dAsDouble());
            }
         }
      }
   }

   public void AAsVoid(class_2616 arg1) {
      if (this.isEnabled()
         && RecoveredRuntimeOperations.m2(273) == 1511285288
         && this.CAsBoolean()
         && this.R.getValue()
         && (arg1.method_11267() == 0 || arg1.method_11267() == 3)
         && getMc().field_1687.method_8469(arg1.method_11269()) instanceof class_1309 class_1309
         && this.DAsBoolean(class_1309)
         && (this.X.size() < 128 || this.X.containsKey(class_1309))) {
         this.X.put(class_1309, mb.dAsDouble() + 2.5);
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(274) == 966548445) {
         if (RecoveredRuntimeOperations.m4(this.CAsBoolean(), 0, 184143503) == 0) {
            this.gAsVoid();
         } else {
            class_243 class_243 = this.getPlayer().method_73189();
            double d0;
            if (this.H != null
               && RecoveredRuntimeOperations.m4((d0 = class_243.method_1025(this.H) - 256.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 2104952486) == 0) {
               this.gAsVoid();
               this.d = getMc().field_1687;
               this.w = this.getPlayer();
            }

            this.H = class_243;
            double d1 = mb.dAsDouble();
            this.X.entrySet().removeIf(var2xx -> d1 > var2xx.getValue() || var2xx.getKey().method_31481());
            this.x.BAsVoid(d1, arg0 -> ((class_1297)arg0).method_31481());

            for (class_1297 class_1297 : getMc().field_1687.method_18112()) {
               if (class_1297 instanceof class_1309 class_1309 && !class_1297.method_31481() && !(class_1297.method_5858(this.getPlayer()) > 64.0)) {
                  Object object = class_1309.method_6065();
                  if (object == null) {
                     object = class_1309.method_66280();
                  }

                  int i = class_1297 == this.getPlayer() ? (this.t.getValue() ? 1 : 0) : (object == this.getPlayer() ? 1 : 0);
                  if (class_1297 != this.getPlayer() && this.R.getValue()) {
                     i |= this.DAsBoolean((class_1297)object) ? 1 : 0;
                     if (i == 0) {
                        for (class_1309 class_1309x : this.X.keySet()) {
                           if (class_1297.method_5858(class_1309x) <= 16.0) {
                              i = 1;
                              break;
                           }
                        }
                     }
                  }

                  if (class_1297 == this.getPlayer() && !this.t.getValue()) {
                     this.x.dAsVoid(class_1297.method_5628());
                  }

                  class_243 class_243x = class_1297.method_73189();
                  this.x
                     .zAsVoid(
                        class_1297.method_5628(),
                        class_1297,
                        class_1309.method_6032(),
                        class_243x.field_1352,
                        class_243x.field_1351,
                        class_243x.field_1350,
                        class_1309.method_17682(),
                        i != 0,
                        d1,
                        this.v.getValue() / 1000.0
                     );
               }
            }
         }
      }
   }

   public void vAsVoid(class_12075 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(275) == 1983930207 && this.CAsBoolean()) {
         if (this.l == null) {
            this.l = new WorldTextRenderer();
         }

         ArrayList arraylist = new ArrayList();
         double d0 = mb.RAsDouble();
         Vector3f vector3f = new Vector3f(0.0F, 0.0F, -1.0F).rotate(arg1.field_63081);
         double d1 = Math.max(0.01, (double)Math.abs(w3.CAsMatrix4fc().m11()));
         double d2 = Math.max(1, getMc().method_22683().method_4502());

         for (xx.Type_b xx$type_b : this.x.vAsList(d0)) {
            double d3 = xx$type_b.x() - arg1.field_63078.field_1352;
            double d4 = xx$type_b.y() - arg1.field_63078.field_1351;
            double d5 = xx$type_b.z() - arg1.field_63078.field_1350;
            double d6 = d3 * vector3f.x + d4 * vector3f.y + d5 * vector3f.z;
            if (!(d6 <= 0.05)) {
               int i = this.D.pAsBoolean("Custom") ? this.I.getValue() : xx.UAsInt(xx$type_b.damage());
               double d7 = 0.5 * d6 / (d2 * d1 * 0.01890625);
               arraylist.add(
                  new WorldTextRenderer.Type_d(
                     xx$type_b.text(),
                     xx$type_b.x(),
                     xx$type_b.y(),
                     xx$type_b.z(),
                     d7 * this.K.getValue() * xx$type_b.scale(),
                     bg.XAsInt(i, xx$type_b.opacity())
                  )
               );
            }
         }

         this.l.nAsVoid(arraylist, arg1);
      }
   }

   public void HAsVoid(class_4587 arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(276) == 1414280970 && this.isRuntimeActive() && this.l != null && this.d == getMc().field_1687) {
         this.l.IAsVoid(arg1, arg2, true);
      }
   }

   public void MAsVoid() {
      if (this.l != null) {
         this.l.GAsVoid();
      }
   }
}
