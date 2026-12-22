package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.GuiTextureDrawing;
import lol.lunexsolutions.TextDrawing;
import lol.lunexsolutions.ThemeSettings;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.Obf_37bd83b7;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.XVoidOps;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2589;
import net.minecraft.class_2595;
import net.minecraft.class_2601;
import net.minecraft.class_2608;
import net.minecraft.class_2611;
import net.minecraft.class_2614;
import net.minecraft.class_2619;
import net.minecraft.class_2627;
import net.minecraft.class_2636;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2818;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3719;
import net.minecraft.class_3720;
import net.minecraft.class_3723;
import net.minecraft.class_3866;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4482;
import net.minecraft.class_638;
import net.minecraft.class_7716;
import net.minecraft.class_8172;
import net.minecraft.class_8887;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class StorageESP extends Module {
   private final BooleanSetting a = this.addSetting(new BooleanSetting("Chests", "Highlight regular and trapped chests", true));
   private final BooleanSetting h = this.addSetting(new BooleanSetting("Ender Chests", "Highlight ender chests", true));
   private final BooleanSetting n = this.addSetting(new BooleanSetting("Shulkers", "Highlight shulker boxes", true));
   private final BooleanSetting w = this.addSetting(new BooleanSetting("Barrels", "Highlight barrels", false));
   private final BooleanSetting t = this.addSetting(new BooleanSetting("Spawners", "Highlight mob spawners", true));
   private final BooleanSetting F = this.addSetting(new BooleanSetting("Hoppers", "Highlight hoppers", false));
   private final BooleanSetting D = this.addSetting(new BooleanSetting("Furnaces", "Highlight furnaces", false));
   private final BooleanSetting H = this.addSetting(new BooleanSetting("Blast Furnaces", "Highlight blast furnaces", false));
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Smokers", "Highlight smokers", false));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Dispensers", "Highlight dispensers", false));
   private final BooleanSetting o = this.addSetting(new BooleanSetting("Droppers", "Highlight droppers", false));
   private final BooleanSetting i = this.addSetting(new BooleanSetting("Crafters", "Highlight crafters", false));
   private final BooleanSetting g = this.addSetting(new BooleanSetting("Brewing Stands", "Highlight brewing stands", false));
   private final BooleanSetting U = this.addSetting(new BooleanSetting("Beehives", "Highlight beehives", false));
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Decorated Pots", "Highlight decorated pots", false));
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Chiseled Bookshelves", "Highlight chiseled bookshelves", false));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Jukeboxes", "Highlight jukeboxes", false));
   private final NumberSetting G = this.addSetting(new NumberSetting("Range", "Loaded storage scan radius", 64.0, 16.0, 128.0, 8.0));
   private final NumberSetting V = this.addSetting(new NumberSetting("Max Blocks", "Nearest storage blocks drawn", 256.0, 16.0, 512.0, 16.0));
   private final ModeSetting I = this.addSetting(new ModeSetting("Mode", "Storage highlight style", "Filled", "Box", "Corners", "Filled"));
   private final BooleanSetting x = this.addSetting(new BooleanSetting("Labels", "Show storage names above highlighted blocks", true));
   private final NumberSetting B = this.addSetting(
      new NumberSetting("Label Range", "Maximum name-tag distance, within the storage scan range", 128.0, 16.0, 128.0, 8.0)
   );
   private final NumberSetting R = this.addSetting(new NumberSetting("Max Labels", "Nearest storage name tags drawn", 64.0, 1.0, 128.0, 1.0));
   private final NumberSetting r = this.addSetting(new NumberSetting("Label Scale", "Name-tag size on screen, the same AtEStateHelper every distance", 1.0, 0.5, 2.0, 0.1));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Label Icons", "Show the block item beside each storage name", true));
   private final BooleanSetting y = this.addSetting(new BooleanSetting("Hide Overlaps", "Skip farther name tags that would cover nearer ones", true));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Boxes", "Draw storage highlight boxes", true));
   private final BooleanSetting Z = this.addSetting(new BooleanSetting("Tracers", "Draw lines to selected storage blocks", false));
   private final ModeSetting d = this.addSetting(
      new ModeSetting("Tracer Origin", "Start AtEStateHelper the camera crosshair or player feet", "Crosshair", "Crosshair", "Feet")
   );
   private final NumberSetting P = this.addSetting(new NumberSetting("Tracer Range", "Maximum line distance, within scan range", 64.0, 16.0, 128.0, 8.0));
   private final NumberSetting N = this.addSetting(new NumberSetting("Max Tracers", "Nearest selected storage lines drawn", 64.0, 1.0, 128.0, 1.0));
   private final ThemeSettings z = new ThemeSettings(var1x -> this.addSetting(var1x));
   private final List<class_2586> c = new ArrayList<>();
   private final Map<class_2248, class_1799> m = new HashMap<>();
   private class_638 X;
   private int T;
   private static StorageESP K;
   private static boolean l;
   private static final int Q = 16;
   private static final int k = 12;

   public StorageESP() {
      super("StorageESP", "Highlight storage blocks", Category.RENDER, -1);

      for (Setting setting : List.of(this.B, this.R, this.r, this.W, this.y)) {
         setting.visibleWhen(this.x::getValue);
      }

      for (Setting setting1 : List.of(this.d, this.P, this.N)) {
         setting1.visibleWhen(this.Z::getValue);
      }

      this.I.visibleWhen(this.s::getValue);
      this.z
         .DAsVoid(
            () -> this.s.getValue() || this.Z.getValue() || this.x.getValue(),
            () -> this.s.getValue() || this.Z.getValue(),
            () -> this.s.getValue() || this.Z.getValue() || this.x.getValue(),
            () -> this.s.getValue() && this.I.pAsBoolean("Filled")
         );

      for (Setting setting2 : this.WAsList()) {
         ((BooleanSetting)setting2).onChanged(var1x -> this.ZAsVoid());
      }

      this.G.onChanged(var1x -> this.ZAsVoid());
      this.V.onChanged(var1x -> this.ZAsVoid());
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)var1x -> this.PlayerActionHandler());
      K = this;
      if (!l) {
         l = true;
         HudElementRegistry.addLast(class_2960.method_60655("lunexsolutions", "storage_esp_labels"), (arg0, var1x) -> K.Obf_863015af(arg0, var1x));
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.T = 0;
         this.c.clear();
         this.X = null;
         ClientLog.XVoidOps("ESP", "StorageESP enabled; received loaded storage only, tracers={}", this.Z.getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XVoidOps("ESP", "StorageESP cleanup; discarded {} cached blocks", this.c.size());
      this.c.clear();
      this.m.clear();
      this.X = null;
   }

   public List<Setting<?>> WAsList() {
      return List.of(this.a, this.h, this.n, this.w, this.t, this.F, this.D, this.H, this.C, this.v, this.o, this.i, this.g, this.U, this.E, this.f, this.u);
   }

   public List<Setting<?>> bAsList() {
      return List.of(this.G, this.V);
   }

   public List<Setting<?>> DAsList() {
      return List.of(this.G, this.s, this.I, this.x, this.Z, this.d);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.V, this.B, this.R, this.P, this.N);
   }

   public List<Setting<?>> wAsList() {
      return List.of(this.Z, this.d, this.P, this.N);
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.s, this.I);
   }

   public List<Setting<?>> AAsList() {
      ArrayList arraylist = new ArrayList<>(this.z.TAsList());
      arraylist.addAll(this.z.OAsList());
      arraylist.addAll(this.z.qAsList());
      arraylist.addAll(List.of(this.r, this.W, this.y));
      return List.copyOf(arraylist);
   }

   private void ZAsVoid() {
      this.T = 0;
      this.c.clear();
   }

   public static class_243 HAsVec3d(class_243 arg0, Quaternionf arg1, class_243 arg2, String arg3) {
      if (arg3.equals("Feet")) {
         return arg2.method_1031(0.0, 0.1, 0.0);
      } else {
         Vector3f vector3f = new Vector3f(0.0F, 0.0F, -1.0F).rotate(arg1);
         return arg0.method_1031(vector3f.x * 0.5, vector3f.y * 0.5, vector3f.z * 0.5);
      }
   }

   public List<Setting<?>> EAsList() {
      return List.of(this.x, this.B, this.R, this.r, this.W, this.y);
   }

   public static String CAsString(class_2586 arg0) {
      return arg0.method_11010().method_26204().method_9518().getString();
   }

   public static class_2338 GAsBlockPos(class_2586 arg0) {
      class_2680 class_2680 = arg0.method_11010();
      return class_2680.method_26204() instanceof class_2281
            && class_2680.method_28498(class_2281.field_10770)
            && class_2680.method_11654(class_2281.field_10770) != class_2745.field_12569
         ? class_2281.method_72581(arg0.method_11016(), class_2680)
         : null;
   }

   public static String pAsString(class_2586 arg0, boolean arg1) {
      return arg1 ? CAsString(arg0) + " x2" : CAsString(arg0);
   }

   public static String wAsString(String arg0, double arg1) {
      String s = (int)arg1 + "m";
      return arg0 != null && !arg0.isBlank() ? arg0 + " · " + s : s;
   }

   private boolean FAsBoolean(class_2586 arg1) {
      if (arg1 instanceof class_2608) {
         return this.o.getValue();
      } else {
         return arg1 instanceof class_2601
            ? this.v.getValue()
            : arg1 instanceof class_2595 && this.a.getValue()
               || arg1 instanceof class_2611 && this.h.getValue()
               || arg1 instanceof class_2627 && this.n.getValue()
               || arg1 instanceof class_3719 && this.w.getValue()
               || arg1 instanceof class_2636 && this.t.getValue()
               || arg1 instanceof class_2614 && this.F.getValue()
               || arg1 instanceof class_3866 && this.D.getValue()
               || arg1 instanceof class_3720 && this.H.getValue()
               || arg1 instanceof class_3723 && this.C.getValue()
               || arg1 instanceof class_8887 && this.i.getValue()
               || arg1 instanceof class_2589 && this.g.getValue()
               || arg1 instanceof class_4482 && this.U.getValue()
               || arg1 instanceof class_8172 && this.E.getValue()
               || arg1 instanceof class_7716 && this.f.getValue()
               || arg1 instanceof class_2619 && this.u.getValue();
      }
   }

   @Override
   public void onTick() {
      if (true && this.isInGame()) {
         if (this.X != Lunexheadles.field_1687) {
            this.c.clear();
            this.X = Lunexheadles.field_1687;
            this.T = 0;
         }

         int i = this.T;
         this.T = ((this.T) + (1));
         if (((i % 10) == 0 ? 1 : 0) != 0) {
            this.c.clear();
            int j = (int)Math.ceil(this.G.getValue() / 16.0) + 1;
            class_1923 class_1923 = Lunexheadles.field_1724.method_31476();

            for (int k = ((class_1923.field_9181) - (j)); k <= class_1923.field_9181 + j; k++) {
               for (int l = class_1923.field_9180 - j; l <= class_1923.field_9180 + j; l++) {
                  class_2818 class_2818 = Lunexheadles.field_1687.method_2935().method_21730(k, l);
                  if (class_2818 != null) {
                     for (class_2586 class_2586 : class_2818.method_12214().values()) {
                        if (!class_2586.method_11015()
                           && this.FAsBoolean(class_2586)
                           && Lunexheadles.field_1724.method_5707(class_243.method_24953(class_2586.method_11016())) <= this.G.getValue() * this.G.getValue()) {
                           this.c.add(class_2586);
                        }
                     }
                  }
               }
            }

            this.c.sort(Comparator.comparingDouble(arg0 -> Lunexheadles.field_1724.method_5707(class_243.method_24953(arg0.method_11016()))));
            if (((this.c.size()) <= (this.V.getValue().intValue()) ? 1 : 0) == 0) {
               this.c.subList(this.V.getValue().intValue(), this.c.size()).clear();
            }
         }
      }
   }

   private boolean ZAsBoolean(class_2586 arg1) {
      if (!arg1.method_11015() && this.FAsBoolean(arg1)) {
         class_2338 class_2338 = arg1.method_11016();
         class_2818 class_2818 = Lunexheadles.field_1687.method_2935().method_21730(class_2338.method_10263() >> 4, class_2338.method_10260() >> 4);
         return class_2818 != null && class_2818.method_12214().get(class_2338) == arg1;
      } else {
         return false;
      }
   }

   private class_238 JAsBox(class_2586 arg1) {
      class_2338 class_2338 = arg1.method_11016();
      class_265 class_265 = arg1.method_11010().method_26218(Lunexheadles.field_1687, class_2338);
      return (class_265.method_1110() ? new class_238(0.0, 0.0, 0.0, 1.0, 1.0, 1.0) : class_265.method_1107()).method_996(class_2338).method_1014(0.003);
   }

   private int wAsInt(class_2586 arg1, double arg2) {
      int i = arg1 instanceof class_2636 ? -943189 : (arg1 instanceof class_2611 ? -5071873 : (arg1 instanceof class_2627 ? -1400362 : -1521772));
      return this.z.iAsInt(i, arg2, this.G.getValue(), 1.0, arg1.method_11016().hashCode());
   }

   private void PlayerActionHandler() {
      if (this.isEnabled() && true && this.isRuntimeActive() && this.isInGame() && this.X == Lunexheadles.field_1687) {
         try {
            int i = 0;
            int j = 0;
            class_4184 class_4184 = Lunexheadles.field_1773.method_19418();
            class_243 class_243 = this.Z.getValue()
               ? HAsVec3d(class_4184.method_71156(), class_4184.method_23767(), Lunexheadles.field_1724.method_73189(), this.d.getValue())
               : null;

            for (class_2586 class_2586 : this.c) {
               if (this.ZAsBoolean(class_2586)) {
                  double d0 = Lunexheadles.field_1724.method_73189().method_1022(class_243.method_24953(class_2586.method_11016()));
                  if (!(d0 >= this.G.getValue())) {
                     if (i++ >= this.V.getValue().intValue()) {
                        break;
                     }

                     class_238 class_238 = this.JAsBox(class_2586);
                     int k = this.wAsInt(class_2586, d0);
                     if (this.s.getValue()) {
                        this.z.AAsVoid(class_238, this.I.getValue(), k);
                     }

                     if (class_243 != null && d0 <= this.P.getValue() && j++ < this.N.getValue().intValue() && k >>> 24 != 0) {
                        this.z.IAsVoid(class_243, class_238.method_1005(), k);
                     }
                  }
               }
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Storage overlay failed", runtimeexception);
         }
      }
   }

   private void Obf_863015af(class_332 arg1, class_9779 arg2) {
      if (this.x.getValue() && this.isRuntimeActive() && this.isInGame() && this.X == Lunexheadles.field_1687 && !Lunexheadles.field_1690.field_1842) {
         long i = Obf_258fd3b6.RAsLong();

         try {
            class_4184 class_4184 = Lunexheadles.field_1773.method_19418();
            class_243 class_243 = class_4184.method_71156();
            Matrix4f matrix4f = XVoidOps.pAsMatrix4f(new Matrix4f());
            Vector3f vector3f = class_4184.method_23767().transform(new Vector3f(0.0F, 1.0F, 0.0F));
            int j = Lunexheadles.method_22683().method_4486();
            int k = Lunexheadles.method_22683().method_4502();
            byte AuraEffectDispatcher = 0;
            float f = this.r.getValue().floatValue();
            int l = this.R.getValue().intValue();
            HashSet hashset = new HashSet();
            ArrayList<float[]> arraylist = new ArrayList<>();
            ArrayList arraylist1 = new ArrayList();

            for (class_2586 class_2586 : this.c) {
               if (arraylist1.size() >= l) {
                  break;
               }

               if (this.ZAsBoolean(class_2586)) {
                  class_2338 class_2338 = class_2586.method_11016();
                  double d0 = Lunexheadles.field_1724.method_73189().method_1022(class_243.method_24953(class_2338));
                  if (!(d0 >= this.G.getValue()) && !(d0 > this.B.getValue())) {
                     class_2338 class_2338x = GAsBlockPos(class_2586);
                     class_238 class_238 = this.JAsBox(class_2586);
                     if (class_2338x != null) {
                        if (hashset.contains(class_2338x)) {
                           continue;
                        }

                        if (Lunexheadles.field_1687.method_8321(class_2338x) instanceof class_2595 class_2595 && this.ZAsBoolean(class_2595)) {
                           class_238 = class_238.method_991(this.JAsBox(class_2595));
                        } else {
                           class_2338x = null;
                        }
                     }

                     hashset.add(class_2338);
                     class_243 class_243x = new class_243(
                        (class_238.field_1323 + class_238.field_1320) / 2.0, class_238.field_1325 + 0.25, (class_238.field_1321 + class_238.field_1324) / 2.0
                     );
                     Obf_37bd83b7.Type_e Obf_37bd83b7$type_e = Obf_37bd83b7.vAsD5_Type_e(class_243x, class_243, matrix4f, vector3f, j, k, AuraEffectDispatcher != 0);
                     if (Obf_37bd83b7$type_e != null) {
                        int i1 = this.wAsInt(class_2586, d0);
                        double PDoubleOps = (i1 >>> 24) / 255.0;
                        if (!(PDoubleOps < 0.03) && (this.z.jAsBoolean() || !this.DAsBoolean(class_243, class_243x, class_2338, class_2338x))) {
                           String s = class_2586 instanceof class_2636 class_2636 ? this.JAsString(class_2636) : null;
                           String s2 = TextDrawing.sAsString(pAsString(class_2586, class_2338x != null), 160, TextDrawing.Type_x.MEDIUM);
                           String s1 = wAsString(s, d0);
                           class_1799 class_1799 = this.W.getValue() ? this.LAsItemStack(class_2586) : net.minecraft.class_1799.field_8037;
                           int j1 = 7
                              + (class_1799.method_7960() ? 0 : 16)
                              + TextDrawing.qAsInt(s2, TextDrawing.Type_x.MEDIUM)
                              + 6
                              + TextDrawing.nAsInt(s1)
                              + 6;
                           float f1 = Obf_37bd83b7$type_e.x() - j1 * f / 2.0F;
                           float f2 = Obf_37bd83b7$type_e.y() - 16.0F * f;
                           float[] afloat = new float[]{f1, f2, f1 + j1 * f, f2 + 16.0F * f};
                           if (!this.y.getValue()
                              || !arraylist.stream()
                                 .anyMatch(
                                    var1x -> afloat[0] < var1x[2] + 1.0F
                                       && afloat[2] + 1.0F > var1x[0]
                                       && afloat[1] < var1x[3] + 1.0F
                                       && afloat[3] + 1.0F > var1x[1]
                                 )) {
                              arraylist.add(afloat);
                              arraylist1.add(new StorageESP.Type_l(Obf_37bd83b7$type_e.x(), Obf_37bd83b7$type_e.y(), j1, s2, s1, class_1799, i1, PDoubleOps));
                           }
                        }
                     }
                  }
               }
            }

            for (int k1 = arraylist1.size() - 1; k1 >= 0; k1--) {
               this.ItemStackHelper(arg1, (StorageESP.Type_l)arraylist1.get(k1), f);
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.hAsVoid("ESP", "Storage name tags failed", runtimeexception);
         } finally {
            Obf_258fd3b6.aAsVoid("StorageESP labels", i);
         }
      }
   }

   private void ItemStackHelper(class_332 arg1, StorageESP.Type_l arg2, float arg3) {
      arg1.method_51448().pushMatrix();

      try {
         arg1.method_51448().translate(arg2.x(), arg2.y()).scale(arg3).translate(-arg2.width() / 2.0F, -16.0F);
         GuiTextureDrawing.EmptyActionMarker(arg1, 0, 0, arg2.width(), 16, Obf_fb0f88b2.pAsInt(-435154666, arg2.alpha()));
         GuiTextureDrawing.EmptyActionMarker(arg1, 0, 0, 2, 16, arg2.color());
         int i = 7;
         if (!arg2.icon().method_7960()) {
            if (arg2.alpha() > 0.5) {
               arg1.method_51448().pushMatrix();
               arg1.method_51448().translate(i, 2.0F).scale(0.75F);
               arg1.method_51427(arg2.icon(), 0, 0);
               arg1.method_51448().popMatrix();
            }

            i += 16;
         }

         TextDrawing.oAsVoid(arg1, arg2.name(), i, 4, Obf_fb0f88b2.pAsInt(-854792, arg2.alpha()), TextDrawing.Type_x.MEDIUM);
         i += TextDrawing.qAsInt(arg2.name(), TextDrawing.Type_x.MEDIUM) + 6;
         TextDrawing.EmptyActionMarker(arg1, arg2.detail(), i, 4, Obf_fb0f88b2.pAsInt(-6511697, arg2.alpha()));
      } finally {
         arg1.method_51448().popMatrix();
      }
   }

   private boolean DAsBoolean(class_243 arg1, class_243 arg2, class_2338 arg3, class_2338 arg4) {
      class_3965 class_3965 = Lunexheadles.field_1687.method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, Lunexheadles.field_1724));
      return class_3965.method_17783() != class_240.field_1332 ? false : !class_3965.method_17777().equals(arg3) && !class_3965.method_17777().equals(arg4);
   }

   private class_1799 LAsItemStack(class_2586 arg1) {
      return this.m.computeIfAbsent(arg1.method_11010().method_26204(), arg0 -> new class_1799(arg0.method_8389()));
   }

   private String JAsString(class_2636 arg1) {
      try {
         class_1297 class_1297 = arg1.method_11390().method_8283(Lunexheadles.field_1687, arg1.method_11016());
         return class_1297 == null ? null : class_1297.method_5864().method_5897().getString();
      } catch (RuntimeException runtimeexception) {
         ClientLog.hAsVoid("ESP", "Spawner mob name unavailable; tag shows the block name", runtimeexception);
         return null;
      }
   }

   private record Type_l(float x, float y, int width, String name, String detail, class_1799 icon, int color, double alpha) {
   }
}
