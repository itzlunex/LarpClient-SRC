package lol.lunexsolutions.module;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;

public class NumberSetting extends Setting<Double> {
   private final double minValue;
   private final double maxValue;
   private final double step;
   private NumberSetting y;
   private NumberSetting Z;
   private String b;

   public NumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      super(arg1, arg2, arg3);
      this.minValue = arg5;
      this.maxValue = arg7;
      this.step = arg9;
   }

   public void setClampedValue(Double arg1) {
      if (arg1 != null && Double.isFinite(arg1)) {
         arg1 = Math.max(this.minValue, Math.min(this.maxValue, arg1));
         arg1 = this.minValue + Math.round((arg1 - this.minValue) / this.step) * this.step;
         arg1 = Math.round(arg1 * 1000.0) / 1000.0;
         super.setValue(Math.clamp(arg1, this.minValue, this.maxValue));
      } else {
         throw new IllegalArgumentException("Non-finite number");
      }
   }

   public NumberSetting WAsNumberSetting(NumberSetting arg1) {
      if (arg1 != this && arg1.minValue == this.minValue && arg1.maxValue == this.maxValue && arg1.step == this.step) {
         this.y = arg1;
         arg1.Z = this;
         return this;
      } else {
         throw new IllegalArgumentException("Range bounds must share limits and step");
      }
   }

   public NumberSetting OAsNumberSetting() {
      return this.y;
   }

   public boolean rAsBoolean() {
      return this.Z != null;
   }

   public NumberSetting dAsNumberSetting(String arg1) {
      this.b = Objects.requireNonNull(arg1);
      return this;
   }

   public boolean PAsBoolean() {
      return this.b != null;
   }

   public String SAsString() {
      return this.b;
   }

   public String XAsString() {
      if (this.y != null) {
         return String.format(Locale.US, "%.1f - %.1f", this.getValue(), this.y.getValue());
      } else {
         return this.b != null ? String.format(Locale.US, "%.1f%s", this.getValue(), this.b) : this.getValueAsString();
      }
   }

   public String JAsString() {
      if (this.y != null) {
         return String.format(Locale.US, "%.1f - %.1f", this.maxValue, this.maxValue);
      } else {
         return this.b != null ? String.format(Locale.US, "%.1f%s", this.maxValue, this.b) : this.getValueAsString();
      }
   }

   public double getMin() {
      return this.minValue;
   }

   public double getMax() {
      return this.maxValue;
   }

   public double getStep() {
      return this.step;
   }

   public double getNormalizedValue() {
      return (this.getValue() - this.minValue) / (this.maxValue - this.minValue);
   }

   public void vAsVoid(double arg1) {
      this.setClampedValue(this.minValue + (this.maxValue - this.minValue) * Math.max(0.0, Math.min(1.0, arg1)));
   }

   public String getEditValueAsString() {
      return BigDecimal.valueOf(this.getValue()).stripTrailingZeros().toPlainString();
   }

   public void setFromEditString(String arg1) {
      double d0 = Double.parseDouble(arg1);
      if (Double.compare(d0, this.getValue()) != 0) {
         this.setClampedValue(d0);
      }
   }

   @Override
   public String getValueAsString() {
      return this.step >= 1.0 ? String.valueOf((int)this.getValue().doubleValue()) : String.format(Locale.ROOT, "%.1f", this.getValue());
   }
}
