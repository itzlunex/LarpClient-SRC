package com.larpclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;

public final class StatusEffectHelper {
   private final ArrayDeque<StatusEffectHelper.Type_o> U = new ArrayDeque<>();
   private double i = -100.0;
   private class_243 W;
   private boolean d;
   private List<StatusEffectHelper.Type_r> l = List.of();
   private boolean X;
   public double n = 1.2;
   public double R = 2.4;
   public double m = 0.45;
   public int t = 6;
   public int Y = -8798209;
   public boolean E = true;
   public String p = "Original";
   public String h = "Smooth";

   public boolean sAsBoolean() {
      return this.X;
   }

   public void KAsVoid(class_243 arg1) {
      if (this.d) {
         this.d = false;
         this.aAsVoid();
      }

      ArrayList arraylist = new ArrayList();
      this.X = false;

      for (StatusEffectHelper.Type_o ok$type_o : this.U) {
         class_10017 class_10017 = ok$type_o.state;
         double d0 = class_10017.field_53325 - arg1.field_1352;
         double d1 = class_10017.field_53326 - arg1.field_1351;
         double d2 = class_10017.field_53327 - arg1.field_1350;
         if (!(d0 * d0 + d1 * d1 + d2 * d2 > 2304.0)) {
            double d3 = Math.clamp((HighResClock.RAsDouble() - ok$type_o.born) / ok$type_o.lifetime, 0.0, 1.0);
            double d4 = this.m * (this.h.equals("Linear") ? 1.0 - d3 : NoiseOscillator.RAsDouble(1.0 - d3));
            if (!(d4 <= 0.0)) {
               String s = this.p;

               CosmeticSubmissionHandler.Type_n cosmeticsubmissionhandler$type_n = switch (s) {
                  case "Original" -> CosmeticSubmissionHandler.Type_n.ORIGINAL;
                  case "Silhouette" -> CosmeticSubmissionHandler.Type_n.SILHOUETTE;
                  case "Hologram" -> CosmeticSubmissionHandler.Type_n.HOLOGRAM;
                  default -> CosmeticSubmissionHandler.Type_n.TINT;
               };
               arraylist.add(new StatusEffectHelper.Type_r(class_10017, cosmeticsubmissionhandler$type_n, this.p.equals("Theme Tint") ? ShaderOverlayStyle.w : this.Y, d4, this.E));
               this.X = this.X | this.E;
            }
         }
      }

      this.l = List.copyOf(arraylist);
   }

   public void xAsVoid() {
      while (this.U.size() > Math.clamp((long)this.t, 1, 12)) {
         this.U.removeFirst();
      }

      this.U.removeIf(arg0 -> HighResClock.dAsDouble() - arg0.born >= arg0.lifetime);
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 == null || !class_310.field_1724.method_5805()) {
         this.rAsVoid();
      }
   }

   public void pAsVoid() {
      this.d = true;
   }

   private void aAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null && class_310.field_1724.method_5805()) {
         double d0 = HighResClock.dAsDouble();
         class_243 class_243 = class_310.field_1724.method_73189();
         if (!(d0 - this.i < this.n) && (this.W == null || !(this.W.method_1025(class_243) < 0.04))) {
            if (this.W == null) {
               this.W = class_243;
               this.i = d0;
            } else if (this.W.method_1025(class_243) > 64.0) {
               this.rAsVoid();
               this.W = class_243;
               this.i = d0;
            } else {
               class_10017 class_10017 = CosmeticSubmissionHandler.oAsEntityRenderState(class_310.field_1724, 1.0F);
               class_10017.field_53337 = null;
               if (class_10017 instanceof class_10055 class_10055) {
                  class_10055.field_53525 = null;
               }

               class_10017.field_61823.clear();
               class_10017.field_61821 = 0;

               while (this.U.size() >= Math.clamp((long)this.t, 1, 12)) {
                  this.U.removeFirst();
               }

               this.U.addLast(new StatusEffectHelper.Type_o(class_10017, d0, this.R));
               this.W = class_243;
               this.i = d0;
            }
         }
      }
   }

   public boolean GAsBoolean() {
      return this.U.isEmpty();
   }

   public void rAsVoid() {
      this.U.clear();
      this.l = List.of();
      this.X = this.d = false;
      this.W = null;
      this.i = -100.0;
   }

   public void BAsVoid(class_4587 arg1, EffectDrawBuffers arg2, boolean arg3) {
      long i = RenderProfiler.RAsLong();

      for (StatusEffectHelper.Type_r ok$type_r : this.l) {
         if (!arg3 || ok$type_r.bloom) {
            CosmeticSubmissionHandler.AAsVoid(ok$type_r.state, arg1, arg2, ok$type_r.material, ok$type_r.color, ok$type_r.alpha * (arg3 ? 0.5 : 1.0), false);
         }
      }

      RenderProfiler.aAsVoid("GhostEcho", i);
   }

   private record Type_o(class_10017 state, double born, double lifetime) {
   }

   private record Type_r(class_10017 state, CosmeticSubmissionHandler.Type_n material, int color, double alpha, boolean bloom) {
   }
}
