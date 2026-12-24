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
import net.minecraft.class_1303;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_238;

public class ItemESP extends Module {
   private final NumberSetting L = this.addSetting(new NumberSetting("Range", "Max render range", 48.0, 8.0, 128.0, 8.0));
   private final NumberSetting u = this.addSetting(new NumberSetting("Max Items", "Nearest drops drawn", 128.0, 16.0, 512.0, 16.0));
   private final ModeSetting x = this.addSetting(new ModeSetting("Mode", "Drop highlight style", "Corners", "Box", "Corners", "Filled"));
   private final BooleanSetting j = this.addSetting(new BooleanSetting("XP Orbs", "Include experience orbs", false));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("Labels", "Item name, count and distance within 24 blocks", true));
   private final ThemeSettings d = new ThemeSettings(arg1 -> this.addSetting(arg1));

   public ItemESP() {
      super("ItemESP", "Highlight dropped items and experience orbs", Category.RENDER, -1);
      this.d.DAsVoid(() -> true, () -> true, () -> true, () -> this.x.pAsBoolean("Filled"));
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.RAsVoid());
   }

   private void RAsVoid() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(387) == 599316463 && this.isOperational() && this.isInGame()) {
         float f = mc.method_61966().method_60637(false);

         try {
            int i = 0;

            for (class_1297 class_1297 : ThemeSettings.jAsList(
               mc.field_1687.method_18112(),
               mc.field_1724,
               this.L.getValue(),
               this.u.getValue().intValue(),
               var1x -> var1x instanceof class_1542 || this.j.getValue() && var1x instanceof class_1303
            )) {
               double d0 = mc.field_1724.method_5739(class_1297);
               int j = this.d.iAsInt(class_1297 instanceof class_1542 ? -3627265 : -7677757, d0, this.L.getValue(), 1.0, class_1297.method_5628());
               class_238 class_238 = ThemeSettings.GAsBox(class_1297, f);
               this.d.AAsVoid(class_238, this.x.getValue(), j);
               if (this.c.getValue() && d0 <= 24.0 && class_1297 instanceof class_1542 class_1542 && i++ < 24) {
                  class_1799 class_1799 = class_1542.method_6983();
                  this.d
                     .NAsVoid(
                        class_238.method_1005().method_1031(0.0, class_238.method_17940() * 0.5 + 0.18, 0.0),
                        class_1799.method_7964().getString() + " ×" + class_1799.method_7947() + " · " + (int)d0 + "m",
                        j
                     );
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Item overlay failed", runtimeexception);
         }
      }
   }

   public List<Setting<?>> GAsList() {
      return List.of(this.x, this.L, this.j, this.c);
   }

   public List<Setting<?>> rAsList() {
      ArrayList arraylist = new ArrayList<>(this.d.TAsList());
      arraylist.addAll(this.d.OAsList());
      arraylist.addAll(this.d.qAsList());
      return List.copyOf(arraylist);
   }

   public List<Setting<?>> CAsList() {
      return List.of(this.u);
   }
}
