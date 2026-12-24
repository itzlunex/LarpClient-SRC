package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_1941;
import net.minecraft.class_2338;
import net.minecraft.class_2404;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3727;
import net.minecraft.class_746;

public final class Jesus extends Module {
   private static Jesus u;
   private static final class_265[] I = iAsClass_265Array();
   private long b = -9223372036854775808L;
   private boolean G;

   public Jesus() {
      super("Jesus", "Walk on water surfaces; hold sneak to swim normally", Category.MOVEMENT, -1);
      u = this;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(508) != 13734256) {
         throw new AuthorizationChangedException();
      } else {
         this.b = -9223372036854775808L;
         this.G = false;
         ClientLog.XAsVoid("Jesus", "Enabled: water surfaces only; sneak and long falls retain normal swimming");
      }
   }

   @Override
   public void onDisable() {
      this.b = -9223372036854775808L;
      this.G = false;
      ClientLog.XAsVoid("Jesus", "Released water support; native collision restored");
   }

   @Override
   public String getStatus() {
      if (!this.isRuntimeActive()) {
         return "Inactive";
      } else if (!this.CAsBoolean()) {
         return "Paused; native water movement";
      } else {
         return this.b != -9223372036854775808L && mc.field_1687.method_75260() - this.b <= 1L ? "Walking on water" : "Approach the water surface from above";
      }
   }

   private boolean CAsBoolean() {
      if (this.isInGame() && r6.VAsBoolean()) {
         class_746 class_746 = mc.field_1724;
         if (!class_746.method_7325()
            && !class_746.method_5765()
            && !class_746.method_6128()
            && !class_746.method_31549().field_7479
            && !class_746.field_5960
            && !class_746.method_6113()
            && !class_746.method_74025()
            && !class_746.method_6101()
            && !class_746.method_5771()
            && !class_746.method_5715()
            && !mc.field_1690.field_1832.method_1434()
            && !(class_746.field_6017 > 3.0)) {
            Fly fly = Fly.bAsFly();
            AirStuck airstuck = AirStuck.zAsAirStuck();
            ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
            return (fly == null || !fly.vAsBoolean()) && (airstuck == null || !airstuck.wAsBoolean()) && (elytramotion == null || !elytramotion.ZAsBoolean());
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static class_265 hAsVoxelShape(class_2680 arg0, class_1941 arg1, class_2338 arg2, class_3727 arg3, class_265 arg4) {
      Jesus jesus = u;
      if (jesus != null && jesus.isRuntimeActive()) {
         try {
            if (arg1 == getMc().field_1687
               && arg3.method_32480() == mc.field_1724
               && arg0.method_26204() instanceof class_2404
               && arg4.method_1110()
               && !arg3.method_16193()
               && jesus.CAsBoolean()) {
               class_3610 class_3610 = arg0.method_26227();
               if (class_3610.method_15767(class_3486.field_15517) && !arg1.method_8316(arg2.method_10084()).method_15767(class_3486.field_15517)) {
                  float f = class_3610.method_15763(arg1, arg2);
                  if (Float.isFinite(f) && !(f <= 0.0F) && !(f > 1.0F)) {
                     int i = Math.round(f * 9.0F);
                     class_265 class_265 = Math.abs(f - i / 9.0F) < 1.0E-6 ? I[i] : class_259.method_1081(0.0, 0.0, 0.0, 1.0, f, 1.0);
                     if (!arg3.method_16192(class_265, arg2, false)) {
                        return arg4;
                     } else {
                        jesus.b = mc.field_1687.method_75260();
                        if (!jesus.G) {
                           jesus.G = true;
                           ClientLog.XAsVoid("Jesus", "Water support active at native fluid height; no forced motion or extra packets");
                        }

                        return class_265;
                     }
                  } else {
                     return arg4;
                  }
               } else {
                  return arg4;
               }
            } else {
               return arg4;
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.lAsVoid("Jesus", "Water collision query failed; disabling and returning native collision", runtimeexception);
            jesus.disable();
            return arg4;
         }
      } else {
         return arg4;
      }
   }

   private static class_265[] iAsClass_265Array() {
      class_265[] aclass_265 = new class_265[10];
      aclass_265[0] = class_259.method_1073();

      for (int i = 1; i <= 9; i++) {
         aclass_265[i] = class_259.method_1081(0.0, 0.0, 0.0, 1.0, i / 9.0F, 1.0);
      }

      return aclass_265;
   }
}
