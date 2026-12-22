package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.CandidateGroup;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.NotificationHud;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1923;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6606;
import org.joml.Vector3f;

public final class MotionScanner extends Module {
   private final NumberSetting c = this.addSetting(new NumberSetting("Opacity", "Opacity of detected chunk volumes", 140.0, 10.0, 255.0, 1.0));
   private final NumberSetting u = this.addSetting(
      new NumberSetting("Sensitivity", "Minimum nearby anomalous chunks required for a discovery", 1.0, 1.0, 5.0, 1.0)
   );
   private final BooleanSetting I = this.addSetting(new BooleanSetting("HUD Notification", "Show a local discovery notification", true));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Sound Notification", "Play the source note-block chime on a discovery", true));
   private final BooleanSetting b = this.addSetting(new BooleanSetting("Chat Notifications", "Write discoveries to local chat", true));
   private final BooleanSetting U = this.addSetting(new BooleanSetting("Show Coords", "Include representative chunk-center coordinates in chat", true));
   private final BooleanSetting n = this.addSetting(new BooleanSetting("Show Tracers", "Draw camera-to-discovery lines", false));
   private final NumberSetting x = this.addSetting(new NumberSetting("Tracers Alpha", "Opacity of camera-to-discovery lines", 70.0, 0.0, 255.0, 1.0));
   private final ColorSetting Q = this.addSetting(new ColorSetting("Highlight Color", "Detected chunk and tracer color; source blue by default", -14122241));
   private final CandidateGroup a = new CandidateGroup();
   private Set<Long> d = Set.of();
   private class_638 Z;
   private boolean J;
   private static MotionScanner O;

