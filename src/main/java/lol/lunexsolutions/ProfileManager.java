package lol.lunexsolutions;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.module.Halloween;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Setting;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

public final class ProfileManager {
   private static final Gson u = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
   private final Path I;
   private final Path N;
   private final Path t;
   private final PreferenceSaveQueue ModuleNumberSeting = new PreferenceSaveQueue(ProfileManager::rAsVoid);
   private String n = "Default";
   private String o;
   private ClientPreferences x = new ClientPreferences();
   private final Map<String, JsonObject> H = new HashMap<>();
   private JsonObject A = new JsonObject();
   private JsonObject U = new JsonObject();
   public static int sm;
   public static int e;
   public static boolean m;
   public static int J;
   public static int w;
   public static int B;
   public static int W;
   public static boolean k;
   public static boolean p;
   public static boolean l;
   public static boolean z;
   public static int P;
   public static boolean V;
   public static int f;
   public static int s;
   public static boolean D;
   public static boolean Q;
   public static int sH;
   public static boolean h;
   public static int F;
   public static boolean r;
   public static boolean X;
   public static int G;
   public static boolean O;
   public static int d;
   public static int Y;
   public static boolean R;
   public static boolean S;
   public static boolean sI;
   public static boolean L;
   public static boolean C;
   public static int i;
   public static int T;
   public static boolean g;
   public static int Z;
   public static int K;
   public static int M;
   public static boolean E;
   public static int a;
   public static boolean y;
   public static boolean sB;
   public static int v;
   public static int j;
   public static boolean c;
   public static boolean sh;
   public static int q;
   public static int b;
   public static int sA;

