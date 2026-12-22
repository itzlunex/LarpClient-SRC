package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.DonutAuctionApi;
import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.FakeSpawnerStateStore;
import lol.lunexsolutions.RealStackExemptions;
import lol.lunexsolutions.ShopPurchaseController;
import lol.lunexsolutions.SpawnerEntityCatalog;
import lol.lunexsolutions.VisualInventory;
import lol.lunexsolutions.al;
import lol.lunexsolutions.r2;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2343;
import net.minecraft.class_310;
import net.minecraft.class_7923;

public final class FakeSpawner extends Module {
   private static final List<String> N = List.of(
      "None",
      "minecraft:cobblestone",
      "minecraft:stone",
      "minecraft:deepslate",
      "minecraft:netherrack",
      "minecraft:end_stone",
      "minecraft:iron_block",
      "minecraft:gold_block",
      "minecraft:glass"
   );
   private static FakeSpawner V;
   private final ModeSetting[] a = new ModeSetting[3];
   public final NumberSetting h = this.addSetting(new NumberSetting("Preview Count", "Count for a standalone menu preview", 1.0, 1.0, 5000.0, 1.0));
   public final BooleanSetting w = this.addSetting(new BooleanSetting("Enchant Glint", "Show an enchantment glint on spawner items", false));
   private final Map<String, NumberSetting> y = new LinkedHashMap<>();
   private boolean f;
   private String B = "§dSpawner";
   private String D = "";
   private final Path L;

   private Path DAsPath() {
      return this.L != null ? this.L : FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/fake-spawner-local.json");
   }

   public FakeSpawner() {
      this(null);
   }

   public FakeSpawner(Path arg1) {
      super("Fake Spawner", "Show blocks as spawners; loot buys real items via /shop", Category.PLAYER, -1);
      this.L = arg1;
      V = this;
      String[] astring = yAsStringArray();

      for (final SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
         this.a[spawnerentitycatalog.ordinal()] = new ModeSetting(
            spawnerentitycatalog.g + " Block",
            "Use a different ordinary block for each mob type",
            spawnerentitycatalog == SpawnerEntityCatalog.SKELETON ? "minecraft:cobblestone" : "None",
            astring
         ) {
            private final Map<String, class_1799> F = new HashMap<>();

            @Override
            public String getDisplayName() {
               return switch (spawnerentitycatalog) {
                  case SKELETON -> "Skeleton";
                  case IRON_GOLEM -> "Iron";
                  case PIGLIN -> "Piglin";
               };
            }

            @Override
            public List<String> getVisibleModes() {
               if (FakeSpawner.N.contains(this.getValue())) {
                  return FakeSpawner.N;
               } else {
                  ArrayList arraylist = new ArrayList<>(FakeSpawner.N);
                  arraylist.add(this.getValue());
                  return List.copyOf(arraylist);
               }
            }

            @Override
            public class_1799 getModeIcon(String arg1) {
               if (arg1.equals("None")) {
                  return class_1799.field_8037;
               } else {
                  class_1792 class_1792 = FakeSpawnerController.SAsItem(arg1);
                  return this.F.computeIfAbsent(arg1, key -> class_1792.method_7854());
               }
            }

            @Override
            public boolean isSearchable() {
               return true;
            }

            @Override
            public String getModeLabel(String arg1) {
               String s1 = arg1.startsWith("minecraft:") ? arg1.substring("minecraft:".length()) : arg1;
               return Arrays.stream(s1.replace('_', ' ').split(" "))
                  .map(arg0 -> (CharSequence)(arg0.isEmpty() ? arg0 : Character.toUpperCase(arg0.charAt(0)) + arg0.substring(1)))
                  .collect(Collectors.joining(" "));
            }

            @Override
            public void setValue(String arg1) {
               if (!arg1.equals("None")) {
                  for (ModeSetting modesetting : FakeSpawner.this.a) {
                     if (modesetting != null && modesetting != this && modesetting.getValue().equals(arg1)) {
                        throw new IllegalArgumentException("Each spawner type needs a different backing block");
                     }
                  }
               }

               super.setValue(arg1);
            }
         };
         this.a[spawnerentitycatalog.ordinal()].onChanged(var1x -> this.IAsVoid());
      }

      for (String s : List.of("bone", "arrow", "iron_ingot", "rotten_flesh", "gold_nugget")) {
         NumberSetting numbersetting = new NumberSetting(
            s.replace('_', ' ') + " Unit Price", "Cosmetic worth per item; -1 uses server order/API prices", -1.0, -1.0, 1.0E12, 0.01
         );
         numbersetting.onChanged(var1x -> this.IAsVoid());
         this.y.put("minecraft:" + s, numbersetting);
      }

      if (arg1 != null) {
         this.pAsVoid();
      }
   }

   private static String[] yAsStringArray() {
      ArrayList<String> arraylist = new ArrayList<>();
      arraylist.add("None");
      class_7923.field_41178
         .method_10220()
         .filter(
            var0x -> var0x instanceof class_1747 class_1747
               && !(class_1747.method_7711() instanceof class_2343)
               && var0x != class_1802.field_8849
               && !class_1747.method_7711().method_9564().method_26215()
         )
         .map(var0x -> class_7923.field_41178.method_10221(var0x).toString())
         .sorted()
         .forEach(arraylist::add);
      return arraylist.toArray(String[]::new);
   }

   public static FakeSpawner kAsFakeSpawner() {
      return V;
   }

