package lol.lunexsolutions.module;

import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.ModuleKeyBinding;
import lol.lunexsolutions.PlayerInputHelper;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class WTap extends Module {
   private static WTap r;
   private final BooleanSetting g = this.addSetting(new BooleanSetting("Players Only", "Only release forward after attacking a player", true));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Weapons Only", "Require a held melee weapon", true));
   private final NumberSetting V = this.addSetting(new NumberSetting("Release Duration", "Forward release in native input ticks", 1.0, 1.0, 3.0, 1.0));
   private final PlayerInputHelper.Type_d d = new PlayerInputHelper.Type_d();
   private final PlayerInputHelper.Type_s k = new PlayerInputHelper.Type_s();
   private class_746 S;
   private Object M;
   private String c = "Waiting for a sprint attack";

   public WTap() {
      super("W Tap", "Briefly release forward after a charged sprint attack", Category.COMBAT, -1);
      r = this;
   }

   public static void jAsVoid(class_1657 arg0, class_1297 arg1) {
      if (r != null && r.isEnabled() && true) {
         WTap wtap = r;
         if (wtap != null && arg0 == getMc().field_1724) {
            wtap.k.uAsVoid();
            if (wtap.isRuntimeActive() && arg0 == getMc().field_1724 && arg0 instanceof class_746 class_746) {
               int i = !b_.pAsBoolean()
                     && Lunexheadles.field_1690.field_1886.method_1434()
                     && Lunexheadles.field_1765 instanceof class_3966 class_3966
                     && class_3966.method_17782() == arg1
                  ? 1
                  : 0;
               boolean flag = wtap.LAsBoolean(arg1);
               boolean flag1 = PlayerInputHelper.LAsBoolean(
                  i != 0,
                  wtap.gAsBoolean(class_746),
                  class_746.method_5624(),
                  Lunexheadles.field_1690.field_1894.method_1434(),
                  Lunexheadles.field_1690.field_1881.method_1434(),
                  Lunexheadles.field_1690.field_1832.method_1434(),
                  class_746.method_7261(0.5F),
                  flag
               );
               wtap.k.TextStyleHelper(arg0, arg1, flag1);
               if (flag1) {
                  wtap.S = class_746;
                  wtap.M = Lunexheadles.field_1687;
               }
            }
         }
      }
   }

   public static void cAsVoid(class_1657 arg0, class_1297 arg1) {
      if (r != null && r.isEnabled() && true) {
         WTap wtap = r;
         if (wtap != null) {
            wtap.k.ZAsVoid(arg0, arg1);
         }
      }
   }

   public static void EAsVoid(class_1657 arg0, class_1297 arg1) {
      if (r != null && r.isEnabled() && true) {
         WTap wtap = r;
         if (wtap != null && arg0 == getMc().field_1724 && wtap.k.vAsBoolean(arg0, arg1) && wtap.isRuntimeActive() && arg0 == wtap.S && wtap.gAsBoolean(wtap.S)
            )
          {
            wtap.d.cAsVoid(wtap.V.getValue().intValue());
            wtap.c = "Forward release queued";
            ClientLog.XVoidOps("WTap", "Executed manual sprint attack; release queued for {} input ticks", wtap.V.getValue().intValue());
         }
      }
   }

   public static class_10185 JAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (r != null && r.isEnabled() && true) {
         WTap wtap = r;
         if (wtap == null || !wtap.isRuntimeActive()) {
            return arg1;
         } else if (wtap.S != arg0 || wtap.M != getMc().field_1687 || !wtap.gAsBoolean(arg0) || !arg1.comp_3159() || arg1.comp_3160() || arg1.comp_3164()) {
            wtap.ItemStackHelper("Input or movement context changed");
            return arg1;
         } else if (!wtap.d.uAsBoolean(arg0.field_6012, true)) {
            wtap.c = "Waiting for a sprint attack";
            return arg1;
         } else {
            wtap.c = "Releasing forward";
            arg0.method_5728(false);
            class_10185 class_10185 = PlayerInputHelper.ZAsPlayerInput(arg1);
            arg0.field_3913.field_55868 = PlayerInputHelper.eAsVec2f(class_10185);
            return class_10185;
         }
      } else {
         return arg1;
      }
   }

   public static boolean MAsBoolean() {
      if (r != null && r.isEnabled() && true) {
         WTap wtap = r;
         class_310 class_310 = getMc();
         if (wtap == null || !wtap.isRuntimeActive() || class_310.field_1724 == null) {
            return false;
         } else if (wtap.S == class_310.field_1724 && wtap.M == class_310.field_1687 && wtap.gAsBoolean(class_310.field_1724)) {
            return wtap.d.IAsBoolean(class_310.field_1724.field_6012);
         } else {
            wtap.ItemStackHelper("Sprint ownership changed");
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean gAsBoolean(class_746 arg1) {
      if (arg1 != null
         && arg1 == getMc().field_1724
         && ModuleKeyBinding.VAsBoolean()
         && b_.PAsBoolean()
         && Lunexheadles.method_1569()
         && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.NONE
         && !arg1.method_6115()
         && !arg1.method_5799()
         && !arg1.method_5771()
         && !arg1.method_6101()
         && !arg1.method_5765()
         && !arg1.method_31549().field_7479
         && !arg1.method_6128()
         && !arg1.method_6113()
         && !arg1.method_74025()
         && !arg1.field_5960
         && !arg1.method_18276()
         && !arg1.method_5715()
         && AutoTunnel.SAsVec2f() == null) {
         AirStuck airstuck = AirStuck.zAsAirStuck();
         ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
         Fly fly = Fly.bAsFly();
         return (airstuck == null || !airstuck.wAsBoolean())
            && (elytramotion == null || !elytramotion.ZAsBoolean())
            && (fly == null || !fly.vAsBoolean())
            && !Aura.rAsBoolean();
      } else {
         return false;
      }
   }

   private boolean LAsBoolean(class_1297 arg1) {
      if (!(
         arg1 instanceof class_1309 class_1309
            && arg1 != Lunexheadles.field_1724
            && class_1309.method_5805()
            && !arg1.method_31481()
            && !arg1.method_7325()
            && arg1.method_73183() == Lunexheadles.field_1687
            && !arg1.method_5767()
            && !Lunexheadles.field_1724.method_5722(arg1)
            && (!this.g.getValue() || arg1 instanceof class_1657)
            && Lunexheadles.field_1724.method_6057(arg1)
            && !(b_.HAsDouble(arg1) > Lunexheadles.field_1724.method_55755() + 1.0E-7)
      )) {
         return false;
      } else if (this.s.getValue() && !iAsBoolean(Lunexheadles.field_1724)) {
         return false;
      } else {
         LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
         MCFriend mcfriend = lunexsolutions != null && lunexsolutions.mAsF() != null ? lunexsolutions.mAsF().EAsModule(MCFriend.class) : null;
         return !(arg1 instanceof class_1657) || mcfriend == null || !mcfriend.SAsBoolean(arg1.method_5477().getString());
      }
   }

   public static boolean iAsBoolean(class_1657 arg0) {
      class_1799 class_1799 = arg0.method_6047();
      return !class_1799.method_7960()
         && (
            class_1799.method_31573(class_3489.field_42611)
               || class_1799.method_31573(class_3489.field_42612)
               || class_1799.method_31573(class_3489.field_63258)
         );
   }

   private void ItemStackHelper(String arg1) {
      if (this.d.GAsBoolean()) {
         ClientLog.XVoidOps("WTap", "Release cancelled: {}; native input resumes", arg1);
      }

      this.d.gAsVoid();
      this.k.uAsVoid();
      this.c = "Waiting for a sprint attack";
   }

   public static void RAsVoid(class_746 arg0) {
      WTap wtap = r;
      if (wtap != null && wtap.S == arg0) {
         wtap.ItemStackHelper("Position correction");
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.ItemStackHelper("Activated");
      }
   }

   @Override
   public void onDisable() {
      this.ItemStackHelper("Disabled or disconnected");
      this.S = null;
      this.M = null;
   }

   public static void EAsVoid() {
      WTap wtap = r;
      if (wtap != null) {
         if (!wtap.isRuntimeActive()) {
            wtap.ItemStackHelper("Runtime unavailable");
         } else if (wtap.S != null && (wtap.S != getMc().field_1724 || wtap.M != Lunexheadles.field_1687 || !wtap.gAsBoolean(Lunexheadles.field_1724))) {
            wtap.ItemStackHelper("Context unavailable");
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         EAsVoid();
      }
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.VANILLA_INPUT);
   }

   @Override
   public String getStatus() {
      return this.c;
   }
}
