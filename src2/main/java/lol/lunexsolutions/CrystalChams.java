package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.ColorSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_243;
import org.joml.Quaternionf;

public final class CrystalChams extends Module {
   private static CrystalChams N;
   private final ModeSetting M = this.addSetting(new ModeSetting("Model", "Crystal appearance", "Vanilla", "Vanilla", "Gem", "Orb", "Prism"));
   private final ModeSetting h = this.addSetting(new ModeSetting("Color mode", "Crystal palette", "Theme", "Theme", "Custom", "Rainbow", "Original"));
   private final ColorSetting T = this.addSetting(new ColorSetting("Color", "Custom crystal tint", -1459895));
   private final NumberSetting R = this.addSetting(new NumberSetting("Opacity", "Crystal opacity in percent", 100.0, 10.0, 100.0, 5.0));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Glow", "Full brightness and luminous core", true));
   private final BooleanSetting A = this.addSetting(new BooleanSetting("Rings", "Thin orbiting rings", true));
   private final NumberSetting c = this.addSetting(new NumberSetting("Size", "Visual scale in percent", 100.0, 20.0, 300.0, 5.0));
   private final NumberSetting n = this.addSetting(new NumberSetting("Spin rate", "Rotation speed in percent", 100.0, 0.0, 600.0, 10.0));
   private final NumberSetting Y = this.addSetting(new NumberSetting("Bounce", "Bob height in percent", 100.0, 0.0, 300.0, 10.0));
   private final ModeSetting P = this.addSetting(new ModeSetting("Base", "Base plate visibility", "Default", "Default", "Always", "Never"));
   private CrystalChams.Type_m W;

   public CrystalChams() {
      super("Crystal Chams", "Crystal colors, motion and Gem, Orb or Prism models", Category.RENDER, -1);
      N = this;
      this.T.visibleWhen(() -> this.h.pAsBoolean("Custom"));
      this.A.visibleWhen(() -> !this.M.pAsBoolean("Vanilla"));
   }

   public static CrystalChams hAsCrystalChams() {
      return N;
   }

   public List<Setting<?>> HAsList() {
      return List.of(this.M, this.c, this.A, this.P);
   }

   public List<Setting<?>> KAsList() {
      return List.of(this.h, this.T, this.R, this.G);
   }

   public List<Setting<?>> SAsList() {
      return List.of(this.n, this.Y);
   }

