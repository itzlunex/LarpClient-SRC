package lol.lunexsolutions;

import lol.lunexsolutions.module.AmbientParticles;
import lol.lunexsolutions.module.Animations;
import lol.lunexsolutions.module.AstralWeaponTrails;
import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.AutoAnchor;
import lol.lunexsolutions.module.AutoArmor;
import lol.lunexsolutions.module.AutoCart;
import lol.lunexsolutions.module.AutoClicker;
import lol.lunexsolutions.module.AutoCrystal;
import lol.lunexsolutions.module.AutoPearlCatch;
import lol.lunexsolutions.module.AutoSell;
import lol.lunexsolutions.module.AutoTrap;
import lol.lunexsolutions.module.BaseFinder;
import lol.lunexsolutions.module.BlockOverlay;
import lol.lunexsolutions.module.CelestialWeather;
import lol.lunexsolutions.module.Chams;
import lol.lunexsolutions.module.ChinaHat;
import lol.lunexsolutions.module.CustomCrosshair;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.DamageMarkers;
import lol.lunexsolutions.module.ESP;
import lol.lunexsolutions.module.EchoHand;
import lol.lunexsolutions.module.FakeSpawner;
import lol.lunexsolutions.module.FlameHands;
import lol.lunexsolutions.module.GUIAnimation;
import lol.lunexsolutions.module.HUD;
import lol.lunexsolutions.module.Halloween;
import lol.lunexsolutions.module.HandChams;
import lol.lunexsolutions.module.HeadlessKorblox;
import lol.lunexsolutions.module.HitFX;
import lol.lunexsolutions.module.HitSounds;
import lol.lunexsolutions.module.HolesESP;
import lol.lunexsolutions.module.HomeMacro;
import lol.lunexsolutions.module.ItemESP;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.KillFX;
import lol.lunexsolutions.module.LightDebug;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.MotionBlur;
import lol.lunexsolutions.module.MotionScanner;
import lol.lunexsolutions.module.Nametags;
import lol.lunexsolutions.module.PearlParticles;
import lol.lunexsolutions.module.Performance;
import lol.lunexsolutions.module.PlayerModel;
import lol.lunexsolutions.module.PlayerTrail;
import lol.lunexsolutions.module.Removals;
import lol.lunexsolutions.module.RodSwap;
import lol.lunexsolutions.module.Scaffold;
import lol.lunexsolutions.module.SelfVisuals;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.SkyShader;
import lol.lunexsolutions.module.StorageESP;
import lol.lunexsolutions.module.SwordModels;
import lol.lunexsolutions.module.TargetAura;
import lol.lunexsolutions.module.Tracers;
import lol.lunexsolutions.module.ViewModel;
import lol.lunexsolutions.module.Wings;
import lol.lunexsolutions.module.WorldColor;
import lol.lunexsolutions.module.XRay;
import lol.lunexsolutions.module.Zoom;
import lol.lunexsolutions.module.ModuleNumberSeting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

