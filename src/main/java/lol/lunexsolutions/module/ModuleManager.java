package lol.lunexsolutions.module;

import lol.lunexsolutions.AirPlace;
import lol.lunexsolutions.AuthorizationState;
import lol.lunexsolutions.AutoFarm;
import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CryptoPets;
import lol.lunexsolutions.CrystalChams;
import lol.lunexsolutions.GuiCategory;
import lol.lunexsolutions.Pets;
import lol.lunexsolutions.RealisticWater;
import lol.lunexsolutions.SnowGround;
import lol.lunexsolutions.WalkStyle;
import lol.lunexsolutions.WavingFoliage;
import lol.lunexsolutions.WetGround;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.PlayerItemTickState;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.PlayerActionHandler;
import lol.lunexsolutions.Component_QS;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;

public class ModuleManager {
   private final List<Module> c = new ArrayList<>();
   private final Component_QS n = new Component_QS();

   public void aAsVoid() {
      this.HAsVoid(true);
   }

   public void HAsVoid(boolean arg1) {
      this.hAsVoid(new Aura());
      this.hAsVoid(new AntiKnockback());
      this.hAsVoid(new Backtrack());
      this.hAsVoid(new Criticals());
      this.hAsVoid(new AutoTotem());
      this.hAsVoid(new HoverTotem());
      this.hAsVoid(new Mace());
      this.hAsVoid(new LungeSwap());
      this.hAsVoid(new TotemHit());
      this.hAsVoid(new ShieldBreaker());
      this.hAsVoid(new RodSwap());
      this.hAsVoid(new Reach());
      this.hAsVoid(new TriggerBot());
      this.hAsVoid(new AutoClicker());
      this.hAsVoid(new AutoCrystal());
      this.hAsVoid(new CrystalOptimizer());
      this.hAsVoid(new AnchorTap());
      this.hAsVoid(new AutoAnchor());
      this.hAsVoid(new AutoCart());
      this.hAsVoid(new AntiTrap());
      this.hAsVoid(new AutoWeb());
      this.hAsVoid(new AutoTrap());
      this.hAsVoid(new IgnoreEntity());
      this.hAsVoid(new AimAssist());
      this.hAsVoid(new WTap());
      this.hAsVoid(new Fly());
      this.hAsVoid(new Speed());
      this.hAsVoid(new GrimSpeed());
      this.hAsVoid(new TargetStrafe());
      this.hAsVoid(new Scaffold());
      this.hAsVoid(new Jesus());
      this.hAsVoid(new NoFall());
      this.hAsVoid(new NoSlowdown());
      this.hAsVoid(new NoJumpDelay());
      this.hAsVoid(new AutoSprint());
      this.hAsVoid(new ElytraFly());
      this.hAsVoid(new EntitySpeed());
      this.hAsVoid(new BoatFly());
      this.hAsVoid(new AirStuck());
      this.hAsVoid(new ElytraMotion());
      this.hAsVoid(new ElytraHelper());
      this.hAsVoid(new AutoPearlCatch());
      this.hAsVoid(new WindChargeHop());
      this.hAsVoid(new AutoMLG());
      this.hAsVoid(new Fullbright());
      this.hAsVoid(new Zoom());
      this.hAsVoid(new ESP());
      this.hAsVoid(new XRay());
      this.hAsVoid(new NoBlockRotation());
      this.hAsVoid(new RealisticWater());
      this.hAsVoid(new WavingFoliage());
      this.hAsVoid(new WetGround());
      this.hAsVoid(new SnowGround());
      this.hAsVoid(new Tracers());
      this.hAsVoid(new Nametags());
      this.hAsVoid(new NoWeather());
      this.hAsVoid(new Chams());
      this.hAsVoid(new HandChams());
      this.hAsVoid(new CrystalChams());
      this.hAsVoid(new WalkStyle());
      this.hAsVoid(new Emotes());
      this.hAsVoid(new Pets());
      this.hAsVoid(new CryptoPets());
      this.hAsVoid(new ItemESP());
      this.hAsVoid(new TimeChanger());
      this.hAsVoid(new Animations());
      this.hAsVoid(new ViewModel());
      this.hAsVoid(new Removals());
      this.hAsVoid(new GUIAnimation());
      this.hAsVoid(new Module3DUI());
      this.hAsVoid(new WorldMenu());
      this.hAsVoid(new LineGlyphs());
      this.hAsVoid(new PearlParticles());
      this.hAsVoid(new SkyShader());
      this.hAsVoid(new SwordModels());
      this.hAsVoid(new StorageESP());
      this.hAsVoid(new PlayerTrail());
      this.hAsVoid(new HitFX());
      this.hAsVoid(new KillFX());
      this.hAsVoid(new Halloween());
      this.hAsVoid(new ItemPhysic());
      this.hAsVoid(new DamageMarkers());
      this.hAsVoid(new WorldLyrics());
      this.hAsVoid(new IslandLyrics());
      this.hAsVoid(new EchoHand());
      this.hAsVoid(new FlameHands());
      this.hAsVoid(new HitSounds());
      this.hAsVoid(new PlayerModel());
      this.hAsVoid(new SkinChanger());
      this.hAsVoid(new Capes());
      this.hAsVoid(new JumpFX());
      this.hAsVoid(new BlockOverlay());
      this.hAsVoid(new TargetAura());
      this.hAsVoid(new SelfVisuals());
      this.hAsVoid(new WorldColor());
      this.hAsVoid(new MotionBlur());
      this.hAsVoid(new AmbientParticles());
      this.hAsVoid(new AstralWeaponTrails());
      this.hAsVoid(new CelestialWeather());
      this.hAsVoid(new TargetHUD());
      this.hAsVoid(new StaffList());
      this.hAsVoid(new CustomCrosshair());
      this.hAsVoid(new ClickPulse());
      this.hAsVoid(new Freelook());
      this.hAsVoid(new HUD());
      this.hAsVoid(new CustomSky());
      this.hAsVoid(new StretchedRes());
      this.hAsVoid(new ChinaHat());
      this.hAsVoid(new Wings());
      this.hAsVoid(new HeadlessKorblox());
      this.hAsVoid(new lunex());
      this.hAsVoid(new NameChanger());
      if (arg1) {
         this.EAsModule(HUD.class).setEnabled(true);
      }

      this.hAsVoid(new Performance());
      this.hAsVoid(new AutoTool());
      this.hAsVoid(new PrimeChunkFinder());
      this.hAsVoid(new Freecam());
      this.hAsVoid(new SmoothCamera());
      this.hAsVoid(new FakeLag());
      this.hAsVoid(new AutoArmor());
      this.hAsVoid(new AutoEat());
      this.hAsVoid(new ChestStealer());
      this.hAsVoid(new AutoRespawn());
      this.hAsVoid(new AutoDisconnect());
      this.hAsVoid(new InvCleaner());
      this.hAsVoid(new MCFriend());
      this.hAsVoid(new AutoGap());
      this.hAsVoid(new NoBreakDelay());
      this.hAsVoid(new FastUse());
      this.hAsVoid(new AutoDrain());
      this.hAsVoid(new SusChunkFinder());
      this.hAsVoid(new SpawnerFinder());
      this.hAsVoid(new BaseFinder());
      this.hAsVoid(new AutoSell());
      this.hAsVoid(new HomeMacro());
      this.hAsVoid(new LightDebug());
      this.hAsVoid(new MotionScanner());
      this.hAsVoid(new HolesESP());
      this.hAsVoid(new AirPlace());
      this.hAsVoid(new AutoFarm());
      this.hAsVoid(new AutoTunnel());
      this.hAsVoid(new FakePay());
      this.hAsVoid(new FakeSpawner());
      this.hAsVoid(new SpinBot());
      if (arg1) {
         this.EAsModule(FakeSpawner.class).pAsVoid();
      }
   }

