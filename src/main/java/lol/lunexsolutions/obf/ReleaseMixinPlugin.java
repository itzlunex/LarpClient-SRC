package lol.lunexsolutions.obf;

import java.lang.System.Logger.Level;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class ReleaseMixinPlugin implements IMixinConfigPlugin {
   private boolean f0;

   private static String m0() {
      return "MCowBQYDK2VwAyEArWjHusXwRacOd8MTDBrSZ7jyqPezfhCqgR/px+YbGH0=";
   }

   public void onLoad(String arg1) {
      this.f0 = false;
   }

   public void acceptTargets(Set<String> arg1, Set<String> arg2) {
      if (this.f0) {
         try {
            ReleaseArchiveVerifier.m2(arg2);
         } catch (IllegalStateException illegalstateexception) {
            throw m1("Mixin target admission", illegalstateexception);
         }
      }
   }

   private static LinkageError m1(String arg0, Exception arg1) {
      String s = "[Larp/Auth] Protected release rejected during " + arg0 + "; remove modifying mods, restore the intact release archive and restart";
      System.getLogger("Larp/Auth").log(Level.ERROR, s, arg1);
      return new LinkageError(s, arg1);
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String arg1, String arg2) {
      return true;
   }

   public List<String> getMixins() {
      return null;
   }

   public void preApply(String arg1, ClassNode arg2, String arg3, IMixinInfo arg4) {
   }

   public void postApply(String arg1, ClassNode arg2, String arg3, IMixinInfo arg4) {
   }
}
