package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.util.*;

/** Effekte, die fest in der Welt stehen (Raster aus Zellen), plus zwei Himmels-Effekte. */
public class WorldFx extends FxBase {
   public enum Style { RAINBOW, GALAXY, CRYSTALS, PILLARS, BUTTERFLIES, JELLYFISH, RINGS }

   private static final double AREA = 48;
   private final Style style;

   public WorldFx(Marve ctx, String name, String sub, Category cat, Style style, int rgb, int amount) {
      super(ctx, name, sub, cat, rgb, amount);
      this.style = style;
   }

   /** Position relativ zur Kamera; in der Welt fest, wiederholt sich alle AREA Bloecke. */
   private static float tile(double world, double cam) {
      double d = world - cam;
      return (float) (d - AREA * Math.floor(d / AREA + 0.5));
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      float t = Colors.time() * this.speed.f();
      float k = this.size.f();
      int n = this.amount.i();
      if (this.style == Style.RAINBOW) {
         this.rainbowArc(n, k);
      } else if (this.style == Style.GALAXY) {
         this.galaxy(n, k, t);
      } else {
         // Hoehe relativ zum Spieler, damit die Effekte immer in Sichtweite sind
         float feet = -1.6F;
         for (PlayerView p : f.players()) {
            if (p.self()) feet = (float) (p.y() - f.camY());
         }
         for (int i = 0; i < n; i++) {
            float x = tile(rnd(i, 1) * AREA, f.camX()), z = tile(rnd(i, 2) * AREA, f.camZ());
            // Am Rand und direkt vor der Kamera ausblenden
            float dist = (float) Math.sqrt(x * x + z * z);
            float fade = Anim.clamp01((24 - dist) / 6) * Anim.clamp01((dist - 2) / 3);
            if (fade <= 0) continue;
            float bob = (float) Math.sin(t * 1.2F + i);
            switch (this.style) {
               case CRYSTALS -> this.crystal(x, feet + 2 + rnd(i, 3) * 4 + bob * 0.3F, z, (0.25F + rnd(i, 4) * 0.3F) * k, t * 0.8F + i, i, fade);
               case PILLARS -> this.pillar(x, feet, z, 0.18F * k, 14 + rnd(i, 3) * 10, i, fade * (0.6F + 0.4F * bob));
               case BUTTERFLIES -> this.butterfly(x + (float) Math.sin(t * 0.7F + i) * 1.5F, feet + 1 + rnd(i, 3) * 2.5F + bob * 0.4F,
                  z + (float) Math.cos(t * 0.5F + i * 2) * 1.5F, 0.18F * k, t, i, fade);
               case JELLYFISH -> this.jellyfish(x, feet + 4 + rnd(i, 3) * 6 + bob * 0.8F, z, 0.7F * k, t, i, fade);
               case RINGS -> this.ring(x, feet + 2.5F + rnd(i, 3) * 4, z, (1 + rnd(i, 4)) * k, t + i, i, fade);
               default -> {
               }
            }
         }
      }
      this.mesh.flush(s, this.style != Style.CRYSTALS && this.style != Style.BUTTERFLIES);
   }

   private void rainbowArc(int arcs, float k) {
      for (int arc = 0; arc < Math.min(arcs, 6); arc++) {
         double turn = arc * 2.4;
         float cos = (float) Math.cos(turn), sin = (float) Math.sin(turn);
         for (int band = 0; band < 7; band++) {
            float in = 62 + band * 1.6F * k, out = in + 1.6F * k;
            for (int i = 0; i < 48; i++) {
               double a0 = Math.PI * i / 48, a1 = Math.PI * (i + 1) / 48;
               int c0 = Colors.a(Colors.hsb((6 - band) / 8.0F, 0.75F, 1), this.alpha.f() * 0.5F * (float) Math.sin(a0));
               int c1 = Colors.a(Colors.hsb((6 - band) / 8.0F, 0.75F, 1), this.alpha.f() * 0.5F * (float) Math.sin(a1));
               this.arcQuad(cos, sin, a0, a1, in, out, c0, c1);
            }
         }
      }
   }

   private void arcQuad(float cos, float sin, double a0, double a1, float in, float out, int c0, int c1) {
      float u0 = (float) Math.cos(a0), v0 = (float) Math.sin(a0), u1 = (float) Math.cos(a1), v1 = (float) Math.sin(a1);
      float dx = -sin * 60, dz = cos * 60; // Abstand der Bogenebene zum Spieler
      this.mesh.quad(dx + cos * u0 * in, v0 * in, dz + sin * u0 * in, c0, dx + cos * u0 * out, v0 * out, dz + sin * u0 * out, c0,
         dx + cos * u1 * out, v1 * out, dz + sin * u1 * out, c1, dx + cos * u1 * in, v1 * in, dz + sin * u1 * in, c1);
   }

   private void galaxy(int n, float k, float t) {
      for (int i = 0; i < n; i++) {
         float r = rnd(i, 1) * 38;
         float a = (i % 3) * 2.0944F + r * 0.14F + (rnd(i, 2) - 0.5F) * 0.7F + t * 0.04F;
         float x = (float) Math.cos(a) * r, z = (float) Math.sin(a) * r;
         int c = this.argb(r / 60, 0.95F - r / 60);
         if (r < 9) c = Colors.a(Colors.lerp(c & 0xFFFFFF, 0xFFF7D6, 1 - r / 9), this.alpha.f());
         // Schraeg am Himmel
         this.diamond(x, 60 + z * 0.35F, z + 30, (0.18F + rnd(i, 3) * 0.3F) * k, c);
      }
   }

