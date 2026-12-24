package com.larpclient;

public final class SoundHelper {
   private final SkyPreset N;
   private int w;

   public SoundHelper(SkyPreset arg1) {
      this.N = arg1;
      this.w = arg1.ordinal();
   }

   public SkyPreset VAsB4() {
      return SkyPreset.values()[this.w];
   }

   public SkyPreset wAsB4() {
      return this.N;
   }

   public void lAsVoid(int arg1) {
      this.w = Math.clamp((long)arg1, 0, SkyPreset.values().length - 1);
   }

   public void fAsVoid(int arg1) {
      this.lAsVoid(this.w + Integer.signum(arg1));
   }

   public SkyPreset AAsB4() {
      return this.N;
   }

   public SkyPreset tAsB4() {
      return this.VAsB4();
   }
}
