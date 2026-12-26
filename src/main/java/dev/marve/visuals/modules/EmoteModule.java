package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

/** Emotes als Effekte um den Spieler (nur fuer dich sichtbar). */
public class EmoteModule extends Module {
   private final Setting.Mode emote = this.mode("Emote", "Love", "Love", "GG", "Laugh", "Angry", "Sad", "Sleep", "Confused", "Music", "Party", "Star Power", "Disco");
   private final Setting.Num duration = this.num("Duration (s)", 4.0, 1.0, 10.0, 0.5);
   private final Setting.Num size = this.num("Size", 1.0, 0.5, 2.5, 0.1);
   private final Mesh mesh = new Mesh();
   private String playing;
   private float start;

   public EmoteModule(Marve ctx) {
      super(ctx, "Emotes", "Emote-Effekte, Taste B.", Category.COSMETICS, "Press B");
      this.defaultOn();
      this.action("Play Emote", this::play);
   }

   public void play() {
      this.play(this.emote.get());
   }

   /** Name ohne Leerzeichen, Gross/klein egal. false = gibt es nicht. */
   public boolean play(String name) {
      for (String o : this.emote.options) {
         if (o.replace(" ", "").equalsIgnoreCase(name.replace(" ", ""))) {
            if (this.isEnabled()) {
               this.playing = o;
               this.start = Colors.time();
            }
            return true;
         }
      }
      return false;
   }

   public String names() {
      return String.join("|", this.emote.options).replace(" ", "").toLowerCase(java.util.Locale.ROOT);
   }

   @Override
   public void onDisable() {
      this.playing = null;
   }

   private void text(Scene3D s, Frame f, String text, float x, float y, float z, float scale, int argb) {
      s.text(new TextCmd(text, 0, x, y, z, f.yaw(), f.pitch(), 0.025F * scale * this.size.f(), 0, 0, 0, 0, 1, argb, true, false));
   }

   /** Symbole, die um den Kopf aufsteigen. */
   private void rising(Scene3D s, Frame f, String symbol, float x, float head, float z, float t, float fade, int rgb) {
      for (int i = 0; i < 7; i++) {
         float q = FxBase.frac(t * 0.45F + i / 7.0F);
         float a = i * 2.4F + t * 0.6F;
         int c = rgb < 0 ? Colors.hsb(i / 7.0F, 0.7F, 1) : rgb;
         this.text(s, f, symbol, x + (float) Math.cos(a) * 0.55F, head - 0.3F + q * 1.1F, z + (float) Math.sin(a) * 0.55F,
            1, Colors.a(c, fade * (float) Math.sin(q * Math.PI)));
      }
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      if (this.playing == null) return;
      float t = Colors.time() - this.start, len = this.duration.f();
      if (t > len) {
         this.playing = null;
         return;
      }
      float fade = Anim.clamp01(Math.min(t * 5, (len - t) * 2));
      float pop = Anim.outBack(Math.min(1, t * 3));
      for (PlayerView p : f.players()) {
         if (!p.self() || p.hidden()) continue;
         float x = (float) (p.x() - f.camX()), y = (float) (p.y() - f.camY()), z = (float) (p.z() - f.camZ());
         float head = y + p.height() + 0.45F;
         int white = Colors.a(0xFFFFFF, fade);
         switch (this.playing) {
            case "Love" -> this.rising(s, f, "\u2764", x, head, z, t, fade, 0xFB7185);
            case "Music" -> this.rising(s, f, "\u266A", x, head, z, t, fade, -1);
            case "Sleep" -> this.rising(s, f, "Z", x, head, z, t, fade, 0x93C5FD);
            case "Confused" -> this.rising(s, f, "?", x, head, z, t, fade, 0xFDE047);
            case "Star Power" -> this.rising(s, f, "\u2605", x, head, z, t, fade, 0xFACC15);
            case "GG" -> this.text(s, f, "GG!", x, head + 0.3F + (float) Math.abs(Math.sin(t * 4)) * 0.2F, z, 2 * pop, Colors.a(Colors.rainbow(0, 4), fade));
            case "Laugh" -> this.text(s, f, "HAHA", x + (float) Math.sin(t * 22) * 0.08F, head + 0.25F, z, 1.5F * pop, Colors.a(0xFDE047, fade));
            case "Angry" -> {
               this.text(s, f, "#@!%", x + (float) Math.sin(t * 40) * 0.05F, head + 0.2F, z, 1.4F * pop, Colors.a(0xEF4444, fade));
               for (int i = 0; i < 24; i++) {
                  float q = FxBase.frac(t + FxBase.rnd(i, 1)), a = FxBase.rnd(i, 2) * 6.2831F;
                  this.cube(x + (float) Math.cos(a) * 0.45F, y + q * 2.2F, z + (float) Math.sin(a) * 0.45F, 0.05F * (1 - q), Colors.a(0xEF4444, fade * (1 - q)));
               }
            }
            case "Sad" -> {
               for (int i = 0; i < 10; i++) {
                  float a = i * 0.628F;
                  this.cube(x + (float) Math.cos(a) * 0.35F, head + 0.45F, z + (float) Math.sin(a) * 0.35F, 0.18F, Colors.a(0x64748B, fade * 0.85F));
               }
               for (int i = 0; i < 30; i++) {
                  float q = FxBase.frac(t * 1.4F + FxBase.rnd(i, 1));
                  this.cube(x + (FxBase.rnd(i, 2) - 0.5F) * 0.8F, head + 0.3F - q * 1.4F, z + (FxBase.rnd(i, 3) - 0.5F) * 0.8F, 0.025F, Colors.a(0x60A5FA, fade));
               }
            }
            case "Party" -> {
               this.text(s, f, "PARTY!", x, head + 0.6F, z, 1.3F * pop, Colors.a(Colors.rainbow(0, 5), fade));
               for (int i = 0; i < 90; i++) {
                  float q = FxBase.frac(t * 0.6F + FxBase.rnd(i, 1)), a = FxBase.rnd(i, 2) * 6.2831F, r = q * (0.6F + FxBase.rnd(i, 3));
                  this.cube(x + (float) Math.cos(a) * r, head + q * 1.8F - q * q * 2.6F, z + (float) Math.sin(a) * r, 0.035F,
                     Colors.a(Colors.hsb(FxBase.rnd(i, 4), 0.85F, 1), fade));
               }
            }
            default -> {
               this.text(s, f, "\u266B", x, head + 0.3F, z, 2 * pop, white);
               for (int i = -3; i < 3; i++) {
                  for (int j = -3; j < 3; j++) {
                     int c = Colors.a(Colors.hsb(FxBase.frac((i * 3 + j * 5 + (int) (t * 4)) / 9.0F), 0.8F, 1), fade * 0.6F);
                     float x0 = x + i * 0.5F + 0.03F, z0 = z + j * 0.5F + 0.03F, h = y + 0.02F;
                     this.mesh.quad(x0, h, z0, c, x0 + 0.44F, h, z0, c, x0 + 0.44F, h, z0 + 0.44F, c, x0, h, z0 + 0.44F, c);
                  }
               }
            }
         }
      }
      this.mesh.flush(s, false);
   }

   private void cube(float x, float y, float z, float r, int c) {
      this.mesh.quad(x - r, y, z, c, x, y - r, z, c, x + r, y, z, c, x, y + r, z, c);
      this.mesh.quad(x, y, z - r, c, x, y - r, z, c, x, y, z + r, c, x, y + r, z, c);
   }
}