   public String zAsString(int arg1) {
      String s = this.a[arg1].getValue();
      return s.equals("None") ? "" : s;
   }

   public String lAsString() {
      return this.zAsString(0);
   }

   public int ZAsInt() {
      return this.h.getValue().intValue();
   }

   public String oAsString() {
      return this.B;
   }

   public boolean EAsBoolean() {
      return this.w.getValue();
   }

   public Double bAsDouble2(String arg1) {
      NumberSetting numbersetting = this.y.get(arg1);
      return numbersetting != null && !(numbersetting.getValue() < 0.0) ? numbersetting.getValue() : null;
   }

   public String PAsString() {
      return this.D;
   }

   public void OAsVoid(String arg1) {
      this.D = arg1 == null ? "" : arg1.trim();
   }

   public String uAsString() {
      return this.B;
   }

   public void QAsVoid(String arg1) {
      this.B = arg1 == null ? "§dSpawner" : arg1;
      this.IAsVoid();
   }

   public void IAsVoid() {
      if (!this.f) {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("itemName", this.B);
         jsonobject.addProperty("apiKey", this.D);

         for (SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
            jsonobject.addProperty(spawnerentitycatalog.name() + "Block", this.a[spawnerentitycatalog.ordinal()].getValue());
         }

         JsonObject jsonobject1 = new JsonObject();
         this.y.forEach((var1x, arg2) -> jsonobject1.addProperty(var1x, arg2.getValue()));
         jsonobject.add("prices", jsonobject1);

         try {
            FakeSpawnerStateStore.VAsVoid(this.DAsPath(), jsonobject.toString());
         } catch (IOException ioexception) {
            ClientLog.lAsVoid("FakeSpawner", "Local preference save failed", ioexception);
         }
      }
   }

   public void pAsVoid() {
      if (Files.exists(this.DAsPath())) {
         this.f = true;

         try {
            JsonObject jsonobject = FakeSpawnerStateStore.MAsJsonObject(this.DAsPath());

            for (ModeSetting modesetting : this.a) {
               modesetting.setValue("None");
            }

            for (SpawnerEntityCatalog spawnerentitycatalog : SpawnerEntityCatalog.values()) {
               String s = spawnerentitycatalog.name() + "Block";
               if (jsonobject.has(s)) {
                  this.a[spawnerentitycatalog.ordinal()].setValue(jsonobject.get(s).getAsString());
               } else {
                  this.a[spawnerentitycatalog.ordinal()].reset();
               }
            }

            if (jsonobject.has("prices")) {
               this.y.forEach((var1xx, arg2) -> {
                  if (jsonobject.getAsJsonObject("prices").has(var1xx)) {
                     arg2.setClampedValue(jsonobject.getAsJsonObject("prices").get(var1xx).getAsDouble());
                  }
               });
            }

            if (jsonobject.has("itemName")) {
               this.B = jsonobject.get("itemName").getAsString();
            }

            if (jsonobject.has("apiKey")) {
               this.D = jsonobject.get("apiKey").getAsString();
            }
         } catch (Exception exception) {
            ClientLog.lAsVoid("FakeSpawner", "Local preferences unreadable; valid values retained and file preserved", exception);
         } finally {
            this.f = false;
         }
      }
   }

   public void YAsVoid() {
      this.f = true;

      try {
         for (ModeSetting modesetting : this.a) {
            modesetting.setValue("None");
         }

         for (ModeSetting modesetting1 : this.a) {
            modesetting1.reset();
         }

         for (NumberSetting numbersetting : this.y.values()) {
            numbersetting.reset();
         }
      } finally {
         this.f = false;
      }

      this.IAsVoid();
   }

   public List<Setting<?>> RAsList() {
      return List.of(this.a);
   }

   public List<Setting<?>> wAsList() {
      return List.of(this.h, this.w);
   }

   public List<Setting<?>> xAsList() {
      return List.copyOf(this.y.values());
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.RENDER_ONLY, k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(417) != 1608326491) {
         throw new AuthorizationChangedException();
      } else {
         this.pAsVoid();
         FakeSpawnerController.ZAsMa().YAsVoid();
         ClientLog.GAsVoid(
            "FakeSpawner", "Active: {} / {} / {}; withdrawal purchases validate raw server lore", this.zAsString(0), this.zAsString(1), this.zAsString(2)
         );
         ClientLog.XAsVoid(
            "FakeSpawner",
            "Inventory clicks predict against real backing reservations; compact block choices show native icons and retain saved legacy selections"
         );
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(418) == 170614239) {
         class_310 class_310 = getMc();
         RealStackExemptions.yAsVoid();
         FakeSpawnerController.ZAsMa().YAsVoid();
         ShopPurchaseController.AAsVoid(class_310);
         r2.RAsVoid();
         VisualInventory.GAsVoid();
         lol.lunexsolutions.o.eAsVoid();
         al.tAsVoid();
         DonutAuctionApi.ZAsA6().AAsVoid();
      }
   }

   @Override
   public void onDisable() {
      ShopPurchaseController.WAsVoid();
      FakeSpawnerController.ZAsMa().rAsVoid();
      VisualInventory.XAsVoid();
      al.eAsVoid();
      lol.lunexsolutions.o.IAsVoid();
      ClientLog.GAsVoid("FakeSpawner", "Runtime released; saved piles retained for matching world/player restoration");
   }
}