   public ProfileManager() {
      this(FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions"));
   }

   public ProfileManager(Path arg1) {
      this.I = arg1;
      this.N = arg1.resolve("profiles");
      this.t = arg1.resolve("active-profile.txt");
   }

   public ClientPreferences yAsN7() {
      return this.x;
   }

   public boolean bAsBoolean(boolean arg1) {
      boolean flag = this.x.u;
      if (flag == arg1) {
         return true;
      } else {
         this.x.u = arg1;
         if (!this.jAsBoolean()) {
            this.x.u = flag;
            return false;
         } else {
            LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
            if (lunexsolutions != null) {
               lunexsolutions.tAsVoid(arg1);
            }

            return true;
         }
      }
   }

   public boolean CAsBoolean(boolean arg1, List<Module> arg2) {
      return arg1 && this.x.v.uAsBoolean() && !this.x.v.lAsBoolean(false, arg2, this.n, this::jAsBoolean)
         ? false
         : this.x.E.WAsBoolean(arg1, arg2, this.n, this::jAsBoolean);
   }

   public boolean GAsBoolean(boolean arg1, List<Module> arg2) {
      return arg1 && this.x.E.RAsBoolean() && !this.x.E.WAsBoolean(false, arg2, this.n, this::jAsBoolean)
         ? false
         : this.x.v.lAsBoolean(arg1, arg2, this.n, this::jAsBoolean);
   }

   public boolean fAsBoolean(boolean arg1) {
      if (this.x.O == arg1) {
         return true;
      } else {
         boolean flag = this.x.O;
         this.x.O = arg1;
         if (!this.jAsBoolean()) {
            this.x.O = flag;
            return false;
         } else {
            SoftParticlePipeline.S = arg1;
            return true;
         }
      }
   }

   public boolean OAsBoolean(BloomQuality.Type_w arg1) {
      Objects.requireNonNull(arg1);
      BloomQuality.Type_w bloomquality$type_w = this.x.a;
      if (arg1 == bloomquality$type_w) {
         return true;
      } else {
         this.x.a = arg1;
         if (!this.jAsBoolean()) {
            this.x.a = bloomquality$type_w;
            return false;
         } else {
            BooleanIntCounter.K = arg1;
            return true;
         }
      }
   }

   public boolean BAsBoolean(Module arg1, Setting<?> arg2, int arg3) {
      SettingShortcuts settingshortcuts = this.x.k.VAsXn();
      this.x.k.bAsVoid(arg1, arg2, arg3);
      if (this.jAsBoolean()) {
         ClientLog.GenericVoidOps("Input", "Setting shortcut {}.{} set to code {}", arg1.getName(), arg2.getName(), arg3);
         return true;
      } else {
         this.x.k = settingshortcuts;
         return false;
      }
   }

   public boolean jAsBoolean() {
      try {
         this.ModuleNumberSeting.lAsVoid(this.I.resolve("menu.json"), PetUniformBinder.toJson(this.x.tAsJsonObject()));
         return true;
      } catch (IOException ioexception) {
         ClientLog.lAsVoid("Menu", "Could not save local interface preferences", ioexception);
         return false;
      }
   }

   public void NAsVoid() {
      this.ModuleNumberSeting.PAsVoid(this.I.resolve("menu.json"), PetUniformBinder.toJson(this.x.tAsJsonObject()));
   }

   public void QAsVoid() {
      if (this.o != null) {
         this.iAsVoid();
      } else {
         String s;
         try {
            s = BAsString(this.MAsJsonObject());
         } catch (IllegalArgumentException illegalargumentexception) {
            ClientLog.lAsVoid("Config", "Profile " + this.n + " was not saved; its previous saved copy is unchanged", illegalargumentexception);
            return;
         }

         this.ModuleNumberSeting.PAsVoid(this.VAsPath(this.n), s);
         this.ModuleNumberSeting.PAsVoid(this.t, this.n);
         this.NAsVoid();
      }
   }

   public String dAsString() {
      return this.ModuleNumberSeting.iAsString();
   }

   public void hAsVoid() {
      try {
         this.ModuleNumberSeting.close();
      } catch (IOException ioexception) {
         ClientLog.lAsVoid("Config", "Final preference flush failed", ioexception);
      }
   }

   private void AAsVoid() {
      Path path = this.I.resolve("menu.json");
      if (Files.exists(path)) {
         try {
            if (Files.isSymbolicLink(path) || Files.size(path) > 131072L) {
               throw new IOException("Unsafe menu preferences");
            }

            this.x = ClientPreferences.LAsN7(this.wAsJsonObject(path));
         } catch (Exception exception) {
            ClientLog.lAsVoid("Menu", "Local interface preferences unavailable; using safe defaults", exception);
         }
      }
   }

   public synchronized void pAsVoid(String arg1, String arg2) throws IOException {
      this.ModuleNumberSeting.tAsVoid();
      Path path = this.VAsPath(arg1);
      Path path1 = this.VAsPath(arg2);
      if (!arg1.equals(arg2)) {
         if (Files.isSymbolicLink(this.N) || Files.isSymbolicLink(path) || Files.isSymbolicLink(path1)) {
            throw new IOException("Unsafe profile path");
         }

         if (Files.exists(path1)) {
            throw new FileAlreadyExistsException("That profile name already exists");
         }

         Files.createLink(path1, path);

         try {
            if (this.n.equals(arg1)) {
               rAsVoid(this.t, arg2);
            }
         } catch (IOException ioexception1) {
            Files.deleteIfExists(path1);
            throw ioexception1;
         }

         try {
            Files.delete(path);
         } catch (IOException ioexception) {
            if (this.n.equals(arg1)) {
               rAsVoid(this.t, arg1);
            }

            Files.deleteIfExists(path1);
            throw ioexception;
         }

         if (this.n.equals(arg1)) {
            this.n = arg2;
         }

         this.x.QuaternionDoubleMath(arg1, arg2);
         this.jAsBoolean();
         ClientLog.GenericVoidOps("Config", "Renamed profile {} to {}", arg1, arg2);
      }
   }

   public synchronized void bAsVoid(String arg1) throws IOException {
      this.ModuleNumberSeting.tAsVoid();
      if (this.n.equals(arg1)) {
         throw new IOException("Load another profile before deleting the current one");
      } else {
         Path path = this.VAsPath(arg1);
         if (!Files.isSymbolicLink(this.N) && !Files.isSymbolicLink(path)) {
            Files.delete(path);
            this.x.oAsVoid(arg1);
            this.jAsBoolean();
            ClientLog.GenericVoidOps("Config", "Deleted profile {}", arg1);
         } else {
            throw new IOException("Unsafe profile path");
         }
      }
   }

   public synchronized void uAsVoid(String arg1, boolean arg2) throws IOException {
      this.wAsVoid(arg1, this.MAsJsonObject(), arg2, true);
   }

   public synchronized void DAsVoid(String arg1, String arg2) throws IOException {
      this.wAsVoid(arg2, this.aAsJsonObject(arg1), false, true);
   }

   public String ZAsString() {
      return this.n;
   }

   private Path VAsPath(String arg1) {
      ProfileCodec.IAsString(arg1);
      return this.N.resolve(arg1 + ".json");
   }

   public List<String> eAsList() {
      try {
         if (!Files.isDirectory(this.N)) {
            return List.of();
         } else {
            List list;
            try (Stream<Path> stream = Files.list(this.N)) {
               list = stream.filter(arg0 -> arg0.toString().endsWith(".json") && Files.isRegularFile(arg0, LinkOption.NOFOLLOW_LINKS))
                  .map(arg0 -> arg0.getFileName().toString().replaceFirst("\\.json$", ""))
                  .filter(arg0 -> {
                     try {
                        ProfileCodec.IAsString(arg0);
                        return true;
                     } catch (IllegalArgumentException illegalargumentexception) {
                        return false;
                     }
                  })
                  .sorted()
                  .toList();
            }

            return list;
         }
      } catch (IOException ioexception) {
         ClientLog.lAsVoid("Config", "Cannot list profiles AtEStateHelper " + this.N, ioexception);
         return List.of();
      }
   }

   public void lAsVoid() {
      if (this.o != null) {
         this.iAsVoid();
      } else {
         this.kAsBoolean(this.n);
      }
   }

   public boolean kAsBoolean(String arg1) {
      try {
         this.ModuleNumberSeting.tAsVoid();
         Path path = this.VAsPath(arg1);
         rAsVoid(path, BAsString(this.MAsJsonObject()));
         rAsVoid(this.t, arg1);
         this.x.v.HAsVoid(this.n, arg1);
         this.x.E.JDoubleOps(this.n, arg1);
         this.n = arg1;
         this.o = null;
         if (this.x.v.uAsBoolean() || this.x.E.RAsBoolean()) {
            this.jAsBoolean();
         }

         ClientLog.GenericVoidOps("Config", "Saved {}", path);
         return true;
      } catch (Exception exception) {
         ClientLog.lAsVoid("Config", "Failed to save profile " + arg1, exception);
         return false;
      }
   }

   public boolean EAsBoolean(String arg1) {
      try {
         this.ModuleNumberSeting.tAsVoid();
         Path path = this.VAsPath(arg1);
         if (!Files.exists(path)) {
            ClientLog.oAsVoid("Config", "Profile not found: {}", path);
            return false;
         } else {
            JsonObject jsonobject = this.aAsJsonObject(arg1);
            String s = this.n;
            rAsVoid(this.t, arg1);

            try {
               this.EmptyActionMarker(jsonobject);
            } catch (RuntimeException runtimeexception) {
               rAsVoid(this.t, s);
               throw runtimeexception;
            }

            this.n = arg1;
            this.o = null;
            this.x.oAsVoid(arg1, System.currentTimeMillis());
            this.jAsBoolean();
            ClientLog.GenericVoidOps("Config", "Loaded {}", path);
            return true;
         }
      } catch (Exception exception) {
         ClientLog.lAsVoid("Config", "Failed to load profile " + arg1 + "; existing values retained where possible", exception);
         return false;
      }
   }

   public void TextStyleHelper(String arg1) {
      try {
         this.bAsVoid(arg1);
      } catch (Exception exception) {
         ClientLog.lAsVoid("Config", "Failed to delete profile " + arg1, exception);
      }
   }

   public void IAsVoid() {
      ClientLog.GenericVoidOps("Config", "Configuration directory: {}", this.I);
      this.AAsVoid();

      try {
         Files.createDirectories(this.N);
         if (Files.exists(this.t)) {
            String s = Files.readString(this.t).trim();

            try {
               this.VAsPath(s);
               this.n = s;
            } catch (IllegalArgumentException illegalargumentexception) {
               ClientLog.oAsVoid("Config", "Invalid active profile; using Default");
            }
         }

         Path path1 = this.VAsPath(this.n);
         if (Files.exists(path1, LinkOption.NOFOLLOW_LINKS)) {
            if (!this.EAsBoolean(this.n)) {
               this.o = this.n;
               this.iAsVoid();
            }
         } else {
            Path path = this.I.resolve("modules.json");
            if (Files.exists(path)) {
               this.EmptyActionMarker(this.wAsJsonObject(path));
               ClientLog.GenericVoidOps("Config", "Migrated legacy {} to schema 2", path);
               this.lAsVoid();
            }
         }
      } catch (Exception exception) {
         this.o = this.n;
         ClientLog.lAsVoid("Config", "Configuration load failed; protecting original profile and retaining defaults", exception);
         this.iAsVoid();
      }

      SoftParticlePipeline.S = this.x.O;
      BooleanIntCounter.K = this.x.a;
      this.IAsVoid(xAsList());
   }

   private synchronized void iAsVoid() {
      String s = this.o;
      if (s != null) {
         try {
            if (Files.isSymbolicLink(this.N)) {
               throw new IOException("Unsafe profile path");
            }

            Files.createDirectories(this.N);
            Path path = Files.createTempFile(this.N, "lunex-recovery-", ".tmp");

            try {
               Files.writeString(path, BAsString(this.MAsJsonObject()));
               long i = 1L;

               String s1;
               while (true) {
                  s1 = "Recovery " + i;

                  try {
                     Files.createLink(this.VAsPath(s1), path);
                     break;
                  } catch (FileAlreadyExistsException filealreadyexistsexception) {
                     i++;
                  }
               }

               rAsVoid(this.t, s1);
               this.x.v.HAsVoid(this.n, s1);
               this.x.E.JDoubleOps(this.n, s1);
               this.n = s1;
               this.o = null;
               this.jAsBoolean();
               ClientLog.oAsVoid("Config", "Rejected startup profile {} preserved; fallback saved as {}", s, s1);
            } finally {
               Files.deleteIfExists(path);
            }
         } catch (Exception exception) {
            ClientLog.lAsVoid("Config", "Recovery save failed; automatic saves will preserve rejected profile " + s, exception);
         }
      }
   }

   void IAsVoid(List<Module> arg1) {
      if (this.x.v.kAsJsonObject().get("active").getAsBoolean() && this.x.E.XAsJsonObject().get("active").getAsBoolean()) {
         this.x.v = new AppearanceRestoreJournal();
         this.x.E = new ActiveProfileJournal();
         this.jAsBoolean();
         ClientLog.oAsVoid("Menu", "Conflicting cosmetic preset journals ignored; loaded profile retained");
      }

      this.x.v.yAsBoolean(arg1, this.n, this::jAsBoolean);
      this.x.E.DAsBoolean(arg1, this.n, this::jAsBoolean);
   }

   private JsonObject wAsJsonObject(Path arg1) throws IOException {
      try {
         return JsonParser.parseString(Files.readString(arg1)).getAsJsonObject();
      } catch (RuntimeException runtimeexception) {
         Path path = arg1.resolveSibling(arg1.getFileName() + ".invalid-" + System.currentTimeMillis());
         Files.copy(arg1, path);
         ClientLog.lAsVoid("Config", "Malformed JSON preserved AtEStateHelper " + path, runtimeexception);
         throw runtimeexception;
      }
   }

   public JsonObject aAsJsonObject(String arg1) throws IOException {
      this.ModuleNumberSeting.tAsVoid();
      Path path = this.VAsPath(arg1);
      if (!Files.isSymbolicLink(path) && !Files.isSymbolicLink(this.N) && Files.size(path) <= 131072L) {
         return this.wAsJsonObject(path);
      } else {
         throw new IOException("Unsafe or oversized profile");
      }
   }

   public boolean WAsBoolean(String arg1) {
      return Files.exists(this.VAsPath(arg1), LinkOption.NOFOLLOW_LINKS);
   }

   public synchronized void WAsVoid(String arg1, JsonObject arg2, boolean arg3, List<Module> arg4) throws IOException {
      this.wAsVoid(arg1, arg2, arg3, false);
   }

   private synchronized void wAsVoid(String arg1, JsonObject arg2, boolean arg3, boolean arg4) throws IOException {
      this.ModuleNumberSeting.tAsVoid();
      arg2 = arg4 ? ProfileCodec.FAsJsonObject(arg2) : ProfileCodec.aAsJsonObject(arg2);
      Path path = this.VAsPath(arg1);
      if (!Files.isSymbolicLink(this.N) && !Files.isSymbolicLink(path)) {
         if (Files.exists(path, LinkOption.NOFOLLOW_LINKS) && !arg3) {
            throw new FileAlreadyExistsException("Choose a new profile name or explicitly confirm replacement.");
         } else {
            String s = BAsString(arg2);
            if (arg3) {
               rAsVoid(path, s);
            } else {
               Files.createDirectories(this.N);
               Path path1 = Files.createTempFile(this.N, "lunex-import-", ".tmp");

               try {
                  Files.writeString(path1, s);
                  Files.createLink(path, path1);
               } finally {
                  Files.deleteIfExists(path1);
               }
            }

            ClientLog.XVoidOps("Config", "Imported profile saved locally");
         }
      } else {
         throw new IOException("Unsafe profile path");
      }
   }

   private JsonObject MAsJsonObject() {
      return this.vAsJsonObject(xAsList());
   }

   private static String BAsString(JsonObject arg0) {
      ProfileCodec.FAsJsonObject(arg0);
      String s = PetUniformBinder.toJson(arg0);
      return s.getBytes(StandardCharsets.UTF_8).length <= 131072 ? s : arg0.toString();
   }

   JsonObject vAsJsonObject(List<Module> arg1) {
      return QAsJsonElement(this.A, this.QAsJsonObject(arg1), this.U).getAsJsonObject();
   }

   private static JsonElement QAsJsonElement(JsonElement arg0, JsonElement arg1, JsonElement arg2) {
      if (arg0 instanceof JsonObject jsonobject && arg1 instanceof JsonObject jsonobject1) {
         JsonObject jsonobject2 = jsonobject.deepCopy();

         for (Entry entry : jsonobject1.entrySet()) {
            JsonElement jsonelement = arg2 instanceof JsonObject jsonobject3 ? jsonobject3.get((String)entry.getKey()) : null;
            jsonobject2.add((String)entry.getKey(), QAsJsonElement(jsonobject.get((String)entry.getKey()), (JsonElement)entry.getValue(), jsonelement));
         }

         return jsonobject2;
      } else {
         return arg0 != null && arg1.equals(arg2) ? arg0.deepCopy() : arg1.deepCopy();
      }
   }

   private JsonObject QAsJsonObject(List<Module> arg1) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 2);
      jsonobject.add("ui", GuiWorkspace.bAsJsonObject());
      JsonObject jsonobject1 = new JsonObject();

