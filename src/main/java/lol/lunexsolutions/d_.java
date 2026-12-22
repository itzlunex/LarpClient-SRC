package lol.lunexsolutions;

public final class d_ {
   private double t;
   private double F;
   private double b;
   private double q;
   private int p;

   public void oAsVoid(double arg1, double arg3) {
      this.t = this.b = arg1;
      this.F = this.q = arg3;
      this.p = 0;
   }

   public Obf_e9a65e8b.Type_d LAsD7_Type_d(double arg1, double arg3, boolean arg5, double arg6) {
      if (arg5) {
         if (this.p == 0 && Math.max(Math.abs(arg1 - this.b), Math.abs(arg3 - this.q)) > 2.0) {
            this.p = Math.abs(arg1 - this.b) >= Math.abs(arg3 - this.q) ? 1 : 2;
         }

         if (this.p == 1) {
            arg3 = this.q;
         }

         if (this.p == 2) {
            arg1 = this.b;
         }
      } else {
         this.p = 0;
      }

      double d0 = 1.0 - Math.pow(0.85, Math.clamp(arg6, 0.0, 0.25) * 60.0);
      this.t = this.t + (arg1 - this.t) * d0;
      this.F = this.F + (arg3 - this.F) * d0;
      if (Math.abs(arg1 - this.t) < 0.25) {
         this.t = arg1;
      }

      if (Math.abs(arg3 - this.F) < 0.25) {
         this.F = arg3;
      }

      return new Obf_e9a65e8b.Type_d((int)Math.round(this.t), (int)Math.round(this.F), -1, -1);
   }

   public static double YAsDouble(Obf_e9a65e8b.Type_q arg0, double arg1, double arg3) {
      double d0 = (arg1 - arg0.mouseX()) / Math.max(20.0, arg0.bounds().width() / arg0.initialScale());
      double PDoubleOps = (arg3 - arg0.mouseY()) / Math.max(20.0, arg0.bounds().height() / arg0.initialScale());
      return Math.clamp(Math.round((arg0.initialScale() + (Math.abs(d0) > Math.abs(PDoubleOps) ? d0 : PDoubleOps)) / 0.02) * 0.02, 0.5, 2.5);
   }
}
