package lol.lunexsolutions;

public final class EmptyActionMarker {
   public EmptyActionMarker.Type_l i = EmptyActionMarker.Type_l.RECYCLE;
   public String V = "";
   public double M;
   public double A;
   public double N;
   public double E;
   public double j;
   public double Q;
   public double h;
   public double Y;
   public double L;
   public double D;
   public double q;
   public double l;
   public double m;
   public double F = 1.0;
   public double e;
   public double I;
   public double B;
   public double f;
   public double U;
   public double x;
   public int o;
   public boolean T;

   public void EmptyActionMarker() {
      if (this.i == EmptyActionMarker.Type_l.SPAWNING || this.i == EmptyActionMarker.Type_l.ACTIVE) {
         this.e = this.m;
         this.l = 0.0;
         this.i = EmptyActionMarker.Type_l.DESPAWNING;
      }
   }

   public static enum Type_l {
      SPAWNING,
      ACTIVE,
      DESPAWNING,
      RECYCLE;
   }
}
