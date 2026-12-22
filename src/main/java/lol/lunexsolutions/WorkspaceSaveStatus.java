package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

public final class WorkspaceSaveStatus {
   public static final int D = 64;
   private static long W = -1L;
   private final BooleanSupplier d;
   private final Predicate<HudRenderer.Type_m> p;
   private final List<Module> H;
   private final HudEditorController M;
   private final ArrayDeque<WorkspaceSaveStatus.Type_m> z = new ArrayDeque<>();
   private final ArrayDeque<WorkspaceSaveStatus.Type_m> N = new ArrayDeque<>();
   private WorkspaceSaveStatus.Type_m v;
   private long m;
   private long S;
   private boolean G;
   private boolean a;
   private String g;

   public WorkspaceSaveStatus(BooleanSupplier arg1, Predicate<HudRenderer.Type_m> arg2) {
      this(arg1, arg2, List.of());
   }

   public WorkspaceSaveStatus(BooleanSupplier arg1, Predicate<HudRenderer.Type_m> arg2, List<Module> arg3) {
      this.m = GuiWorkspace.m;
      this.g = "Saved";
      this.H = List.copyOf(arg3);
      this.d = arg1;
      this.p = arg2;
      this.G = W == GuiWorkspace.m;
      if (this.G) {
         this.g = "Save failed. Retry";
      }

      this.M = new HudEditorController(this::bAsBoolean, arg0 -> {}, () -> {});
      this.M.NAsVoid(arg2);
   }

   public HudEditorController gAsOz() {
      return this.M;
   }

   public HudRenderer.Type_m aAsLp_Type_m() {
      return this.M.nAsLp_Type_m();
   }

   public boolean CAsBoolean() {
      return !this.z.isEmpty();
   }

   public boolean yAsBoolean() {
      return !this.N.isEmpty();
   }

   public int cAsInt() {
      return this.z.size();
   }

   public boolean jAsBoolean() {
      return this.G;
   }

   public String EAsString() {
      return this.g;
   }

   public void eAsVoid(HudRenderer.Type_m arg1) {
      this.M.pAsVoid(arg1);
      this.bAsBoolean();
   }

   public void rAsVoid() {
      this.KAsBoolean();
      if (this.v == null) {
         this.v = WorkspaceSaveStatus.Type_m.capture(this.H);
      }
   }

   public void VAsVoid() {
      this.a = true;
   }

   public void WAsVoid(Runnable arg1) {
      this.rAsVoid();
      arg1.run();
      this.bAsBoolean();
   }

   public boolean bAsBoolean() {
      if (this.m != GuiWorkspace.m) {
         this.KAsBoolean();
         return true;
      } else {
         byte AuraEffectDispatcher = (byte)(this.a ? 1 : 0);
         if (this.v != null) {
            if (!this.v.equals(WorkspaceSaveStatus.Type_m.capture(this.H))) {
               AAsVoid(this.z, this.v);
               this.N.clear();
               AuraEffectDispatcher = 1;
            }

            this.v = null;
         }

         this.G |= AuraEffectDispatcher != 0;
         this.a = false;
         return AuraEffectDispatcher != 0 ? this.EAsBoolean() : !this.G;
      }
   }

   public boolean EAsBoolean() {
      if (!this.G) {
         return true;
      } else {
         this.S++;
         if (this.d.getAsBoolean()) {
            this.G = false;
            W = -1L;
            this.g = "Saved";
            ClientLog.XVoidOps("HUD editor", "Saved completed workspace edit");
            return true;
         } else {
            W = this.m;
            this.g = "Save failed. Retry";
            ClientLog.oAsVoid("HUD editor", "Workspace save failed; pending edits retained for retry");
            return false;
         }
      }
   }

   public boolean xAsBoolean() {
      return this.sAsBoolean(this.z, this.N);
   }

   public boolean sAsBoolean() {
      return this.sAsBoolean(this.N, this.z);
   }

   private boolean sAsBoolean(ArrayDeque<WorkspaceSaveStatus.Type_m> arg1, ArrayDeque<WorkspaceSaveStatus.Type_m> arg2) {
      this.M.NAsBoolean(0);
      this.bAsBoolean();
      if (arg1.isEmpty()) {
         return false;
      } else {
         AAsVoid(arg2, WorkspaceSaveStatus.Type_m.capture(this.H));
         arg1.removeLast().restore();
         this.G = true;
         this.EAsBoolean();
         return true;
      }
   }

   private static void AAsVoid(ArrayDeque<WorkspaceSaveStatus.Type_m> arg0, WorkspaceSaveStatus.Type_m arg1) {
      if (arg0.size() == 64) {
         arg0.removeFirst();
      }

      arg0.addLast(arg1);
   }

