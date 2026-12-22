package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ThemeSettings;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.joml.Vector3f;

public class Tracers extends Module {
   private final BooleanSetting l = this.addSetting(new BooleanSetting("Players", "Trace players", true));
   private final BooleanSetting y = this.addSetting(new BooleanSetting("Mobs", "Trace hostile mobs", false));
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Animals", "Trace animals", false));
   private final NumberSetting V = this.addSetting(new NumberSetting("Range", "Max tracer range", 96.0, 16.0, 256.0, 8.0));
   private final NumberSetting S = this.addSetting(new NumberSetting("Max Entities", "Nearest targets drawn", 64.0, 8.0, 256.0, 8.0));
   private final ThemeSettings T = new ThemeSettings(arg1 -> this.addSetting(arg1), false);

   public Tracers() {
      super("Tracers", "Draw lines to entities", Category.RENDER, -1);
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.lAsVoid());
   }

   private void lAsVoid() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(12) == 2069607329 && this.isOperational() && this.isInGame()) {
         class_4184 class_4184 = mc.field_1773.method_19418();
         Vector3f vector3f = new Vector3f(0.0F, 0.0F, -1.0F).rotate(class_4184.method_23767());
         class_243 class_243 = class_4184.method_71156().method_1031(vector3f.x * 0.5, vector3f.y * 0.5, vector3f.z * 0.5);
         float f = mc.method_61966().method_60637(false);

         try {
            for (class_1297 class_1297 : ThemeSettings.jAsList(
               mc.field_1687.method_18112(),
               mc.field_1724,
               this.V.getValue(),
               this.S.getValue().intValue(),
               var1x -> var1x instanceof class_1309
                  && (
                     var1x instanceof class_1657
                        ? this.l.getValue()
                        : (var1x instanceof class_1569 ? this.y.getValue() : var1x instanceof class_1429 && this.N.getValue())
                  )
            )) {
               int i = class_1297 instanceof class_1657 ? -4221441 : (class_1297 instanceof class_1569 ? -943189 : -7677757);
               int j = this.T
                  .iAsInt(
                     i, mc.field_1724.method_5739(class_1297), this.V.getValue(), ThemeSettings.sAsDouble((class_1309)class_1297), class_1297.method_5628()
                  );
               this.T.IAsVoid(class_243, class_1297.method_30950(f).method_1031(0.0, class_1297.method_17682() * 0.5, 0.0), j);
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Tracer overlay failed", runtimeexception);
         }
      }
   }

   public List<Setting<?>> oAsList() {
      return List.of(this.l, this.y, this.N);
   }

   public List<Setting<?>> JAsList() {
      ArrayList arraylist = new ArrayList<>(List.of(this.V));
      arraylist.addAll(this.T.TAsList());
      arraylist.addAll(this.T.OAsList());
      return List.copyOf(arraylist);
   }

   public List<Setting<?>> yAsList() {
      return List.of(this.S);
   }
}
