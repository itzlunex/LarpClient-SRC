package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.oe;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2561;

public final class HomeMacro extends Module {
   private final NumberSetting o = this.addSetting(new NumberSetting("Home Slot", "Numbered home to delete and set again", 1.0, 1.0, 5.0, 1.0));
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Chat Feedback", "Confirm when the replacement command is sent", true));
   private Object y;
   private Object W;
   private Object Q;
   private final oe.Type_z H = new oe.Type_z();
   private int A;

   public HomeMacro() {
      super("Home Macro", "Delete a numbered home, then set it again after one second", Category.PLAYER, -1);
   }

   @Override
   public String getDisplayName() {
      return "Home Macro";
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.o, this.C);
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.H.TAsBoolean() ? "Replacing Home " + this.A : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(233) != 1514632733) {
         throw new AuthorizationChangedException();
      } else {
         this.onDisable();
         if (this.isInGame() && mc.field_1724.field_3944 != null) {
            this.y = mc.field_1724;
            this.W = mc.field_1687;
            this.Q = mc.field_1724.field_3944;
            this.A = this.o.getValue().intValue();
            this.H.qAsVoid(this.A, System.nanoTime());
            mc.field_1724.field_3944.method_45730("delhome " + this.A);
            ClientLog.XAsVoid("HomeMacro", "Delete sent for home {}; replacement waits one second", this.A);
         } else {
            this.disable();
         }
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(234) == 2056917068 && RecoveredRuntimeOperations.m4(this.H.TAsBoolean(), 0, 684418355) != 0) {
         if (this.isInGame()
            && mc.field_1724 == this.y
            && mc.field_1687 == this.W
            && mc.field_1724.field_3944 == this.Q
            && RecoveredRuntimeOperations.m4(mc.field_1724.method_5805(), 0, 959765990) != 0) {
            int i = this.H.BAsInt(System.nanoTime());
            if (RecoveredRuntimeOperations.m4(i, 0, 781527366) != 0) {
               mc.field_1724.field_3944.method_45730("sethome " + this.A);
               if (RecoveredRuntimeOperations.m4(this.C.getValue(), 0, 442698042) == 0) {
                  mc.method_44714().method_44736(class_2561.method_43470("[Lunex] Home " + this.A + " replacement command sent."), false);
               }

               ClientLog.XAsVoid("HomeMacro", "Replacement command sent for home {}", this.A);
               this.disable();
            }
         } else {
            ClientLog.XAsVoid("HomeMacro", "Replacement cancelled because the active session changed");
            this.disable();
         }
      }
   }

   @Override
   public void onDisable() {
      this.H.AAsVoid();
      this.A = 0;
      this.y = this.W = this.Q = null;
   }
}