public final class ControlSettings {
   public static List<ControlSettings.Type_h> FAsList(Module arg0) {
      if (arg0 instanceof ModuleNk ModuleNk) {
         ArrayList arraylist1 = new ArrayList();
         arraylist1.add(new ControlSettings.Type_h("Sky", List.of(ModuleNk.wAsModeSetting())));
         if (ModuleNk.IAsModule() instanceof CustomSky customsky) {
            arraylist1.addAll(rAsList(customsky));
         } else if (ModuleNk.IAsModule() instanceof SkyShader skyshader1) {
            arraylist1.addAll(vAsList(skyshader1));
         }

         arraylist1.add(ControlSettings.Type_h.advanced("Existing keybinds", ModuleNk.BlockPosListUtils()));
         return List.copyOf(arraylist1);
      } else {
         ArrayList arraylist = new ArrayList();
         Set set = Collections.newSetFromMap(new IdentityHashMap());
         if (arg0.keybindMode() != null) {
            set.add(arg0.keybindMode());
         }

         if (arg0 instanceof AutoClicker autoclicker) {
            arraylist.add(new ControlSettings.Type_h("Click controls", autoclicker.nAsList()));
            arraylist.add(new ControlSettings.Type_h("Timing", autoclicker.LAsList()));
            arraylist.add(new ControlSettings.Type_h("Targets and mining", autoclicker.FAsList()));
         }

         if (arg0 instanceof RodSwap rodswap) {
            arraylist.add(new ControlSettings.Type_h("Rod controls", rodswap.qAsList()));
            arraylist.add(new ControlSettings.Type_h("Range and timing", rodswap.jAsList()));
         }

         if (arg0 instanceof Halloween halloween) {
            arraylist.add(new ControlSettings.Type_h("After Dark", halloween.MAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Customize Effects", halloween.VAsList()));
         }

         if (arg0 instanceof Zoom zoom) {
            arraylist.add(new ControlSettings.Type_h("Zoom controls", zoom.jAsList()));
            arraylist.add(new ControlSettings.Type_h("View", zoom.FAsList()));
         }

         if (arg0 instanceof Removals removals) {
            arraylist.add(new ControlSettings.Type_h("Effects", removals.QAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Sounds", removals.dAsList(), true));
         }

         if (arg0 instanceof AutoCrystal autocrystal) {
            arraylist.add(new ControlSettings.Type_h("Actions", autocrystal.HAsList()));
            arraylist.add(new ControlSettings.Type_h("Obsidian bases", autocrystal.NAsList()));
            arraylist.add(new ControlSettings.Type_h("Targets", autocrystal.zAsList()));
            arraylist.add(new ControlSettings.Type_h("Aim", autocrystal.kAsList()));
            arraylist.add(new ControlSettings.Type_h("Damage and pauses", autocrystal.VAsList()));
         }

         if (arg0 instanceof AutoAnchor autoanchor) {
            arraylist.add(new ControlSettings.Type_h("Actions", autoanchor.BlockPosListUtils()));
            arraylist.add(new ControlSettings.Type_h("Targets", autoanchor.sAsList()));
            arraylist.add(new ControlSettings.Type_h("Aim", autoanchor.MAsList()));
            arraylist.add(new ControlSettings.Type_h("Damage and pauses", autoanchor.wAsList()));
         }

         if (arg0 instanceof AutoCart autocart) {
            arraylist.add(new ControlSettings.Type_h("Aim", autocart.QAsList()));
            arraylist.add(new ControlSettings.Type_h("Shot", autocart.YListOps()));
            arraylist.add(new ControlSettings.Type_h("Targets", autocart.dAsList()));
            arraylist.add(new ControlSettings.Type_h("Damage", autocart.qAsList()));
         }

         if (arg0 instanceof AutoPearlCatch autopearlcatch) {
            arraylist.add(new ControlSettings.Type_h("Catch", autopearlcatch.LAsList()));
            arraylist.add(new ControlSettings.Type_h("Aim", autopearlcatch.zAsList()));
         }

         if (arg0 instanceof Performance performance) {
            arraylist.add(new ControlSettings.Type_h("Render quality", performance.BlockPosListUtils()));
            arraylist.add(new ControlSettings.Type_h("Chunks and frame rate", performance.RAsList()));
         }

         if (arg0 instanceof AutoArmor autoarmor) {
            arraylist.add(new ControlSettings.Type_h("Armor materials", autoarmor.mAsList()));
         }

         if (arg0 instanceof Aura aura) {
            arraylist.add(new ControlSettings.Type_h("Rotation", aura.cAsList()));
            arraylist.add(new ControlSettings.Type_h("Attack", aura.zAsList()));
            arraylist.add(new ControlSettings.Type_h("Targets", aura.BoxListHelper(), true));
            arraylist.add(new ControlSettings.Type_h("Selection", aura.MAsList()));
            arraylist.add(new ControlSettings.Type_h("Utils", aura.PAsList(), true));
            arraylist.add(new ControlSettings.Type_h("No Attack When", aura.mAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Indicators", aura.ZAsList()));
         }

         if (arg0 instanceof HitSounds hitsounds) {
            arraylist.add(new ControlSettings.Type_h("Custom sound", hitsounds.fAsList()));
            arraylist.add(new ControlSettings.Type_h("Behavior", hitsounds.BoxListHelper()));
         }

         if (arg0 instanceof HitFX hitfx) {
            arraylist.add(new ControlSettings.Type_h("Impact style", hitfx.AAsList()));
            arraylist.add(new ControlSettings.Type_h("Hit rings", hitfx.RAsList()));
            arraylist.add(new ControlSettings.Type_h("Colors", hitfx.tAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Advanced", hitfx.eAsList()));
         }

         if (arg0 instanceof KillFX killfx) {
            arraylist.add(new ControlSettings.Type_h("Finisher", killfx.lAsList()));
            arraylist.add(new ControlSettings.Type_h("Feedback", killfx.XAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Distance", killfx.cAsList()));
         }

         if (arg0 instanceof CustomSky customsky1) {
            arraylist.add(new ControlSettings.Type_h("Sky", List.of(customsky1.YAsModeSetting())));
            arraylist.addAll(rAsList(customsky1));
         }

         if (arg0 instanceof SkyShader skyshader) {
            arraylist.add(new ControlSettings.Type_h("Sky", List.of(skyshader.kAsModeSetting())));
            arraylist.addAll(vAsList(skyshader));
         }

         if (arg0 instanceof WorldColor worldcolor) {
            arraylist.add(new ControlSettings.Type_h("World ambience", List.of(worldcolor.R, worldcolor.p)));
            arraylist.add(new ControlSettings.Type_h("Color grading", List.of(worldcolor.s, worldcolor.a, worldcolor.l)));
            arraylist.add(ControlSettings.Type_h.advanced("Fine grading", List.of(worldcolor.Y, worldcolor.L, worldcolor.t, worldcolor.b, worldcolor.o)));
         }

         if (arg0 instanceof MotionBlur motionblur) {
            arraylist.add(new ControlSettings.Type_h("Motion blur", List.of(motionblur.n, motionblur.h)));
            arraylist.add(ControlSettings.Type_h.advanced("Streaks", List.of(motionblur.G, motionblur.o)));
         }

         if (arg0 instanceof AmbientParticles ambientparticles) {
            arraylist.add(
               new ControlSettings.Type_h(
                  "World particles",
                  List.of(ambientparticles.g, ambientparticles.H, ambientparticles.x, ambientparticles.h, ambientparticles.W, ambientparticles.v)
               )
            );
            arraylist.add(
               new ControlSettings.Type_h("Floating motion", List.of(ambientparticles.G, ambientparticles.E, ambientparticles.N, ambientparticles.z))
            );
            arraylist.add(new ControlSettings.Type_h("Flying comets", List.of(ambientparticles.Q, ambientparticles.O, ambientparticles.T)));
            arraylist.add(
               new ControlSettings.Type_h(
                  "Appearance", List.of(ambientparticles.k, ambientparticles.o, ambientparticles.X, ambientparticles.J, ambientparticles.d)
               )
            );
            arraylist.add(ControlSettings.Type_h.advanced("Particle limit", List.of(ambientparticles.C)));
         }

         if (arg0 instanceof Wings wings) {
            arraylist.add(new ControlSettings.Type_h("Wearers", wings.tAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Appearance", wings.XAsList()));
         }

         if (arg0 instanceof HeadlessKorblox headlesskorblox) {
            arraylist.add(new ControlSettings.Type_h("Wearers", List.of(headlesskorblox.i, headlesskorblox.O), true));
            arraylist.add(new ControlSettings.Type_h("Headless head", List.of(headlesskorblox.T, headlesskorblox.D)));
            arraylist.add(new ControlSettings.Type_h("Korblox leg", List.of(headlesskorblox.a, headlesskorblox.V, headlesskorblox.u, headlesskorblox.P)));
            arraylist.add(new ControlSettings.Type_h("Spike colors", List.of(headlesskorblox.s, headlesskorblox.K, headlesskorblox.Q)));
         }

         if (arg0 instanceof ChinaHat chinahat) {
            arraylist.add(new ControlSettings.Type_h("Wearers", chinahat.aAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Appearance", chinahat.FAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Shape", chinahat.QAsList()));
         }

         if (arg0 instanceof PlayerTrail playertrail) {
            arraylist.add(new ControlSettings.Type_h("Trail", playertrail.qAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", playertrail.fAsList()));
            arraylist.add(new ControlSettings.Type_h("Motion", playertrail.jAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("History and limits", playertrail.hAsList()));
         }

         if (arg0 instanceof AstralWeaponTrails astralweapontrails) {
            arraylist.add(new ControlSettings.Type_h("Effect", astralweapontrails.rAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", astralweapontrails.JAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Advanced", astralweapontrails.BlockPosListUtils()));
         }

         if (arg0 instanceof CelestialWeather celestialweather) {
            arraylist.add(new ControlSettings.Type_h("Effect", celestialweather.XAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", celestialweather.BAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Advanced", celestialweather.NAsList()));
         }

         if (arg0 instanceof SelfVisuals selfvisuals) {
            arraylist.add(new ControlSettings.Type_h("Body effect", selfvisuals.BlockPosListUtils()));
            arraylist.add(new ControlSettings.Type_h("Appearance", selfvisuals.LAsList()));
            arraylist.add(new ControlSettings.Type_h("Motion", selfvisuals.ZAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Refraction", selfvisuals.aAsList()));
         }

         if (arg0 instanceof JumpFX jumpfx) {
            arraylist.add(new ControlSettings.Type_h("Jump effect", jumpfx.gAsList()));
            arraylist.add(new ControlSettings.Type_h("Shape and timing", jumpfx.RAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", jumpfx.zAsList()));
         }

         if (arg0 instanceof TargetAura targetaura) {
            arraylist.add(new ControlSettings.Type_h("Target effect", targetaura.fAsList()));
            arraylist.add(new ControlSettings.Type_h("Colors", targetaura.aAsList()));
         }

         if (arg0 instanceof CustomCrosshair customcrosshair) {
            arraylist.add(new ControlSettings.Type_h("Shape", customcrosshair.yAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", customcrosshair.BlockPosListUtils()));
         }

         if (arg0 instanceof EchoHand echohand) {
            arraylist.add(new ControlSettings.Type_h("Hand effect", echohand.QAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", echohand.pAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("History and motion", echohand.RAsList()));
         }

         if (arg0 instanceof FlameHands flamehands) {
            arraylist.add(new ControlSettings.Type_h("Hand flames", flamehands.MAsList()));
            arraylist.add(new ControlSettings.Type_h("Colors", flamehands.iAsList()));
            arraylist.add(new ControlSettings.Type_h("Motion", flamehands.UAsList()));
         }

         if (arg0 instanceof PearlParticles pearlparticles) {
            arraylist.add(new ControlSettings.Type_h("Pearl trail", pearlparticles.lAsList()));
            arraylist.add(new ControlSettings.Type_h("Colors", pearlparticles.PAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Drift and fade", pearlparticles.vAsList()));
         }

         if (arg0 instanceof DamageMarkers damagemarkers) {
            arraylist.add(new ControlSettings.Type_h("Damage sources", damagemarkers.rAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Labels", damagemarkers.dAsList()));
         }

         if (arg0 instanceof PlayerModel playermodel) {
            arraylist.add(new ControlSettings.Type_h("Character", playermodel.eAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Diagnostics", playermodel.QAsList()));
         }

         if (arg0 instanceof GUIAnimation guianimation) {
            arraylist.add(new ControlSettings.Type_h("Interface", guianimation.vAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Camera", guianimation.XAsList(), true));
            arraylist.add(new ControlSettings.Type_h("World and timing", guianimation.qAsList()));
         }

         if (arg0 instanceof Chams chams) {
            arraylist.add(new ControlSettings.Type_h("Entities", chams.tAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Colors", chams.cAsList()));
            arraylist.add(new ControlSettings.Type_h("Outline and fill", chams.h.xAsList()));
            arraylist.add(new ControlSettings.Type_h("Glow", chams.h.sAsList()));
            arraylist.add(new ControlSettings.Type_h("Gradient motion", chams.h.bAsList()));
            arraylist.add(new ControlSettings.Type_h("Occlusion", chams.OAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Distance and limits", chams.kAsList()));
         }

         if (arg0 instanceof HandChams handchams) {
            arraylist.add(new ControlSettings.Type_h("Colors", handchams.t.PAsList()));
            arraylist.add(new ControlSettings.Type_h("Outline and fill", handchams.t.xAsList()));
            arraylist.add(new ControlSettings.Type_h("Glow", handchams.t.sAsList()));
            arraylist.add(new ControlSettings.Type_h("Gradient motion", handchams.t.bAsList()));
         }

         if (arg0 instanceof ESP esp) {
            arraylist.add(new ControlSettings.Type_h("Entities", esp.OAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Highlight", esp.EAsList()));
            arraylist.add(new ControlSettings.Type_h("Colors", esp.rAsList()));
            arraylist.add(new ControlSettings.Type_h("Stroke", esp.wAsList()));
            arraylist.add(new ControlSettings.Type_h("Health", esp.IAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Limits and alerts", esp.dAsList()));
         }

         if (arg0 instanceof ItemESP itemesp) {
            arraylist.add(new ControlSettings.Type_h("Drops", itemesp.BoxListHelper()));
            arraylist.add(new ControlSettings.Type_h("Appearance", itemesp.rAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Item limit", itemesp.BlockPosListUtils()));
         }

         if (arg0 instanceof Tracers tracers) {
            arraylist.add(new ControlSettings.Type_h("Entities", tracers.oAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Lines", tracers.JAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Entity limit", tracers.yAsList()));
         }

         if (arg0 instanceof Nametags nametags) {
            arraylist.add(new ControlSettings.Type_h("Entities", nametags.ModuleKeyList(), true));
            arraylist.add(new ControlSettings.Type_h("Label content", nametags.sAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Placement", nametags.EAsList()));
         }

         if (arg0 instanceof XRay xray) {
            arraylist.add(new ControlSettings.Type_h("Ore view", xray.OAsList()));
            arraylist.add(new ControlSettings.Type_h("Show", xray.yAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Markers", xray.YListOps()));
            arraylist.add(ControlSettings.Type_h.advanced("Marker limit", xray.zAsList()));
         }

         if (arg0 instanceof CrystalChams crystalchams) {
            arraylist.add(new ControlSettings.Type_h("Crystal", crystalchams.HAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", crystalchams.ModuleKeyList()));
            arraylist.add(new ControlSettings.Type_h("Motion", crystalchams.SAsList()));
         }

         if (arg0 instanceof Pets pets) {
            arraylist.add(new ControlSettings.Type_h("Companion", pets.lAsList()));
            arraylist.add(new ControlSettings.Type_h("Follow", pets.WAsList()));
            arraylist.add(new ControlSettings.Type_h("Finish", pets.FAsList()));
            arraylist.add(new ControlSettings.Type_h("Glow", pets.LAsList()));
         }

         if (arg0 instanceof CryptoPets cryptopets) {
            arraylist.add(new ControlSettings.Type_h("Coins", cryptopets.mAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Ring", cryptopets.DAsList()));
         }

         if (arg0 instanceof RealisticWater realisticwater) {
            arraylist.add(
               new ControlSettings.Type_h("Surface", List.of(realisticwater.C, realisticwater.T, realisticwater.I, realisticwater.K, realisticwater.h))
            );
            arraylist.add(new ControlSettings.Type_h("Water view", List.of(realisticwater.P, realisticwater.L)));
         }

         if (arg0 instanceof WavingFoliage wavingfoliage) {
            arraylist.add(new ControlSettings.Type_h("Foliage", List.of(wavingfoliage.n, wavingfoliage.G, wavingfoliage.R), true));
            arraylist.add(new ControlSettings.Type_h("Wind", List.of(wavingfoliage.Z, wavingfoliage.m, wavingfoliage.M)));
         }

         if (arg0 instanceof WetGround wetground) {
            arraylist.add(new ControlSettings.Type_h("Puddles", List.of(wetground.i, wetground.d, wetground.t, wetground.E, wetground.m)));
            arraylist.add(new ControlSettings.Type_h("Rain", List.of(wetground.X, wetground.r), true));
         }

         if (arg0 instanceof SnowGround snowground) {
            arraylist.add(new ControlSettings.Type_h("Ground", List.of(snowground.I, snowground.j, snowground.G, snowground.P)));
            arraylist.add(new ControlSettings.Type_h("Snowfall", List.of(snowground.a, snowground.R, snowground.S, snowground.o)));
            arraylist.add(new ControlSettings.Type_h("Footsteps", List.of(snowground.Q, snowground.Y)));
         }

         if (arg0 instanceof BlockOverlay blockoverlay) {
            arraylist.add(new ControlSettings.Type_h("Appearance", blockoverlay.MAsList()));
            arraylist.add(new ControlSettings.Type_h("Animation", blockoverlay.vAsList()));
         }

         if (arg0 instanceof ModuleNumberSeting ModuleNumberSeting) {
            arraylist.add(new ControlSettings.Type_h("Detection", ModuleNumberSeting.detectionSettings()));
            if (ModuleNumberSeting instanceof BaseFinder basefinder) {
               arraylist.add(new ControlSettings.Type_h("Diagnostics", basefinder.WAsList()));
            }

            arraylist.add(new ControlSettings.Type_h("Scanning", ModuleNumberSeting.AAsList()));
            arraylist.add(new ControlSettings.Type_h("Markers", ModuleNumberSeting.markerSettings()));
            arraylist.add(new ControlSettings.Type_h("Alerts", ModuleNumberSeting.tAsList()));
         }

         if (arg0 instanceof AutoSell autosell) {
            arraylist.add(new ControlSettings.Type_h("Items", autosell.TAsList()));
            arraylist.add(new ControlSettings.Type_h("Sell menu", autosell.QAsList()));
            arraylist.add(new ControlSettings.Type_h("Timing", autosell.nAsList()));
            arraylist.add(new ControlSettings.Type_h("Feedback", autosell.OAsList()));
         }

         if (arg0 instanceof MotionScanner motionscanner) {
            arraylist.add(new ControlSettings.Type_h("Detection", motionscanner.LAsList()));
            arraylist.add(new ControlSettings.Type_h("Alerts", motionscanner.fAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", motionscanner.SAsList()));
         }

         if (arg0 instanceof HomeMacro homemacro) {
            arraylist.add(new ControlSettings.Type_h("Home replacement", homemacro.zAsList()));
         }

         if (arg0 instanceof LightDebug lightdebug) {
            arraylist.add(new ControlSettings.Type_h("Scanning", lightdebug.pAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", lightdebug.NAsList()));
         }

         if (arg0 instanceof HolesESP holesesp) {
            arraylist.add(new ControlSettings.Type_h("Passage colors", holesesp.BAsList()));
            arraylist.add(new ControlSettings.Type_h("Rendering", holesesp.gAsList()));
         }

         if (arg0 instanceof StorageESP storageesp) {
            arraylist.add(new ControlSettings.Type_h("Storage types", storageesp.WAsList(), true));
            arraylist.add(new ControlSettings.Type_h("Highlights", storageesp.DAsList()));
            arraylist.add(new ControlSettings.Type_h("Appearance", storageesp.AAsList()));
            arraylist.add(ControlSettings.Type_h.advanced("Distance and limits", storageesp.PAsList()));
         }

         if (arg0 instanceof HUD hud) {
            return List.of(new ControlSettings.Type_h("Widgets", hud.FAsList(), true), new ControlSettings.Type_h("Panels", hud.qAsList()));
         } else {
            if (arg0 instanceof Animations animations) {
               arraylist.add(new ControlSettings.Type_h("Swing", animations.JAsList()));
               arraylist.add(ControlSettings.Type_h.advanced("Fine tuning", animations.SAsList()));
            }

            if (arg0 instanceof ViewModel viewmodel) {
               arraylist.add(new ControlSettings.Type_h("Main hand", viewmodel.uAsList()));
               arraylist.add(new ControlSettings.Type_h("Offhand", viewmodel.hAsList()));
            }

            if (arg0 instanceof SwordModels swordmodels) {
               arraylist.add(new ControlSettings.Type_h("Appearance", List.of(swordmodels.W, swordmodels.K, swordmodels.D)));
               arraylist.add(new ControlSettings.Type_h("Inspect", List.of(swordmodels.U, swordmodels.A, swordmodels.e)));
               arraylist.add(ControlSettings.Type_h.advanced("Hand placement", List.of(swordmodels.f, swordmodels.H, swordmodels.F, swordmodels.C)));
            }

            if (arg0 instanceof FakeSpawner fakespawner) {
               arraylist.add(new ControlSettings.Type_h("Backing blocks", fakespawner.RAsList()));
               arraylist.add(new ControlSettings.Type_h("Appearance", fakespawner.wAsList()));
               arraylist.add(new ControlSettings.Type_h("Loot worth", fakespawner.xAsList()));
            }

            if (arg0 instanceof AutoTrap autotrap) {
               arraylist.add(new ControlSettings.Type_h("Trap", autotrap.PAsList()));
               arraylist.add(ControlSettings.Type_h.advanced("Advanced", autotrap.UAsList()));
            }

            if (arg0 instanceof Scaffold scaffold) {
               arraylist.add(new ControlSettings.Type_h("Bridge", scaffold.sAsList()));
               arraylist.add(ControlSettings.Type_h.advanced("Advanced", scaffold.pAsList()));
            }

            if (arg0 instanceof PlacementPreview.Type_e placementpreview$type_e) {
               arraylist.add(
                  !(arg0 instanceof AutoTrap) && !(arg0 instanceof Scaffold)
                     ? new ControlSettings.Type_h("Highlight", placementpreview$type_e.placementHighlight().BAsList())
                     : ControlSettings.Type_h.advanced("Highlight", placementpreview$type_e.placementHighlight().BAsList())
               );
            }

            for (Object _o : arraylist) {
               ControlSettings.Type_h controlsettings$type_h = (ControlSettings.Type_h)_o;
               set.addAll(controlsettings$type_h.settings());
            }

            List list = arg0.getSettings().stream().filter(var1x -> !set.contains(var1x)).toList();
            if (!list.isEmpty()) {
               String s = arraylist.isEmpty() ? "Settings" : (arg0 instanceof CustomSky ? "General" : "Defaults");
               if (arg0 instanceof BaseFinder || arg0 instanceof StorageESP) {
                  s = "Appearance";
               }

               arraylist.add(new ControlSettings.Type_h(s, list));
            }

            return List.copyOf(arraylist);
         }
      }
   }

   private static List<ControlSettings.Type_h> rAsList(CustomSky arg0) {
      return List.of(
         new ControlSettings.Type_h("Appearance", arg0.EAsList()),
         new ControlSettings.Type_h("Motion", arg0.yAsList()),
         new ControlSettings.Type_h("Atmosphere", arg0.TAsList()),
         ControlSettings.Type_h.advanced("Detail and placement", arg0.PAsList())
      );
   }

   private static List<ControlSettings.Type_h> vAsList(SkyShader arg0) {
      return List.of(new ControlSettings.Type_h("Appearance", arg0.tAsList()), new ControlSettings.Type_h("Motion and pattern", arg0.lAsList()));
   }

   public record Type_h(String title, List<Setting<?>> settings, boolean chips, boolean collapsed) {
      public Type_h(String arg1, List<Setting<?>> arg2) {
         this(arg1, arg2, false, false);
      }

      public Type_h(String arg1, List<Setting<?>> arg2, boolean arg3) {
         this(arg1, arg2, arg3, false);
      }

      public static ControlSettings.Type_h advanced(String arg0, List<Setting<?>> arg1) {
         return new ControlSettings.Type_h(arg0, arg1, false, true);
      }
   }
}
