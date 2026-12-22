package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerEntityAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.HandledScreenAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.VisualInventory;
import lol.lunexsolutions.MxAStateHelper;
import lol.lunexsolutions.AuraCombatState;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_465;

public final class HoverTotem extends Module {
   private static HoverTotem a;
   private final BooleanSetting c = this.addSetting(
      new BooleanSetting("Hotbar Refill", "After filling the offhand, move hovered totems into the chosen hotbar slot", false)
   );
   private final NumberSetting G = this.addSetting(
      new NumberSetting("Hotbar Slot", "Hotbar slot to refill, replacing its current item when needed", 1.0, 1.0, 9.0, 1.0)
   );

   public HoverTotem() {
      super("HoverTotem", "Move hovered totems into your offhand or chosen hotbar slot", Category.COMBAT, -1);
      this.G.visibleWhen(this.c::getValue);
      a = this;
   }

   public static HoverTotem pAsHoverTotem() {
      return a;
   }

   @Override
   public String getDisplayName() {
      return "Hover Totem";
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.XVoidOps("HoverTotem", "Ready for native container hover swaps; AutoTotem has priority");
      }
   }

   @Override
   public void onTick() {
      if (true
         && this.isInGame()
         && Lunexheadles.field_1761 != null
         && Lunexheadles.field_1724.method_5805()
         && ((Lunexheadles.field_1724.method_7325()) != 0 ? 1 : 0) == 0
         && !Lunexheadles.field_1724.method_56992()
         && !AuraCombatState.oAsBoolean()
         && ((Lunexheadles.method_1569()) == 0 ? 1 : 0) == 0
         && Lunexheadles.field_1755 instanceof class_465 class_465
         && !AutoTotem.NAsBoolean()) {
         ClientPlayerEntityAccessor clientplayerentityaccessor = (ClientPlayerEntityAccessor)Lunexheadles.field_1724;
         class_10185 class_10185 = clientplayerentityaccessor.lastSentInput();
         if (class_10185 != null
            && MxAStateHelper.uAsBoolean(
               clientplayerentityaccessor.wasSprinting(),
               class_10185.comp_3159(),
               class_10185.comp_3160(),
               class_10185.comp_3161(),
               class_10185.comp_3162(),
               class_10185.comp_3163(),
               class_10185.comp_3164()
            )) {
            class_1703 class_1703 = class_465.method_17577();
            if (class_1703 == Lunexheadles.field_1724.field_7512
               && class_1703.method_7597(Lunexheadles.field_1724)
               && class_1703.method_34255().method_7960()
               && Lunexheadles.field_1724.field_7498.method_34255().method_7960()) {
               class_1735 class_1735 = ((HandledScreenAccessor)class_465).hoveredSlot();
               class_1735 class_1735x = XAsSlot(class_1703, class_1735);
               if (class_1735x != null && class_1735x.method_7682() && !class_1735x.method_55059() && class_1735x.method_7674(Lunexheadles.field_1724)) {
                  int i = this.G.getValue().intValue();
                  int j = class_1735x.field_7871 == Lunexheadles.field_1724.method_31548() ? class_1735x.method_34266() : -1;
                  MxAStateHelper.Type_a MxAStateHelper$type_a = MxAStateHelper.rAsMx_Type_a(
                     class_1735x.field_7874,
                     class_1735x.method_7677().method_31574(class_1802.field_8288),
                     j,
                     Lunexheadles.field_1724.method_6079().method_31574(class_1802.field_8288),
                     this.c.getValue(),
                     i,
                     Lunexheadles.field_1724.method_31548().method_5438(i - 1).method_31574(class_1802.field_8288)
                  );
                  if (MxAStateHelper$type_a != null && this.LAsBoolean(class_1703, MxAStateHelper$type_a.button())) {
                     class_1799 class_1799 = Lunexheadles.field_1724.method_31548().method_5438(MxAStateHelper$type_a.button());
                     if (class_1799.method_7960()
                        || class_1735x.method_7680(class_1799)
                           && ((class_1799.method_7947()) <= (class_1735x.method_7676(class_1799)) ? 1 : 0) != 0) {
                        Lunexheadles.field_1761.method_2906(class_1703.field_7763, MxAStateHelper$type_a.menuSlot(), MxAStateHelper$type_a.button(), class_1713.field_7791, Lunexheadles.field_1724);
                        ClientLog.XVoidOps(
                           "HoverTotem",
                           "Swapped hovered menu slot {} to {} in container {}",
                           MxAStateHelper$type_a.menuSlot(),
                           ((MxAStateHelper$type_a.button()) != (40) ? 1 : 0) == 0 ? "offhand" : "hotbar " + (MxAStateHelper$type_a.button() + 1),
                           class_1703.field_7763
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static class_1735 XAsSlot(class_1703 arg0, class_1735 arg1) {
      if (arg1 != null
         && arg1.method_7677().method_31574(class_1802.field_8288)
         && !VisualInventory.YAsBoolean(arg1)
         && arg1.field_7874 >= 0
         && arg1.field_7874 < arg0.field_7761.size()) {
         class_1735 class_1735 = (class_1735)arg0.field_7761.get(arg1.field_7874);
         if (class_1735 != arg1 && !(arg1 instanceof VisualInventory.Type_m)) {
            return null;
         } else {
            return class_1735.field_7871 == arg1.field_7871
                  && class_1735.method_34266() == arg1.method_34266()
                  && class_1799.method_7973(class_1735.method_7677(), arg1.method_7677())
               ? class_1735
               : null;
         }
      } else {
         return null;
      }
   }

   private boolean LAsBoolean(class_1703 arg1, int arg2) {
      if (arg2 != 40 && VisualInventory.jAsBoolean()) {
         for (class_1735 class_1735 : arg1.field_7761) {
            if (class_1735.field_7871 == Lunexheadles.field_1724.method_31548() && class_1735.method_34266() == arg2) {
               class_1735 class_1735x = VisualInventory.eAsSlot(arg1, class_1735);
               return class_1735x.field_7874 == class_1735.field_7874
                  && !VisualInventory.YAsBoolean(class_1735x)
                  && class_1799.method_7973(class_1735x.method_7677(), class_1735.method_7677());
            }
         }

         return false;
      } else {
         return true;
      }
   }
}
