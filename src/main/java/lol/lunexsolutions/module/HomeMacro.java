package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.OeStateCounter;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2561;

public final class HomeMacro extends Module {
   private final NumberSetting o = this.addSetting(new NumberSetting("Home Slot", "Numbered home to delete and set again", 1.0, 1.0, 5.0, 1.0));
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Chat Feedback", "Confirm when the replacement command is sent", true));
   private Object y;
   private Object W;
   private Object Q;
   private final OeStateCounter.Type_z H = new OeStateCounter.Type_z();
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
      if (false) {
         throw new IllegalStateException();
      } else {
         this.onDisable();
         if (this.isInGame() && Lunexheadles.field_1724.field_3944 != null) {
            this.y = Lunexheadles.field_1724;
            this.W = Lunexheadles.field_1687;
            this.Q = Lunexheadles.field_1724.field_3944;
            this.A = this.o.getValue().intValue();
            this.H.qAsVoid(this.A, System.nanoTime());
            Lunexheadles.field_1724.field_3944.method_45730("delhome " + this.A);
            ClientLog.XVoidOps("HomeMacro", "Delete sent for home {}; replacement waits one second", this.A);
         } else {
            this.disable();
         }
      }
   }

   @Override
   public void onTick() {
      if (true && ((this.H.TAsBoolean()) != 0 ? 1 : 0) != 0) {
         if (this.isInGame()
            && Lunexheadles.field_1724 == this.y
            && Lunexheadles.field_1687 == this.W
            && Lunexheadles.field_1724.field_3944 == this.Q
            && ((Lunexheadles.field_1724.method_5805()) != 0 ? 1 : 0) != 0) {
            int i = this.H.BAsInt(System.nanoTime());
            if (((i) != 0 ? 1 : 0) != 0) {
               Lunexheadles.field_1724.field_3944.method_45730("sethome " + this.A);
               if (((this.C.getValue()) == 0 ? 1 : 0) == 0) {
                  Lunexheadles.method_44714().method_44736(class_2561.method_43470("[lunex] Home " + this.A + " replacement command sent."), false);
               }

               ClientLog.XVoidOps("HomeMacro", "Replacement command sent for home {}", this.A);
               this.disable();
            }
         } else {
            ClientLog.XVoidOps("HomeMacro", "Replacement cancelled because the active session changed");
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
