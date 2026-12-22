package lol.lunexsolutions;

import net.minecraft.class_243;

public final class ParticleEmitterConfig {
   public ParticleEmitterConfig.Type_s E = ParticleEmitterConfig.Type_s.NONE;
   public double h = 0.0 / 0.0;
   public class_243 y = new class_243(0.0, 1.0, 0.0);
   public ParticleEmitterConfig.Type_i H = ParticleEmitterConfig.Type_i.ParticleEmitterConfig;
   public ParticleEmitterConfig.Type_o B = ParticleEmitterConfig.Type_o.POINT;
   public ParticleEmitterEngine.Type_a q = ParticleEmitterEngine.Type_a.Glow;
   public ParticleEmitterConfig.Type_g j = ParticleEmitterConfig.Type_g.ADDITIVE;
   public RDoubleOps.Type_r t = RDoubleOps.Type_r.SMOOTH;
   public RDoubleOps.Type_z o = RDoubleOps.Type_z.POP;
   public int M = 8;
   public int I = -1;
   public int A = -1;
   public int K;
   public double x = 0.3;
   public double v = 0.65;
   public double g = 0.04;
   public double R = 0.1;
   public double z = 1.0;
   public double s = 1.0;
   public double c = 1.0;
   public double w = 0.7;
   public double Q = 1.0;
   public double b = 0.3;
   public double a = 0.4;
   public double D = 1.2;
   public double f;
   public double L = 0.2;
   public double J;
   public double V = 3.0;
   public double Z;
   public double e;
   public double P;
   public double p = 1.0;
   public double n = 0.035;
   public double N;
   public double C;
   public double r;
   public double S = 5.0;
   public int O = 2048;
   public double d = 0.0 / 0.0;
   public boolean G;
   public boolean Y;
   public double l = 1.0;
   public double T = 0.0 / 0.0;
   public boolean i = true;

   public static enum Type_g {
      ALPHA,
      ADDITIVE,
      PREMULTIPLIED_ALPHA;
   }

   public static enum Type_i {
      ParticleEmitterConfig("effects.png"),
      HITFX("hitfx.png"),
      BLOOM("bloom.png");

      public final String k;

      private Type_i(String arg3) {
         this.k = arg3;
      }
   }

   public static enum Type_o {
      POINT,
      BOX,
      SPHERE,
      CYLINDER,
      RING;
   }

   public static enum Type_s {
      NONE,
      BOUNCE,
      SETTLE;
   }
}
