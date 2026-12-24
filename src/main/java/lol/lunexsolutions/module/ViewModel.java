package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public final class ViewModel extends Module {
   public static final double k = 0.1;
   public static final double F = 2.0;
   private final ViewModel.Type_u b = this.WAsViewModel_Type_u("Main", "main hand");
   private final ViewModel.Type_u W = this.WAsViewModel_Type_u("Off", "offhand");
   private static ViewModel P;

   public ViewModel() {
      super("ViewModel", "Resize, move and rotate each hand's item. Drag hands in chat to place them", Category.VISUALS, -1);
      P = this;
   }

   public static ViewModel qAsViewModel() {
      return P;
   }

   public List<Setting<?>> uAsList() {
      return this.b.settings();
   }

   public List<Setting<?>> hAsList() {
      return this.W.settings();
   }

   private ViewModel.Type_u jAsViewModel_Type_u(class_1268 arg1) {
      return arg1 == class_1268.field_5810 ? this.W : this.b;
   }

   public void GAsVoid(class_4587 arg1, class_1268 arg2, boolean arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(50) == 727168341) {
         ViewModel.Type_u viewmodel$type_u = this.jAsViewModel_Type_u(arg2);
         arg1.method_22904((arg3 ? -1 : 1) * viewmodel$type_u.x().getValue(), viewmodel$type_u.y().getValue(), viewmodel$type_u.z().getValue());
      }
   }

   public void yAsVoid(class_4587 arg1, class_1268 arg2, boolean arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(51) == 1493546778) {
         ViewModel.Type_u viewmodel$type_u = this.jAsViewModel_Type_u(arg2);
         float f = arg3 ? -1.0F : 1.0F;
         arg1.method_22907(class_7833.field_40714.rotationDegrees(viewmodel$type_u.pitch().getValue().floatValue()));
         arg1.method_22907(class_7833.field_40716.rotationDegrees(f * viewmodel$type_u.yaw().getValue().floatValue()));
         arg1.method_22907(class_7833.field_40718.rotationDegrees(f * viewmodel$type_u.roll().getValue().floatValue()));
         float f1 = viewmodel$type_u.scale().getValue().floatValue();
         arg1.method_22905(f1, f1, f1);
      }
   }

   public void nAsVoid(class_4587 arg1, class_1268 arg2, boolean arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(52) == 170053680) {
         float f = (arg3 ? 6 : -6) / 16.0F;
         float f1 = 0.75F;
         arg1.method_46416(f, f1, 0.0F);
         this.yAsVoid(arg1, arg2, arg3);
         arg1.method_46416(-f, -f1, 0.0F);
      }
   }

   public double RAsDouble(class_1268 arg1) {
      return this.jAsViewModel_Type_u(arg1).scale().getValue();
   }

   public double HAsDouble(class_1268 arg1) {
      return this.jAsViewModel_Type_u(arg1).x().getValue();
   }

   public double NAsDouble(class_1268 arg1) {
      return this.jAsViewModel_Type_u(arg1).y().getValue();
   }

   public void IAsVoid(class_1268 arg1, double arg2, double arg4) {
      ViewModel.Type_u viewmodel$type_u = this.jAsViewModel_Type_u(arg1);
      viewmodel$type_u.x().setClampedValue(arg2);
      viewmodel$type_u.y().setClampedValue(arg4);
   }

   public void WAsVoid(class_1268 arg1, double arg2) {
      ViewModel.Type_u viewmodel$type_u = this.jAsViewModel_Type_u(arg1);
      viewmodel$type_u.scale().setClampedValue(viewmodel$type_u.scale().getValue() + arg2 * 0.05);
   }

   public void UAsVoid(class_1268 arg1) {
      ViewModel.Type_u viewmodel$type_u = this.jAsViewModel_Type_u(arg1);

      for (NumberSetting numbersetting : List.of(viewmodel$type_u.scale(), viewmodel$type_u.x(), viewmodel$type_u.y(), viewmodel$type_u.z())) {
         numbersetting.reset();
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(53) != 374668588) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid("ViewModel", "Active: main {}x, offhand {}x", this.b.scale().getValue(), this.W.scale().getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.GAsVoid("ViewModel", "Hands returned to vanilla placement");
   }

   private ViewModel.Type_u WAsViewModel_Type_u(String arg1, String arg2) {
      return new ViewModel.Type_u(
         this.IAsNumberSetting(arg1 + " Scale", "Size", "Size of the " + arg2 + " item or arm", 1.0, 0.1, 2.0, 0.05),
         this.IAsNumberSetting(arg1 + " X", "Sideways", "Positive moves the " + arg2 + " outward", 0.0, -2.5, 2.5, 0.01),
         this.IAsNumberSetting(arg1 + " Y", "Height", "Vertical offset of the " + arg2, 0.0, -2.0, 2.0, 0.01),
         this.IAsNumberSetting(arg1 + " Z", "Depth", "Negative moves the " + arg2 + " away from you", 0.0, -2.0, 1.0, 0.01),
         this.IAsNumberSetting(arg1 + " Pitch", "Pitch", "Tilt of the " + arg2 + " item", 0.0, -180.0, 180.0, 1.0),
         this.IAsNumberSetting(arg1 + " Yaw", "Yaw", "Turn of the " + arg2 + " item", 0.0, -180.0, 180.0, 1.0),
         this.IAsNumberSetting(arg1 + " Roll", "Roll", "Roll of the " + arg2 + " item", 0.0, -180.0, 180.0, 1.0)
      );
   }

   private NumberSetting IAsNumberSetting(String arg1, String arg2, String arg3, double arg4, double arg6, double arg8, double arg10) {
      NumberSetting numbersetting = this.addSetting(new NumberSetting(arg1, arg3, arg4, arg6, arg8, arg10));
      numbersetting.displayName(arg2);
      return numbersetting;
   }

   private record Type_u(NumberSetting scale, NumberSetting x, NumberSetting y, NumberSetting z, NumberSetting pitch, NumberSetting yaw, NumberSetting roll) {
      List<Setting<?>> settings() {
         return List.of(this.scale, this.x, this.y, this.z, this.pitch, this.yaw, this.roll);
      }
   }
}
