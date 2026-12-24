package com.larpclient;

import net.minecraft.class_238;

public record PlacementSearchMode(int storage, int utilities, int crafted, int altered, int dedicated, int sampleY, String clue, class_238 bounds, int enderChests) {
   public static final PlacementSearchMode EMPTY = new PlacementSearchMode(0, 0, 0, 0, 0, 0, "");

   public PlacementSearchMode(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, String arg7, class_238 arg8) {
      this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, 0);
   }

   public PlacementSearchMode(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, String arg7) {
      this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, null);
   }

   public boolean qualifies(String arg1, int arg2, int arg3) {
      return this.qualifies(arg1, arg2, arg3, 1);
   }

   public boolean qualifies(String arg1, int arg2, int arg3, int arg4) {
      if (this.dedicated > this.enderChests || this.enderChests >= arg4) {
         return true;
      } else if (arg1.equals("Conservative")) {
         return false;
      } else {
         return this.storage >= arg2 && this.utilities >= arg3
            ? true
            : arg1.equals("Broad") && this.storage >= Math.max(2, arg2 / 2) && (this.utilities > 0 || this.crafted >= 16 || this.altered >= 4);
      }
   }

   public int weight() {
      return Math.min(this.dedicated, 8) * 32
         + Math.min(this.storage, 32) * 3
         + Math.min(this.utilities, 16) * 2
         + Math.min(this.crafted, 32) / 4
         + Math.min(this.altered, 8);
   }

   public String describe() {
      String s = this.storage + " storage, " + this.utilities + " utility";
      if (this.enderChests > 0) {
         s = s + ", " + this.enderChests + " ender chests";
      }

      if (this.crafted > 0) {
         s = s + ", " + this.crafted + " crafted";
      }

      if (this.altered > 0) {
         s = s + ", " + this.altered + " terrain clues";
      }

      return (this.dedicated > 0 ? this.clue + " · " : "Possible build · ") + s + " · Y:" + this.sampleY;
   }
}
