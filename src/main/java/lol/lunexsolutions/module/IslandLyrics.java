package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.IslandLyricsPreview;
import lol.lunexsolutions.LyricsController;
import net.minecraft.class_332;

public final class IslandLyrics extends Module {
   private static IslandLyrics N;
   private final IslandLyricsPreview D = new IslandLyricsPreview();
   private LyricsController s;

   public IslandLyrics() {
      super(
         "Island Lyrics",
         "The current Spotify lyric line in a movable pill. Song title, artist, album and duration are sent to LRCLIB to find lyrics.",
         Category.RENDER,
         -1
      );
      N = this;
   }

   public static IslandLyrics zAsIslandLyrics() {
      return N;
   }

   public static boolean cAsBoolean() {
      return N != null && Aura.isOperational();
   }

   public static boolean tAsBoolean() {
      return N != null && Aura.isEnabled() && true ? N != null && Aura.yAsBoolean() : false;
   }

   @Override
   public String getStatus() {
      return this.s == null ? "Play a song in Spotify desktop" : this.s.kAsWk_Type_r().status();
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.eAsVoid();
         this.s = LyricsController.oAsWk(this);
         ClientLog.GenericVoidOps("IslandLyrics", "Island Lyrics enabled; whole cue lines in the HUD element, shared Spotify worker");
      }
   }

   @Override
   public void onDisable() {
      this.eAsVoid();
      ClientLog.XVoidOps("IslandLyrics", "Released the shared Spotify worker and reset the pill");
   }

   private void eAsVoid() {
      if (this.s != null) {
         LyricsController.eAsVoid(this);
         this.s = null;
      }

      this.D.ChunkRegionHelper();
   }

   public boolean yAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.s != null && this.D.oAsBoolean(this.s.kAsWk_Type_r(), System.nanoTime())
         : false;
   }

   public void WAsVoid(class_332 arg1, int arg2, int arg3, int arg4, boolean arg5) {
      long i = System.nanoTime();
      if (arg5) {
         this.D.NAsVoid(arg1, arg2, arg3, arg4, i);
      } else if (this.isRuntimeActive() && this.s != null) {
         this.D.Obf_863015af(arg1, arg2, arg3, arg4, this.s.kAsWk_Type_r(), i);
      }
   }
}
