package com.larpclient;

import com.larpclient.module.NumberSetting;
import com.larpclient.module.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;

public final class HudWidgetSettings {
   private final List<GuiWidget> V = new ArrayList<>();
   private final Runnable y;
   private final Runnable b;
   private HudBounds.Type_p x;
   private HudRenderer.Type_m Z;
   private GuiWidget l;
   private boolean B;
   private double w;
   private double P;
   private int t;
   private final SmoothValue h = new SmoothValue(0.0);

   public HudWidgetSettings(Runnable arg1, Runnable arg2) {
      this.y = arg1;
      this.b = arg2;
   }

   public boolean rAsBoolean() {
      return this.x != null;
   }

   public HudBounds.Type_p lAsD7_Type_p() {
      return this.x;
   }

   public void KAsVoid() {
      this.V.clear();
      this.x = null;
      this.l = null;
      this.B = false;
      this.t = 0;
   }

   public void YAsVoid() {
      if (this.rAsBoolean()) {
         for (GuiWidget guiwidget : this.V) {
            guiwidget.hAsVoid();
         }

         this.V.clear();
         this.x = null;
         this.l = null;
         this.B = false;
         this.t = 0;
         this.b.run();
      }
   }

   public void EAsVoid(int arg1, int arg2, int arg3, int arg4) {
      this.YAsVoid();
      this.Z = null;

      for (HudRenderer.Type_m hudrenderer$type_m : HudRenderer.S) {
         ActionButton actionbutton = new ActionButton(HudRenderer.XAsString(hudrenderer$type_m.a), () -> {
            int i = !HudRenderer.HAsBoolean(hudrenderer$type_m) ? 1 : 0;
            HudRenderer.IAsVoid(hudrenderer$type_m, i != 0);
            this.y.run();
            this.b.run();
            GuiSounds.rAsVoid(i != 0 ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
         });
         actionbutton.a = null;
         actionbutton.F = 22;
         this.V.add(actionbutton);
      }

      this.KAsVoid(arg1, arg2, 220, arg3, arg4);
   }

   public void zAsVoid(HudRenderer.Type_m arg1, int arg2, int arg3, int arg4, int arg5) {
      this.YAsVoid();
      this.Z = arg1;
      NumberSetting numbersetting = new NumberSetting("Widget Size", "Scale this HUD widget", arg1.BAsDouble(), 0.5, 2.5, 0.02);
      numbersetting.onChanged(var2x -> {
         arg1.iAsVoid(var2x);
         this.y.run();
      });
      this.V.add(new SettingWidget(numbersetting, true));

      for (Setting setting : HudRenderer.HAsList(arg1)) {
         this.V.add(new SettingWidget(setting, true));
      }

      ActionButton actionbutton = new ActionButton("Hide widget", () -> {
         arg1.xAsVoid(true);
         this.y.run();
         this.YAsVoid();
      });
      ActionButton actionbutton1 = new ActionButton("Reset placement", () -> {
         arg1.AAsVoid();
         this.y.run();
         this.b.run();
      });
      this.V.add(actionbutton);
      this.V.add(actionbutton1);
      this.KAsVoid(arg2, arg3, 252, arg4, arg5);
      GuiSounds.rAsVoid(GuiSounds.Type_o.SETTINGS_OPEN);
   }

   private void KAsVoid(int arg1, int arg2, int arg3, int arg4, int arg5) {
      int i = Math.min(arg5 - 10, 46 + this.V.stream().mapToInt(arg0 -> arg0.F + 2).sum());
      this.x = new HudBounds.Type_p(HudBounds.LAsInt(arg1, Math.min(arg3, arg4 - 10), arg4), HudBounds.LAsInt(arg2, i, arg5), Math.max(1, Math.min(arg3, arg4 - 10)), Math.max(1, i));
      this.t = 0;
      this.h.aAsVoid(0.0);
      this.h.bAsDouble(1.0, 300);
      this.BAsVoid();
   }

   private void BAsVoid() {
      int i = this.x.y() + 39 - this.t;

      for (GuiWidget guiwidget : this.V) {
         guiwidget.bounds(this.x.x() + 10, i, Math.max(1, this.x.width() - 20));
         if (guiwidget instanceof ActionButton && this.Z == null) {
            guiwidget.F = 22;
         }

         if (guiwidget instanceof SettingWidget settingwidget) {
            settingwidget.fAsVoid(this.x.y() + 39, this.x.y() + this.x.height() - 7);
         }

         i += guiwidget.F + 2;
      }
   }

   private boolean pAsBoolean(double arg1, double arg3) {
      return this.x.contains(arg1, arg3, 0) && arg3 >= this.x.y() + 39 && arg3 < this.x.y() + this.x.height() - 7;
   }

   public boolean iAsBoolean(double arg1, double arg3, int arg5, int arg6, int arg7) {
      if (!this.rAsBoolean()) {
         return false;
      } else {
         this.BAsVoid();
         if (!this.x.contains(arg1, arg3, 0)) {
            this.YAsVoid();
            return false;
         } else if (arg3 < this.x.y() + 34) {
            if (arg1 >= this.x.x() + this.x.width() - 24) {
               GuiSounds.rAsVoid(GuiSounds.Type_o.SETTINGS_CLOSE);
               this.YAsVoid();
            } else if (arg5 == 0) {
               this.B = true;
               this.w = arg1 - this.x.x();
               this.P = arg3 - this.x.y();
            }

            return true;
         } else {
            for (GuiWidget guiwidget : this.V) {
               if (guiwidget instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
                  if (settingwidget.uAsBoolean(arg1, arg3)) {
                     settingwidget.oAsBoolean(arg1, arg3, arg5);
                     this.l = guiwidget;
                     this.y.run();
                     return true;
                  }

                  settingwidget.BAsVoid();
               }
            }

            if (!this.pAsBoolean(arg1, arg3)) {
               return true;
            } else {
               for (int i = 0; i < this.V.size(); i++) {
                  GuiWidget guiwidget2 = this.V.get(i);
                  if (guiwidget2.x >= this.x.y() + 39 && guiwidget2.x + guiwidget2.F <= this.x.y() + this.x.height() - 7 && guiwidget2.contains(arg1, arg3)) {
                     if (this.Z == null && arg5 == 1) {
                        this.zAsVoid(HudRenderer.S.get(i), (int)arg1, (int)arg3, arg6, arg7);
                        return true;
                     }

                     for (GuiWidget guiwidget1 : this.V) {
                        if (guiwidget1 != guiwidget2) {
                           guiwidget1.hAsVoid();
                        }
                     }

                     if (guiwidget2.click(arg1, arg3, arg5)) {
                        this.l = guiwidget2;
                        this.y.run();
                     }

                     return true;
                  }
               }

               return true;
            }
         }
      }
   }

   public boolean CAsBoolean(double arg1, double arg3, int arg5, int arg6) {
      if (!this.rAsBoolean()) {
         return false;
      } else if (this.B) {
         this.x = new HudBounds.Type_p(
            HudBounds.LAsInt((int)Math.round(arg1 - this.w), this.x.width(), arg5),
            HudBounds.LAsInt((int)Math.round(arg3 - this.P), this.x.height(), arg6),
            this.x.width(),
            this.x.height()
         );
         this.BAsVoid();
         return true;
      } else if (this.l != null) {
         this.l.drag(arg1, arg3);
         this.y.run();
         return true;
      } else {
         return false;
      }
   }

   public boolean cAsBoolean() {
      int i = !this.B && this.l == null ? 0 : 1;
      this.B = false;
      if (this.l != null) {
         this.l.release();
         this.l = null;
         this.b.run();
      }

      return i != 0;
   }

   public boolean YAsBoolean(int arg1) {
      for (GuiWidget guiwidget : this.V) {
         if (guiwidget instanceof SettingWidget settingwidget && settingwidget.xAsBoolean()) {
            boolean flag = settingwidget.key(arg1);
            this.y.run();
            return flag;
         }
      }

      return false;
   }

   public boolean DAsBoolean(int arg1) {
      for (GuiWidget guiwidget : this.V) {
         if (guiwidget instanceof SettingWidget settingwidget && settingwidget.xAsBoolean()) {
            settingwidget.character(arg1);
            return true;
         }
      }

      return false;
   }

   public boolean fAsBoolean(double arg1, double arg3, double arg5) {
      if (this.rAsBoolean() && this.x.contains(arg1, arg3, 0)) {
         for (GuiWidget guiwidget : this.V) {
            if (guiwidget instanceof SettingWidget settingwidget && settingwidget.uAsBoolean(arg1, arg3)) {
               settingwidget.OAsVoid(arg5);
               return true;
            }
         }

         int i = this.V.stream().mapToInt(arg0 -> arg0.F + 2).sum();
         this.t = Math.clamp((long)(this.t - (int)Math.round(arg5 * 22.0)), 0, Math.max(0, i - this.x.height() + 46));
         this.BAsVoid();
         return true;
      } else {
         return false;
      }
   }

   public void rAsVoid(class_332 arg1, int arg2, int arg3) {
      if (this.rAsBoolean()) {
         this.BAsVoid();

         try (AlphaScope qg = com.larpclient.AlphaScope.nAsQg(this.h.yAsDouble())) {
            GuiTextureDrawing.AAsVoid(arg1, this.x.x() - 3, this.x.y() - 3, this.x.width() + 6, this.x.height() + 6, 13.0F, 1593835520);
            GuiTextureDrawing.AAsVoid(arg1, this.x.x(), this.x.y(), this.x.width(), this.x.height(), 10.0F, -183957239);
            FontTextRenderer.fAsVoid(arg1, this.Z == null ? "HUD Elements" : HudRenderer.XAsString(this.Z.a), this.x.x() + 12, this.x.y() + 11, 13.0, -1250068);
            GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("x"), this.x.x() + this.x.width() - 20, this.x.y() + 12, 12, -5592406);
            GuiTextureDrawing.CAsVoid(arg1, this.x.x() + 2, this.x.y() + 32, this.x.width() - 4, 1, 675036230);
            arg1.method_44379(this.x.x(), this.x.y() + 39, this.x.x() + this.x.width(), this.x.y() + this.x.height() - 7);

            try {
               for (int i = 0; i < this.V.size(); i++) {
                  GuiWidget guiwidget = this.V.get(i);
                  if (guiwidget.x + guiwidget.F >= this.x.y() + 39 && guiwidget.x < this.x.y() + this.x.height() - 7) {
                     if (this.Z == null && guiwidget instanceof ActionButton actionbutton) {
                        actionbutton.e = true;
                        actionbutton.i = HudRenderer.HAsBoolean(HudRenderer.S.get(i));
                        actionbutton.g = actionbutton.i;
                     }

                     guiwidget.render(arg1, this.pAsBoolean(arg2, arg3) ? arg2 : -1, arg3);
                  }
               }
            } finally {
               arg1.method_44380();
            }

            for (GuiWidget guiwidget1 : this.V) {
               if (guiwidget1 instanceof SettingWidget settingwidget && settingwidget.yAsBoolean()) {
                  settingwidget.oAsVoid(arg1, arg2, arg3);
               }
            }
         }
      }
   }
}
