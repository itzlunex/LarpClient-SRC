package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.GlyphAtlas;
import lol.lunexsolutions.ay;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.mb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1684;
import net.minecraft.class_243;
import net.minecraft.class_4587;

public final class PearlParticles extends Module {
   private static PearlParticles u;
   private final ColorSetting Q = this.addSetting(new ColorSetting("Color", "Particle tint", -8866817));
   private final NumberSetting Z = this.xAsNumberSetting("Spawn Rate", "Particles per pearl each tick", 10.0, 1.0, 10.0, 1.0);
   private final NumberSetting V = this.xAsNumberSetting("Size", "Billboard width in blocks", 0.3, 0.05, 0.5, 0.01);
   private final NumberSetting K = this.xAsNumberSetting("Lifetime", "Seconds", 0.5, 0.5, 3.0, 0.1);
   private final NumberSetting P = this.xAsNumberSetting("Spread", "Initial velocity spread", 0.2, 0.01, 0.2, 0.01);
   private final NumberSetting b = this.xAsNumberSetting("Gravity", "Downward acceleration per tick", 0.008, 0.0, 0.03, 0.001);
   private final NumberSetting I = this.xAsNumberSetting("Fade Speed", "Opacity fade exponent", 2.0, 0.3, 2.0, 0.1);
   private final BooleanSetting i = this.addSetting(new BooleanSetting("Color Animation", "Animate the theme gradient", false));
   private final HashMap<Integer, class_1684> M = new HashMap<>();
   private final ArrayList<PearlParticles.Type_y> F = new ArrayList<>();
   private final Random N = new Random();
   private Object J;
   private Object x;
   private class_243 a;
   private int o;

   public PearlParticles() {
      super("Pearl Particles", "Add glowing trails to ender pearls", Category.VISUALS, -1);
      u = this;
      this.Q.visibleWhen(() -> !this.i.getValue());
   }

