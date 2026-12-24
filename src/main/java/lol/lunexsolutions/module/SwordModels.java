package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KnifeAssets;
import lol.lunexsolutions.KnifeType;
import lol.lunexsolutions.WatchInspectAnimation;
import lol.lunexsolutions.bj;
import lol.lunexsolutions.mb;
import lol.lunexsolutions.r8;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_746;

public final class SwordModels extends Module {
   public final ModeSetting W = this.addSetting(
      new ModeSetting("Model", "First-person sword replacement", "Bayonet", "Bayonet", "Stiletto", "Butterfly", "Luxury Watch", "Ledger Nano S")
   );
   public final ModeSetting K = this.addSetting(
      new ModeSetting("Finish", "Moving galaxy colors on the blade", "Galaxy", "Galaxy", "Violet", "Rose", "Ice", "Steel")
   );
   public final NumberSetting f = this.addSetting(new NumberSetting("Model Scale", "Knife size or watch case size", 1.0, 0.7, 1.3, 0.05));
   public final NumberSetting H = this.addSetting(new NumberSetting("Hand X", "Horizontal hand offset", 0.0, -0.2, 0.2, 0.01));
   public final NumberSetting F = this.addSetting(new NumberSetting("Hand Y", "Vertical hand offset", 0.0, -0.2, 0.2, 0.01));
   public final NumberSetting C = this.addSetting(new NumberSetting("Hand Z", "Depth of the hand", 0.0, -0.2, 0.15, 0.01));
   public final KeybindSetting U = this.addSetting(
      new KeybindSetting("Inspect Key", "Inspect main-hand knife or watch, or offhand if main hand is not a sword", 71)
   );
   public final NumberSetting A = this.addSetting(new NumberSetting("Inspect Speed", "2 matches the reference showcase tempo", 2.0, 0.5, 2.0, 0.05));
   public final BooleanSetting e = this.addSetting(new BooleanSetting("Idle Motion", "Subtle breathing motion", true));
   public final BooleanSetting D = this.addSetting(new BooleanSetting("Enchantment Glint", "Show enchantment shimmer on the model geometry", true));
   private final BooleanSetting M = this.addSetting(new BooleanSetting("Reset Defaults", "Restore all Sword Skins settings", false));
   private static SwordModels y;
   private final bj[] b = new bj[]{new bj(), new bj()};
   private final r8[] B = new r8[]{new r8(), new r8()};
   private final WatchInspectAnimation[] Q = new WatchInspectAnimation[]{new WatchInspectAnimation(), new WatchInspectAnimation()};
   private final class_1799[] g = new class_1799[]{class_1799.field_8037, class_1799.field_8037};
   private int O = -1;

   public SwordModels() {
      super("Sword Models", "Replace held swords with CS:GO knives, a Ledger or a wristwatch", Category.VISUALS, -1);
      y = this;
      this.K.visibleWhen(() -> !this.fAsBc().XAsBoolean());
      this.M.visibleWhen(() -> false);
      this.U.visibleWhen(() -> this.fAsBc().VAsBoolean());
      this.A.visibleWhen(() -> this.fAsBc().VAsBoolean());
      this.e.visibleWhen(() -> !this.fAsBc().XAsBoolean());
      this.W.onChanged(arg1 -> this.AAsVoid());
      this.M.onChanged(arg1 -> {
         if (arg1) {
            for (Setting setting : this.getSettings()) {
               setting.reset();
            }

            this.AAsVoid();
         }
      });
   }

   @Override
   public String getDisplayName() {
      return "Sword Skins";
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of("CS:GO Swords", "Knives");
   }

   public static SwordModels vAsSwordModels() {
      return y;
   }

   public static boolean PAsBoolean(class_1799 arg0) {
      return arg0 != null && !arg0.method_7960() && arg0.method_31573(class_3489.field_42611);
   }

   public KnifeType fAsBc() {
      return KnifeType.bAsBc(this.W.getValue());
   }

   public bj WAsBj(class_1268 arg1) {
      return this.b[arg1 == class_1268.field_5808 ? 0 : 1];
   }

   public r8 NAsR8(class_1268 arg1) {
      return this.B[arg1 == class_1268.field_5808 ? 0 : 1];
   }

   public WatchInspectAnimation NAsQt(class_1268 arg1) {
      return this.Q[arg1 == class_1268.field_5808 ? 0 : 1];
   }

   private void HAsVoid(int arg1) {
      this.b[arg1].QAsVoid();
      this.B[arg1].aAsVoid();
      this.Q[arg1].KAsVoid();
   }

   public boolean rAsBoolean(class_1799 arg1) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(41) == 1826968739
         ? this.isOperational() && PAsBoolean(arg1) && KnifeAssets.lAsDe(this.fAsBc()) != null
         : false;
   }

   public int ZAsInt() {
      String s = this.K.getValue();

      return switch (s) {
         case "Violet" -> 1;
         case "Rose" -> 2;
         case "Ice" -> 3;
         case "Steel" -> 4;
         default -> 0;
      };
   }

   private void AAsVoid() {
      for (int i = 0; i < this.b.length; i++) {
         this.HAsVoid(i);
      }

      this.g[0] = this.g[1] = class_1799.field_8037;
      this.O = -1;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(42) != 1030980719) {
         throw new AuthorizationChangedException();
      } else {
         this.AAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.AAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(43) == 1784867673) {
         class_746 class_746 = this.getPlayer();
         if (class_746 == null) {
            this.AAsVoid();
         } else {
            int i = class_746.method_31548().method_67532();
            if (RecoveredRuntimeOperations.m4(i, this.O, 1319525230) == 0) {
               this.HAsVoid(0);
               this.O = i;
            }

            for (class_1268 class_1268 : class_1268.values()) {
               int j = class_1268 == class_1268.field_5808 ? 0 : 1;
               class_1799 class_1799 = class_746.method_5998(class_1268);
               if (class_1799 != this.g[j] || !PAsBoolean(class_1799)) {
                  this.HAsVoid(j);
               }

               this.g[j] = class_1799;
               if (class_746.field_6252 && class_746.field_6266 == class_1268) {
                  this.b[j].sAsVoid();
               }
            }
         }
      }
   }

   public void oAsVoid(int arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(44) == 1145516293) {
         class_310 class_310 = getMc();
         int i = arg1 == this.U.getValue()
               && this.isOperational()
               && class_310.field_1724 != null
               && class_310.field_1755 == null
               && class_310.method_1569()
               && !class_310.method_1493()
            ? 1
            : 0;
         if (i != 0) {
            class_746 class_746 = class_310.field_1724;
            class_1268 class_1268 = PAsBoolean(class_746.method_6047()) ? net.minecraft.class_1268.field_5808 : net.minecraft.class_1268.field_5810;
            if (this.fAsBc().VAsBoolean()
               && this.rAsBoolean(class_746.method_5998(class_1268))
               && !class_746.field_6252
               && !class_746.method_6115()
               && this.WAsBj(class_1268).oAsBoolean(mb.RAsDouble(), this.A.getValue())
               && this.fAsBc() == KnifeType.WATCH) {
               ClientLog.XAsVoid("SwordModels", "Watch inspect started in {} at speed {}", class_1268, this.A.getValue());
            }
         }
      }
   }
}
