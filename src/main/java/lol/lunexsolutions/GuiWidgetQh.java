package lol.lunexsolutions;

import java.util.function.Consumer;
import net.minecraft.class_332;

public final class GuiWidgetQh extends GuiWidget {
   public final String i;
   public final String u;
   private final Runnable C;
   private final W2 v = new W2(0.0);
   private final W2 Z = new W2(0.0);
   private final W2 m = new W2(0.0);
   private final W2 I = new W2(0.0);
   private Aq.Type_x a = new Aq.Type_x(1.0, 0.0);
   public boolean z;
   public double e;
   public Consumer<class_332> b;
   public boolean P;
   public boolean J;
   public double c = 1.0;
   private long t;

   public GuiWidgetQh(String arg1, String arg2, Runnable arg3) {
      this.i = arg1;
      this.u = arg2;
      this.C = arg3;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (this.Y) {
         boolean flag = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z;
         double d0 = flag
            ? this.v.bAsDouble(this.contains(arg2, arg3) || this.y && this.Q ? 1.0 : 0.0, 140)
            : (this.contains(arg2, arg3) || this.y && this.Q ? 1.0 : 0.0);
         double PDoubleOps = flag ? this.Z.bAsDouble(System.nanoTime() < this.t ? 1.0 : 0.0, 90) : 0.0;
         double d2 = flag ? this.m.bAsDouble(this.P ? 1.0 : 0.0, 220) : (this.P ? 1.0 : 0.0);
         this.a = AnimationStateTracker.vAsAq_Type_x(d0, PDoubleOps, this.e, flag, this.z);
         int i = this.J ? -24915 : AutoCloseableResource.u;
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate(this.k + this.V / 2.0F, (float)(this.x + this.F / 2.0 + this.a.offsetY()));
            arg1.method_51448().scale((float)this.a.scale(), (float)this.a.scale());
            arg1.method_51448().translate(-this.k - this.V / 2.0F, -this.x - this.F / 2.0F);
            GuiDrawing.EmptyActionMarker(
               arg1,
               this.k,
               this.x,
               this.V,
               this.F,
               5,
               Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(-987684056, Obf_fb0f88b2.Obf_fb0f88b2(this.J ? -24915 : AutoCloseableResource.w, 0.45), Math.max(d2 * 0.55, d0 * 0.6 + PDoubleOps * 0.2)), this.c)
            );
            if (this.y && this.Q) {
               GuiDrawing.vAsVoid(arg1, this.k, this.x, this.V, this.F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, this.c));
            }

            if (this.b != null) {
               this.b.accept(arg1);
            } else if (!this.u.isEmpty()) {
               GuiIcons.aAsVoid(
                  arg1, GuiIcons.PAsIdentifier(this.u), this.k + (this.V - 14) / 2, this.x + (this.F - 14) / 2, 14, Obf_fb0f88b2.pAsInt(this.B ? i : AutoCloseableResource.W, this.c)
               );
            } else {
               TextDrawing.uAsVoid(
                  arg1, TextDrawing.LAsString(this.i, this.V - 12), this.k + this.V / 2, this.x + (this.F - 9) / 2, Obf_fb0f88b2.pAsInt(this.B ? i : AutoCloseableResource.W, this.c)
               );
            }
         } finally {
            arg1.method_51448().popMatrix();
         }
      }
   }

   @Override
   public boolean contains(double arg1, double arg3) {
      return super.contains(this.a.localX(arg1, this.k + this.V / 2.0), this.a.localY(arg3, this.x + this.F / 2.0));
   }

   public void QuaternionDoubleMath(class_332 arg1, int arg2, int arg3, int arg4, int arg5) {
      if (this.Y) {
         boolean flag = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z;
         int i = this.contains(arg2, arg3) || this.y && this.Q ? 1 : 0;
         double d0 = flag ? this.I.bAsDouble(i != 0 ? 1.0 : 0.0, i != 0 ? 160 : 100) : (i != 0 ? 1.0 : 0.0);
         if (!(d0 < 0.01)) {
            String s = TextDrawing.LAsString(this.i, arg4 - 20);
            int j = TextDrawing.nAsInt(s) + 14;
            int k = Math.clamp((long)(this.k + this.V / 2 - j / 2), 4, Math.max(4, arg4 - j - 4));
            int l = Math.clamp((long)(this.x - 23 + (int)Math.round(this.a.offsetY() + (1.0 - d0) * 4.0)), 4, Math.max(4, arg5 - 24));
            GuiDrawing.EmptyActionMarker(arg1, k, l, j, 19, 4, Obf_fb0f88b2.pAsInt(-283567328, d0));
            TextDrawing.EmptyActionMarker(arg1, s, k + 7, l + 5, Obf_fb0f88b2.pAsInt(AutoCloseableResource.u, d0));
         }
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (this.contains(arg1, arg3) && arg5 == 0) {
         this.t = System.nanoTime() + 90000000L;
         this.C.run();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (!this.Y || !this.B || !this.y || arg1 != 257 && arg1 != 32) {
         return false;
      } else {
         this.t = System.nanoTime() + 90000000L;
         this.C.run();
         return true;
      }
   }
}