   public void dAsVoid(int arg1, int arg2, int arg3, int arg4) {
      HudRenderer.Type_m hudrenderer$type_m = this.aAsLp_Type_m();
      if (hudrenderer$type_m != null && !this.p.test(hudrenderer$type_m)) {
         this.WAsVoid(
            () -> hudrenderer$type_m.TextStyleHelper(
               Obf_e9a65e8b.LAsInt(hudrenderer$type_m.PAsInt(arg3) + arg1, hudrenderer$type_m.vAsInt(), arg3),
               Obf_e9a65e8b.LAsInt(hudrenderer$type_m.ZAsInt(arg4) + arg2, hudrenderer$type_m.IntTableOps(), arg4),
               arg3,
               arg4
            )
         );
      }
   }

   public void TextStyleHelper() {
      this.WAsVoid(() -> HudRenderer.dAsVoid(arg1 -> !this.p.test(arg1)));
   }

   public void JDoubleOps(boolean arg1, boolean arg2) {
      GuiWorkspace.Type_a guiworkspace$type_a = GuiWorkspace.c;
      if (guiworkspace$type_a.snapping() != arg1 || guiworkspace$type_a.grid() != arg2) {
         GuiWorkspace.c = new GuiWorkspace.Type_a(guiworkspace$type_a.panel(), guiworkspace$type_a.collapsed(), arg1, arg2);
         this.G = true;
         this.EAsBoolean();
      }
   }

   public boolean KAsBoolean() {
      if (this.m == GuiWorkspace.m) {
         return false;
      } else {
         this.M.eAsVoid(true, true);
         this.z.clear();
         this.N.clear();
         this.v = null;
         this.G = this.a = false;
         this.g = "Saved";
         this.m = GuiWorkspace.m;
         return true;
      }
   }

   public void kAsVoid() {
      this.M.NAsBoolean(0);
      this.bAsBoolean();
   }

   public void LAsVoid() {
      long i = this.S;
      this.M.xAsVoid();
      this.bAsBoolean();
      if (this.S == i) {
         this.EAsBoolean();
      }
   }

   public static enum Type_d {
      NONE,
      WIDGETS,
      STYLE,
      POSITION,
      OPTIONS;
   }

   public record Type_f(Obf_e9a65e8b.Type_p dock, Obf_e9a65e8b.Type_p panel, Obf_e9a65e8b.Type_p body, Obf_e9a65e8b.Type_p retry, List<Obf_e9a65e8b.Type_p> tools, int width, int height) {
      public Type_f(Obf_e9a65e8b.Type_p dock, Obf_e9a65e8b.Type_p panel, Obf_e9a65e8b.Type_p body, Obf_e9a65e8b.Type_p retry, List<Obf_e9a65e8b.Type_p> tools, int width, int height) {
         tools = List.copyOf(tools);
         this.dock = dock;
         this.panel = panel;
         this.body = body;
         this.retry = retry;
         this.tools = tools;
         this.width = width;
         this.height = height;
      }

      public static WorkspaceSaveStatus.Type_f calculate(
         int arg0, int arg1, WorkspaceSaveStatus.Type_d arg2, int arg3, int arg4, int arg5, boolean arg6, boolean arg7
      ) {
         if (!arg6) {
            return new WorkspaceSaveStatus.Type_f(null, null, null, null, List.of(), arg0, arg1);
         } else {
            int i = Math.min(12, Math.max(0, arg0 / 4));
            int j = Math.max(1, Math.min(340, arg0 - i * 2));
            Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_p = new Obf_e9a65e8b.Type_p((arg0 - j) / 2, Math.max(0, arg1 - i - 42), j, Math.min(42, arg1));
            ArrayList arraylist = new ArrayList();
            int k = Math.max(2, j - 172);
            int[] aint = new int[]{k / 2 + 4, 28, 28, 28, k - k / 2 - 4, 56};
            double d0 = Math.min(1.0, (double)Math.max(1, j - 32) / Arrays.stream(aint).sum());
            int l = Obf_e9a65e8b$type_p.x() + 6;

            for (int i1 : aint) {
               int j1 = Math.max(1, (int)Math.floor(i1 * d0));
               arraylist.add(new Obf_e9a65e8b.Type_p(l, Obf_e9a65e8b$type_p.y() + 6, j1, Math.min(30, Obf_e9a65e8b$type_p.height())));
               l += j1 + 4;
            }

            Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_px = arg7 ? new Obf_e9a65e8b.Type_p((arg0 - Math.min(208, j)) / 2, Math.max(0, Obf_e9a65e8b$type_p.y() - 29), Math.min(208, j), 22) : null;
            if (arg2 == WorkspaceSaveStatus.Type_d.NONE) {
               return new WorkspaceSaveStatus.Type_f(Obf_e9a65e8b$type_p, null, null, Obf_e9a65e8b$type_px, arraylist, arg0, arg1);
            } else {
               int i2 = Math.max(1, Math.min(arg2 == WorkspaceSaveStatus.Type_d.WIDGETS ? 268 : 260, arg0 - i * 2));
               int j2 = header(arg2);
               int k2 = Math.max(1, Obf_e9a65e8b$type_p.y() - (arg7 ? 40 : 12) - i);
               int l2 = Math.min(j2 + Math.min(Math.max(0, arg3), 280) + 10, k2);
               int k1 = Math.clamp(arg4 < 0 ? Obf_e9a65e8b$type_p.x() : arg4, i, Math.max(i, arg0 - i - i2));
               int l1 = Math.clamp(arg5 < 0 ? Obf_e9a65e8b$type_p.y() - l2 - 12 : arg5, i, Math.max(i, Obf_e9a65e8b$type_p.y() - (arg7 ? 40 : 12) - l2));
               Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_pxx = new Obf_e9a65e8b.Type_p(k1, l1, i2, l2);
               Obf_e9a65e8b.Type_p Obf_e9a65e8b$type_pxxx = new Obf_e9a65e8b.Type_p(k1 + 10, l1 + Math.min(j2, l2), Math.max(1, i2 - 20), Math.max(0, l2 - j2 - 10));
               return new WorkspaceSaveStatus.Type_f(Obf_e9a65e8b$type_p, Obf_e9a65e8b$type_pxx, Obf_e9a65e8b$type_pxxx, Obf_e9a65e8b$type_px, arraylist, arg0, arg1);
            }
         }
      }