   public MotionScanner() {
      super("Motion Scanner", "Detect unusual received skylight patterns below sea level", Category.RENDER, -1);
      O = this;
      this.x.visibleWhen(this.n::getValue);
      this.U.visibleWhen(this.b::getValue);
      this.u.onChanged(arg1 -> this.J = true);
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(arg1, arg2) -> {
         if (arg1 == this.Z) {
            this.a.CAsVoid(arg2.method_12004().method_8324());
            this.J = true;
            this.d = this.a.jAsSet();
         }
      });
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.JAsVoid());
   }

   public List<Setting<?>> LAsList() {
      return List.of(this.u);
   }

   public List<Setting<?>> fAsList() {
      return List.of(this.I, this.W, this.b, this.U);
   }

   public List<Setting<?>> SAsList() {
      return List.of(this.c, this.Q, this.n, this.x);
   }

   private void IAsVoid(class_638 arg1) {
      this.a.VAsVoid();
      this.d = Set.of();
      this.J = false;
      this.Z = arg1;
      NotificationHud.GAsW8().HAsVoid(this.getName());
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(181) != 1743484550) {
         throw new AuthorizationChangedException();
      } else {
         this.IAsVoid(getMc().field_1687);
         ClientLog.GAsVoid("BaseFinding", "Motion Scanner active: explicit zeroed sky-light sections below Y 62, cluster threshold {}", this.u.getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("BaseFinding", "Motion Scanner cleanup: {} tracked chunks", this.a.mAsInt());
      this.IAsVoid(null);
   }

   public static void oAsVoid(class_638 arg0, int arg1, int arg2, class_6606 arg3) {
      if (O != null && O.isEnabled() && RecoveredRuntimeOperations.m2(182) == 330419421) {
         MotionScanner motionscanner = O;
         if (motionscanner != null && motionscanner.isRuntimeActive() && arg0 != null && arg3 != null) {
            class_310 class_310 = getMc();
            if (class_310.method_18854() && class_310.field_1687 == arg0 && class_310.field_1724 != null && !(class_310.field_1724.method_23318() < 0.0)) {
               if (motionscanner.Z != arg0) {
                  motionscanner.IAsVoid(arg0);
               }

               if (arg0.method_2935().method_21730(arg1, arg2) != null) {
                  try {
                     List list = arg3.method_38606().stream().map(CandidateGroup::eAsX0_Type_n).toList();
                     boolean flag = motionscanner.a
                        .oAsBoolean(arg1, arg2, arg0.method_32890(), arg0.method_32891(), arg3.method_38601(), arg3.method_38604(), list);
                     motionscanner.J |= flag;
                  } catch (RuntimeException runtimeexception) {
                     ClientLog.hAsVoid("BaseFinding", "Motion Scanner packet classification failed; later light updates can recover", runtimeexception);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(183) == 724609367 && this.isInGame()) {
         if (this.Z != mc.field_1687) {
            this.IAsVoid(mc.field_1687);
         }

         if (RecoveredRuntimeOperations.m4(this.a.TAsBoolean(var1x -> {
            class_1923 class_1923 = new class_1923(var1x);
            return this.Z.method_2935().method_21730(class_1923.field_9181, class_1923.field_9180) != null;
         }), 0, 1584934295) == 0) {
            this.d = this.a.jAsSet();
         }

         double d0;
         if (RecoveredRuntimeOperations.m4((d0 = mc.field_1724.method_23318() - 0.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 1341138826) == 0
            && RecoveredRuntimeOperations.m4(this.J, 0, 1543513015) != 0) {
            class_1923 class_1923 = mc.field_1724.method_31476();

            for (long i : this.a.RAsList(this.u.getValue().intValue(), class_1923.field_9181, class_1923.field_9180)) {
               this.zAsVoid(i);
            }

            this.d = this.a.jAsSet();
            this.J = false;
         }
      }
   }

   private void zAsVoid(long arg1) {
      class_1923 class_1923 = new class_1923(arg1);
      int i = class_1923.method_8326() + 8;
      int j = class_1923.method_8328() + 8;
      ClientLog.XAsVoid("BaseFinding", "Motion Scanner discovery: chunk [{}, {}], center {}, {}", class_1923.field_9181, class_1923.field_9180, i, j);
      if (this.W.getValue()) {
         mc.field_1724.method_5783((class_3414)class_3417.field_14725.comp_349(), 1.2F, 1.2F);
      }

      if (this.b.getValue()) {
         mc.method_44714().method_44736(class_2561.method_43470("(Motion Scanner) Base detected" + (this.U.getValue() ? ": " + i + ", " + j : "")), false);
      }

      if (this.I.getValue()) {
         NotificationHud.GAsW8().MAsVoid(this.getName(), "Base detected", NotificationHud.Type_u.INFO);
      }
   }

   private void JAsVoid() {
      if (this.isRuntimeActive() && this.isInGame() && this.Z == mc.field_1687) {
         class_1923 class_1923 = mc.field_1724.method_31476();
         int i = this.Q.getValue() & 16777215 | this.c.getValue().intValue() << 24;
         class_4184 class_4184 = mc.field_1773.method_19418();
         Vector3f vector3f = new Vector3f(0.0F, 0.0F, -1.0F).rotate(class_4184.method_23767());
         class_243 class_243 = class_4184.method_71156().method_1031(vector3f.x * 0.1, vector3f.y * 0.1, vector3f.z * 0.1);

         try {
            for (long j : this.d) {
               class_1923 class_1923x = new class_1923(j);
               if (Math.abs((long)class_1923x.field_9181 - class_1923.field_9181) <= 17L
                  && Math.abs((long)class_1923x.field_9180 - class_1923.field_9180) <= 17L
                  && this.Z.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) != null) {
                  class_238 class_238 = new class_238(
                     class_1923x.method_8326(), -64.0, class_1923x.method_8328(), class_1923x.method_8326() + 16, 320.0, class_1923x.method_8328() + 16
                  );
                  class_12180.method_75541(class_238, class_12179.method_75539(i)).method_75533();
                  if (this.n.getValue() && this.x.getValue() > 0.0) {
                     class_12180.method_75546(class_243, class_238.method_1005(), i & 16777215 | this.x.getValue().intValue() << 24, 1.0F).method_75533();
                  }
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("BaseFinding", "Motion Scanner render failed; evidence retained", runtimeexception);
         }
      }
   }

   @Override
   public String getStatus() {
      return this.d.size() + " discoveries";
   }
}