   public boolean yAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(536) == 1706591463 ? this.isRuntimeActive() && !this.M.pAsBoolean("Vanilla") : false;
   }

   public float SAsFloat() {
      return this.isRuntimeActive() ? this.c.getValue().floatValue() / 100.0F : 1.0F;
   }

   public float xAsFloat() {
      return this.isRuntimeActive() ? this.n.getValue().floatValue() / 100.0F : 1.0F;
   }

   public float kAsFloat() {
      return this.isRuntimeActive() ? this.Y.getValue().floatValue() / 100.0F : 1.0F;
   }

   public boolean VAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(537) == 71240932 ? this.isRuntimeActive() && this.G.getValue() : false;
   }

   public boolean JAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(538) == 423034084 ? this.R.getValue() < 100.0 : false;
   }

   public boolean AAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(539) == 351760862
         ? this.isRuntimeActive() && (!this.h.pAsBoolean("Original") || this.JAsBoolean() || this.G.getValue())
         : false;
   }

   public Boolean xAsBoolean2() {
      return this.isRuntimeActive() && !this.P.pAsBoolean("Default") ? this.P.pAsBoolean("Always") : null;
   }

   public int CAsInt(int arg1) {
      double d0 = mb.RAsDouble();
      String s = this.h.getValue();

      int i = switch (s) {
         case "Custom" -> this.T.getValue();
         case "Original" -> -1;
         case "Rainbow" -> bg.sAsInt((float)((d0 * 0.12 + arg1 * 0.13) % 1.0), 0.7F, 1.0F);
         default -> bg.xAsInt(bd.w, bd.Q, 0.5 + 0.5 * Math.sin(d0 + arg1 * 0.1));
      };
      return bg.XAsInt(i, this.R.getValue() / 100.0);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(540) != 2062201306) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("CrystalChams", "Native crystal appearance activated: {}", this.M.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.nAsVoid();
   }

   public void nAsVoid() {
      this.W = null;
   }

   public boolean YAsBoolean(Object arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(541) == 1848482419) {
         CrystalChams.Type_m crystalchams$type_m = this.W;
         return SharedRenderEffects.RAsBoolean() && this.yAsBoolean() && crystalchams$type_m != null && arg1 instanceof wj wj
            ? crystalchams$type_m.crystals.stream().anyMatch(var1x -> var1x.id == wj.lunexCrystalId())
            : false;
      } else {
         return false;
      }
   }

   public void hAsVoid(float arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(542) == 1581466101) {
         this.W = null;
         if (this.yAsBoolean() && this.isInGame()) {
            ArrayList arraylist = new ArrayList();

            for (class_1297 class_1297 : getMc().field_1687.method_18112()) {
               if (class_1297 instanceof class_1511 class_1511 && !(class_1297.method_5858(getMc().field_1724) > 9216.0)) {
                  if (arraylist.size() >= 128) {
                     break;
                  }

                  float f = class_1511.field_7034 + arg1;
                  double d0 = Math.sin(f * 0.2) / 2.0 + 0.5;
                  double d1 = (d0 * d0 + d0) * 0.4 * this.kAsFloat();
                  class_243 class_243 = class_1511.method_30950(arg1);
                  class_243 class_243x = class_243.method_1031(0.0, 1.2 + d1, 0.0);
                  int i = this.h.pAsBoolean("Original")
                     ? bg.XAsInt(-3707905, this.R.getValue() / 100.0)
                     : this.CAsInt((int)(class_243.field_1352 * 7.0 + class_243.field_1350 * 13.0));
                  arraylist.add(
                     new CrystalChams.Type_j(
                        class_1511.method_5628(),
                        class_243x,
                        class_243,
                        f,
                        Math.toRadians(f * 3.0F * this.xAsFloat()),
                        i,
                        this.xAsBoolean2() == null ? class_1511.method_6836() : this.xAsBoolean2()
                     )
                  );
               }
            }

            this.W = new CrystalChams.Type_m(this.M.getValue(), (double)this.SAsFloat(), this.A.getValue(), this.G.getValue(), List.copyOf(arraylist));
         }
      }
   }

   public boolean nAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(543) == 1894027076 ? this.W != null && this.W.glow && !this.W.crystals.isEmpty() : false;
   }

   public void TAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(544) == 721449988) {
         CrystalChams.Type_m crystalchams$type_m = this.W;
         if (crystalchams$type_m != null && (!arg2 || crystalchams$type_m.glow)) {
            for (CrystalChams.Type_j crystalchams$type_j : crystalchams$type_m.crystals) {
               int i;
               br br;
               label108: {
                  int j = crystalchams$type_j.tint;
                  i = bg.xAsInt(j, bg.XAsInt(-1, (j >>> 24) / 255.0), 0.35);
                  br = new br(arg1, crystalchams$type_j.center, new Quaternionf(), crystalchams$type_m.scale, arg2);
                  if (!arg2 && crystalchams$type_j.base) {
                     br brx = new br(arg1, crystalchams$type_j.foot, new Quaternionf(), 1.0, false);
                     brx.SAsVoid(0.0, 0.125, 0.0, 0.375, 0.125, 0.375, -14278098);
                     brx.KAsVoid(0.27, 0.012, new Quaternionf(), j);
                  }

                  String arg18 = crystalchams$type_m.model;
                  int k;
                  int l;
                  br brx;
                  switch (arg18) {
                     case "Gem":
                        br.rAsVoid(0.13, 0.24, 0.07, -crystalchams$type_j.angle * 1.7, i);
                        if (!arg2) {
                           br.rAsVoid(0.36, 0.6, 0.22, crystalchams$type_j.angle, bg.pAsInt(j, 0.85));
                        }
                        break label108;
                     case "Orb":
                        double d0 = 0.85 + 0.15 * Math.sin(crystalchams$type_j.age * 0.25);
                        br.LAsVoid(0.0, 0.0, 0.0, 0.15 * d0, 0.15 * d0, 0.15 * d0, i);
                        if (!arg2) {
                           br.LAsVoid(0.0, 0.0, 0.0, 0.42, 0.42, 0.42, bg.pAsInt(j, 0.7));
                           br.KAsVoid(0.48, 0.03, new Quaternionf().rotationY((float)crystalchams$type_j.angle).rotateX(0.35F), bg.xAsInt(j, -1459895, 0.4));
                        }
                        break label108;
                     default:
                        float f = (float)Math.sqrt(0.5);
                        Quaternionf quaternionf = new Quaternionf().rotationY((float)crystalchams$type_j.angle).rotateAxis(1.0471976F, f, 0.0F, f);
                        Quaternionf quaternionf1 = new Quaternionf(quaternionf)
                           .mul(new Quaternionf().setAngleAxis(1.0471976F, f, 0.0F, f).rotateY((float)crystalchams$type_j.angle * 1.4F));
                        br brxx = new br(arg1, crystalchams$type_j.center, quaternionf1, crystalchams$type_m.scale, arg2);
                        brxx.SAsVoid(0.0, 0.0, 0.0, 0.126, 0.126, 0.126, i);
                        if (arg2) {
                           break label108;
                        }

                        brxx.SAsVoid(0.0, 0.0, 0.0, 0.225, 0.225, 0.225, bg.pAsInt(j, 0.55));
                        brx = new br(arg1, crystalchams$type_j.center, quaternionf, crystalchams$type_m.scale, false);
                        brx.SAsVoid(0.0, 0.0, 0.0, 0.3, 0.3, 0.3, bg.pAsInt(j, 0.5));
                        k = bg.xAsInt(j, -1459895, 0.55);
                        l = 0;
                  }

                  while (l < 3) {
                     for (int j1 = -1; j1 <= 1; j1 += 2) {
                        for (int k1 = -1; k1 <= 1; k1 += 2) {
                           double[] adouble = new double[3];
                           double[] adouble1 = new double[]{0.022, 0.022, 0.022};
                           adouble[(l + 1) % 3] = j1 * 0.3;
                           adouble[(l + 2) % 3] = k1 * 0.3;
                           adouble1[l] = 0.322;
                           brx.SAsVoid(adouble[0], adouble[1], adouble[2], adouble1[0], adouble1[1], adouble1[2], k);
                        }
                     }

                     l++;
                  }
               }

               if (crystalchams$type_m.rings) {
                  for (int i1 = 0; i1 < 2; i1++) {
                     br.KAsVoid(
                        0.62 + i1 * 0.1,
                        0.008,
                        new Quaternionf().rotationY((float)(crystalchams$type_j.angle * (i1 == 0 ? 1.6 : -1.2) + i1)).rotateX(0.5F + i1 * 0.6F),
                        bg.pAsInt(i, 0.9)
                     );
                  }
               }
            }
         }
      }
   }

   private record Type_j(int id, class_243 center, class_243 foot, float age, double angle, int tint, boolean base) {
   }

   private record Type_m(String model, double scale, boolean rings, boolean glow, List<CrystalChams.Type_j> crystals) {
   }
}
