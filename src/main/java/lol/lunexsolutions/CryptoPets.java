package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Quaternionf;

public final class CryptoPets extends Module {
   public static final int a = 12;
   private static CryptoPets Z;
   private final Map<BitcoinPetMesh.Type_w, BooleanSetting> I = new LinkedHashMap<>();
   private final NumberSetting D = this.addSetting(new NumberSetting("Count", "How many coins circle you", 4.0, 1.0, 12.0, 1.0));
   private final NumberSetting b = this.addSetting(new NumberSetting("Size", "Coin size", 1.3, 0.5, 2.5, 0.05));
   private final NumberSetting S = this.addSetting(new NumberSetting("Radius", "Distance from you in blocks", 1.2, 0.6, 3.0, 0.05));
   private final NumberSetting o = this.addSetting(new NumberSetting("Orbit speed", "How fast the ring turns", 1.0, 0.0, 3.0, 0.05));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Sparkle trail", "Sparks follow each coin", true));
   private final BooleanSetting X = this.addSetting(new BooleanSetting("In first person", "Show the coins in first person", true));
   private Object L;
   private Object B;
   private final double[] l = new double[12];
   private final double[] J = new double[12];
   private double U;
   private double p = 1.0;
   private double n;
   private double w;
   private double s;
   private boolean r;
   private boolean A;
   private final ArrayDeque<CryptoPets.Type_b> i = new ArrayDeque<>();
   private final Random h = new Random(1129470288L);
   private CryptoPets.Type_f m;

   public CryptoPets() {
      super("Crypto Pets", "Spinning crypto coins that circle you", Category.RENDER, -1);
      Z = this;

      for (BitcoinPetMesh.Type_w bitcoinpetmesh$type_w : BitcoinPetMesh.h) {
         this.I
            .put(
               bitcoinpetmesh$type_w,
               this.addSetting(new BooleanSetting(bitcoinpetmesh$type_w.style(), "Include " + bitcoinpetmesh$type_w.style() + " coins", true))
            );
      }
   }

   public static CryptoPets IAsCryptoPets() {
      return Z;
   }

   public List<Setting<?>> mAsList() {
      return List.copyOf(this.I.values());
   }

