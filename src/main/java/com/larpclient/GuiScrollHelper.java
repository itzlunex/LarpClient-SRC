package com.larpclient;

public final class GuiScrollHelper {
   private static final double B = 0.5;
   private Object t;
   private KnifeType q;
   private GuiScrollHelper.Type_m J = GuiScrollHelper.Type_m.IDLE;
   private double z;
   private double L = 0.0 / 0.0;
   private double H;
   private final GuiScrollHelper.Type_i p = new GuiScrollHelper.Type_i();

   public GuiScrollHelper.Type_m DAsBj_Type_m() {
      return this.J;
   }

   public void QAsVoid() {
      this.t = null;
      this.q = null;
      this.L = 0.0 / 0.0;
      this.J = GuiScrollHelper.Type_m.IDLE;
   }

   public void sAsVoid() {
      if (this.t != null) {
         this.J = GuiScrollHelper.Type_m.ATTACK;
      }
   }

   public boolean oAsBoolean(double arg1, double arg3) {
      if (this.t != null && this.J == GuiScrollHelper.Type_m.IDLE) {
         this.J = GuiScrollHelper.Type_m.INSPECT;
         this.z = arg1;
         this.H = this.q.I / (this.q.r * Math.clamp(Double.isFinite(arg3) ? arg3 : 2.0, 0.5, 2.0));
         return true;
      } else {
         return false;
      }
   }

   public GuiScrollHelper.Type_i CAsBj_Type_i(Object arg1, KnifeType arg2, double arg3, float arg5, boolean arg6) {
      int i = this.p.J == 2 ? 1 : 0;
      this.p.iAsVoid();
      if (arg1 == null) {
         this.QAsVoid();
         return this.p;
      } else {
         if (!Double.isFinite(arg3)) {
            arg3 = 0.0;
         }

         if (arg1 != this.t || arg2 != this.q) {
            i = 0;
            this.t = arg1;
            this.q = arg2;
            this.J = GuiScrollHelper.Type_m.EQUIP;
            this.z = arg3;
         } else if (Double.isFinite(this.L) && (arg3 < this.L || arg3 - this.L > 0.500001)) {
            i = 0;
            this.J = GuiScrollHelper.Type_m.IDLE;
         }

         this.L = arg3;
         arg5 = Float.isFinite(arg5) ? Math.clamp(arg5, 0.0F, 1.0F) : 0.0F;
         this.p.q = i != 0 && (this.J == GuiScrollHelper.Type_m.ATTACK || arg5 > 0.0F);
         if (arg5 > 0.0F) {
            this.J = GuiScrollHelper.Type_m.ATTACK;
         } else if (this.J == GuiScrollHelper.Type_m.ATTACK) {
            this.J = GuiScrollHelper.Type_m.IDLE;
         }

         if (this.J == GuiScrollHelper.Type_m.EQUIP) {
            float f = (float)Math.clamp((arg3 - this.z) / this.q.F, 0.0, 1.0);
            this.p.J = 1;
            this.p.L = f;
            if (f >= 1.0F) {
               this.J = GuiScrollHelper.Type_m.IDLE;
            }
         } else if (this.J == GuiScrollHelper.Type_m.INSPECT) {
            float f1 = (float)Math.clamp((arg3 - this.z) / this.H, 0.0, 1.0);
            this.p.J = 2;
            this.p.L = f1;
            if (f1 >= 1.0F) {
               this.J = GuiScrollHelper.Type_m.IDLE;
               this.p.iAsVoid();
            }
         } else if (this.J == GuiScrollHelper.Type_m.ATTACK) {
            this.p.J = 3;
            this.p.L = arg5;
         }

         if (arg6 && this.J == GuiScrollHelper.Type_m.IDLE) {
            this.p.v = this.p.v + 0.003F * (float)Math.sin(arg3 * 1.8);
         }

         return this.p;
      }
   }

   public static final class Type_i {
      public float v;
      public float L;
      public int J;
      public boolean q;

      private void iAsVoid() {
         this.v = this.L = 0.0F;
         this.J = 0;
         this.q = false;
      }
   }

   public static enum Type_m {
      EQUIP,
      IDLE,
      INSPECT,
      ATTACK;
   }
}
