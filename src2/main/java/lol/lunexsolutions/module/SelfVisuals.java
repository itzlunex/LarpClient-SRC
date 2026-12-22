package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.EntityHaloEffect;
import lol.lunexsolutions.EntityMaterialRenderer;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.ai;
import lol.lunexsolutions.bd;
import java.util.List;
import net.minecraft.class_10042;
import net.minecraft.class_10055;

public final class SelfVisuals extends Module {
   private static SelfVisuals j;
   public final ModeSetting z = this.addSetting(
      new ModeSetting(
         "Style",
         "Player material",
         "Rainbow Outline",
         "Rainbow Outline",
         "Hologram",
         "Comets",
         "Outline",
         "Liquid Glass",
         "Solid",
         "Glow",
         "Metallic",
         "Camo",
         "Marble",
         "Glitter",
         "Ghost"
      )
   );
   public final NumberSetting Y = this.addSetting(new NumberSetting("Rainbow Speed", "Cycles per second", 0.18, 0.0, 2.0, 0.01));
   public final ModeSetting U = this.addSetting(new ModeSetting("Direction", "Gradient flow", "Downward", "Downward", "Upward", "Horizontal", "Static"));
   public final NumberSetting M = this.addSetting(new NumberSetting("Gradient Scale", "Rainbow cycles per block", 0.5, 0.1, 2.0, 0.05));
   public final NumberSetting n = this.addSetting(new NumberSetting("Saturation", "Rainbow saturation", 0.62, 0.0, 1.0, 0.02));
   public final NumberSetting K = this.addSetting(new NumberSetting("Brightness", "Rainbow brightness", 0.95, 0.1, 1.0, 0.025));
   public final NumberSetting r = this.addSetting(new NumberSetting("Model Opacity", "Body opacity", 1.0, 0.05, 1.0, 0.05));
   public final BooleanSetting t = this.addSetting(new BooleanSetting("Outline", "Screen-space silhouette outline", true));
   public final ColorSetting o = this.addSetting(new ColorSetting("Outline Color", "Silhouette border", -1));
   public final NumberSetting b = this.addSetting(new NumberSetting("Outline Thickness", "Screen pixels", 1.5, 0.5, 5.0, 0.5));
   public final NumberSetting C = this.addSetting(new NumberSetting("Outline Opacity", "Border opacity", 0.7, 0.0, 1.0, 0.05));
   public final BooleanSetting k = this.addSetting(new BooleanSetting("Outline Bloom", "Soft halo outside border", false));
   public final BooleanSetting I = this.addSetting(new BooleanSetting("Model Bloom", "Explicit body glow", false));
   public final BooleanSetting c = this.addSetting(new BooleanSetting("Affect Cape", "Apply Rainbow Outline to your Minecraft cape", false));
   public final NumberSetting w = this.addSetting(new NumberSetting("Comet Size", "Core radius in blocks", 0.055, 0.025, 0.12, 0.005));
   public final NumberSetting T = this.addSetting(new NumberSetting("Orbit Speed", "Orbits per second", 0.32, 0.05, 1.2, 0.01));
   public final NumberSetting v = this.addSetting(new NumberSetting("Orbit Radius", "Blocks; kept outside the current body", 0.52, 0.3, 1.0, 0.01));
   public final NumberSetting Q = this.addSetting(new NumberSetting("Trail Length", "Seconds of previous orbit positions", 0.24, 0.08, 0.6, 0.01));
   public final NumberSetting A = this.addSetting(new NumberSetting("Glow Intensity", "Halo and trail brightness", 1.0, 0.2, 2.0, 0.05));
   public final BooleanSetting S = this.addSetting(new BooleanSetting("Comet Bloom", "Submit comets to the shared bloom pass", true));
   public final BooleanSetting N = this.addSetting(new BooleanSetting("Theme Colors", "Use current theme accents for comets", true));
   public final ColorSetting D = this.addSetting(new ColorSetting("Comet Color", "Core and trail head", bd.w));
   public final ColorSetting H = this.addSetting(new ColorSetting("Tail Color", "Faded trail end", bd.Q));
   public final NumberSetting a = this.addSetting(new NumberSetting("Glass Opacity", "Liquid surface opacity", 0.62, 0.1, 1.0, 0.02));
   public final NumberSetting W = this.addSetting(new NumberSetting("Refraction Strength", "Screen displacement in pixels", 3.5, 0.0, 12.0, 0.25));
   public final NumberSetting G = this.addSetting(new NumberSetting("Surface Flow", "Fluid surface motion speed", 0.65, 0.0, 2.0, 0.05));
   public final NumberSetting g = this.addSetting(new NumberSetting("Gloss", "Broad soft reflections to tight highlights", 0.78, 0.0, 1.0, 0.02));
   public final NumberSetting P = this.addSetting(new NumberSetting("Edge Highlight", "Viewing-angle surface highlights", 0.8, 0.0, 1.0, 0.02));
   public final NumberSetting l = this.addSetting(new NumberSetting("Iridescence", "Mild viewing-angle interference", 0.18, 0.0, 1.0, 0.02));
   public final BooleanSetting i = this.addSetting(new BooleanSetting("Enhanced Refraction", "Local scene refraction where effects quality permits", true));
   public final BooleanSetting s = this.addSetting(new BooleanSetting("Theme Palette", "Use current theme accents for chams colors", false));
   public final ColorSetting m = this.addSetting(new ColorSetting("Primary Color", "Main chams color", -15814));
   public final ColorSetting e = this.addSetting(new ColorSetting("Secondary Color", "Pattern, vein and shadow color", -14018044));
   public final NumberSetting V = this.addSetting(new NumberSetting("Shading", "Flat color to fully lit faces", 0.6, 0.0, 1.0, 0.05));
   public final NumberSetting u = this.addSetting(new NumberSetting("Pattern Scale", "Pattern cells per skin area", 1.0, 0.25, 4.0, 0.05));
   public final NumberSetting X = this.addSetting(new NumberSetting("Pattern Speed", "Pattern drift and twinkle cycles per second", 0.25, 0.0, 2.0, 0.05));
   private static final List<String> y = List.of("Solid", "Glow", "Metallic", "Camo", "Marble", "Glitter", "Ghost");
   public final BooleanSetting p = this.addSetting(new BooleanSetting("Affect Armor", "Apply material to armor", false));
   public final BooleanSetting f = this.addSetting(new BooleanSetting("Affect Held Items", "Apply material to equipped items", false));
   public final BooleanSetting F = this.addSetting(new BooleanSetting("First Person Arms", "Apply material to arms independently of held items", false));
   public final BooleanSetting Z = this.addSetting(new BooleanSetting("Third Person", "Style the local player in third person", true));

