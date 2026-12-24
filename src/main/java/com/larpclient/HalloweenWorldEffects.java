package com.larpclient;

import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_8143;
import net.minecraft.class_2874.class_12326;

public final class HalloweenWorldEffects {
   private final HalloweenCinders H = new HalloweenCinders();
   private final WorldGeometryHelper C = new WorldGeometryHelper();
   private Object U;
   private Object x;
   private class_243 F;
   private int B = -1;
   private int u;
   private int f = -1;
   private boolean K;
   private boolean O;

   private boolean fAsBoolean(class_310 arg1, boolean arg2) {
      if (arg1.field_1687 != null && arg1.field_1724 != null) {
         class_243 class_243 = arg1.field_1773.method_19418().method_71156();
         boolean flag = arg1.field_1690.method_31044().method_31034();
         if (this.U != arg1.field_1687 || this.x != arg1.field_1724 || this.B != BloomQuality.J || this.F != null && this.F.method_1025(class_243) > 256.0) {
            this.bAsVoid();
            this.U = arg1.field_1687;
            this.x = arg1.field_1724;
            this.B = BloomQuality.J;
            if (arg2) {
               WeaponTrailRenderer.LAsVoid();
            }

            ClientLog.XAsVoid("Halloween", "World effects initialized; reload and relocation clear transient geometry");
         }

         if (arg2 && flag != this.O) {
            WeaponTrailRenderer.LAsVoid();
         }

         this.O = flag;
         this.F = class_243;
         return true;
      } else {
         this.bAsVoid();
         return false;
      }
   }

   public void aAsVoid(class_310 arg1, CinematicQuality arg2, boolean arg3, boolean arg4) {
      if (this.fAsBoolean(arg1, arg4)) {
         if (arg3 && arg1.field_1687.method_8597().comp_5220() == class_12326.field_64386) {
            if (this.u++ % 5 == 0) {
               class_2338 class_2338 = net.minecraft.class_2338.method_49638(this.F);
               this.K = arg1.field_1687.method_22340(class_2338) && arg1.field_1687.method_8311(class_2338);
            }

            this.H.YAsVoid(this.F, arg2, this.K);
         } else {
            this.H.jAsVoid();
         }

         if (arg4) {
            this.C.EAsVoid();
            int i = arg1.field_1724.method_31548().method_67532();
            if (i != this.f || !this.O || !arg1.field_1724.method_5805()) {
               WeaponTrailRenderer.LAsVoid();
            }

            this.f = i;
            WeaponTrailRenderer.PAsVoid(HighResClock.dAsDouble(), 0.22);
         } else {
            this.C.yAsVoid();
         }
      }
   }

   public void fAsVoid(class_310 arg1, class_8143 arg2, CinematicQuality arg3) {
      if (this.fAsBoolean(arg1, true) && arg2.comp_1269() == arg1.field_1724.method_5628()) {
         class_1297 class_1297 = arg1.field_1687.method_8469(arg2.comp_1267());
         if (class_1297 instanceof class_1309 class_1309
            && class_1297 != arg1.field_1724
            && !class_1297.method_31481()
            && !(class_1297.method_73189().method_1025(arg1.field_1724.method_73189()) > 1600.0)) {
            class_243 class_243 = class_1309.method_73189().method_1031(0.0, class_1309.method_17682() * 0.6, 0.0);
            this.C.VAsVoid(class_243, class_243.method_1020(arg1.field_1724.method_33571()).method_1029(), arg3);
         }
      }
   }

   public void EAsVoid(float arg1, class_12075 arg2, boolean arg3, boolean arg4) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.U == class_310.field_1687 && this.x == class_310.field_1724 && this.B == BloomQuality.J) {
         float f = class_310.method_1493() ? 1.0F : arg1;
         if (arg3) {
            this.H.pAsVoid(f, arg2);
         }

         if (arg4) {
            this.C.RAsVoid(f, arg2);
         }
      } else {
         this.bAsVoid();
      }
   }

   public void SAsVoid(EffectGeometryRenderer arg1, boolean arg2, boolean arg3, boolean arg4) {
      if (this.B == BloomQuality.J) {
         if (arg3) {
            this.H.cAsVoid(arg1, arg2);
         }

         if (arg4) {
            this.C.oAsVoid(arg1, arg2);
         }
      }
   }

   public boolean pAsBoolean(boolean arg1, boolean arg2) {
      return arg1 && this.H.eAsBoolean() || arg2 && this.C.SAsBoolean();
   }

   public boolean uAsBoolean(boolean arg1, boolean arg2) {
      return arg1 && this.H.LAsBoolean() || arg2 && this.C.gAsBoolean();
   }

   public void xAsVoid() {
      this.H.jAsVoid();
   }

   public void hAsVoid() {
      this.C.yAsVoid();
   }

   public void bAsVoid() {
      this.H.jAsVoid();
      this.C.yAsVoid();
      this.U = this.x = null;
      this.F = null;
      this.B = -1;
      this.u = 0;
      this.f = -1;
      this.K = false;
   }
}
