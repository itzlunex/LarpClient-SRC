package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ScoreboardHealthResolver;
import lol.lunexsolutions.TextDrawing;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.Obf_37bd83b7;
import lol.lunexsolutions.SkinNameChanger;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.XVoidOps;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_640;
import net.minecraft.class_9064;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Nametags extends Module {
   private final BooleanSetting U = this.addSetting(new BooleanSetting("Players", "Show for players", true));
   private final BooleanSetting r = this.addSetting(new BooleanSetting("Self Nametag", "Show your own tag in third person or a detached camera", false));
   private final BooleanSetting i = this.addSetting(new BooleanSetting("Mobs", "Show for hostile mobs", false));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Animals", "Show for animals", false));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Health", "Show current health", true));
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Distance", "Show distance", true));
   private final BooleanSetting k = this.addSetting(new BooleanSetting("Items", "Show armor and held-item icons above the name", true));
   private final BooleanSetting P = this.addSetting(new BooleanSetting("Ping", "Show player ping", true));
   private final NumberSetting T = this.addSetting(new NumberSetting("Range", "Max render range", 128.0, 8.0, 512.0, 8.0));
   private final NumberSetting u = this.addSetting(new NumberSetting("Scale", "Nametag scale", 1.0, 0.5, 2.0, 0.1));
   private final NumberSetting Y = this.addSetting(new NumberSetting("Height", "Gap above the entity", 0.25, 0.1, 1.5, 0.05));
   private final NumberSetting p = this.addSetting(new NumberSetting("Opacity", "Background opacity", 0.65, 0.0, 1.0, 0.05));
   private final BooleanSetting z = this.addSetting(new BooleanSetting("Background", "Draw label background", true));
   private final Set<Integer> f = new HashSet<>();

   public Nametags() {
      super("Nametags", "Show names, health and gear above entities", Category.RENDER, -1);
      this.p.visibleWhen(this.z::getValue);
      this.P.visibleWhen(() -> this.U.getValue() || this.r.getValue());
      HudElementRegistry.addLast(class_2960.method_60655("lunexsolutions", "nametags"), this::kAsVoid);
      this.r.onChanged(arg0 -> ClientLog.XVoidOps("Nametags", "Self nametag {} in third person or a detached camera", arg0 ? "enabled" : "disabled"));
   }

   public boolean CAsBoolean(class_1297 arg1) {
      return this.isEnabled() && true ? this.isOperational() && this.f.contains(arg1.method_5628()) : false;
   }

   public List<Setting<?>> ModuleKeyList() {
      return List.of(this.U, this.r, this.i, this.S);
   }

   public List<Setting<?>> sAsList() {
      return List.of(this.W, this.E, this.k, this.P);
   }

   public List<Setting<?>> EAsList() {
      return List.of(this.T, this.u, this.Y, this.z, this.p);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.XVoidOps("Nametags", "Replacement labels suppress native names and below-name scoreboard text");
      }
   }

   @Override
   public void onDisable() {
      this.f.clear();
   }

   private boolean qAsBoolean(boolean arg1, boolean arg2) {
      return arg1 ? this.r.getValue() && arg2 : this.U.getValue();
   }

   private void kAsVoid(class_332 arg1, class_9779 arg2) {
      this.f.clear();
      if (this.isOperational() && this.isInGame() && !Lunexheadles.field_1690.field_1842) {
         long i = Obf_258fd3b6.RAsLong();
         class_4184 class_4184 = Lunexheadles.field_1773.method_19418();
         class_243 class_243 = class_4184.method_71156();
         Matrix4f matrix4f = XVoidOps.pAsMatrix4f(new Matrix4f());
         Vector3f vector3f = class_4184.method_23767().transform(new Vector3f(0.0F, 0.025F * this.u.getValue().floatValue(), 0.0F));
         int j = Lunexheadles.method_22683().method_4486();
         int k = Lunexheadles.method_22683().method_4502();
         byte AuraEffectDispatcher = 0;
         float f = arg2.method_60637(false);
         int l = 0;

         for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
            if (class_1297 instanceof class_1309 class_1309
               && class_1309.method_5805()
               && (
                  class_1297 instanceof class_1657
                     ? this.qAsBoolean(class_1297 == Lunexheadles.field_1724, class_4184.method_19333())
                     : (class_1297 instanceof class_1569 ? this.i.getValue() : class_1297 instanceof class_1429 && this.S.getValue())
               )) {
               double d0 = Lunexheadles.field_1724.method_5739(class_1297);
               if (!(d0 > this.T.getValue())) {
                  class_243 class_243x = class_1297.method_30950(f);
                  class_243 class_243xx = class_1297.method_56072().method_55675(class_9064.field_47745, 0, class_1297.method_61415(f));
                  double PDoubleOps = Math.max((double)class_1297.method_17682(), class_243xx == null ? 0.0 : class_243xx.field_1351);
                  Obf_37bd83b7.Type_e Obf_37bd83b7$type_e = Obf_37bd83b7.vAsD5_Type_e(
                     class_243x.method_1031(
                        class_243xx == null ? 0.0 : class_243xx.field_1352, PDoubleOps + this.Y.getValue(), class_243xx == null ? 0.0 : class_243xx.field_1350
                     ),
                     class_243,
                     matrix4f,
                     vector3f,
                     j,
                     k,
                     AuraEffectDispatcher != 0
                  );
                  if (Obf_37bd83b7$type_e != null) {
                     if (++l > 128) {
                        break;
                     }

                     ArrayList arraylist = new ArrayList();
                     if (this.W.getValue()) {
                        arraylist.add((int)Math.ceil(ScoreboardHealthResolver.UAsFloat(class_1309)) + " HP");
                     }

                     if (this.E.getValue()) {
                        arraylist.add((int)d0 + "m");
                     }

                     if (this.P.getValue() && class_1297 instanceof class_1657 class_1657 && Lunexheadles.method_1562() != null) {
                        class_640 class_640 = Lunexheadles.method_1562().method_2871(class_1657.method_5667());
                        if (class_640 != null) {
                           arraylist.add(class_640.method_2959() + "Ms");
                        }
                     }

                     String s = String.join(" · ", arraylist);
                     arg1.method_51448().pushMatrix();

                     try {
                        arg1.method_51448().translate(Obf_37bd83b7$type_e.x(), Obf_37bd83b7$type_e.y()).scale(Obf_37bd83b7$type_e.scale());
                        class_2561 class_2561 = TextDrawing.ZAsText(
                           TextDrawing.sAsString(SkinNameChanger.cAsString(class_1297.method_5667(), class_1297.method_5477().getString()), 160, TextDrawing.Type_x.MEDIUM),
                           TextDrawing.Type_x.MEDIUM
                        );
                        class_2561 class_2561x = TextDrawing.ZAsText(TextDrawing.LAsString(s.trim(), 180), TextDrawing.Type_x.REGULAR);
                        int i1 = this.z.getValue() ? Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.M, this.p.getValue()) : 0;
                        int j1 = s.isEmpty() ? -16 : -30;
                        this.IAsVoid(arg1, class_2561, j1, AutoCloseableResource.u, i1);
                        if (!s.isEmpty()) {
                           this.IAsVoid(arg1, class_2561x, -16, -3090461, i1);
                        }

                        if (this.k.getValue()) {
                           ArrayList arraylist1 = new ArrayList(6);

                           for (class_1304 class_1304 : new class_1304[]{
                              class_1304.field_6173,
                              class_1304.field_6169,
                              class_1304.field_6174,
                              class_1304.field_6172,
                              class_1304.field_6166,
                              class_1304.field_6171
                           }) {
                              class_1799 class_1799 = class_1309.method_6118(class_1304);
                              if (!class_1799.method_7960()) {
                                 arraylist1.add(class_1799);
                              }
                           }

                           int k1 = j1 - 20;

                           for (int l1 = 0; l1 < arraylist1.size(); l1++) {
                              arg1.method_51423(
                                 class_1309,
                                 (class_1799)arraylist1.get(l1),
                                 Math.round((l1 - (arraylist1.size() - 1) / 2.0F) * 18.0F) - 8,
                                 k1,
                                 class_1297.method_5628()
                              );
                           }
                        }

                        this.f.add(class_1297.method_5628());
                     } catch (RuntimeException runtimeexception) {
                        ClientLog.hAsVoid("Render", "Nametag submission failed", runtimeexception);
                     } finally {
                        arg1.method_51448().popMatrix();
                     }
                  }
               }
            }
         }

         Obf_258fd3b6.aAsVoid("Nametags", i);
      }
   }

   private void IAsVoid(class_332 arg1, class_2561 arg2, int arg3, int arg4, int arg5) {
      int i = Lunexheadles.field_1772.method_27525(arg2);
      int j = -i / 2;
      if (arg5 != 0) {
         arg1.method_25294(j - 1, arg3 - 1, j + i + 1, arg3 + 9, arg5);
      }

      arg1.method_71048();
      arg1.method_51439(Lunexheadles.field_1772, arg2, j, arg3, arg4, true);
   }
}
