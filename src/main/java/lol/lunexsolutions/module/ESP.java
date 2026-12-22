package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.GuiTextureDrawing;
import lol.lunexsolutions.NotificationHud;
import lol.lunexsolutions.NotificationSound;
import lol.lunexsolutions.ScoreboardHealthResolver;
import lol.lunexsolutions.TextDrawing;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.Obf_37bd83b7;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.XVoidOps;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class ESP extends Module {
   private final ModeSetting E = this.addSetting(
      new ModeSetting(
         "Mode", "Box/corners/fill, schematic skeleton, or entity silhouette", "Corners", "Box", "Corners", "Filled", "Skeleton", "Outline", "3D Box"
      )
   );
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Players", "Show players", true));
   private final BooleanSetting P = this.addSetting(new BooleanSetting("Mobs", "Show hostile mobs", true));
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Animals", "Show animals", false));
   private final NumberSetting L = this.addSetting(new NumberSetting("Range", "Max render distance", 128.0, 8.0, 512.0, 8.0));
   private final ThemeSettings u = new ThemeSettings(arg1 -> this.addSetting(arg1));
   private final NumberSetting X = this.addSetting(new NumberSetting("Max Entities", "Nearest entities drawn", 128.0, 16.0, 512.0, 16.0));
   private final BooleanSetting h = this.addSetting(new BooleanSetting("Health Bars", "High-contrast screen-space health bar", true));
   private final NumberSetting z = this.addSetting(new NumberSetting("Health Width", "Health bar width in GUI pixels", 3.0, 2.0, 6.0, 1.0));
   private final BooleanSetting I = this.addSetting(new BooleanSetting("Health Text", "Show numeric HP beneath the health bar", true));
   private static ESP c;
   private final Set<Integer> o = new HashSet<>();
   private final BooleanSetting q = this.addSetting(new BooleanSetting("Notifications", "Notify when new player enters range", false));
   private final Set<Integer> w = new HashSet<>();
   private final Set<Integer> Y = new HashSet<>();
   private boolean T = true;

   public ESP() {
      super("ESP", "See entities through walls", Category.RENDER, -1);
      c = this;
      this.z.visibleWhen(this.h::getValue);
      this.I.visibleWhen(this.h::getValue);
      this.u
         .DAsVoid(() -> true, () -> !this.E.pAsBoolean("Outline"), () -> !this.E.pAsBoolean("Outline") || this.h.getValue(), () -> this.E.pAsBoolean("Filled"));
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register(this::zAsVoid);
      HudElementRegistry.addLast(class_2960.method_60655("lunexsolutions", "entity_esp"), this::ItemStackHelper);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.o.clear();
         this.w.clear();
         this.Y.clear();
         this.T = true;
      }
   }

   public List<Setting<?>> OAsList() {
      return List.of(this.R, this.P, this.N);
   }

   public List<Setting<?>> EAsList() {
      return List.of(this.E, this.L);
   }

   public List<Setting<?>> rAsList() {
      return this.u.TAsList();
   }

   public List<Setting<?>> wAsList() {
      ArrayList arraylist = new ArrayList<>(this.u.OAsList());
      arraylist.addAll(this.u.qAsList());
      return List.copyOf(arraylist);
   }

   public List<Setting<?>> IAsList() {
      return List.of(this.h, this.z, this.I);
   }

   public List<Setting<?>> dAsList() {
      return List.of(this.X, this.q);
   }

   @Override
   public void onDisable() {
      this.o.clear();
      this.w.clear();
      this.Y.clear();
   }

   @Override
   public void onTick() {
      if (true && this.isInGame()) {
         this.o.clear();
         if (((this.E.pAsBoolean("Outline")) == 0 ? 1 : 0) == 0) {
            for (class_1297 class_1297 : ThemeSettings.jAsList(
               Lunexheadles.field_1687.method_18112(), Lunexheadles.field_1724, this.L.getValue(), this.X.getValue().intValue(), this::kAsBoolean
            )) {
               this.o.add(class_1297.method_5628());
            }
         }

         if (((this.q.getValue()) != 0 ? 1 : 0) != 0) {
            HashSet hashset = new HashSet();

            for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
               if (class_1297 != Lunexheadles.field_1724 && class_1297 instanceof class_1657 class_1657 && class_1657.method_5805()) {
                  double d0 = Lunexheadles.field_1724.method_5739(class_1297);
                  if (!(d0 > this.L.getValue())) {
                     hashset.add(class_1297.method_5628());
                     int i = !this.w.contains(class_1297.method_5628()) ? 1 : 0;
                     int j = !this.Y.contains(class_1297.method_5628()) ? 1 : 0;
                     if ((i != 0 || j != 0) && !this.T) {
                        this.w.add(class_1297.method_5628());
                        String s = class_1657.method_5477().getString();
                        int k = (int)ScoreboardHealthResolver.UAsFloat(class_1657);
                        String s1 = String.format("%.0fm", d0);
                        NotificationHud.GAsW8().RAsVoid("Player Detected", s + " - " + k + "HP - " + s1, NotificationHud.Type_u.WARNING, 10000L);
                        NotificationSound.XVoidOps();
                     } else {
                        this.w.add(class_1297.method_5628());
                     }
                  }
               }
            }

            this.w.retainAll(hashset);
            this.Y.clear();
            this.Y.addAll(hashset);
            this.T = false;
         }
      }
   }

   private boolean kAsBoolean(class_1297 arg1) {
      return arg1 instanceof class_1309
         && (
            arg1 instanceof class_1657 ? this.R.getValue() : (arg1 instanceof class_1569 ? this.P.getValue() : arg1 instanceof class_1429 && this.N.getValue())
         );
   }

   public static int IntegerHelper(class_1309 arg0) {
      if (c == null || !c.isEnabled() || false) {
         return 0;
      } else if (c != null
         && c.isOperational()
         && c.E.pAsBoolean("Outline")
         && c.isInGame()
         && arg0 != Lunexheadles.field_1724
         && arg0.method_5805()
         && c.kAsBoolean(arg0)
         && c.o.contains(arg0.method_5628())) {
         double d0 = Lunexheadles.field_1724.method_5739(arg0);
         return d0 >= c.L.getValue() ? 0 : c.WAsInt(arg0, d0);
      } else {
         return 0;
      }
   }

   private int WAsInt(class_1309 arg1, double arg2) {
      int i = arg1 instanceof class_1657 ? -4221441 : (arg1 instanceof class_1569 ? -943189 : -7677757);
      return this.u.iAsInt(i, arg2, this.L.getValue(), ThemeSettings.sAsDouble(arg1), arg1.method_5628());
   }

   private void zAsVoid(WorldRenderContext arg1) {
      if (this.isEnabled() && true && this.isOperational() && this.isInGame() && this.E.pAsBoolean("3D Box")) {
         float f = Lunexheadles.method_61966().method_60637(false);
         long i = Obf_258fd3b6.RAsLong();

         try {
            for (class_1297 class_1297 : ThemeSettings.jAsList(
               Lunexheadles.field_1687.method_18112(), Lunexheadles.field_1724, this.L.getValue(), this.X.getValue().intValue(), this::kAsBoolean
            )) {
               int j = this.WAsInt((class_1309)class_1297, Lunexheadles.field_1724.method_5739(class_1297));
               class_238 class_238 = ThemeSettings.GAsBox(class_1297, f);
               this.u.AAsVoid(class_238, "Box", j);
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Entity overlay failed", runtimeexception);
         } finally {
            Obf_258fd3b6.aAsVoid("ESP", i);
         }
      }
   }

   private void ItemStackHelper(class_332 arg1, class_9779 arg2) {
      if (this.isOperational() && this.isInGame() && !Lunexheadles.field_1690.field_1842) {
         class_4184 class_4184 = Lunexheadles.field_1773.method_19418();
         Matrix4f matrix4f = XVoidOps.pAsMatrix4f(new Matrix4f());
         int i = Lunexheadles.method_22683().method_4486();
         int j = Lunexheadles.method_22683().method_4502();
         float f = arg2.method_60637(false);
         byte AuraEffectDispatcher = 0;

         for (class_1297 class_1297 : ThemeSettings.jAsList(
            Lunexheadles.field_1687.method_18112(), Lunexheadles.field_1724, this.L.getValue(), this.X.getValue().intValue(), this::kAsBoolean
         )) {
            if (this.u.jAsBoolean() || Lunexheadles.field_1724.method_6057(class_1297)) {
               Obf_37bd83b7.Type_s Obf_37bd83b7$type_s = Obf_37bd83b7.dAsD5_Type_s(ThemeSettings.GAsBox(class_1297, f), class_4184.method_71156(), matrix4f, i, j, AuraEffectDispatcher != 0);
               if (Obf_37bd83b7$type_s != null) {
                  int k = Obf_37bd83b7$type_s.left();
                  int l = Obf_37bd83b7$type_s.top();
                  int i1 = Obf_37bd83b7$type_s.right() - k;
                  int j1 = Obf_37bd83b7$type_s.bottom() - l;
                  class_1309 class_1309 = (class_1309)class_1297;
                  int k1 = this.WAsInt(class_1309, Lunexheadles.field_1724.method_5739(class_1297));
                  if (k1 >>> 24 != 0) {
                     if (this.E.pAsBoolean("Box") || this.E.pAsBoolean("Corners") || this.E.pAsBoolean("Filled")) {
                        if (this.E.pAsBoolean("Filled")) {
                           GuiTextureDrawing.EmptyActionMarker(arg1, k, l, i1, j1, Obf_fb0f88b2.pAsInt(k1, this.u.uAsDouble()));
                        }

                        int l1 = Math.max(1, Math.round(this.u.iAsFloat()));
                        int i2 = this.E.pAsBoolean("Corners") ? Math.max(3, i1 / 4) : i1;
                        int j2 = this.E.pAsBoolean("Corners") ? Math.max(3, j1 / 5) : j1;
                        ArrayList arraylist = new ArrayList();
                        if (!this.E.pAsBoolean("Corners")) {
                           arraylist.add(new int[]{k, l, i1, l1});
                           arraylist.add(new int[]{k, l + j1 - l1, i1, l1});
                           arraylist.add(new int[]{k, l, l1, j1});
                           arraylist.add(new int[]{k + i1 - l1, l, l1, j1});
                        } else {
                           for (int k2 = 0; k2 < 2; k2++) {
                              for (int l2 = 0; l2 < 2; l2++) {
                                 arraylist.add(new int[]{k2 == 0 ? k : k + i1 - i2, l2 == 0 ? l : l + j1 - l1, i2, l1});
                                 arraylist.add(new int[]{k2 == 0 ? k : k + i1 - l1, l2 == 0 ? l : l + j1 - j2, l1, j2});
                              }
                           }
                        }

                        for (Object oAint : arraylist) {
                           int[] aint = (int[])oAint;
                           GuiTextureDrawing.EmptyActionMarker(arg1, aint[0] - 1, aint[1] - 1, aint[2] + 2, aint[3] + 2, -401600234);
                        }

                        for (Object oAint1 : arraylist) {
                           int[] aint1 = (int[])oAint1;
                           GuiTextureDrawing.EmptyActionMarker(arg1, aint1[0], aint1[1], aint1[2], aint1[3], k1);
                        }
                     }

                     if (this.E.pAsBoolean("Skeleton")) {
                        try {
                           this.pAsVoid(arg1, class_1309, f, class_4184, matrix4f, i, j, AuraEffectDispatcher != 0, k1);
                        } catch (RuntimeException runtimeexception) {
                           ClientLog.hAsVoid("ESP", "Skeleton overlay failed", runtimeexception);
                        }
                     }

                     if (this.h.getValue()) {
                        int i4 = this.z.getValue().intValue();
                        int j4 = k - i4 - 5;
                        if (j4 < 4) {
                           j4 = Math.min(i - i4 - 2, k + i1 + 5);
                        }

                        double d0 = ThemeSettings.sAsDouble(class_1309);
                        int k4 = (int)Math.round(j1 * d0);
                        GuiTextureDrawing.EmptyActionMarker(arg1, j4 - 1, l - 1, i4 + 2, j1 + 2, -267382506);
                        GuiTextureDrawing.EmptyActionMarker(arg1, j4, l, i4, j1, -13420994);
                        int l4 = d0 < 0.5 ? Obf_fb0f88b2.xAsInt(-44442, -10660, d0 * 2.0) : Obf_fb0f88b2.xAsInt(-10660, -10951269, (d0 - 0.5) * 2.0);
                        GuiTextureDrawing.EmptyActionMarker(arg1, j4, l + j1 - k4, i4, k4, l4);
                        if (class_1309.method_6067() > 0.0F) {
                           int i3 = Math.round(j1 * Math.min(1.0F, class_1309.method_6067() / Math.max(1.0F, class_1309.method_6063())));
                           GuiTextureDrawing.EmptyActionMarker(arg1, j4 - 3, l + j1 - i3, 2, i3, -10660);
                        }

                        if (this.I.getValue()) {
                           String s = (int)Math.ceil(ScoreboardHealthResolver.UAsFloat(class_1309)) + " HP";
                           int j3 = TextDrawing.nAsInt(s);
                           int k3 = Math.max(1, Math.min(i - j3 - 3, j4));
                           int l3 = Math.min(j - 12, l + j1 + 3);
                           GuiTextureDrawing.EmptyActionMarker(arg1, k3 - 2, l3 - 1, j3 + 4, 11, -401600234);
                           TextDrawing.EmptyActionMarker(arg1, s, k3, l3, -1);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void pAsVoid(class_332 arg1, class_1309 arg2, float arg3, class_4184 arg4, Matrix4f arg5, int arg6, int arg7, boolean arg8, int arg9) {
      class_243 class_243 = arg2.method_30950(arg3);
      double d0 = arg2.method_17682();
      double PDoubleOps = arg2.method_17681();
      double d2 = Math.toRadians(class_3532.method_17821(arg3, arg2.field_6220, arg2.field_6283));
      class_243 class_243x = new class_243(-Math.sin(d2), 0.0, Math.cos(d2));
      class_243 class_243xx = new class_243(Math.cos(d2), 0.0, Math.sin(d2));
      double d3 = arg2.field_42108.method_48572(arg3) * 0.6662;
      double VoidPredicate3 = Math.min(1.0F, arg2.field_42108.method_48570(arg3));
      double Obf_37bd83b7 = Math.cos(d3) * 1.4 * VoidPredicate3;
      double d6 = Math.cos(d3) * VoidPredicate3;
      class_243 class_243xxx = class_243.method_1031(0.0, d0 * 0.375, 0.0);
      class_243 class_243xxxx = class_243.method_1031(0.0, d0 * 0.75, 0.0);
      class_243 class_243xxxxx = class_243.method_1031(0.0, d0 * 0.6875, 0.0);
      class_243 class_243xxxxxx = class_243xxxxx.method_1019(class_243xx.method_1021(PDoubleOps * 0.55));
      class_243 class_243xxxxxxx = class_243xxxxx.method_1019(class_243xx.method_1021(-PDoubleOps * 0.55));
      class_243 class_243xxxxxxxx = class_243xxx.method_1019(class_243xx.method_1021(PDoubleOps * 0.18));
      class_243 class_243xxxxxxxxx = class_243xxx.method_1019(class_243xx.method_1021(-PDoubleOps * 0.18));
      class_243[][] aclass_243 = new class_243[][]{
         {class_243xxx, class_243xxxx},
         {class_243xxxxxx, class_243xxxxxxx},
         {class_243xxxxxxxx, class_243xxxxxxxxx},
         {class_243xxxxxx, NAsVec3d(class_243xxxxxx, class_243x, d0 * 0.3125, d6)},
         {class_243xxxxxxx, NAsVec3d(class_243xxxxxxx, class_243x, d0 * 0.3125, -d6)},
         {class_243xxxxxxxx, NAsVec3d(class_243xxxxxxxx, class_243x, d0 * 0.375, -Obf_37bd83b7)},
         {class_243xxxxxxxxx, NAsVec3d(class_243xxxxxxxxx, class_243x, d0 * 0.375, Obf_37bd83b7)}
      };
      class_243 class_243xxxxxxxxxx = arg4.method_71156();
      ArrayList<lol.lunexsolutions.Obf_37bd83b7.Type_w> arraylist = new ArrayList<>(aclass_243.length);

      for (class_243[] aclass_2431 : aclass_243) {
         lol.lunexsolutions.Obf_37bd83b7.Type_w Obf_37bd83b7$type_w = lol.lunexsolutions.Obf_37bd83b7.CAsD5_Type_w(aclass_2431[0], aclass_2431[1], class_243xxxxxxxxxx, arg5, arg6, arg7, arg8);
         if (Obf_37bd83b7$type_w != null) {
            arraylist.add(Obf_37bd83b7$type_w);
         }
      }

      lol.lunexsolutions.Obf_37bd83b7.Type_e Obf_37bd83b7$type_e = lol.lunexsolutions.Obf_37bd83b7.vAsD5_Type_e(
         class_243.method_1031(0.0, d0 * 0.875, 0.0), class_243xxxxxxxxxx, arg5, new Vector3f(arg4.method_19336()), arg6, arg7, arg8
      );
      int j = Obf_37bd83b7$type_e == null ? 0 : Math.max(1, Math.round(Obf_37bd83b7$type_e.scale() * (float)d0 * 0.125F));
      int k = Math.max(1, Math.round(this.u.iAsFloat()));
      int l = Obf_fb0f88b2.pAsInt(-401600234, (arg9 >>> 24) / 255.0);

      for (int i1 = 0; i1 < 2; i1++) {
         int i = i1 == 0 ? l : arg9;
         float f = i1 == 0 ? k + 2 : k;

         for (lol.lunexsolutions.Obf_37bd83b7.Type_w Obf_37bd83b7$type_w : arraylist) {
            GuiTextureDrawing.dAsVoid(arg1, Obf_37bd83b7$type_w.x1(), Obf_37bd83b7$type_w.y1(), Obf_37bd83b7$type_w.x2(), Obf_37bd83b7$type_w.y2(), f, i);
         }

         if (Obf_37bd83b7$type_e != null) {
            GuiTextureDrawing.RAsVoid(arg1, Math.round(Obf_37bd83b7$type_e.x()), Math.round(Obf_37bd83b7$type_e.y()), j + (i1 == 0 ? 1 : 0), i);
         }
      }
   }

   private static class_243 NAsVec3d(class_243 arg0, class_243 arg1, double arg2, double arg4) {
      return arg0.method_1019(arg1.method_1021(-Math.sin(arg4) * arg2)).method_1031(0.0, -Math.cos(arg4) * arg2, 0.0);
   }
}