   private void hAsVoid(Module arg1) {
      if (GuiCategory.SAsAk(arg1) == GuiCategory.COMBAT) {
         arg1.offerHoldKeybind();
      }

      this.c.add(arg1);
   }

   public void PlayerActionHandler() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!AuthorizationState.ZAsBoolean() || !true) {
         for (Module module : this.c) {
            module.suspendForDisconnect();
         }

         PlayerItemTickState.yAsVoid();
         AuraCombatState.gAsVoid();
         PlayerStateCheck.bAsVoid();
         b_.AAsVoid();
         PlayerActionHandler.kAsVoid();
      }

      if (this.n.qAsBoolean(class_310.field_1724, class_310.field_1687, class_310.field_1724 != null && class_310.field_1724.method_5805())) {
         for (Module module1 : this.c) {
            module1.suspendForDisconnect();
         }

         FakeLag.AAsVoid();
         PlayerItemTickState.yAsVoid();
         AuraCombatState.gAsVoid();
         PlayerStateCheck.bAsVoid();
         b_.AAsVoid();
         PlayerActionHandler.kAsVoid();
      }
   }

   public void rAsVoid() {
      this.PlayerActionHandler();
      PlayerStateCheck.bAsVoid();
      b_.RenderKStage();

      for (Module module : this.c) {
         module.activatePending();
      }

      for (Module.Type_s module$type_s : Module.Type_s.values()) {
         for (Module module1 : this.c) {
            if (module1.isRuntimeActive() && module1.getTickPhase() == module$type_s) {
               try {
                  module1.onTick();
               } catch (IllegalStateException authorizationchangedexception) {
                  module1.suspendForDisconnect();
               } catch (RuntimeException runtimeexception) {
                  ClientLog.lAsVoid("Module", "Tick failed; disabling " + module1.getName(), runtimeexception);
                  module1.disable();
               }
            }
         }

         if (module$type_s == Module.Type_s.INTENT) {
            PlayerStateCheck.aAsVoid();
         }
      }
   }

   public List<Module> NAsList() {
      return this.c;
   }

   public List<Module> ZAsList(Category arg1) {
      ArrayList arraylist = new ArrayList();

      for (Module module : this.c) {
         if (module.getCategory() == arg1) {
            arraylist.add(module);
         }
      }

      return arraylist;
   }

   public List<Module> FAsList() {
      ArrayList arraylist = new ArrayList();

      for (Module module : this.c) {
         if (module.isEnabled()) {
            arraylist.add(module);
         }
      }

      return arraylist;
   }

   public Module TAsModule(String arg1) {
      for (Module module : this.c) {
         if (module.getName().equalsIgnoreCase(arg1)) {
            return module;
         }
      }

      return null;
   }

   public <T extends Module> T EAsModule(Class<T> arg1) {
      for (Module module : this.c) {
         if (arg1.isInstance(module)) {
            return (T)module;
         }
      }

      return null;
   }
}
