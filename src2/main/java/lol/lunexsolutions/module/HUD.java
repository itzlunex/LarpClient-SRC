package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.TextDrawing;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class HUD extends Module {
   public final ModeSetting T = this.addSetting(new ModeSetting("HUD Font", "Font used by every HUD overlay", "Inter", "Inter", "SF Pro", "Minecraft"));
   public final TextSetting O = this.addSetting(new TextSetting("Staff Names", "Donut account names, comma separated; blank uses the reference list", ""));
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Watermark", "Show Lunex watermark", true));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Module List", "Show active modules", true));
   private final BooleanSetting Y = this.addSetting(new BooleanSetting("Info Panel", "Show coords/fps/ping etc", true));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Keybinds", "Show active module keybinds", true));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Potions", "Show active potion effects", false));
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Armor", "Show armor display", true));
   public final BooleanSetting k = this.addSetting(new BooleanSetting("Speed", "Show the speed graph", false));
   public final BooleanSetting K = this.addSetting(new BooleanSetting("Inventory", "Show the Larp inventory widget", false));
   public final BooleanSetting x = this.addSetting(new BooleanSetting("Cooldowns", "Show item cooldowns", false));
   public final BooleanSetting U = this.addSetting(new BooleanSetting("Radar", "Show nearby players", false));
   public final BooleanSetting o = this.addSetting(new BooleanSetting("Keystrokes", "Show movement keys and mouse buttons as they are pressed", false));
   public final BooleanSetting C = this.addSetting(new BooleanSetting("Music Bar", "Retired music-widget preference", false));
   public final BooleanSetting r = this.addSetting(new BooleanSetting("Watermark User", "Show player name", true));
   public final BooleanSetting X = this.addSetting(new BooleanSetting("Watermark IP", "Show server address", true));
   public final BooleanSetting v = this.addSetting(new BooleanSetting("Watermark FPS", "Show frame rate", true));
   public final BooleanSetting h = this.addSetting(new BooleanSetting("Watermark Time", "Show local time", true));
   public final ModeSetting a = this.addSetting(new ModeSetting("Watermark Logo Side", "Logo tile position", "Left", "Left", "Right"));
   public final ModeSetting H = this.addSetting(
      new ModeSetting("Keybind Display", "Show every bound module or only enabled modules", "Always", "Always", "Active Only")
   );
   public final ModeSetting V = this.addSetting(new ModeSetting("Cooldown Items", "Which cooldown items to display", "Combat", "Combat", "All"));
   public final BooleanSetting G = this.addSetting(new BooleanSetting("Inventory Header", "Show inventory title", true));
   public final NumberSetting p = this.addSetting(new NumberSetting("Radar Range", "Nearby radar range in blocks", 47.0, 20.0, 80.0, 5.0));
   public final BooleanSetting s = this.addSetting(new BooleanSetting("Radar Mobs", "Show nearby mobs", false));
   public final BooleanSetting c = this.addSetting(new BooleanSetting("Keystrokes Mouse", "Show the left and right mouse buttons", true));
   public final BooleanSetting n = this.addSetting(new BooleanSetting("Keystrokes Space", "Show the jump key", true));
   public final BooleanSetting i = this.addSetting(new BooleanSetting("Keystrokes CPS", "Clicks per second under each mouse button", true));
   public final BooleanSetting E = this.addSetting(new BooleanSetting("Keystrokes Arrows", "Label the movement keys with arrows instead of WASD", false));
   public final NumberSetting L = this.addSetting(new NumberSetting("Keystrokes Padding", "Space between the keys and the card edge", 5.0, 1.0, 10.0, 1.0));
   public final NumberSetting A = this.addSetting(new NumberSetting("Keystrokes BG Alpha", "Card background opacity, from 0 to 255", 150.0, 0.0, 255.0, 5.0));
   public final BooleanSetting l = this.addSetting(new BooleanSetting("Keystrokes Shadow", "Soft shadow under the card", true));
   public final ModeSetting J = this.addSetting(new ModeSetting("Music Layout", "Music card layout", "Bottom", "Bottom", "Compact"));
   public final BooleanSetting y = this.addSetting(new BooleanSetting("Music Progress", "Show track progress", true));
   public final BooleanSetting z = this.addSetting(new BooleanSetting("Music Time", "Show track position and duration", true));
   public final ModeSetting w = this.addSetting(new ModeSetting("Armor Layout", "Equipment arrangement", "Horizontal", "Horizontal", "Vertical"));
   public final NumberSetting d = this.addSetting(new NumberSetting("Armor Spacing", "Space between equipment slots", 5.0, 0.0, 20.0, 1.0));
   public final ModeSetting q = this.addSetting(new ModeSetting("Armor Durability", "Durability labels", "Percent", "Off", "Percent", "Remaining"));
   public final BooleanSetting e = this.addSetting(new BooleanSetting("Armor Bars", "Color-coded durability bars", true));
   public final BooleanSetting F = this.addSetting(new BooleanSetting("Armor Background", "Draw equipment panel", false));
   public final BooleanSetting W = this.addSetting(
      new BooleanSetting("Armor Empty Slots", "Reserve spacing for empty slots without drawing placeholders", true)
   );
   public final BooleanSetting N = this.addSetting(new BooleanSetting("Armor Reverse", "Reverse equipment order", false));
   public final BooleanSetting j = this.addSetting(new BooleanSetting("Armor Held Items", "Include main hand and offhand", false));
   public final ColorSetting P = this.addSetting(new ColorSetting("Speed Header", "Speed graph header color and opacity", -1291845632));
   public final ColorSetting b = this.addSetting(new ColorSetting("Speed Background", "Speed graph body color and opacity", -1291845632));
   public final ColorSetting D = this.addSetting(new ColorSetting("Speed Line", "Speed graph curve color", -1841171));
   private final BooleanSetting I = this.addSetting(new BooleanSetting("Blur Panels", "Reuse one scene blur beneath HUD panels", false));
   private final BooleanSetting Q = this.addSetting(new BooleanSetting("Light Sweep", "Faint light band crossing every HUD panel", true));
   private static HUD t;

   public List<Setting<?>> GAsList() {
      return List.of(this.P, this.b, this.D);
   }

   public List<Setting<?>> CAsList() {
      return List.of(this.c, this.n, this.i, this.E, this.L, this.A);
   }

   public List<Setting<?>> FAsList() {
      return List.of(this.B, this.S, this.Y, this.R, this.u, this.f, this.k, this.K, this.x, this.U, this.o);
   }

   public List<Setting<?>> cAsList() {
      return List.of(this.C, this.J, this.y, this.z, this.O, this.l);
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.T, this.I, this.Q);
   }

   public List<Setting<?>> LAsList(String arg1) {
      List list = switch (arg1) {
         case "speed" -> this.GAsList();
         case "keybinds" -> List.of(this.H, this.I);
         case "inventory" -> List.of(this.G, this.I);
         case "cooldowns" -> List.of(this.V, this.I);
         case "staffs" -> List.of(this.I);
         case "keystrokes" -> {
            ArrayList arraylist = new ArrayList<>(this.CAsList());
            arraylist.add(this.I);
            yield List.copyOf(arraylist);
         }
         case "radar" -> List.of(this.p, this.s, this.I);
         case "armor" -> List.of(this.w, this.d, this.q, this.e, this.F, this.W, this.N, this.j, this.I);
         case "watermark" -> List.of(this.r, this.X, this.v, this.h, this.a, this.I);
         case "info", "effects", "target" -> List.of(this.I);
         default -> List.of();
      };
      return Stream.concat(Stream.of(this.T), list.stream()).distinct().toList();
   }

   public boolean VAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(358) == 1734432567 ? this.isOperational() && this.k.getValue() : false;
   }

   public boolean fAsBoolean(String arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(359) == 1117951808) {
         if (this.isOperational()) {
            switch (arg1) {
               case "inventory":
                  if (this.K.getValue()) {
                     return true;
                  }
                  break;
               case "cooldowns":
                  if (this.x.getValue()) {
                     return true;
                  }
                  break;
               case "radar":
                  if (this.U.getValue()) {
                     return true;
                  }
                  break;
               case "keystrokes":
                  if (this.o.getValue()) {
                     return true;
                  }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean wAsBoolean() {
      return this.isOperational() && this.I.getValue();
   }

   public boolean PAsBoolean() {
      return this.Q.getValue();
   }

   public HUD() {
      super("HUD", "Choose on-screen information", Category.RENDER, -1);
      t = this;
      this.T.onChanged(arg0 -> {
         TextDrawing.XAsVoid();
         ClientLog.GAsVoid("HUD", "HUD font changed to {}", arg0);
      });

      for (Setting setting : List.of(this.r, this.X, this.v, this.h, this.a)) {
         setting.visibleWhen(this.B::getValue);
      }

      this.H.visibleWhen(this.R::getValue);
      this.V.visibleWhen(this.x::getValue);
      this.G.visibleWhen(this.K::getValue);
      this.p.visibleWhen(this.U::getValue);
      this.s.visibleWhen(this.U::getValue);

      for (Setting setting2 : this.CAsList()) {
         setting2.visibleWhen(this.o::getValue);
      }

      this.i.visibleWhen(() -> this.o.getValue() && this.c.getValue());

      for (Setting setting3 : this.cAsList()) {
         setting3.visibleWhen(() -> false);
      }

      for (Setting setting4 : this.GAsList()) {
         setting4.visibleWhen(this.k::getValue);
      }

      for (Setting setting1 : new Setting[]{this.w, this.d, this.q, this.e, this.F, this.W, this.N, this.j}) {
         setting1.visibleWhen(this.f::getValue);
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(360) != 2036076434) {
         throw new AuthorizationChangedException();
      }
   }

   @Override
   public void onDisable() {
   }

   public static HUD EAsHUD() {
      return t;
   }

   public boolean RAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(361) == 1917509125 ? this.isOperational() && this.B.getValue() : false;
   }

   public boolean UAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(362) == 728092685 ? this.isOperational() && this.S.getValue() : false;
   }

   public boolean zAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(363) == 341539365 ? this.isOperational() && this.Y.getValue() : false;
   }

   public boolean cAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(364) == 1815438244 ? this.isOperational() && this.R.getValue() : false;
   }

   public boolean rAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(365) == 1333483233 ? this.isOperational() && this.u.getValue() : false;
   }

   public boolean BAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(366) == 2081889770 ? this.isOperational() && this.f.getValue() : false;
   }
}