   private void crystal(float x, float y, float z, float r, float turn, int i, float fade) {
      int base = this.argb(rnd(i, 5) * 0.3F, fade) & 0xFFFFFF;
      int alpha = Math.round(fade * this.alpha.f() * 220) << 24;
      for (int j = 0; j < 6; j++) {
         float a = turn + j * 1.0472F, b = a + 1.0472F;
         float ax = x + (float) Math.cos(a) * r, az = z + (float) Math.sin(a) * r;
         float bx = x + (float) Math.cos(b) * r, bz = z + (float) Math.sin(b) * r;
         int light = alpha | Colors.lerp(base, 0xFFFFFF, 0.15F + 0.1F * j);
         int dark = alpha | Colors.scale(base, 0.45F + 0.08F * j);
         this.mesh.tri(x, y + r * 2.4F, z, light, ax, y, az, alpha | base, bx, y, bz, alpha | base);
         this.mesh.tri(x, y - r * 2.4F, z, dark, ax, y, az, alpha | base, bx, y, bz, alpha | base);
      }
   }

   private void pillar(float x, float y, float z, float w, float h, int i, float fade) {
      int low = this.argb(i * 0.07F, fade * 0.45F), top = this.argb(i * 0.07F + 0.2F, 0);
      this.mesh.quad(x - w, y, z, low, x + w, y, z, low, x + w, y + h, z, top, x - w, y + h, z, top);
      this.mesh.quad(x, y, z - w, low, x, y, z + w, low, x, y + h, z + w, top, x, y + h, z - w, top);
   }

   private void butterfly(float x, float y, float z, float r, float t, int i, float fade) {
      float flap = (float) Math.sin(t * 14 + i) * 1.1F;
      float heading = rnd(i, 6) * 6.2831F;
      float fx = (float) Math.cos(heading), fz = (float) Math.sin(heading);
      int inner = this.argb(rnd(i, 5) * 0.4F, fade);
      int outer = Colors.a(Colors.lerp(inner & 0xFFFFFF, 0xFFFFFF, 0.5F), fade * this.alpha.f());
      for (int side = -1; side <= 1; side += 2) {
         float sx = -fz * side * (float) Math.cos(flap) * r, sz = fx * side * (float) Math.cos(flap) * r;
         float lift = (float) Math.sin(flap) * r;
         this.mesh.tri(x, y, z, inner, x + sx * 1.6F + fx * r, y + lift, z + sz * 1.6F + fz * r, outer, x + sx * 1.3F, y + lift, z + sz * 1.3F, inner);
         this.mesh.tri(x, y, z, inner, x + sx * 1.3F, y + lift, z + sz * 1.3F, inner, x + sx - fx * r, y + lift * 0.8F, z + sz - fz * r, outer);
      }
   }

   private void jellyfish(float x, float y, float z, float r, float t, int i, float fade) {
      float pulse = 1 + 0.15F * (float) Math.sin(t * 2.5F + i);
      float w = r * pulse, h = r * 0.9F / pulse;
      int top = this.argb(rnd(i, 5), fade * 0.8F), rim = this.argb(rnd(i, 5) + 0.15F, fade * 0.25F);
      for (int j = 0; j < 10; j++) {
         float a = j * 0.628318F, b = (j + 1) * 0.628318F;
         float ax = x + (float) Math.cos(a) * w, az = z + (float) Math.sin(a) * w;
         this.mesh.tri(x, y + h, z, top, ax, y, az, rim, x + (float) Math.cos(b) * w, y, z + (float) Math.sin(b) * w, rim);
         if (j % 2 == 0) {
            float sway = (float) Math.sin(t * 2 + i + j) * r * 0.4F;
            this.mesh.tri(ax - 0.04F, y, az, rim, ax + 0.04F, y, az, rim, ax + sway, y - r * 2.5F, az + sway, rim & 0xFFFFFF);
         }
      }
   }

   private void ring(float x, float y, float z, float r, float turn, int i, float fade) {
      float ax = (float) Math.cos(turn * 0.5F), az = (float) Math.sin(turn * 0.5F);
      for (int j = 0; j < 32; j++) {
         float a = j * 0.19635F, b = (j + 1) * 0.19635F;
         int c = this.argb(i * 0.1F + j / 64.0F, fade * (0.35F + 0.65F * frac(j / 32.0F - turn * 0.4F)));
         float au = (float) Math.cos(a), av = (float) Math.sin(a), bu = (float) Math.cos(b), bv = (float) Math.sin(b);
         float in = r * 0.85F;
         this.mesh.quad(x + ax * au * in, y + av * in, z + az * au * in, c, x + ax * au * r, y + av * r, z + az * au * r, c,
            x + ax * bu * r, y + bv * r, z + az * bu * r, c, x + ax * bu * in, y + bv * in, z + az * bu * in, c);
      }
   }
}