      for (Module module : arg1) {
         JsonObject jsonobject2 = new JsonObject();
         jsonobject2.addProperty("enabled", module.isEnabledPreference());
         jsonobject2.addProperty("keybind", module.getKeyBind());
         JsonObject jsonobject3 = new JsonObject();

         for (Setting setting : module.getSettings()) {
            jsonobject3.add(setting.getName(), PetUniformBinder.toJsonTree(setting.getValue()));
         }

         jsonobject2.add("settings", jsonobject3);
         this.x.v.HAsVoid(module, jsonobject2);
         this.x.E.aAsVoid(module, jsonobject2);
         if (this.H.containsKey(module.getName())) {
            jsonobject2.add("legacySettings", this.H.get(module.getName()).deepCopy());
         }

         jsonobject1.add(module.getName(), jsonobject2);
      }

      jsonobject.add("modules", jsonobject1);
      return jsonobject;
   }

   private void EmptyActionMarker(JsonObject arg1) {
      this.ChunkRegionHelper(arg1, xAsList());
   }

   private static List<Module> xAsList() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      return lunexsolutions == null ? List.of() : lunexsolutions.mAsF().NAsList();
   }

   void ChunkRegionHelper(JsonObject arg1, List<Module> arg2) {
      JsonObject jsonobject = ProfileCodec.FAsJsonObject(arg1);
      ModuleMigrationNames.qAsVoid(arg1, jsonobject);
      JsonObject jsonobject1 = jsonobject.has("modules") ? jsonobject.getAsJsonObject("modules") : jsonobject;
      this.x.v.yAsVoid(arg2, this::jAsBoolean);
      this.x.E.uAsVoid(arg2, this::jAsBoolean);
      if (jsonobject.has("ui")) {
         GuiWorkspace.Obf_863015af(jsonobject.getAsJsonObject("ui"));
      } else {
         GuiWorkspace.m++;
      }

      if (!jsonobject.has("schema")) {
         ClientLog.GenericVoidOps("Config", "Reading legacy module configuration");
      }

      CustomSkySettings.wAsVoid(jsonobject1);
      JsonObject jsonobject2 = new JsonObject();

      for (Entry entry : jsonobject1.entrySet()) {
         String s = arg2.stream().map(Module::getName).filter(((String)entry.getKey())::equalsIgnoreCase).findFirst().orElse((String)entry.getKey());
         jsonobject2.add(s, (JsonElement)entry.getValue());
      }

      jsonobject1 = jsonobject2;
      jsonobject.add("modules", jsonobject2);
      this.H.clear();

      for (Module module1 : arg2) {
         if (module1 instanceof Halloween halloween) {
            halloween.wAsVoid(jsonobject1.keySet().stream().anyMatch("Halloween"::equalsIgnoreCase));
         }
      }

      for (Entry entry1 : jsonobject1.entrySet()) {
         String s1 = (String)entry1.getKey();
         Module module = arg2.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(s1)).findFirst().orElse(null);
         if (module == null) {
            ClientLog.oAsVoid("Config", "Unknown module {} ignored", s1);
         } else {
            try {
               JsonObject jsonobject3 = ((JsonElement)entry1.getValue()).getAsJsonObject();
               ModuleConfigCodec moduleconfigcodec = ModuleConfigCodec.decode(module, jsonobject3);
               moduleconfigcodec.apply(module);
               if (moduleconfigcodec.archive() != null) {
                  this.H.put(module.getName(), moduleconfigcodec.archive());
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.lAsVoid("Config", "Invalid module entry " + s1, runtimeexception);
            }
         }
      }

      this.A = jsonobject.deepCopy();
      this.U = this.QAsJsonObject(arg2);
      ClientLog.GenericVoidOps("Config", "Applied supported profile values; unfamiliar values retained for future saves");
   }

   private static void rAsVoid(Path arg0, String arg1) throws IOException {
      Files.createDirectories(arg0.getParent());
      Path path = Files.createTempFile(arg0.getParent(), "lunex-", ".tmp");

      try {
         Files.writeString(path, arg1);

         try {
            Files.move(path, arg0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException atomicmovenotsupportedexception) {
            Files.move(path, arg0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(path);
      }
   }
}
