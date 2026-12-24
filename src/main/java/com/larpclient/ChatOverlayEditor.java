package com.larpclient;

import com.larpclient.module.ViewModel;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_332;

public final class ChatOverlayEditor {
   private static final long g = 750000000L;
   private final BooleanSupplier A;
   private class_1268 O;
   private class_1268 K;
   private ViewModelCameraData.Type_w E;
   private double Z;
   private double Q;
   private double o;
   private double N;
   private double M;
   private boolean k;
   private long e;

   public ChatOverlayEditor() {
      this(() -> {
         ProfileManager profilemanager = LarpClient.CAsLarpClient().fAsBo();
         return profilemanager.kAsBoolean(profilemanager.ZAsString());
      });
   }

   public ChatOverlayEditor(BooleanSupplier arg1) {
      this.A = arg1;
   }

   private static ViewModel MAsViewModel() {
      ViewModel viewmodel = ViewModel.qAsViewModel();
      return viewmodel != null && viewmodel.isRuntimeActive() ? viewmodel : null;
   }

   public boolean SAsBoolean() {
      return this.K != null;
   }

   public class_1268 BAsHand() {
      return this.O;
   }

   private class_1268 QAsHand(double arg1, double arg3) {
      if (this.O != null && GAsBoolean(this.O, arg1, arg3)) {
         return this.O;
      } else {
         for (class_1268 class_1268 : class_1268.values()) {
            if (GAsBoolean(class_1268, arg1, arg3)) {
               return class_1268;
            }
         }

         return null;
      }
   }

   private static boolean GAsBoolean(class_1268 arg0, double arg1, double arg3) {
      ViewModelCameraData.Type_w li$type_w = ViewModelCameraData.YAsLi_Type_w(arg0);
      return li$type_w != null && li$type_w.contains(arg1, arg3);
   }

   public boolean uAsBoolean(double arg1, double arg3, int arg5) {
      ViewModel viewmodel = MAsViewModel();
      if (this.SAsBoolean()) {
         return true;
      } else {
         class_1268 class_1268 = viewmodel == null ? null : this.QAsHand(arg1, arg3);
         if (class_1268 == null) {
            this.vAsVoid();
            return false;
         } else if (arg5 == 0) {
            this.E = ViewModelCameraData.YAsLi_Type_w(class_1268);
            this.O = this.K = class_1268;
            this.Z = arg1;
            this.Q = arg3;
            this.o = viewmodel.HAsDouble(class_1268);
            this.N = viewmodel.NAsDouble(class_1268);
            ClientLog.XAsVoid("ViewModel", "Dragging {} in chat", BAsString(class_1268));
            return true;
         } else if (arg5 == 1) {
            this.O = class_1268;
            viewmodel.UAsVoid(class_1268);
            this.EAsVoid();
            this.WAsVoid();
            ClientLog.XAsVoid("ViewModel", "Reset {} size and position from chat", BAsString(class_1268));
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean OAsBoolean(double arg1, double arg3, int arg5) {
      if (this.SAsBoolean() && arg5 == 0) {
         ViewModel viewmodel = MAsViewModel();
         if (viewmodel == null) {
            this.OAsVoid();
            return true;
         } else if (this.E == null) {
            return true;
         } else {
            double d0 = (arg1 - this.Z) * this.E.unitsPerPixelX() * (this.E.left() ? -1 : 1);
            double d1 = -(arg3 - this.Q) * this.E.unitsPerPixelY();
            viewmodel.IAsVoid(this.K, this.o + d0, this.N + d1);
            this.EAsVoid();
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean sAsBoolean(int arg1) {
      if (this.SAsBoolean() && arg1 == 0) {
         this.OAsVoid();
         return true;
      } else {
         return false;
      }
   }

   public boolean rAsBoolean(double arg1, double arg3, double arg5) {
      ViewModel viewmodel = MAsViewModel();
      if (viewmodel != null && this.O != null && GAsBoolean(this.O, arg1, arg3)) {
         this.M += arg5;
         int i = (int)this.M;
         if (i != 0) {
            this.M -= i;
            viewmodel.WAsVoid(this.O, i);
            this.EAsVoid();
         }

         return true;
      } else {
         return false;
      }
   }

   public void vAsVoid() {
      if (this.SAsBoolean()) {
         this.OAsVoid();
      }

      this.O = null;
      this.M = 0.0;
   }

   public void rAsVoid(boolean arg1) {
      if (!arg1 && this.SAsBoolean()) {
         this.OAsVoid();
      }
   }

   public void NAsVoid() {
      this.vAsVoid();
      this.WAsVoid();
   }

   private void OAsVoid() {
      this.K = null;
      this.E = null;
      this.WAsVoid();
   }

   private void EAsVoid() {
      this.k = true;
      this.e = System.nanoTime();
   }

   private void WAsVoid() {
      if (this.k) {
         if (this.A.getAsBoolean()) {
            this.k = false;
            ClientLog.XAsVoid("ViewModel", "Saved chat hand placement to the active profile");
         } else {
            ClientLog.oAsVoid("ViewModel", "Hand placement save failed; retrying on the next edit or when chat closes");
         }
      }
   }

   public void sAsVoid(class_332 arg1, int arg2, int arg3, boolean arg4) {
      ViewModel viewmodel = MAsViewModel();
      if (viewmodel == null) {
         if (this.O != null || this.SAsBoolean()) {
            this.vAsVoid();
         }
      } else {
         if (this.k && !this.SAsBoolean() && System.nanoTime() - this.e > 750000000L) {
            this.WAsVoid();
         }

         class_1268 class_1268 = !arg4 && !this.SAsBoolean() ? this.QAsHand(arg2, arg3) : null;
         HandChamsOutline.gAsVoid(this.O, class_1268);

         for (class_1268 class_1268x : class_1268.values()) {
            ViewModelCameraData.Type_w li$type_w = ViewModelCameraData.YAsLi_Type_w(class_1268x);
            if (li$type_w != null && (class_1268x == this.O || class_1268x == class_1268)) {
               String s = BAsString(class_1268x) + " " + String.format(Locale.ROOT, "%.2fx", viewmodel.RAsDouble(class_1268x));
               int i = li$type_w.y() > 16 ? li$type_w.y() - 13 : li$type_w.y() + li$type_w.height() + 3;
               FontTextRenderer.fAsVoid(arg1, s, Math.max(2, li$type_w.x()), i, 10.0, class_1268x == this.O ? -1 : -1325400065);
               if (class_1268x == this.O && !this.SAsBoolean()) {
                  FontTextRenderer.fAsVoid(
                     arg1,
                     "Drag to move, scroll to resize, right-click to reset",
                     Math.max(2, li$type_w.x()),
                     li$type_w.y() > 16 ? i - 11 : i + 11,
                     9.0,
                     -1694498817
                  );
               }
            }
         }
      }
   }

   private static String BAsString(class_1268 arg0) {
      return arg0 == class_1268.field_5810 ? "Offhand" : "Main hand";
   }
}
