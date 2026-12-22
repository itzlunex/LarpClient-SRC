package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LyricsController;
import lol.lunexsolutions.WorldTextRenderer;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.BlockRaycastHelper;
import lol.lunexsolutions.N8CAsBolean;
import lol.lunexsolutions.QuaternionDoubleMath;
import lol.lunexsolutions.XVoidOps;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.joml.Quaterniond;
import org.joml.Vector3d;

public final class WorldLyrics extends Module {
   private static final double x = 0.75;
   private static WorldLyrics O;
   private final ModeSetting W = this.addSetting(new ModeSetting("Style", "Fixed plane tilt for new lyric lines", "Calm", "Calm", "Floating", "Dreamy"));
   private final ModeSetting P = this.addSetting(new ModeSetting("Motion", "How letters enter, move while sung and leave", "Pop", "Pop", "Wave", "Fade"));
   private final NumberSetting F = this.addSetting(new NumberSetting("Density", "Length and amount of fading lyric trail", 16.0, 4.0, 32.0, 1.0));
   private final NumberSetting M = this.addSetting(new NumberSetting("Size", "World text size", 1.0, 0.5, 2.0, 0.1));
   private final ColorSetting e = this.addSetting(new ColorSetting("Color", "Lyric tint", -724993));
   private final BooleanSetting z = this.addSetting(new BooleanSetting("Gradient", "Flow the lyric tint into the client accent color", true));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Glow", "Soft text bloom", true));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Through Walls", "Keep lyrics visible behind blocks and entities", true));
   private final N8CAsBolean w = new N8CAsBolean();
   private final QuaternionDoubleMath f = new QuaternionDoubleMath();
   private final Quaterniond m = new Quaterniond();
   private LyricsController r;
   private WorldTextRenderer o;
   private Object g;
   private Object n;
   private boolean Z;
   private boolean I;
   private long t;
   private double c;

   public WorldLyrics() {
      super(
         "WorldLyrics",
         "Whole Spotify lyric lines spawn near your crosshair, travel with you and animate letter by letter. Song title, artist, album and duration are sent to LRCLIB to find lyrics.",
         Category.VISUALS,
         -1
      );
      O = this;
   }

   public static WorldLyrics TAsWorldLyrics() {
      return O;
   }

   @Override
   public String getDisplayName() {
      return "Spotify World Lyrics";
   }

   @Override
   public String getStatus() {
      return this.r == null ? "Play a song in Spotify desktop" : this.r.kAsWk_Type_r().status();
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.wAsVoid();
         this.r = LyricsController.oAsWk(this);
         ClientLog.GenericVoidOps(
            "WorldLyrics",
            "Spotify World Lyrics enabled; motion="
               + this.P.getValue()
               + ", throughWalls="
               + this.d.getValue()
               + ", lines follow the player with fixed birth orientation"
         );
      }
   }

   @Override
   public void onDisable() {
      this.wAsVoid();
   }

   public void wAsVoid() {
      if (this.r != null) {
         LyricsController.eAsVoid(this);
         this.r = null;
      }

      this.WAsVoid();
      ClientLog.XVoidOps("WorldLyrics", "Stopped playback worker and released world text resources");
   }

   public void WAsVoid() {
      this.w.iAsVoid();
      this.f.QuaternionDoubleMath();
      if (this.o != null) {
         this.o.close();
         this.o = null;
      }

      this.g = this.n = null;
      this.I = this.Z = false;
      this.t = 0L;
      this.c = 0.0;
   }

   public void gAsVoid(class_12075 arg1) {
      if (this.isEnabled() && true) {
         this.I = this.Z = false;
         class_310 class_310 = getMc();
         if (this.isRuntimeActive() && this.isInGame() && this.getPlayer().method_5805()) {
            if (this.g != class_310.field_1687 || this.n != class_310.field_1724) {
               this.WAsVoid();
               this.g = class_310.field_1687;
               this.n = class_310.field_1724;
               ClientLog.GenericVoidOps(
                  "WorldLyrics",
                  "Lyric planes initialized; player-following placement, per-letter motion, "
                     + (this.d.getValue() ? "drawn through blocks" : "native scene depth with surface-aware birth")
               );
            }

            long i = System.nanoTime();
            double d0 = this.t == 0L ? 0.0 : Math.clamp((i - this.t) / 1.0E9, 0.0, 0.1);
            this.t = i;
            if (class_310.method_1493()) {
               d0 = 0.0;
            }

            this.c += d0;
            this.f.nAsVoid(this.F.getValue().intValue());
            if (!class_310.method_1493() && this.r != null) {
               boolean flag = this.w.CAsBoolean(this.r.kAsWk_Type_r(), i);
               if (this.w.fAsBoolean()) {
                  this.f.QuaternionDoubleMath();
               }

               if (flag || this.w.fAsBoolean()) {
                  if (!this.w.BoxListHelper().isEmpty()) {
                     this.f.XVoidOps(this.d.getValue() ? 8.0 : this.gAsDouble(arg1));
                  }

                  this.f.Obf_863015af(this.w.BoxListHelper(), this.w.AAsInt());
               }
            }

            if (this.o == null) {
               this.o = new WorldTextRenderer();
            }

            double PDoubleOps = this.W.pAsBoolean("Floating") ? 1.5 : (this.W.pAsBoolean("Dreamy") ? 2.2 : 0.65);
            List<QuaternionDoubleMath.Type_x> list = this.f
               .ModuleKeyList(
                  arg1.field_63078.field_1352,
                  arg1.field_63078.field_1351,
                  arg1.field_63078.field_1350,
                  this.m.set(arg1.field_63081),
                  1.0F / XVoidOps.CAsMatrix4fc().m00(),
                  1.0F / XVoidOps.CAsMatrix4fc().m11(),
                  this.M.getValue(),
                  PDoubleOps,
                  d0,
                  this.o::mAsInt
               );
            int j = this.P.pAsBoolean("Pop") ? 1 : (this.P.pAsBoolean("Wave") ? 2 : 0);
            int k = this.z.getValue() ? AutoCloseableResource.w | 0xFF000000 : 0;
            List list1 = list.stream()
               .map(
                  var3x -> new WorldTextRenderer.Type_d(
                     var3x.text(),
                     var3x.x(),
                     var3x.y(),
                     var3x.z(),
                     var3x.scale(),
                     Obf_fb0f88b2.pAsInt(this.e.getValue(), j == 0 ? var3x.opacity() : 1.0),
                     (float)var3x.qx(),
                     (float)var3x.MatrixStackHelper(),
                     (float)var3x.qz(),
                     (float)var3x.qw(),
                     true,
                     j == 0 && k == 0 ? null : new WorldTextRenderer.Type_c(j, Math.min(1.0, var3x.age() / 0.75), var3x.exit(), this.c, k)
                  )
               )
               .toList();
            this.o.nAsVoid(list1, arg1);
            this.I = !list1.isEmpty();
            this.Z = this.I && this.R.getValue();
         }
      }
   }

   private double gAsDouble(class_12075 arg1) {
      Vector3d vector3d = new Vector3d(0.0, 0.0, -1.0).rotate(this.m.set(arg1.field_63081)).normalize();
      class_243 class_243 = arg1.field_63078.method_1031(vector3d.x * 7.99, vector3d.y * 7.99, vector3d.z * 7.99);
      BlockRaycastHelper.Type_l BlockRaycastHelper$type_l = BlockRaycastHelper.AAsLq_Type_l(getMc().field_1687, arg1.field_63078, class_243);
      return BlockRaycastHelper$type_l == null ? 8.0 : Math.max(0.6, arg1.field_63078.method_1022(BlockRaycastHelper$type_l.point()) - 0.35);
   }

   public boolean jAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.Z && this.o != null && this.o.TAsBoolean()
         : false;
   }

   public void pAsVoid(class_4587 arg1, class_12075 arg2, boolean arg3) {
      if (this.isEnabled()
         && true
         && this.isRuntimeActive()
         && this.I
         && this.o != null
         && this.g == getMc().field_1687
         && (!arg3 || this.Z)) {
         this.o.EmptyActionMarker(arg1, arg2, this.d.getValue(), !arg3, arg3 ? 0.3 : 1.0);
      }
   }

   public void PlayerActionHandler() {
      if (this.o != null) {
         this.o.GenericVoidOps();
      }
   }
}