   public List<Setting<?>> lAsList() {
      return List.of(this.Z, this.V, this.K);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.i, this.Q);
   }

   public List<Setting<?>> vAsList() {
      return List.of(this.P, this.b, this.I);
   }

   private NumberSetting xAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public static PearlParticles iAsPearlParticles() {
      return u;
   }

   public void XAsVoid() {
      this.M.clear();
      this.F.clear();
      this.J = this.x = null;
      this.a = null;
      this.o = 0;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(265) != 1772624151) {
         throw new AuthorizationChangedException();
      } else {
         this.XAsVoid();
         ClientLog.GAsVoid("PearlParticles", "Enabled; max 32 observed pearls, 4096 particles; source bloom sprite");
      }
   }

   @Override
   public void onDisable() {
      this.XAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(266) == 633274640) {
         if (this.isRuntimeActive() && this.isInGame()) {
            class_243 class_243 = this.getPlayer().method_73189();
            double d0;
            if (this.J != getMc().field_1687
               || this.x != this.getPlayer()
               || this.a != null
                  && RecoveredRuntimeOperations.m4((d0 = class_243.method_1025(this.a) - 256.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 799574656) == 0) {
               this.XAsVoid();
            }

            this.J = getMc().field_1687;
            this.x = this.getPlayer();
            this.a = class_243;
            double d1 = mb.dAsDouble();
            this.M.entrySet().removeIf(arg0 -> getMc().field_1687.method_8469(arg0.getKey()) != arg0.getValue() || arg0.getValue().method_31481());
            HashSet hashset = new HashSet();
            int i = 0;

            for (class_1297 class_1297 : getMc().field_1687.method_18112()) {
               if (class_1297 instanceof class_1684 class_1684 && !class_1684.method_31481() && !(class_1684.method_5858(this.getPlayer()) > 16384.0)) {
                  if (++i > 32) {
                     break;
                  }

                  hashset.add(class_1684.method_5628());
                  if (this.M.get(class_1684.method_5628()) == class_1684) {
                     double d2 = this.P.getValue();

                     for (int j = 0; j < this.Z.getValue().intValue() && this.F.size() < 4096; j++) {
                        this.F
                           .add(
                              new PearlParticles.Type_y(
                                 class_1684.method_73189(),
                                 new class_243(
                                    (this.N.nextDouble() * 2.0 - 1.0) * d2,
                                    (this.N.nextDouble() * 2.0 - 1.0) * d2 * 0.25,
                                    (this.N.nextDouble() * 2.0 - 1.0) * d2
                                 ),
                                 this.b.getValue(),
                                 d1,
                                 this.o++
                              )
                           );
                     }
                  }

                  if (this.M.size() < 32 || this.M.containsKey(class_1684.method_5628())) {
                     this.M.put(class_1684.method_5628(), class_1684);
                  }
               }
            }

            this.M.keySet().retainAll(hashset);
            this.F.removeIf(arg3 -> arg3.hAsBoolean(d1, this.K.getValue()));
         } else {
            this.XAsVoid();
         }
      }
   }

   public boolean LAsBoolean(double arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(267) == 872692513) {
         if (this.isRuntimeActive() && this.isInGame() && this.J == getMc().field_1687) {
            for (PearlParticles.Type_y pearlparticles$type_y : this.F) {
               double d0 = this.hAsDouble(pearlparticles$type_y, arg1);
               if (d0 >= 0.001 && bg.pAsInt(this.iAsInt(pearlparticles$type_y, arg1), d0) >>> 24 != 0) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private double hAsDouble(PearlParticles.Type_y arg1, double arg2) {
      double d0 = Math.clamp((arg2 - arg1.G) / this.K.getValue(), 0.0, 1.0);
      return Math.pow(1.0 - d0, this.I.getValue());
   }

   private int iAsInt(PearlParticles.Type_y arg1, double arg2) {
      return this.i.getValue() ? bg.xAsInt(bd.w, bd.Q, 0.5 + 0.5 * Math.sin(arg2 * 2.0 + arg1.O * 0.04)) : this.Q.getValue();
   }

   public void aAsVoid(class_4587 arg1, EffectDrawBuffers arg2, class_12075 arg3, double arg4, boolean arg6) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(268) == 208449963 && this.isRuntimeActive() && this.J == getMc().field_1687) {
         GlyphAtlas glyphatlas = new GlyphAtlas(arg1, arg2, arg3);

         for (PearlParticles.Type_y pearlparticles$type_y : this.F) {
            double d0 = this.hAsDouble(pearlparticles$type_y, arg4);
            if (!(d0 < 0.001)) {
               class_243 class_243 = pearlparticles$type_y.D.method_35590(pearlparticles$type_y.P, mb.LAsFloat());
               int i = this.iAsInt(pearlparticles$type_y, arg4);
               double d1 = Math.clamp((arg4 - pearlparticles$type_y.G) / this.K.getValue(), 0.0, 1.0);
               i = bg.xAsInt(i, i & 0xFF000000 | 16777215, 0.22 * Math.pow(1.0 - d1, 4.0));
               glyphatlas.aAsVoid(class_243, xAsDouble(this.V.getValue(), d1, pearlparticles$type_y.O), bg.pAsInt(i, d0));
            }
         }
      }
   }

   public static double xAsDouble(double arg0, double arg2, int arg4) {
      int i = arg4 * -1640531527;
      i ^= i >>> 16;
      double d0 = 0.74 + 0.26 * (i >>> 8 & 65535) / 65535.0;
      return arg0 * d0 * (1.0 - 0.55 * ay.RAsDouble(arg2));
   }

   private static final class Type_y {
      class_243 P;
      class_243 D;
      class_243 v;
      final double N;
      final double G;
      final int O;

      Type_y(class_243 arg1, class_243 arg2, double arg3, double arg5, int arg7) {
         this.P = this.D = arg1;
         this.v = arg2;
         this.N = arg3;
         this.G = arg5;
         this.O = arg7;
      }

      boolean hAsBoolean(double arg1, double arg3) {
         this.D = this.P;
         this.P = this.P.method_1019(this.v);
         this.v = this.v.method_1031(0.0, -this.N, 0.0).method_1021(0.96);
         return arg1 - this.G >= arg3;
      }
   }
}
