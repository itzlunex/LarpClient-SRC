package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.ChinaHatFireRenderer;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.EffectDrawBuffers;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.HatMeshLoader;
import lol.lunexsolutions.HornsMeshRenderer;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.ParticleEmitterConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_10017;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_742;
import org.joml.Matrix4f;

public final class ChinaHat extends Module {
   private static ChinaHat v;
   private final ModeSetting g = this.addSetting(new ModeSetting("Mode", "Hat style", "Cone", "Cone", "Kippah", "Crown", "Halo", "Horns"));
   private final ColorSetting Y = this.addSetting(new ColorSetting("Kippah Color", "Skullcap fabric color", -15258800));
   private final ColorSetting D = this.addSetting(new ColorSetting("Star Color", "Star of David embroidery", -7517));
   private final NumberSetting T = this.addSetting(bAsNumberSetting("Kippah Size", "Skullcap radius in blocks", 0.22, 0.15, 0.3, 0.01));
   private final NumberSetting j = this.addSetting(bAsNumberSetting("Kippah Height", "Rounded dome height in blocks", 0.08, 0.03, 0.14, 0.01));
   private final NumberSetting E = this.addSetting(new NumberSetting("Kippah Offset", "Clearance above the head in blocks", 0.005, 0.0, 0.1, 0.005) {
      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, "%.3f", this.getValue());
      }
   });
   private final NumberSetting e = this.addSetting(bAsNumberSetting("Accessory Size", "Crown, halo or horns scale", 1.0, 0.6, 1.4, 0.05));
   private final NumberSetting C = this.addSetting(bAsNumberSetting("Accessory Opacity", "Crown or halo transparency", 1.0, 0.1, 1.0, 0.05));
   private final BooleanSetting z = this.addSetting(new BooleanSetting("Self", "Show your hat in third person", true));
   private final BooleanSetting l = this.addSetting(new BooleanSetting("Other Players", "Local preview on nearby players; never advertises their hats", false));
   private final BooleanSetting x = this.addSetting(new BooleanSetting("Theme Colors", "Use the current theme gradient", true));
   private final ColorSetting I = this.addSetting(new ColorSetting("Top Color", "Cone tip color", -3429889));
   private final ColorSetting P = this.addSetting(new ColorSetting("Rim Color", "Brim color", -8890948));
   private final NumberSetting Q = this.addSetting(new NumberSetting("Radius", "Brim radius in blocks", 0.6, 0.25, 1.0, 0.05));
   private final NumberSetting o = this.addSetting(new NumberSetting("Height", "Cone height in blocks", 0.3, 0.1, 0.7, 0.05));
   private final NumberSetting R = this.addSetting(new NumberSetting("Offset", "Height above the head", 0.04, 0.0, 0.5, 0.01));
   private final NumberSetting J = this.addSetting(new NumberSetting("Opacity", "Hat transparency", 0.65, 0.1, 1.0, 0.05));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Outline", "Fine brim outline", true));
   private final ColorSetting u = this.addSetting(new ColorSetting("Horn Color", "Horn and thorn color", -61184));
   private final BooleanSetting U = this.addSetting(new BooleanSetting("Horn Theme", "Horns use the theme's second color", false));
   private final ColorSetting w = this.addSetting(new ColorSetting("Fire Color", "Outer flames and the horn tips", -42752));
   private final ColorSetting X = this.addSetting(new ColorSetting("Fire Core Color", "Bright inner flames and the hottest tip points", -2304));
   private final BooleanSetting t = this.addSetting(new BooleanSetting("Fire Theme", "Fire uses the theme accent", false));
   private final NumberSetting p = this.addSetting(bAsNumberSetting("Fire Size", "Width and height of the fire between the horns", 1.0, 0.5, 2.0, 0.05));
   private final NumberSetting L = this.addSetting(bAsNumberSetting("Fire Heat", "How fast and high the flames rise", 1.0, 0.5, 2.0, 0.05));
   private List<ChinaHat.Type_k> f = List.of();
   private class_638 y;
   private final Map<Integer, ChinaHatFireRenderer> K = new HashMap<>();
   private long A;
   private long c = -1L;

   public ChinaHat() {
      super("China Hat", "Wear a cone hat, kippah, crown, halo or fiery horns", Category.VISUALS, -1);
      v = this;

      for (Setting setting : new Setting[]{this.Y, this.D, this.T, this.j, this.E}) {
         setting.visibleWhen(() -> this.g.pAsBoolean("Kippah"));
      }

      for (Setting setting1 : new Setting[]{this.x, this.Q, this.o, this.R}) {
         setting1.visibleWhen(() -> this.g.pAsBoolean("Cone"));
      }

      this.e.visibleWhen(() -> this.OAsNu_Type_l() != null || this.gAsBoolean());
      this.C.visibleWhen(() -> this.OAsNu_Type_l() != null);

      for (Setting setting2 : new Setting[]{this.J, this.G}) {
         setting2.visibleWhen(() -> this.OAsNu_Type_l() == null && !this.gAsBoolean());
      }

      for (Setting setting3 : new Setting[]{this.U, this.t, this.p, this.L}) {
         setting3.visibleWhen(this::gAsBoolean);
      }

      this.u.visibleWhen(() -> this.gAsBoolean() && !this.U.getValue());

      for (Setting setting4 : new Setting[]{this.w, this.X}) {
         setting4.visibleWhen(() -> this.gAsBoolean() && !this.t.getValue());
      }

      this.I.visibleWhen(() -> this.g.pAsBoolean("Cone") && !this.x.getValue());
      this.P.visibleWhen(() -> this.g.pAsBoolean("Cone") && !this.x.getValue());
   }

   private static NumberSetting bAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, arg8) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, "%.2f", this.getValue());
         }
      };
   }

   private HatMeshLoader.Type_l OAsNu_Type_l() {
      return this.g.pAsBoolean("Crown") ? HatMeshLoader.Type_l.CROWN : (this.g.pAsBoolean("Halo") ? HatMeshLoader.Type_l.HALO : null);
   }

   private boolean gAsBoolean() {
      return this.g.pAsBoolean("Horns");
   }

   private ChinaHat.Type_y FAsChinaHat_Type_y() {
      int i = this.t.getValue() ? AutoCloseableResource.w : this.w.getValue();
      return new ChinaHat.Type_y(
         this.U.getValue() ? AutoCloseableResource.Q : this.u.getValue(),
         i,
         this.t.getValue() ? HornsMeshRenderer.lAsInt(AutoCloseableResource.w) : this.X.getValue(),
         this.p.getValue(),
         this.L.getValue()
      );
   }

   public Setting<?> XAsSetting() {
      return this.g;
   }

   public Setting<?> WAsSetting() {
      return this.z;
   }

   public static ChinaHat uAsChinaHat() {
      return v;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.GenericVoidOps(
            "ChinaHat", "Cosmetic enabled; mode={}, cached geometry, depth tested; Kippah, Crown, Halo and Horns follow vanilla head pose", this.g.getValue()
         );
      }
   }

   private JsonObject lAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("version", 1);
      jsonobject.addProperty("enabled", this.isOperational() && this.g.pAsBoolean("Cone"));
      jsonobject.addProperty("top", this.x.getValue() ? AutoCloseableResource.w : this.I.getValue());
      jsonobject.addProperty("rim", this.x.getValue() ? AutoCloseableResource.Q : this.P.getValue());
      jsonobject.addProperty("radius", this.Q.getValue());
      jsonobject.addProperty("height", this.o.getValue());
      jsonobject.addProperty("offset", this.R.getValue());
      jsonobject.addProperty("opacity", this.J.getValue());
      jsonobject.addProperty("outline", this.G.getValue());
      return jsonobject;
   }

   public ChinaHat.Type_a VAsChinaHat_Type_a() {
      if (!this.isEnabled() || false) {
         return null;
      } else if (!this.isOperational() || !this.z.getValue()) {
         return null;
      } else if (this.gAsBoolean()) {
         double d2 = this.e.getValue();
         double PDoubleOps = (0.23999999463558197 + ChinaHatFireRenderer.NAsDouble(1.0, this.L.getValue()) * this.p.getValue()) * d2;
         return new ChinaHat.Type_a(false, d2, Math.max(HornsMeshRenderer.XAsDouble(d2), PDoubleOps), 0.0, -1, 0, false, null, this.FAsChinaHat_Type_y());
      } else {
         HatMeshLoader.Type_l hatmeshloader$type_l = this.OAsNu_Type_l();
         if (hatmeshloader$type_l != null) {
            return new ChinaHat.Type_a(
               false,
               this.e.getValue(),
               HatMeshLoader.LAsDouble(hatmeshloader$type_l, this.e.getValue()),
               0.0,
               Obf_fb0f88b2.Obf_fb0f88b2(16777215, this.C.getValue()),
               0,
               false,
               hatmeshloader$type_l
            );
         } else {
            double d0 = this.J.getValue();
            return this.g.pAsBoolean("Kippah")
               ? new ChinaHat.Type_a(
                  true,
                  this.T.getValue(),
                  this.j.getValue(),
                  this.E.getValue(),
                  Obf_fb0f88b2.Obf_fb0f88b2(this.Y.getValue(), d0),
                  Obf_fb0f88b2.Obf_fb0f88b2(this.D.getValue(), d0),
                  this.G.getValue()
               )
               : new ChinaHat.Type_a(
                  false,
                  this.Q.getValue(),
                  this.o.getValue(),
                  this.R.getValue(),
                  Obf_fb0f88b2.Obf_fb0f88b2(this.x.getValue() ? AutoCloseableResource.w : this.I.getValue(), d0),
                  Obf_fb0f88b2.Obf_fb0f88b2(this.x.getValue() ? AutoCloseableResource.Q : this.P.getValue(), d0),
                  this.G.getValue()
               );
         }
      }
   }

   public List<Setting<?>> aAsList() {
      return List.of(this.z, this.l);
   }

   public List<Setting<?>> FAsList() {
      return List.of(this.g, this.x, this.I, this.P, this.Y, this.D, this.U, this.u, this.t, this.w, this.X, this.J, this.C, this.G, this.p, this.L);
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.Q, this.o, this.R, this.T, this.j, this.E, this.e);
   }

   @Override
   public void onDisable() {
      this.f = List.of();
      this.y = null;
      this.K.clear();
      this.c = -1L;
   }

   public void PlayerActionHandler(float arg1) {
      if (this.isEnabled() && true) {
         if (this.y != null && this.y != Lunexheadles.field_1687) {
            this.K.clear();
         }

         this.f = List.of();
         this.y = null;
         this.c = -1L;
         if (!this.isInGame()) {
            this.K.clear();
         } else {
            ArrayList<ChinaHat.Type_k> arraylist = new ArrayList<>();
            JsonObject jsonobject = this.lAsJsonObject();
            jsonobject.addProperty("enabled", this.isEnabled());
            boolean flag = this.g.pAsBoolean("Kippah");
            HatMeshLoader.Type_l hatmeshloader$type_l = this.OAsNu_Type_l();
            HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = this.gAsBoolean() ? HornsMeshRenderer.RAsM5_Type_s() : null;
            ChinaHat.Type_y chinahat$type_y = hornsmeshrenderer$type_s == null ? null : this.FAsChinaHat_Type_y();
            int i = 0;

            for (class_742 class_742 : Lunexheadles.field_1687.method_18456()) {
               if ((
                     class_742 == Lunexheadles.field_1724
                        ? this.isOperational() && this.z.getValue() && !Lunexheadles.field_1690.method_31044().method_31034()
                        : this.isOperational() && this.l.getValue()
                  )
                  && jsonobject.get("enabled").getAsBoolean()) {
                  int j = Obf_fb0f88b2.Obf_fb0f88b2(jsonobject.get("top").getAsInt(), jsonobject.get("opacity").getAsDouble());
                  int k = Obf_fb0f88b2.Obf_fb0f88b2(jsonobject.get("rim").getAsInt(), jsonobject.get("opacity").getAsDouble());
                  if (class_742.method_5805()
                     && !class_742.method_5767()
                     && !class_742.method_7325()
                     && !class_742.method_5681()
                     && !class_742.method_6128()
                     && !class_742.method_20448()
                     && !class_742.method_6113()
                     && !(class_742.method_5858(Lunexheadles.field_1724) > 2304.0)) {
                     if (this.gAsBoolean()) {
                        if (hornsmeshrenderer$type_s != null && (class_742 == Lunexheadles.field_1724 || i++ < 16)) {
                           ChinaHatFireRenderer chinahatfirerenderer = this.K
                              .computeIfAbsent(class_742.method_5628(), arg0 -> new ChinaHatFireRenderer(arg0.intValue()));
                           arraylist.add(
                              new ChinaHat.Type_k(
                                 false,
                                 null,
                                 CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1),
                                 this.e.getValue(),
                                 0.0,
                                 0.0,
                                 -1,
                                 0,
                                 false,
                                 null,
                                 chinahat$type_y,
                                 chinahatfirerenderer
                              )
                           );
                        }
                     } else if (hatmeshloader$type_l != null) {
                        if (class_742 == Lunexheadles.field_1724 || i++ < 16) {
                           arraylist.add(
                              new ChinaHat.Type_k(
                                 false,
                                 null,
                                 CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1),
                                 this.e.getValue(),
                                 0.0,
                                 0.0,
                                 Obf_fb0f88b2.Obf_fb0f88b2(16777215, this.C.getValue()),
                                 0,
                                 false,
                                 hatmeshloader$type_l,
                                 null,
                                 null
                              )
                           );
                        }
                     } else if (flag) {
                        if (class_742 == Lunexheadles.field_1724 || i++ < 16) {
                           double d0 = this.J.getValue();
                           arraylist.add(
                              new ChinaHat.Type_k(
                                 true,
                                 null,
                                 CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1),
                                 this.T.getValue(),
                                 this.j.getValue(),
                                 this.E.getValue(),
                                 Obf_fb0f88b2.Obf_fb0f88b2(this.Y.getValue(), d0),
                                 Obf_fb0f88b2.Obf_fb0f88b2(this.D.getValue(), d0),
                                 this.G.getValue()
                              )
                           );
                        }
                     } else {
                        class_243 class_243 = class_742.method_30950(arg1)
                           .method_1031(0.0, class_742.method_17682() + jsonobject.get("offset").getAsDouble(), 0.0);
                        arraylist.add(
                           new ChinaHat.Type_k(
                              false,
                              class_243,
                              CosmeticSubmissionHandler.oAsEntityRenderState(class_742, arg1),
                              jsonobject.get("radius").getAsDouble(),
                              jsonobject.get("height").getAsDouble(),
                              jsonobject.get("offset").getAsDouble(),
                              j,
                              k,
                              jsonobject.get("outline").getAsBoolean()
                           )
                        );
                     }
                  }
               }
            }

            this.y = Lunexheadles.field_1687;
            this.f = List.copyOf(arraylist);
            this.K.values().removeIf(var1x -> arraylist.stream().noneMatch(var1xxx -> var1xxx.fire == var1x));
         }
      }
   }

   public void LAsVoid(EffectGeometryRenderer arg1, float arg2) {
      if (this.isEnabled() && true) {
         this.A++;
         if (this.y == Lunexheadles.field_1687) {
            arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
            double d0 = JDoubleOps.RDoubleOps();
            byte AuraEffectDispatcher = 0;

            for (ChinaHat.Type_k chinahat$type_k : this.f) {
               if (chinahat$type_k.horns != null) {
                  if (AuraEffectDispatcher != 0
                     || (
                           AuraEffectDispatcher = (byte)(
                              HornsMeshRenderer.XAsBoolean(chinahat$type_k.horns.horn(), chinahat$type_k.horns.fire(), chinahat$type_k.horns.core()) ? 1 : 0
                           )
                        )
                        != 0) {
                     Matrix4f matrix4f = chinahat$type_k.model == null ? null : arg1.zAsMatrix4f(chinahat$type_k.model, chinahat$type_k.radius);
                     if (matrix4f != null) {
                        chinahat$type_k.fire.M.set(matrix4f);
                        chinahat$type_k.fire.q = this.c = this.A;
                     }
                  }
               } else if (chinahat$type_k.accessory != null) {
                  if (chinahat$type_k.model != null) {
                     arg1.QAsVoid(chinahat$type_k.model, chinahat$type_k.accessory, chinahat$type_k.radius, (chinahat$type_k.top >>> 24) / 255.0);
                  }
               } else if (chinahat$type_k.kippah && chinahat$type_k.model != null) {
                  arg1.dAsVoid(
                     chinahat$type_k.model,
                     chinahat$type_k.radius,
                     chinahat$type_k.height,
                     chinahat$type_k.offset,
                     chinahat$type_k.top,
                     chinahat$type_k.rim,
                     chinahat$type_k.outline
                  );
               } else if (!chinahat$type_k.kippah) {
                  arg1.UAsVoid(
                     chinahat$type_k.model,
                     chinahat$type_k.base,
                     chinahat$type_k.radius,
                     chinahat$type_k.height,
                     chinahat$type_k.offset,
                     chinahat$type_k.top,
                     chinahat$type_k.rim,
                     chinahat$type_k.outline
                  );
               }
            }

            for (ChinaHat.Type_k chinahat$type_k1 : this.f) {
               if (chinahat$type_k1.fire != null && chinahat$type_k1.fire.q == this.A) {
                  arg1.zAsVoid(
                     chinahat$type_k1.fire,
                     chinahat$type_k1.fire.M,
                     chinahat$type_k1.radius,
                     chinahat$type_k1.horns.size(),
                     chinahat$type_k1.horns.heat(),
                     chinahat$type_k1.horns.fire(),
                     chinahat$type_k1.horns.core(),
                     d0
                  );
               }
            }
         }
      }
   }

   public boolean jAsBoolean() {
      return this.isEnabled() && true ? this.isOperational() && this.y == Lunexheadles.field_1687 && this.c == this.A : false;
   }

   public void QAsVoid(EffectGeometryRenderer arg1, EffectDrawBuffers arg2) {
      if (this.isEnabled() && true && this.jAsBoolean()) {
         for (ChinaHat.Type_k chinahat$type_k : this.f) {
            if (chinahat$type_k.fire != null && chinahat$type_k.fire.q == this.A) {
               arg1.ZAsVoid(chinahat$type_k.fire.M, chinahat$type_k.radius);
            }
         }

         for (ChinaHat.Type_k chinahat$type_k1 : this.f) {
            if (chinahat$type_k1.fire != null && chinahat$type_k1.fire.q == this.A) {
               arg1.pAsVoid(chinahat$type_k1.fire, chinahat$type_k1.horns.fire(), chinahat$type_k1.horns.core(), 0.6);
            }
         }

         arg2.EmptyActionMarker();
      }
   }

   public record Type_a(
      boolean kippah, double radius, double height, double offset, int top, int rim, boolean outline, HatMeshLoader.Type_l accessory, ChinaHat.Type_y horns
   ) {
      public Type_a(boolean arg1, double arg2, double arg4, double arg6, int arg8, int arg9, boolean arg10) {
         this(arg1, arg2, arg4, arg6, arg8, arg9, arg10, null, null);
      }

      public Type_a(boolean arg1, double arg2, double arg4, double arg6, int arg8, int arg9, boolean arg10, HatMeshLoader.Type_l arg11) {
         this(arg1, arg2, arg4, arg6, arg8, arg9, arg10, arg11, null);
      }

      public double rise() {
         return this.offset + this.height;
      }

      public String label() {
         return this.horns != null ? "Horns" : (this.accessory != null ? this.accessory.m : (this.kippah ? "Kippah" : "Cone"));
      }
   }

   private record Type_k(
      boolean kippah,
      class_243 base,
      class_10017 model,
      double radius,
      double height,
      double offset,
      int top,
      int rim,
      boolean outline,
      HatMeshLoader.Type_l accessory,
      ChinaHat.Type_y horns,
      ChinaHatFireRenderer fire
   ) {
      Type_k(boolean arg1, class_243 arg2, class_10017 arg3, double arg4, double arg6, double arg8, int arg10, int arg11, boolean arg12) {
         this(arg1, arg2, arg3, arg4, arg6, arg8, arg10, arg11, arg12, null, null, null);
      }
   }

   public record Type_y(int horn, int fire, int core, double size, double heat) {
   }
}