   public boolean YAsBoolean() {
      return this.z.pAsBoolean("Liquid Glass");
   }

   public boolean DAsBoolean() {
      return y.contains(this.z.getValue());
   }

   private boolean TAsBoolean() {
      return this.z.pAsBoolean("Camo") || this.z.pAsBoolean("Marble") || this.z.pAsBoolean("Glitter");
   }

   public int pAsInt() {
      return this.s.getValue() ? bd.w : this.m.getValue();
   }

   public int gAsInt() {
      return this.s.getValue() ? bd.Q : this.e.getValue();
   }

   public CosmeticSubmissionHandler.Type_n rAsO0_Type_n() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(17) == 2045754153) {
         String sx = this.z.getValue();

         return switch (sx) {
            case "Rainbow Outline" -> CosmeticSubmissionHandler.Type_n.RAINBOW;
            case "Hologram" -> CosmeticSubmissionHandler.Type_n.HOLOGRAM;
            case "Liquid Glass" -> CosmeticSubmissionHandler.Type_n.GLASS;
            case "Solid" -> CosmeticSubmissionHandler.Type_n.CHAMS_SOLID;
            case "Glow" -> CosmeticSubmissionHandler.Type_n.CHAMS_GLOW;
            case "Metallic" -> CosmeticSubmissionHandler.Type_n.CHAMS_METALLIC;
            case "Camo" -> CosmeticSubmissionHandler.Type_n.CHAMS_CAMO;
            case "Marble" -> CosmeticSubmissionHandler.Type_n.CHAMS_MARBLE;
            case "Glitter" -> CosmeticSubmissionHandler.Type_n.CHAMS_GLITTER;
            case "Ghost" -> CosmeticSubmissionHandler.Type_n.CHAMS_GHOST;
            default -> null;
         };
      } else {
         return null;
      }
   }

   public double hAsDouble() {
      return this.YAsBoolean() ? this.a.getValue() : this.r.getValue();
   }

   public boolean VAsBoolean() {
      return !this.z.pAsBoolean("Comets") && !this.z.pAsBoolean("Outline");
   }

   public boolean MAsBoolean() {
      return this.VAsBoolean() || this.z.pAsBoolean("Outline");
   }

   public boolean KAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(18) == 680558509 ? this.z.pAsBoolean("Rainbow Outline") && this.c.getValue() : false;
   }

   public SelfVisuals() {
      super("SelfVisuals", "Style your player with colors and comets", Category.VISUALS, -1);
      j = this;

      for (Setting setting : new Setting[]{this.Y, this.U, this.M, this.n, this.K}) {
         setting.visibleWhen(() -> this.z.pAsBoolean("Rainbow Outline"));
      }

      this.Y.visibleWhen(() -> this.z.pAsBoolean("Rainbow Outline") && !this.U.pAsBoolean("Static"));

      for (Setting setting1 : new Setting[]{this.o, this.b, this.C, this.k}) {
         setting1.visibleWhen(() -> this.MAsBoolean() && this.t.getValue());
      }

      this.c.visibleWhen(() -> this.z.pAsBoolean("Rainbow Outline"));
      this.s.visibleWhen(this::DAsBoolean);
      this.m.visibleWhen(() -> this.DAsBoolean() && !this.s.getValue());
      this.e.visibleWhen(() -> (this.TAsBoolean() || this.z.pAsBoolean("Metallic")) && !this.s.getValue());
      this.V.visibleWhen(() -> this.DAsBoolean() && !this.z.pAsBoolean("Glow") && !this.z.pAsBoolean("Ghost"));
      this.u.visibleWhen(this::TAsBoolean);
      this.X.visibleWhen(this::TAsBoolean);

      for (Setting setting2 : new Setting[]{this.r, this.t, this.I, this.p, this.f, this.F}) {
         setting2.visibleWhen(this::VAsBoolean);
      }

      this.r.visibleWhen(() -> this.VAsBoolean() && !this.YAsBoolean());
      this.f.visibleWhen(() -> this.VAsBoolean() && !this.YAsBoolean());

      for (Setting setting3 : new Setting[]{this.a, this.G, this.g, this.P, this.l, this.i}) {
         setting3.visibleWhen(this::YAsBoolean);
      }

      this.W.visibleWhen(() -> this.YAsBoolean() && this.i.getValue());
      this.t.visibleWhen(this::MAsBoolean);

      for (Setting setting4 : new Setting[]{this.w, this.T, this.v, this.Q, this.A, this.S, this.N}) {
         setting4.visibleWhen(() -> this.z.pAsBoolean("Comets"));
      }

      this.D.visibleWhen(() -> this.z.pAsBoolean("Comets") && !this.N.getValue());
      this.H.visibleWhen(() -> this.z.pAsBoolean("Comets") && !this.N.getValue());
      this.z.onChanged(arg0 -> {
         ai.uAsVoid();
         ClientLog.GAsVoid("SelfVisuals", "Style: {}", arg0);
      });
   }

   public List<Setting<?>> CAsList() {
      return List.of(this.z, this.Z, this.t, this.p, this.f, this.F, this.c);
   }

   public List<Setting<?>> LAsList() {
      return List.of(
         this.M,
         this.n,
         this.K,
         this.s,
         this.m,
         this.e,
         this.V,
         this.u,
         this.r,
         this.o,
         this.b,
         this.C,
         this.k,
         this.I,
         this.w,
         this.A,
         this.S,
         this.N,
         this.D,
         this.H,
         this.a,
         this.g,
         this.P,
         this.l
      );
   }

   public List<Setting<?>> ZAsList() {
      return List.of(this.U, this.Y, this.X, this.T, this.v, this.Q, this.G);
   }

   public List<Setting<?>> aAsList() {
      return List.of(this.i, this.W);
   }

   public static SelfVisuals zAsSelfVisuals() {
      return j;
   }

   public boolean tAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(19) == 2100028800
         ? SharedRenderEffects.RAsBoolean()
            && SharedRenderEffects.ZAsBoolean("SelfVisuals")
            && this.isOperational()
            && (!this.YAsBoolean() || PlayerModel.hAsPlayerModel() == null || !PlayerModel.hAsPlayerModel().zAsBoolean())
            && this.Z.getValue()
            && this.isInGame()
            && !mc.field_1690.method_31044().method_31034()
         : false;
   }

   public static boolean HAsBoolean(class_10042 arg0) {
      if (j != null && j.isEnabled() && RecoveredRuntimeOperations.m2(20) == 462131849) {
         SelfVisuals selfvisuals = j;
         return selfvisuals != null
            && selfvisuals.tAsBoolean()
            && selfvisuals.VAsBoolean()
            && SharedRenderEffects.BAsBoolean(arg0)
            && (!selfvisuals.YAsBoolean() || EntityMaterialRenderer.YAsBoolean())
            && arg0 instanceof class_10055 class_10055
            && class_10055.field_53528 == getMc().field_1724.method_5628();
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(21) != 1967970918) {
         throw new AuthorizationChangedException();
      } else {
         ai.uAsVoid();
         ClientLog.GAsVoid("SelfVisuals", "Style: {}; third-person: {}; first-person arms: {}", this.z.getValue(), this.Z.getValue(), this.F.getValue());
      }
   }

   @Override
   public void onDisable() {
      ai.uAsVoid();
      CosmeticSubmissionHandler.XAsVoid();
      EntityHaloEffect.aAsVoid();
   }
}
