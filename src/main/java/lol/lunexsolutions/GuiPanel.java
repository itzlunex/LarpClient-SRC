package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_437;

public abstract class GuiPanel extends class_437 {
   protected final List<GuiWidget> Q = new ArrayList<>();
   protected GuiWidget b;
   protected GuiWidget t;

   protected GuiPanel(String arg1) {
      super(class_2561.method_43470(arg1));
   }

   protected void yAsVoid() {
      for (GuiWidget guiwidget : this.Q) {
         guiwidget.hAsVoid();
      }

      this.Q.clear();
      this.b = this.t = null;
   }

   protected boolean accepts(GuiWidget arg1, double arg2, double arg4) {
      return arg1.contains(arg2, arg4);
   }

   public boolean method_25402(class_11909 arg1, boolean arg2) {
      if (this.b != null && this.b.pAsBoolean(arg1.method_74245())) {
         return true;
      } else {
         for (GuiWidget guiwidget : this.Q) {
            if (this.accepts(guiwidget, arg1.comp_4798(), arg1.comp_4799())) {
               if (this.b != null && this.b != guiwidget) {
                  this.b.hAsVoid();
               }

               this.b = guiwidget;
               guiwidget.y = true;
               guiwidget.Q = false;
               if (guiwidget.click(arg1.comp_4798(), arg1.comp_4799(), arg1.method_74245())) {
                  this.t = guiwidget;
                  return true;
               }
            }
         }

         if (this.b != null) {
            this.b.hAsVoid();
         }

         this.b = null;
         return false;
      }
   }

   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      if (this.t != null) {
         this.t.drag(arg1.comp_4798(), arg1.comp_4799());
         return true;
      } else {
         return false;
      }
   }

   public boolean method_25406(class_11909 arg1) {
      if (this.t != null) {
         this.t.release();
      }

      this.t = null;
      return true;
   }

   public boolean method_25404(class_11908 arg1) {
      if (arg1.comp_4795() != 258) {
         return this.b != null && this.b.key(arg1.comp_4795()) ? true : super.method_25404(arg1);
      } else {
         int i = (arg1.comp_4797() & 1) != 0 ? -1 : 1;
         int j = this.b == null ? (i > 0 ? -1 : 0) : this.Q.indexOf(this.b);
         if (this.b != null) {
            this.b.hAsVoid();
         }

         for (int k = 0; k < this.Q.size(); k++) {
            j = Math.floorMod(j + i, this.Q.size());
            GuiWidget guiwidget = this.Q.get(j);
            if (guiwidget.B && guiwidget.Y) {
               this.b = guiwidget;
               guiwidget.y = true;
               guiwidget.Q = true;
               this.focusChanged(guiwidget);
               break;
            }
         }

         return true;
      }
   }

   protected void focusChanged(GuiWidget arg1) {
   }

   public boolean method_25400(class_11905 arg1) {
      return this.b != null && this.b.character(arg1.comp_4793());
   }

   public boolean method_25421() {
      return false;
   }
}
