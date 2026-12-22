package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ActivityReporter;
import lol.lunexsolutions.SelfVisualsRenderer;
import lol.lunexsolutions.EntityPacketProjection;
import lol.lunexsolutions.KnockbackVectorHelper;
import lol.lunexsolutions.module.AimAssist;
import lol.lunexsolutions.module.AutoCart;
import lol.lunexsolutions.module.AutoCrystal;
import lol.lunexsolutions.module.AutoSell;
import lol.lunexsolutions.module.BoatFly;
import lol.lunexsolutions.module.DamageMarkers;
import lol.lunexsolutions.module.FakeLag;
import lol.lunexsolutions.module.Fly;
import lol.lunexsolutions.module.Freecam;
import lol.lunexsolutions.module.GrimSpeed;
import lol.lunexsolutions.module.Halloween;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.KillFX;
import lol.lunexsolutions.module.Reach;
import lol.lunexsolutions.module.Speed;
import lol.lunexsolutions.module.TargetStrafe;
import lol.lunexsolutions.module.WTap;
import lol.lunexsolutions.module.ModuleQuickDrop;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_10182;
import net.minecraft.class_1297;
import net.minecraft.class_1324;
import net.minecraft.class_243;
import net.minecraft.class_2616;
import net.minecraft.class_2645;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2692;
import net.minecraft.class_2696;
import net.minecraft.class_2709;
import net.minecraft.class_2761;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_634.class})
public class ClientPlayNetworkHandlerOnCloseScreenMixin {
   @Inject(
      method = {"method_11102(Lnet/minecraft/class_2645;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void d(class_2645 arg1, CallbackInfo arg2) {
      AutoSell.ItemStackHelper(arg1.method_36148());
   }

   @Inject(
      method = {"method_11079(Lnet/minecraft/class_2761;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void J(class_2761 arg1, CallbackInfo arg2) {
      q.ChunkRegionHelper();
   }

   @Inject(
      method = {"method_49034(Lnet/minecraft/class_8143;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void q(class_8143 arg1, CallbackInfo arg2) {
      ActivityReporter.pAsVoid(arg1);
      DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
      if (damagemarkers != null) {
         damagemarkers.qAsVoid(arg1);
      }

      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         killfx.aAsVoid(arg1);
      }

      Halloween halloween = Halloween.HAsHalloween();
      if (halloween != null) {
         halloween.kAsVoid(arg1);
      }
   }

   @Inject(
      method = {"method_11148(Lnet/minecraft/class_2663;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void S(class_2663 arg1, CallbackInfo arg2) {
      ActivityReporter.qAsVoid(arg1);
      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         killfx.lAsVoid(arg1);
      }

      AutoCrystal autocrystal = AutoCrystal.vAsAutoCrystal();
      if (autocrystal != null) {
         autocrystal.AAsVoid(arg1);
      }
   }

   @Inject(
      method = {"method_11134(Lnet/minecraft/class_2692;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5641(DDDFF)V",
         shift = Shift.AFTER
      )}
   )
   private void x(class_2692 arg1, CallbackInfo arg2) {
      BoatFly.gAsVoid();
   }

   @Inject(
      method = {"method_11160(Lnet/minecraft/class_2616;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void N(class_2616 arg1, CallbackInfo arg2) {
      DamageMarkers damagemarkers = DamageMarkers.DAsDamageMarkers();
      if (damagemarkers != null) {
         damagemarkers.AAsVoid(arg1);
      }
   }

   @Inject(
      method = {"method_64897(Lnet/minecraft/class_10182;Ljava/util/Set;Lnet/minecraft/class_1297;Z)Z"},
      AtEStateHelper = {@At("RETURN")}
   )
   private static void E(class_10182 arg0, Set<class_2709> arg1, class_1297 arg2, boolean arg3, CallbackInfoReturnable<Boolean> arg4) {
      if (arg2 instanceof class_746 class_746) {
         EntityPacketProjection.tAsVoid();
         FakeLag.QAsVoid(class_746);
         Speed.dAsVoid(class_746);
         TargetStrafe.LAsVoid(class_746);
         GrimSpeed.PAsVoid(class_746);
         AimAssist.fAsVoid(class_746);
         WTap.RAsVoid(class_746);
         SelfVisualsRenderer.uAsVoid();
         JumpFX jumpfx = JumpFX.JAsJumpFX();
         if (jumpfx != null) {
            jumpfx.TextStyleHelper();
         }
      }
   }

   @Redirect(
      method = {"method_11124(Lnet/minecraft/class_2664;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2664;comp_2884()Ljava/util/Optional;"
      )}
   )
   private Optional<class_243> a(class_2664 arg1) {
      return arg1.comp_2884().map(arg0 -> KnockbackVectorHelper.eAsVec3d(arg0, true));
   }

   @Inject(
      method = {"method_11124(Lnet/minecraft/class_2664;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void n(class_2664 arg1, CallbackInfo arg2) {
      AutoCart.RenderKStage(arg1.comp_2883(), arg1.comp_4594());
   }

   @Redirect(
      method = {"method_11149(Lnet/minecraft/class_2781;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1324;method_6192(D)V"
      )}
   )
   private void h(class_1324 arg1, double arg2) {
      Reach reach = Reach.nAsReach();
      if (reach != null) {
         reach.bAsVoid(arg1);
      }

      arg1.method_6192(arg2);
   }

   @Inject(
      method = {"method_11154(Lnet/minecraft/class_2696;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1657;method_31549()Lnet/minecraft/class_1656;",
         ordinal = 0
      )}
   )
   private void C(class_2696 arg1, CallbackInfo arg2) {
      Fly fly = Fly.bAsFly();
      if (fly != null) {
         fly.jAsVoid();
      }

      Freecam.QuaternionDoubleMath();
   }
}
