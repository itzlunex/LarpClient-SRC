package lol.lunexsolutions;

public final class WatchInspectAnimation {
   public static final double u = 0.14;
   private static final WatchInspectAnimation.Type_g d = new WatchInspectAnimation.Type_g(0.0F, 0.0F);
   private float p;
   private float Y;
   private float k;
   private double B = 0.0 / 0.0;

   public void RenderKStage() {
      this.p = this.Y = this.k = 0.0F;
      this.B = 0.0 / 0.0;
   }

   public WatchInspectAnimation.Type_g sAsQt_Type_g(GenericBjState.Type_i arg1, double arg2) {
      if (arg1.J == 2) {
         this.B = 0.0 / 0.0;
         this.p = arg1.L;
         this.Y = m_.eAsFloat(this.p);
         return new WatchInspectAnimation.Type_g(this.p, this.Y);
      } else {
         if (arg1.q && this.Y > 0.0F) {
            this.B = arg2;
            this.k = this.Y;
            ClientLog.XVoidOps("SwordModels", "Watch inspect interrupted AtEStateHelper phase {}, releasing over {}s", String.format("%.2f", this.p), 0.14);
         }

         this.Y = 0.0F;
         if (Double.isFinite(this.B) && Double.isFinite(arg2)) {
            float f = (float)Math.clamp((arg2 - this.B) / 0.14, 0.0, 1.0);
            if (!(f >= 1.0F) && !(arg2 < this.B)) {
               float f1 = 1.0F - f * f * (3.0F - 2.0F * f);
               return new WatchInspectAnimation.Type_g(this.p, this.k * f1);
            } else {
               this.B = 0.0 / 0.0;
               return d;
            }
         } else {
            return d;
         }
      }
   }

   public record Type_g(float phase, float weight) {
   }
}