      public static int header(WorkspaceSaveStatus.Type_d arg0) {
         return arg0 == WorkspaceSaveStatus.Type_d.WIDGETS
            ? 78
            : (arg0 != WorkspaceSaveStatus.Type_d.STYLE && arg0 != WorkspaceSaveStatus.Type_d.POSITION ? 45 : 76);
      }

      public boolean panelContains(double arg1, double arg3) {
         return this.panel != null && this.panel.contains(arg1, arg3, 0);
      }

      public boolean canvasContains(double arg1, double arg3) {
         return arg1 >= 0.0
            && arg1 < this.width
            && arg3 >= 0.0
            && arg3 < this.height
            && !this.panelContains(arg1, arg3)
            && (this.dock == null || !this.dock.contains(arg1, arg3, 0))
            && (this.retry == null || !this.retry.contains(arg1, arg3, 0));
      }

      public boolean controlContains(Obf_e9a65e8b.Type_p arg1, double arg2, double arg4) {
         return this.body != null && this.body.contains(arg2, arg4, 0) && arg1.contains(arg2, arg4, 0);
      }
   }

   public record Type_m(
      Map<String, GuiWorkspace.Type_g> positions, Map<String, GuiWorkspace.Type_z> styles, Map<Setting<?>, Object> settings, Map<Module, Boolean> owners
   ) {
      public Type_m(
         Map<String, GuiWorkspace.Type_g> positions, Map<String, GuiWorkspace.Type_z> styles, Map<Setting<?>, Object> settings, Map<Module, Boolean> owners
      ) {
         positions = Map.copyOf(positions);
         styles = Map.copyOf(styles);
         settings = Map.copyOf(settings);
         owners = Map.copyOf(owners);
         this.positions = positions;
         this.styles = styles;
         this.settings = settings;
         this.owners = owners;
      }

      public static WorkspaceSaveStatus.Type_m capture() {
         return capture(List.of());
      }

      public static WorkspaceSaveStatus.Type_m capture(List<Module> arg0) {
         LinkedHashMap linkedhashmap = new LinkedHashMap();
         LinkedHashMap linkedhashmap1 = new LinkedHashMap();

         for (Module module : arg0) {
            linkedhashmap1.put(module, module.isEnabled());

            for (Setting setting : module.getSettings()) {
               linkedhashmap.put(setting, setting.getValue());
            }
         }

         return new WorkspaceSaveStatus.Type_m(GuiWorkspace.B, GuiWorkspace.v, linkedhashmap, linkedhashmap1);
      }

      private static void restoreSetting(Setting<?> arg0, Object arg1) {
         if (!Objects.equals(arg0.getValue(), arg1)) {
            ((Setting<Object>)arg0).setValue(arg1);
         }
      }

      public void restore() {
         GuiWorkspace.B.clear();
         GuiWorkspace.B.putAll(this.positions);
         GuiWorkspace.v.clear();
         GuiWorkspace.v.putAll(this.styles);
         this.settings.forEach(WorkspaceSaveStatus.Type_m::restoreSetting);
         this.owners.forEach((arg0, arg1) -> {
            if (arg0.isEnabled() != arg1) {
               arg0.setEnabled(arg1);
            }
         });
      }
   }
}
