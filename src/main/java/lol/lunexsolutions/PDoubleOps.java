package lol.lunexsolutions;

public final class PDoubleOps {
   public int X = 32;
   public double V = 4.0;
   public double i = 14.0;
   public double d = -2.0;
   public double r = 7.0;
   public double D = 1.8;
   public double C = 1.0;
   public double P = 0.3;
   public double G = 5.0;
   public double u = 0.1;
   public double B = 1.0;
   public double j = 3.0;
   public double l = 1.2;
   public double J = 1.2;
   public double k = 24.0;
   public double I = 18.0;
   public double b = 28.0;
   public double Y = 0.9;
   public double A = 0.35;
   public boolean N = true;
   public boolean h = false;
   public boolean H = true;
   public int x = -2109441;
   public int O = -7873035;
   public PDoubleOps.Type_n z = PDoubleOps.Type_n.WORLD;
   public PDoubleOps.Type_m E = PDoubleOps.Type_m.BILLBOARD;
   public PDoubleOps.Type_k c = PDoubleOps.Type_k.UNIFORM;
   public PDoubleOps.Type_q p = PDoubleOps.Type_q.CALM;
   public PDoubleOps.Type_f a = PDoubleOps.Type_f.NORMAL;
   public PDoubleOps.Type_l M = PDoubleOps.Type_l.GRADIENT;

   public double PDoubleOps() {
      return Math.min(this.V, this.i);
   }

   public double aAsDouble() {
      return Math.max(this.V, this.i);
   }

   public double DoubleFormatter() {
      return Math.min(this.d, this.r);
   }

   public double IAsDouble() {
      return Math.max(this.d, this.r);
   }

   public static enum Type_f {
      NORMAL,
      THROUGH_WALLS,
      SOFT_OCCLUSION;
   }

   public static enum Type_k {
      UNIFORM,
      MOVEMENT_DIRECTION,
      LOOK_DIRECTION;
   }

   public static enum Type_l {
      STATIC,
      GRADIENT,
      RAINBOW;
   }

   public static enum Type_m {
      BILLBOARD,
      FIXED,
      Y_AXIS_BILLBOARD;
   }

   public static enum Type_n {
      WORLD,
      PLAYER;
   }

   public static enum Type_q {
      CALM,
      FLOATING,
      DREAMY,
      CHAOTIC,
      STATIC;
   }
}
