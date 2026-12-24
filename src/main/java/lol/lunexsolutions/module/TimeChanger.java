package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;

public class TimeChanger extends Module {
   private final NumberSetting t = this.addSetting(new NumberSetting("Time", "Local clock: 6000 is noon, 18000 is midnight", 6000.0, 0.0, 24000.0, 500.0));
   private static TimeChanger e;

   public TimeChanger() {
      super("TimeChanger", "Set the time shown in your world", Category.RENDER, -1);
      e = this;
   }

   public static TimeChanger QAsTimeChanger() {
      return e;
   }

   public long rAsLong() {
      return (long)this.t.getValue().doubleValue();
   }

   public static long xAsLong(long arg0, long arg2) {
      return Math.floorDiv(arg0, 24000L) * 24000L + Math.floorMod(arg2, 24000L);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(15) != 1909516445) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid("TimeChanger", "Local overworld clock override enabled; time={}; server clock retained", this.rAsLong());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("TimeChanger", "Local clock override released; native time resumes");
   }
}
