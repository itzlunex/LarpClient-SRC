package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ChamsOutlineEffect;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.bp;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_4587;

public class Chams extends Module {
   private final BooleanSetting J = this.addSetting(new BooleanSetting("Players", "Apply to players", true));
   private final BooleanSetting j = this.addSetting(new BooleanSetting("Mobs", "Apply to mobs", false));
   private final NumberSetting G = this.addSetting(new NumberSetting("Red", "Red color component", 1.0, 0.0, 1.0, 0.05));
   private final NumberSetting p = this.addSetting(new NumberSetting("Green", "Green color component", 0.3, 0.0, 1.0, 0.05));
   private final NumberSetting b = this.addSetting(new NumberSetting("Blue", "Blue color component", 0.3, 0.0, 1.0, 0.05));
   private final BooleanSetting T = this.addSetting(new BooleanSetting("Theme Colors", "Use the live Larp accent instead of RGB", true));
   private final NumberSetting N = this.addSetting(new NumberSetting("Range", "Maximum material distance", 128.0, 16.0, 512.0, 16.0));
   private final NumberSetting e = this.addSetting(new NumberSetting("Visible Opacity", "Material strength on visible surfaces", 0.3, 0.0, 1.0, 0.05));
   private final NumberSetting r = this.addSetting(new NumberSetting("Hidden Opacity", "Material strength behind walls", 0.55, 0.0, 1.0, 0.05));
   private final ColorSetting P = this.addSetting(new ColorSetting("Hidden Color", "Color of occluded surfaces", -1077331));
   private final BooleanSetting x = this.addSetting(new BooleanSetting("Through Walls", "Draw the occluded material pass", true));
   private final BooleanSetting D = this.addSetting(new BooleanSetting("Outline", "Add a vanilla silhouette outline", false));
   private final NumberSetting t = this.addSetting(new NumberSetting("Max Entities", "Nearest models drawn", 32.0, 8.0, 128.0, 8.0));
   public final bp h = new bp(var1x -> this.addSetting(var1x));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Render Self", "Include your model in third person", false));
   private final BooleanSetting a = this.addSetting(new BooleanSetting("Team Colors", "Use entity team colors instead of the gradient", false));
   private final ChamsOutlineEffect H = new ChamsOutlineEffect("Chams");
   private static Chams v;
   private List<ChamsOutlineEffect.Type_a> E = List.of();
   private bp.Type_e R;
   private Object V;
   private Object g;
   private boolean z;

   public Chams() {
      super("Chams", "Animated gradient outlines, fill and glow on entities", Category.RENDER, -1);
      v = this;

      for (Setting setting : List.of(this.G, this.p, this.b, this.T, this.e, this.r, this.P, this.D)) {
         setting.visibleWhen(() -> false);
      }

      this.h.z.visibleWhen(() -> !this.a.getValue());
      this.h.t.visibleWhen(() -> !this.a.getValue());
   }

   public static Chams mAsChams() {
      return v;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(342) != 1742463196) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid("Chams", "Echo gradient enabled; nearest model surfaces, stable wall visibility and native skin retained");
      }
   }

   public List<Setting<?>> tAsList() {
      return List.of(this.J, this.j, this.u);
   }

   public List<Setting<?>> cAsList() {
      return List.of(this.a, this.h.z, this.h.t);
   }

   public List<Setting<?>> OAsList() {
      return List.of(this.x);
   }

   public List<Setting<?>> kAsList() {
      return List.of(this.N, this.t);
   }

   public boolean VAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(343) == 70197496 ? this.isOperational() && this.J.getValue() : false;
   }

   public boolean NAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(344) == 499417734 ? this.isOperational() && this.j.getValue() : false;
   }

   public float TAsFloat() {
      return this.G.getValue().floatValue();
   }

   public float iAsFloat() {
      return this.p.getValue().floatValue();
   }

   public float EAsFloat() {
      return this.b.getValue().floatValue();
   }

   public int uAsInt(class_1309 arg1) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(345) == 470232430 ? 0 : 0;
   }

   public void WAsVoid(float arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(346) == 92552908) {
         this.E = List.of();
         this.R = null;
         if (this.isRuntimeActive() && this.isInGame()) {
            this.V = mc.field_1687;
            this.g = mc.field_1724;
            this.z = this.x.getValue();
            this.R = this.h.NAsBp_Type_e(this.a.getValue());
            ArrayList arraylist = new ArrayList();
            if (this.u.getValue() && !mc.field_1690.method_31044().method_31034() && mc.field_1724.method_5805()) {
               arraylist.add(new ChamsOutlineEffect.Type_a(CosmeticSubmissionHandler.oAsEntityRenderState(mc.field_1724, arg1), this.iAsInt(mc.field_1724)));
            }

            for (class_1297 class_1297 : ThemeSettings.jAsList(
               mc.field_1687.method_18112(),
               mc.field_1724,
               this.N.getValue(),
               this.t.getValue().intValue() - arraylist.size(),
               var1x -> var1x instanceof class_1309 class_1309 && class_1309.method_5805() && var1x instanceof class_1657
                  ? this.J.getValue()
                  : this.j.getValue()
            )) {
               arraylist.add(
                  new ChamsOutlineEffect.Type_a(
                     CosmeticSubmissionHandler.oAsEntityRenderState(class_1297, arg1),
                     bg.pAsInt(this.iAsInt(class_1297), ThemeSettings.RAsDouble(mc.field_1724.method_5739(class_1297), this.N.getValue()))
                  )
               );
            }

            this.E = List.copyOf(arraylist);
         }
      }
   }

   public void FAsVoid(class_4587 arg1, EffectDrawBuffers arg2, float arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(347) == 346208330) {
         if (this.isRuntimeActive() && this.isInGame() && this.V == mc.field_1687 && this.g == mc.field_1724 && this.R != null) {
            arg2.CAsVoid();
            this.H.GAsVoid(this.E, arg1, this.R, this.z);
         } else {
            this.jAsVoid();
         }
      }
   }

   private int iAsInt(class_1297 arg1) {
      return this.a.getValue() ? 0xFF000000 | arg1.method_22861() : -1;
   }

   public void jAsVoid() {
      this.E = List.of();
      this.R = null;
      this.V = this.g = null;
      this.H.close();
      this.h.EAsVoid();
   }

   @Override
   public void onDisable() {
      this.jAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(348) == 830133079 && (!this.isInGame() || this.V != null && (this.V != mc.field_1687 || this.g != mc.field_1724))) {
         this.jAsVoid();
      }
   }
}
