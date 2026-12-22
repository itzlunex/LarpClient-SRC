package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public final class ModuleKeyList {
   private Module[] h = new Module[0];
   private boolean[] H = new boolean[0];
   private Object X;
   private int T;
   private int e;
   private List<ModuleKeyList.Type_x> O = List.of();

   public List<ModuleKeyList.Type_x> ModuleKeyList(List<Module> arg1, Object arg2, int arg3, int arg4, ToIntFunction<String> arg5) {
      int i = this.X == arg2 && this.T == arg3 && this.e == arg4 && this.h.length == arg1.size() ? 0 : 1;
      if (i == 0) {
         for (int j = 0; j < this.h.length; j++) {
            Module module = arg1.get(j);
            if (this.h[j] != module || this.H[j] != module.isEnabled()) {
               i = 1;
               break;
            }
         }
      }

      if (i == 0) {
         return this.O;
      } else {
         Module[] amodule = arg1.toArray(Module[]::new);
         boolean[] aboolean = new boolean[amodule.length];
         ArrayList arraylist = new ArrayList();

         for (int k = 0; k < amodule.length; k++) {
            Module module1 = amodule[k];
            aboolean[k] = module1.isEnabled();
            if (aboolean[k]) {
               arraylist.add(new ModuleKeyList.Type_x(module1.getDisplayName(), arg5.applyAsInt(module1.getDisplayName())));
            }
         }

         arraylist.sort(Comparator.comparingInt(ModuleKeyList.Type_x::width).reversed().thenComparing(ModuleKeyList.Type_x::name));
         this.O = List.copyOf(arraylist);
         this.h = amodule;
         this.H = aboolean;
         this.X = arg2;
         this.T = arg3;
         this.e = arg4;
         return this.O;
      }
   }

   public record Type_x(String name, int width) {
   }
}
