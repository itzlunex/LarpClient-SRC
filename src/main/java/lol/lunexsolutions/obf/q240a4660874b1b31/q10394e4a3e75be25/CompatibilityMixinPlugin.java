package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class CompatibilityMixinPlugin implements IMixinConfigPlugin {
   private static final String l = "lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25.BasePreviewRendererMixin";
   private static final String J = "lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25.q72c797094c618004.q60fa02d054d41a68.LevelSliceMixin";

   public void onLoad(String arg1) {
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String arg1, String arg2) {
      if ("lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25.BasePreviewRendererMixin".equals(arg2)) {
         return FabricLoader.getInstance().isModLoaded("shulkerboxtooltip");
      } else {
         return "lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25.q72c797094c618004.q60fa02d054d41a68.LevelSliceMixin".equals(arg2)
            ? FabricLoader.getInstance()
               .getModContainer("sodium")
               .map(arg0 -> arg0.getMetadata().getVersion().getFriendlyString().startsWith("0.8."))
               .orElse(false)
            : true;
      }
   }

   public void acceptTargets(Set<String> arg1, Set<String> arg2) {
   }

   public List<String> getMixins() {
      return null;
   }

   public void preApply(String arg1, ClassNode arg2, String arg3, IMixinInfo arg4) {
   }

   public void postApply(String arg1, ClassNode arg2, String arg3, IMixinInfo arg4) {
   }
}
