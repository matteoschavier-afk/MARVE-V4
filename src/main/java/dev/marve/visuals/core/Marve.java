package dev.marve.visuals.core;

import dev.marve.visuals.modules.*;
import dev.marve.visuals.api.Canvas;
import dev.marve.visuals.api.Frame;
import dev.marve.visuals.api.Platform;
import dev.marve.visuals.api.Scene3D;
import dev.marve.visuals.api.TickCtx;
import dev.marve.visuals.fx.Particles;
import dev.marve.visuals.lyrics.Spotify;
import dev.marve.visuals.modules.CpsModule;
import dev.marve.visuals.modules.HitEffectsModule;
import dev.marve.visuals.modules.LyricsModule;
import dev.marve.visuals.modules.PresetsModule;
import dev.marve.visuals.modules.SkyModule;
import dev.marve.visuals.modules.TargetRingModule;
import dev.marve.visuals.modules.ThemeModule;

public final class Marve {
   public final Platform platform;
   public final ModuleManager modules;
   public final Particles fx = new Particles();
   public final Config config;
   public final ThemeModule theme;

   public Marve(Platform p) {
      this.platform = p;
      this.modules = new ModuleManager(this);
      this.theme = this.modules.get(ThemeModule.class);
      this.config = new Config(this);
      this.config.loadCurrent();
      this.modules.get(PresetsModule.class).refresh();
   }

   public void tick(TickCtx t) {
      if (t.self() == null) {
         this.fx.clear();
      } else {
         this.fx.tick();
      }

      this.modules.tick(t);
   }

   public void hud(Canvas c) {
      this.modules.hud(c);
   }

   public void world(Scene3D s, Frame f) {
      try {
         this.fx.render(s, f);
      } catch (Throwable var4) {
         this.platform.log("Partikel: " + var4);
         this.fx.clear();
      }

      this.modules.world(s, f);
   }

   public void attack(double x, double y, double z, float height) {
      TargetRingModule t = this.modules.get(TargetRingModule.class);
      if (t.isEnabled()) {
         t.hit(x, y, z, height);
      }

      ComboModule combo = this.modules.get(ComboModule.class);
      if (combo.isEnabled()) {
         combo.hit();
      }

      this.modules.hit(x, y, z, height);
      HitEffectsModule h = this.modules.get(HitEffectsModule.class);
      if (h.isEnabled()) {
         h.hit(x, y, z, height);
      }
   }

   public void mouseButton(int button) {
      this.modules.get(CpsModule.class).press(button);
   }

   /** 0 = Deutsch, 1 = English, 2 = Español, 3 = Italiano. */
   public int lang() {
      String s = this.theme.language.get();
      if (s.equals("Auto")) {
         String code = String.valueOf(this.platform.language());
         return code.startsWith("de") ? 0 : code.startsWith("es") ? 2 : code.startsWith("it") ? 3 : 1;
      }
      return Math.max(0, this.theme.language.options.indexOf(s) - 1);
   }

   public String tr(String s) {
      return Lang.tr(s, this.lang());
   }

   public int skyColor() {
      SkyModule s = this.modules.get(SkyModule.class);
      return s.isEnabled() ? s.color() : 0;
   }

   public void shutdown() {
      this.config.saveCurrent();
      this.modules.get(LyricsModule.class).spotify().stop();
   }

   public void command(String[] a) {
      if (a.length == 0) {
         this.platform.chat("/marve preset <save|load|list> [name]  ·  /marve spotify <id|login|status> [client-id]  ·  /marve emote <name>");
      } else {
         String var2 = a[0];
         switch (var2) {
            case "preset":
               if (a.length >= 2 && a[1].equals("list")) {
                  this.platform.chat(this.tr("Presets") + ": " + String.join(", ", this.config.listPresets()));
               } else if (a.length >= 3 && a[1].equals("save")) {
                  this.platform.chat(this.config.savePreset(a[2]) ? this.tr("Preset saved") + ": " + a[2] : this.tr("Invalid name"));
               } else if (a.length >= 3 && a[1].equals("load")) {
                  this.platform.chat(this.config.loadPreset(a[2]) ? this.tr("Preset loaded") + ": " + a[2] : this.tr("Preset not found"));
               } else {
                  this.platform.chat("/marve preset <save|load|list> [name]");
               }
               break;
            case "spotify":
               Spotify sp = this.modules.get(LyricsModule.class).spotify();
               if (a.length >= 3 && a[1].equals("id")) {
                  sp.setClientId(a[2]);
                  this.platform.chat(this.tr("Client ID saved. Now:") + " /marve spotify login");
               } else if (a.length >= 2 && a[1].equals("login")) {
                  sp.login();
               } else if (a.length >= 2 && a[1].equals("status")) {
                  this.platform.chat("Spotify: " + sp.status());
               } else {
                  this.platform.chat("/marve spotify <id <client-id>|login|status>");
               }
               break;
            case "emote":
               var em = this.modules.get(dev.marve.visuals.modules.EmoteModule.class);
               if (a.length < 2) {
                  this.platform.chat("/marve emote <" + em.names() + ">");
               } else if (!em.play(String.join("", java.util.Arrays.copyOfRange(a, 1, a.length)))) {
                  this.platform.chat(this.tr("Emote not found") + ": " + em.names());
               }
               break;
            default:
               this.platform.chat(this.tr("Unknown command"));
         }
      }
   }
}