   public List<Setting<?>> DAsList() {
      return List.of(this.D, this.b, this.S, this.o, this.G, this.X);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(552) != 791227603) {
         throw new AuthorizationChangedException();
      } else {
         this.sAsVoid();
         ClientLog.XAsVoid("Pets", "Crypto Pets activated: {} coins", this.D.getValue().intValue());
      }
   }

   @Override
   public void onDisable() {
      this.sAsVoid();
   }

   public void sAsVoid() {
      this.m = null;
      this.L = this.B = null;
      this.i.clear();
      this.s = 0.0;
      this.n = this.U = 0.0;
      this.p = 1.0;
      this.r = this.A = false;
      Arrays.fill(this.l, 0.0);
      Arrays.fill(this.J, 0.0);
      this.w = mb.RAsDouble();
      this.h.setSeed(1129470288L);
   }

   private List<BitcoinPetMesh.Type_w> zAsList() {
      ArrayList arraylist = new ArrayList();
      this.I.forEach((var1xx, arg2) -> {
         if (arg2.getValue()) {
            arraylist.add(var1xx);
         }
      });
      return arraylist;
   }

   public void WAsVoid(float arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(553) == 1240362532) {
         this.m = null;
         if (this.isRuntimeActive() && this.isInGame()) {
            class_310 class_310 = getMc();
            if (this.L != class_310.field_1687 || this.B != class_310.field_1724) {
               this.sAsVoid();
               this.L = class_310.field_1687;
               this.B = class_310.field_1724;
            }

            double d0 = Math.clamp(mb.RAsDouble() - this.w, 0.0, 0.1);
            this.w = mb.RAsDouble();
            this.n += d0;
            List list = this.zAsList();
            int i = list.isEmpty() ? 0 : this.D.getValue().intValue();
            double d1 = this.A ? 1.0 - Math.exp(-6.0 * d0) : 1.0;

            for (int j = 0; j < 12; j++) {
               if (j < i) {
                  this.l[j] = this.l[j] + (6.283185307179586 * j / i - this.l[j]) * d1;
               }

               this.J[j] = this.J[j] + ((j < i ? 1 : 0) - this.J[j]) * d1;
            }

            this.A = true;
            this.U = (this.U + d0 * this.o.getValue() * 0.9) % 6.283185307179586;
            if (class_310.field_1724.field_6252 && !this.r) {
               this.p = 0.0;
            }

            this.r = class_310.field_1724.field_6252;
            this.p = Math.min(1.0, this.p + d0 / 0.65);
            this.i.removeIf(var1x -> this.n - var1x.birth > var1x.lifetime);
            if (!this.G.getValue()) {
               this.i.clear();
               this.s = 0.0;
            }

            int l = class_310.field_1690.method_31044().method_31034() && !this.X.getValue() ? 0 : 1;
            if (l != 0 && !list.isEmpty()) {
               BitcoinPetMesh.hAsVoid();
               class_243 class_243 = class_310.field_1724.method_5836(arg1);
               double d2 = this.p < 1.0 ? (1.0 - Math.pow(1.0 - this.p, 3.0)) * 3.141592653589793 * 2.0 : 0.0;
               ArrayList arraylist = new ArrayList();

               for (int k = 0; k < 12; k++) {
                  if (!(this.J[k] < 0.01)) {
                     BitcoinPetMesh.Type_w bitcoinpetmesh$type_w = (BitcoinPetMesh.Type_w)list.get(k % list.size());
                     double d3 = VAsDouble(bitcoinpetmesh$type_w, this.b.getValue()) * this.J[k];
                     double d4 = this.U + this.l[k];
                     class_243 class_243x = class_243.method_1031(
                        Math.cos(d4) * this.S.getValue(), -0.35 + Math.sin(this.n * 2.1 + k * 1.7) * 0.06, Math.sin(d4) * this.S.getValue()
                     );
                     class_3965 class_3965 = class_310.field_1687
                        .method_17742(new class_3959(class_243, class_243x, class_3960.field_17558, class_242.field_1348, class_310.field_1724));
                     if (class_3965.method_17783() == class_240.field_1332) {
                        class_243x = class_3965.method_17784().method_1020(class_243x.method_1020(class_243).method_1029().method_1021(0.3 * d3));
                     }

                     class_3965 class_3965x = class_310.field_1687
                        .method_17742(
                           new class_3959(
                              class_243x, class_243x.method_1031(0.0, -4.5, 0.0), class_3960.field_17558, class_242.field_1347, class_310.field_1724
                           )
                        );
                     class_243 class_243xx = class_3965x.method_17783() == class_240.field_1332
                        ? class_3965x.method_17784().method_1031(0.0, 0.012, 0.0)
                        : null;
                     double d5 = class_243xx == null
                        ? 0.0
                        : Math.pow(Math.max(0.0, 1.0 - (class_243x.field_1351 - class_243xx.field_1351) / 4.5), 2.0) * 0.4 * this.J[k];
                     Quaternionf quaternionf = new Quaternionf().rotationY((float)((this.n * 1.6 + k * 0.9 + d2) % 6.283185307179586));
                     arraylist.add(new CryptoPets.Type_e(bitcoinpetmesh$type_w, class_243x, quaternionf, d3, class_243xx, d5));
                     if (this.G.getValue() && d0 > 0.0 && this.h.nextDouble() < d0 * 15.0) {
                        class_243 class_243xxx = class_243x.method_1031(
                           this.h.nextGaussian() * 0.06 * d3, this.h.nextGaussian() * 0.06 * d3, this.h.nextGaussian() * 0.06 * d3
                        );
                        this.i
                           .addLast(
                              new CryptoPets.Type_b(
                                 class_243xxx, this.n, 0.8 + this.h.nextDouble() * 0.8, 0.8 + this.h.nextDouble() * 0.8, bitcoinpetmesh$type_w.spark()
                              )
                           );

                        while (this.i.size() > 96) {
                           this.i.removeFirst();
                        }
                     }
                  }
               }

               this.m = new CryptoPets.Type_f(List.copyOf(arraylist), this.n, this.G.getValue() ? 0.5 : 0.0, List.copyOf(this.i));
            }
         }
      }
   }

   public static double VAsDouble(BitcoinPetMesh.Type_w arg0, double arg1) {
      return arg1 * arg0.scale();
   }

   public boolean tAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(554) == 1684319491
         ? this.m != null && this.m.glowStrength > 0.0 && !this.m.coins.isEmpty()
         : false;
   }

   public void rAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(555) == 295418970) {
         CryptoPets.Type_f cryptopets$type_f = this.m;
         if (cryptopets$type_f != null && (!arg2 || !(cryptopets$type_f.glowStrength <= 0.0))) {
            for (CryptoPets.Type_e cryptopets$type_e : cryptopets$type_f.coins) {
               if (!arg2) {
                  if (cryptopets$type_e.shadow != null) {
                     arg1.oAsVoid(
                        cryptopets$type_e.shadow,
                        0.18 * cryptopets$type_e.scale,
                        0.16 * cryptopets$type_e.scale,
                        bg.XAsInt(-16777216, cryptopets$type_e.shadowAlpha)
                     );
                  }

                  BitcoinPetMesh.uAsVoid(arg1, cryptopets$type_e.kind, cryptopets$type_e.center, cryptopets$type_e.rotation, (float)cryptopets$type_e.scale);
               }
            }

            for (CryptoPets.Type_b cryptopets$type_b : cryptopets$type_f.sparks) {
               double d0 = Math.clamp(1.0 - (cryptopets$type_f.time - cryptopets$type_b.birth) / cryptopets$type_b.lifetime, 0.0, 1.0);
               arg1.BAsVoid(
                  cryptopets$type_b.point.field_1352,
                  cryptopets$type_b.point.field_1351 + 0.08 * (1.0 - d0),
                  cryptopets$type_b.point.field_1350,
                  0.035 * this.b.getValue() * d0 * cryptopets$type_b.scale,
                  cryptopets$type_f.time,
                  bg.XAsInt(cryptopets$type_b.color, d0 * d0 * cryptopets$type_f.glowStrength)
               );
            }
         }
      }
   }

   private record Type_b(class_243 point, double birth, double lifetime, double scale, int color) {
   }

   public record Type_e(BitcoinPetMesh.Type_w kind, class_243 center, Quaternionf rotation, double scale, class_243 shadow, double shadowAlpha) {
   }

   public record Type_f(List<CryptoPets.Type_e> coins, double time, double glowStrength, List<CryptoPets.Type_b> sparks) {
   }
}
