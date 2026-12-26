package dev.marve.visuals.core;

import dev.marve.visuals.modules.*;
import dev.marve.visuals.api.Canvas;
import dev.marve.visuals.api.Frame;
import dev.marve.visuals.api.Scene3D;
import dev.marve.visuals.api.TickCtx;
import dev.marve.visuals.modules.AmbienceModule;
import dev.marve.visuals.modules.AuroraModule;
import dev.marve.visuals.modules.BlockOverlayModule;
import dev.marve.visuals.modules.ChinaHatModule;
import dev.marve.visuals.modules.ConstellationModule;
import dev.marve.visuals.modules.CpsModule;
import dev.marve.visuals.modules.CrosshairModule;
import dev.marve.visuals.modules.EnergyModule;
import dev.marve.visuals.modules.FootstepsModule;
import dev.marve.visuals.modules.FpsModule;
import dev.marve.visuals.modules.GridModule;
import dev.marve.visuals.modules.HaloModule;
import dev.marve.visuals.modules.HitEffectsModule;
import dev.marve.visuals.modules.JumpCircleModule;
import dev.marve.visuals.modules.KeystrokesModule;
import dev.marve.visuals.modules.KillEffectsModule;
import dev.marve.visuals.modules.LanternsModule;
import dev.marve.visuals.modules.LyricsModule;
import dev.marve.visuals.modules.PetalsModule;
import dev.marve.visuals.modules.PresetsModule;
import dev.marve.visuals.modules.ShieldModule;
import dev.marve.visuals.modules.SkyModule;
import dev.marve.visuals.modules.StardustModule;
import dev.marve.visuals.modules.TargetRingModule;
import dev.marve.visuals.modules.ThemeModule;
import dev.marve.visuals.modules.TrailsModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ModuleManager {
   public final List<Module> all = new ArrayList<>();
   private final Map<Class<?>, Module> byClass = new HashMap<>();
   private final Marve ctx;

   public ModuleManager(Marve ctx) {
      this.ctx = ctx;
      this.reg(new SkyModule(ctx));
      this.reg(new SnowModule(ctx));
      this.reg(new SkyDomeModule(ctx));
      this.reg(new WorldFx(ctx, "Rainbow Arc", "Huge rainbow", Category.SKY, WorldFx.Style.RAINBOW, 0xFFFFFF, 2));
      this.reg(new WorldFx(ctx, "Galaxy Spiral", "Spinning galaxy", Category.SKY, WorldFx.Style.GALAXY, 0xA78BFA, 500));
      this.reg(new WorldFx(ctx, "Crystals", "Floating crystals", Category.WORLD, WorldFx.Style.CRYSTALS, 0x67E8F9, 30));
      this.reg(new WorldFx(ctx, "Light Pillars", "Beams of light", Category.WORLD, WorldFx.Style.PILLARS, 0xC4B5FD, 20));
      this.reg(new WorldFx(ctx, "Butterflies", "Fluttering wings", Category.WORLD, WorldFx.Style.BUTTERFLIES, 0xF9A8D4, 35));
      this.reg(new WorldFx(ctx, "Jellyfish", "Drifting glow", Category.WORLD, WorldFx.Style.JELLYFISH, 0x818CF8, 12));
      this.reg(new WorldFx(ctx, "Portal Rings", "Spinning portals", Category.WORLD, WorldFx.Style.RINGS, 0x34D399, 10));
      this.reg(new PlanetsModule(ctx));
      this.reg(new AmbientFx(ctx, "Comets", "Bright comets", Category.SKY, AmbientFx.Style.COMETS, 0x93C5FD, 6));
      this.reg(new AmbientFx(ctx, "Fireworks", "Sky fireworks", Category.SKY, AmbientFx.Style.FIREWORKS, 0xF472B6, 5));
      this.reg(new AmbientFx(ctx, "Meteor Rain", "Falling meteors", Category.SKY, AmbientFx.Style.METEORS, 0xFDBA74, 12));
      this.reg(new AmbientFx(ctx, "Nebula Clouds", "Glowing clouds", Category.SKY, AmbientFx.Style.NEBULA, 0xA855F7, 22));
      this.reg(new AmbientFx(ctx, "Star Orbit", "Moving stars", Category.SKY, AmbientFx.Style.ORBITS, 0xE0E7FF, 120));
      this.reg(new AmbientFx(ctx, "Fireflies", "Glowing bugs", Category.WORLD, AmbientFx.Style.FIREFLIES, 0xBEF264, 90));
      this.reg(new AmbientFx(ctx, "Bubbles", "Rising bubbles", Category.WORLD, AmbientFx.Style.BUBBLES, 0x7DD3FC, 60));
      this.reg(new AmbientFx(ctx, "Leaves", "Autumn leaves", Category.WORLD, AmbientFx.Style.LEAVES, 0xF59E0B, 120));
      this.reg(new AmbientFx(ctx, "Embers", "Rising sparks", Category.WORLD, AmbientFx.Style.EMBERS, 0xFB923C, 120));
      this.reg(new AmbientFx(ctx, "Confetti", "Party rain", Category.WORLD, AmbientFx.Style.CONFETTI, 0xFFFFFF, 150));
      this.reg(new AmbientFx(ctx, "Flame Aura", "Fire around you", Category.COSMETICS, AmbientFx.Style.FLAMES, 0xF97316, 60));
      this.reg(new AmbientFx(ctx, "Heart Aura", "Floating hearts", Category.COSMETICS, AmbientFx.Style.HEARTS, 0xFB7185, 10));
      this.reg(new AmbientFx(ctx, "Atom Rings", "Orbiting atoms", Category.COSMETICS, AmbientFx.Style.ATOM, 0x22D3EE, 18));
      this.reg(new AmbientFx(ctx, "Helix", "Double spiral", Category.COSMETICS, AmbientFx.Style.HELIX, 0xC084FC, 40));
      this.reg(new AmbientFx(ctx, "Frost Aura", "Icy sparkle", Category.COSMETICS, AmbientFx.Style.FLAMES, 0xBAE6FD, 70));
      this.reg(new ImpactFx(ctx, "Lightning", "Lightning strike", ImpactFx.Style.LIGHTNING, 0xBFDBFE, 1));
      this.reg(new ImpactFx(ctx, "Shockwave", "Ground wave", ImpactFx.Style.SHOCKWAVE, 0x38BDF8, 1));
      this.reg(new ImpactFx(ctx, "Love Hit", "Heart burst", ImpactFx.Style.HEARTS, 0xFB7185, 14));
      this.reg(new ImpactFx(ctx, "Firework Hit", "Colour burst", ImpactFx.Style.FIREWORK, 0xFACC15, 30));
      this.reg(new ImpactFx(ctx, "Slash", "Sword slash", ImpactFx.Style.SLASH, 0xFFFFFF, 1));
      this.reg(new HudFx(ctx, "Wave Banner", "Animated name", HudFx.Style.BANNER, 0.5, 0.02));
      this.reg(new HudFx(ctx, "Equalizer", "Dancing bars", HudFx.Style.EQUALIZER, 0.99, 0.14));
      this.reg(new HudFx(ctx, "Radar", "Spinning radar", HudFx.Style.RADAR, 0.99, 0.25));
      this.reg(new HudFx(ctx, "Heartbeat", "Pulse line", HudFx.Style.HEARTBEAT, 0.01, 0.6));
      this.reg(new HudFx(ctx, "Loader", "Sliding bar", HudFx.Style.LOADER, 0.5, 0.08));
      this.reg(new MenuFx(ctx, "Menu Sparkles", "Twinkling menu", MenuFx.Style.SPARKLES, 0xE0E7FF, 40, true));
      this.reg(new MenuFx(ctx, "Menu Bubbles", "Menu bubbles", MenuFx.Style.BUBBLES, 0x8B5CF6, 30, false));
      this.reg(new MenuFx(ctx, "Menu Meteors", "Menu meteors", MenuFx.Style.METEORS, 0x93C5FD, 5, false));
      this.reg(new MenuFx(ctx, "Menu Waves", "Bottom waves", MenuFx.Style.WAVES, 0xC084FC, 1, false));
      this.reg(new MenuFx(ctx, "Cursor Trail", "Mouse trail", MenuFx.Style.TRAIL, 0x38BDF8, 1, true));
      this.reg(new HatsModule(ctx));
      this.reg(new EmoteModule(ctx));
      this.reg(new KeyFxModule(ctx));
      this.reg(new BodyFx(ctx, "Fairies", "Fairies around you", BodyFx.Style.FAIRIES, 0xF9A8D4, 5));
      this.reg(new BodyFx(ctx, "Spark Aura", "Glitter around you", BodyFx.Style.SPARKS, 0xFDE68A, 60));
      this.reg(new BodyFx(ctx, "Magic Circle", "Runes at your feet", BodyFx.Style.CIRCLE, 0xA78BFA, 8));
      this.reg(new BodyFx(ctx, "Ribbons", "Flowing ribbons", BodyFx.Style.RIBBONS, 0x22D3EE, 3));
      this.reg(new BodyFx(ctx, "Butterfly Aura", "Butterflies around you", BodyFx.Style.BUTTERFLIES, 0x93C5FD, 8));
      this.reg(new BodyFx(ctx, "Snow Aura", "Snow circles you", BodyFx.Style.SNOW, 0xE0F2FE, 50));
      this.reg(new BodyFx(ctx, "Orb Aura", "Glowing orbs", BodyFx.Style.ORBS, 0x34D399, 6));
      this.reg(new ImpactFx(ctx, "Comic Words", "POW and BAM", ImpactFx.Style.WORDS, 0xFDE047, 1));
      this.reg(new ImpactFx(ctx, "Cross Cut", "Double slash", ImpactFx.Style.CROSS, 0xF43F5E, 1));
      this.reg(new ImpactFx(ctx, "Vortex", "Spinning swirl", ImpactFx.Style.VORTEX, 0xA855F7, 1));
      this.reg(new ImpactFx(ctx, "Ice Spikes", "Frozen burst", ImpactFx.Style.SPIKES, 0xBAE6FD, 12));
      this.reg(new ImpactFx(ctx, "Energy Sphere", "Expanding bubble", ImpactFx.Style.SPHERE, 0x22D3EE, 1));
      this.reg(new WingsModule(ctx));
      this.reg(new OrbitModule(ctx));
      this.reg(new ShootingStarsModule(ctx));
      this.reg(new WatermarkModule(ctx));
      this.reg(new CoordsModule(ctx));
      this.reg(new ClockModule(ctx));
      this.reg(new ComboModule(ctx));
      this.reg(new LyricsModule(ctx));
      this.reg(new HitEffectsModule(ctx));
      this.reg(new ChinaHatModule(ctx));
      this.reg(new TrailsModule(ctx));
      this.reg(new ShieldModule(ctx));
      this.reg(new ConstellationModule(ctx));
      this.reg(new AuroraModule(ctx));
      this.reg(new PetalsModule(ctx));
      this.reg(new LanternsModule(ctx));
      this.reg(new StardustModule(ctx));
      this.reg(new GridModule(ctx));
      this.reg(new EnergyModule(ctx));
      this.reg(new BlockOverlayModule(ctx));
      this.reg(new KillEffectsModule(ctx));
      this.reg(new FootstepsModule(ctx));
      this.reg(new JumpCircleModule(ctx));
      this.reg(new HaloModule(ctx));
      this.reg(new TargetRingModule(ctx));
      this.reg(new AmbienceModule(ctx));
      this.reg(new FpsModule(ctx));
      this.reg(new CpsModule(ctx));
      this.reg(new KeystrokesModule(ctx));
      this.reg(new CrosshairModule(ctx));
      this.reg(new ThemeModule(ctx));
      this.reg(new PresetsModule(ctx));
   }

   private void reg(Module m) {
      switch (m.name) {
         case "Sky", "Aurora", "Lyrics", "Constellation", "Stardust", "Lanterns", "Shooting Stars", "Snowfall", "Planets", "Comets", "Fireworks", "Meteor Rain", "Nebula Clouds", "Star Orbit" -> m.category = Category.SKY;
         case "Hit Effects", "Kill Effects", "Target Ring" -> m.category = Category.COMBAT;
         case "China Hat", "Halo", "Shield", "Trails", "Footsteps", "Jump Circles", "Wings", "Orbit Orbs" -> m.category = Category.COSMETICS;
         case "Fireflies", "Bubbles", "Leaves", "Embers", "Confetti", "Ambience", "Petals", "Grid", "Energy", "Block Overlay" -> m.category = Category.WORLD;
         default -> {
         }
      }

      this.all.add(m);
      this.byClass.put(m.getClass(), m);
   }

   public <T extends Module> T get(Class<T> c) {
      return c.cast(this.byClass.get(c));
   }

   public List<Module> in(Category c) {
      List<Module> l = new ArrayList<>();

      for (Module m : this.all) {
         if (m.category == c) {
            l.add(m);
         }
      }

      return l;
   }

   private void fail(Module m, Throwable t) {
      this.ctx.platform.log("Modul '" + m.name + "' abgestürzt und deaktiviert: " + t);
      m.broken = true;
      m.setEnabled(false);
   }

   private boolean live(Module m) {
      return m.isEnabled() && !m.broken;
   }

   public void hit(double x, double y, double z, float height) {
      for (Module m : this.all) {
         if (this.live(m)) {
            try {
               m.onHit(x, y, z, height);
            } catch (Throwable e) {
               this.fail(m, e);
            }
         }
      }
   }

   public void tick(TickCtx t) {
      for (Module m : this.all) {
         if (this.live(m)) {
            try {
               m.onTick(t);
            } catch (Throwable var5) {
               this.fail(m, var5);
            }
         }
      }
   }

   public void hud(Canvas c) {
      for (Module m : this.all) {
         if (this.live(m)) {
            try {
               m.onHud(c);
            } catch (Throwable var5) {
               this.fail(m, var5);
            }
         }
      }
   }

   public void world(Scene3D s, Frame f) {
      for (Module m : this.all) {
         if (this.live(m)) {
            try {
               m.onWorld(s, f);
            } catch (Throwable var6) {
               this.fail(m, var6);
            }
         }
      }
   }
}
