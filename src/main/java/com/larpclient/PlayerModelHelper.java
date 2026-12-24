package com.larpclient;

import net.minecraft.class_243;

public final class PlayerModelHelper {
   private PlayerModelHelper.Type_a r;
   private boolean E;
   private boolean V;
   private class_243 z;

   public void xAsVoid() {
      this.r = null;
      this.E = this.V = false;
      this.z = null;
   }

   public PlayerModelHelper.Type_u IAsMd_Type_u(PlayerModelHelper.Type_a arg1) {
      PlayerModelHelper.Type_u md$type_u = this.MAsMd_Type_u(arg1);
      if (arg1.eligible && arg1.grounded && this.E) {
         this.z = arg1.position;
      }

      return md$type_u;
   }

   public PlayerModelHelper.Type_u MAsMd_Type_u(PlayerModelHelper.Type_a arg1) {
      if (this.r != null
         && this.r.world == arg1.world
         && this.r.player == arg1.player
         && arg1.eligible
         && this.r.eligible
         && !(this.r.position.method_1025(arg1.position) > 16.0)) {
         PlayerModelHelper.Type_u md$type_u = PlayerModelHelper.Type_u.NONE;
         if (arg1.grounded) {
            if (this.E && this.V) {
               md$type_u = new PlayerModelHelper.Type_u(PlayerModelHelper.Type_p.LAND, arg1.position);
            }

            this.E = true;
            this.V = false;
            this.z = null;
         } else if (this.E) {
            if (this.z != null && arg1.position.field_1351 > this.z.field_1351 + 0.001) {
               md$type_u = new PlayerModelHelper.Type_u(PlayerModelHelper.Type_p.JUMP, this.z);
            }

            this.V = this.V | this.r.position.method_1025(arg1.position) > 1.0E-6;
            this.z = null;
         }

         this.r = arg1;
         return md$type_u;
      } else {
         this.xAsVoid();
         this.r = arg1;
         return PlayerModelHelper.Type_u.NONE;
      }
   }

   public static boolean vAsBoolean(String arg0, PlayerModelHelper.Type_p arg1) {
      return arg1 != PlayerModelHelper.Type_p.NONE && (arg0.equals("Both") || arg0.equals(arg1 == PlayerModelHelper.Type_p.JUMP ? "Jump" : "Land"));
   }

   public record Type_a(Object world, Object player, class_243 position, boolean grounded, boolean eligible) {
   }

   public static enum Type_p {
      NONE,
      JUMP,
      LAND;
   }

   public record Type_u(PlayerModelHelper.Type_p event, class_243 source) {
      public static final PlayerModelHelper.Type_u NONE = new PlayerModelHelper.Type_u(PlayerModelHelper.Type_p.NONE, class_243.field_1353);
   }
}
