package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

public class AmbientFx extends FxBase {
   public enum Style { COMETS, FIREWORKS, METEORS, NEBULA, ORBITS, FIREFLIES, BUBBLES, LEAVES, EMBERS, CONFETTI, FROST, FLAMES, HEARTS, ATOM, HELIX }
   private final Style style;

   public AmbientFx(Marve ctx, String name, String sub, Category cat, Style style, int rgb, int amount) {
      super(ctx, name, sub, cat, rgb, amount);
      this.style = style;
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      float t = Colors.time() * this.speed.f();
      float k = this.size.f();
      int n = this.amount.i();
      switch (this.style) {
         case COMETS, METEORS -> {
            boolean meteor = this.style == Style.METEORS;
            for (int i = 0; i < n; i++) {
               float c = t * (meteor ? 0.35F : 0.08F) + rnd(i, 1);
               float p = frac(c);
               float a = rnd(i, 2) * 6.2831F;
               float x = (float) Math.cos(a) * 55 + (meteor ? p * 20 : p * 35);
               float y = meteor ? 60 - p * 45 : 35 + rnd(i, 3) * 20;
               float z = (float) Math.sin(a) * 55;
               float fade = (float) Math.sin(p * Math.PI);
               float tx = meteor ? 6 : 14, ty = meteor ? 13 : 1;
               this.mesh.tri(x, y - 0.5F * k, z, argb(i * 0.1F, fade), x, y + 0.5F * k, z, argb(i * 0.1F, fade), x - tx * k, y + ty * k, z, argb(i * 0.1F, 0));
               this.diamond(x, y, z, 0.6F * k, argb(i * 0.1F, fade));
            }
         }
         case FIREWORKS -> {
            for (int i = 0; i < n; i++) {
               float c = t * 0.4F + rnd(i, 1);
               int run = (int) Math.floor(c) * 17 + i;
               float p = frac(c);
               float a = rnd(run, 2) * 6.2831F;
               float cx = (float) Math.cos(a) * 45, cy = 30 + rnd(run, 3) * 20, cz = (float) Math.sin(a) * 45;
               for (int j = 0; j < 28; j++) {
                  float yaw = rnd(j, 4) * 6.2831F, up = rnd(j, 5) * 2 - 1;
                  float flat = (float) Math.sqrt(1 - up * up);
                  float r = 9 * k * (1 - (1 - p) * (1 - p));
                  this.diamond(cx + (float) Math.cos(yaw) * flat * r, cy + up * r - p * p * 5, cz + (float) Math.sin(yaw) * flat * r, 0.35F * k * (1 - p), argb(rnd(run, 6), 1 - p));
               }
            }
         }
         case NEBULA -> {
            for (int i = 0; i < n; i++) {
               float a = rnd(i, 1) * 6.2831F + t * 0.02F;
               float x = (float) Math.cos(a) * 70, z = (float) Math.sin(a) * 70, y = 25 + rnd(i, 2) * 35;
               float r = (7 + rnd(i, 3) * 9) * k;
               int mid = argb(rnd(i, 4), 0.14F), edge = argb(rnd(i, 4), 0);
               for (int j = 0; j < 10; j++) {
                  float b0 = j * 0.62832F, b1 = (j + 1) * 0.62832F;
                  float sx = -(float) Math.sin(a), sz = (float) Math.cos(a);
                  this.mesh.tri(x, y, z, mid, x + sx * (float) Math.cos(b0) * r, y + (float) Math.sin(b0) * r * 0.6F, z + sz * (float) Math.cos(b0) * r, edge,
                     x + sx * (float) Math.cos(b1) * r, y + (float) Math.sin(b1) * r * 0.6F, z + sz * (float) Math.cos(b1) * r, edge);
               }
            }
         }
         case ORBITS -> {
            for (int i = 0; i < n; i++) {
               float a = rnd(i, 1) * 6.2831F + t * (0.03F + rnd(i, 2) * 0.05F);
               float r = 50 + rnd(i, 3) * 20;
               this.diamond((float) Math.cos(a) * r, 30 + rnd(i, 4) * 30 + (float) Math.sin(a * 3) * 4, (float) Math.sin(a) * r, 0.3F * k, argb(i * 0.05F, 0.9F));
            }
         }
         case FIREFLIES, BUBBLES, LEAVES, EMBERS, CONFETTI, FROST -> {
            boolean falls = this.style == Style.LEAVES || this.style == Style.CONFETTI || this.style == Style.FROST;
            float rise = this.style == Style.EMBERS ? 1.2F : this.style == Style.BUBBLES ? 0.6F : falls ? -0.8F : 0;
            for (int i = 0; i < n; i++) {
               float x = frac(rnd(i, 1) + (float) Math.sin(t * 0.4F + i) * 0.03F - (float) (f.camX() / 20)) * 20 - 10;
               float z = frac(rnd(i, 2) + (float) Math.cos(t * 0.3F + i) * 0.03F - (float) (f.camZ() / 20)) * 20 - 10;
               float y = frac(rnd(i, 3) + t * rise * (0.7F + rnd(i, 4) * 0.6F) / 12 - (float) (f.camY() / 12)) * 12 - 6;
               float r = 0.05F * k;
               float glow = this.style == Style.FIREFLIES ? 0.5F + 0.5F * (float) Math.sin(t * 3 + i * 2) : 1;
               int c = argb(this.style == Style.CONFETTI ? rnd(i, 5) : i * 0.02F, glow);
               if (this.style == Style.CONFETTI) c = Colors.a(Colors.hsb(rnd(i, 5), 0.8F, 1), this.alpha.f());
               if (this.style == Style.BUBBLES) {
                  for (int j = 0; j < 10; j++) {
                     float a0 = j * 0.62832F, a1 = (j + 1) * 0.62832F, o = r * 1.8F, in = r * 1.45F;
                     this.mesh.quad(x + (float) Math.cos(a0) * in, y + (float) Math.sin(a0) * in, z, c, x + (float) Math.cos(a0) * o, y + (float) Math.sin(a0) * o, z, c,
                        x + (float) Math.cos(a1) * o, y + (float) Math.sin(a1) * o, z, c, x + (float) Math.cos(a1) * in, y + (float) Math.sin(a1) * in, z, c);
                  }
               } else if (this.style == Style.LEAVES || this.style == Style.CONFETTI) {
                  float w = (float) Math.sin(t * 3 + i) * r * 1.6F;
                  this.mesh.quad(x - r, y, z, c, x, y - w, z + r, c, x + r, y, z, c, x, y + w, z - r, c);
               } else {
                  this.diamond(x, y, z, this.style == Style.FROST ? r * 0.6F : r, c);
               }
            }
         }
         case FLAMES, HEARTS, ATOM, HELIX -> {
            if (!f.thirdPerson()) return;
            for (PlayerView p : f.players()) {
               if (!p.self() || p.hidden()) continue;
               float px = (float) (p.x() - f.camX()), py = (float) (p.y() - f.camY()), pz = (float) (p.z() - f.camZ());
               for (int i = 0; i < n; i++) {
                  float q = frac(t * 0.5F + rnd(i, 1));
                  float a = rnd(i, 2) * 6.2831F;
                  if (this.style == Style.FLAMES) {
                     float r = 0.55F * (1 - q * 0.5F);
                     this.diamond(px + (float) Math.cos(a) * r, py + q * p.height(), pz + (float) Math.sin(a) * r, 0.07F * k * (1 - q), argb(q * 0.3F, 1 - q));
                  } else if (this.style == Style.HEARTS) {
                     float x = px + (float) Math.cos(a) * 0.65F, y = py + q * (p.height() + 0.5F), z = pz + (float) Math.sin(a) * 0.65F, r = 0.07F * k;
                     int c = argb(i * 0.1F, 1 - q);
                     this.mesh.tri(x - r * 2, y, z, c, x, y - r * 2, z, c, x + r * 2, y, z, c);
                     this.mesh.tri(x - r * 2, y, z, c, x - r, y + r, z, c, x, y, z, c);
                     this.mesh.tri(x, y, z, c, x + r, y + r, z, c, x + r * 2, y, z, c);
                  } else if (this.style == Style.ATOM) {
                     float b = t * 3 + i * 6.2831F / n;
                     int ring = i % 3;
                     float tilt = ring * 1.047F;
                     float ox = (float) Math.cos(b) * 0.85F, oy = (float) Math.sin(b) * 0.55F;
                     this.diamond(px + ox * (float) Math.cos(tilt), py + p.height() * 0.5F + oy, pz + ox * (float) Math.sin(tilt), 0.06F * k, argb(ring * 0.3F, 1));
                  } else {
                     float u = frac((float) i / n + t * 0.15F);
                     float b = u * 12.566F + t * 2 + (i % 2) * 3.14159F;
                     this.diamond(px + (float) Math.cos(b) * 0.7F, py + u * p.height(), pz + (float) Math.sin(b) * 0.7F, 0.055F * k, argb(u, (float) Math.sin(u * Math.PI)));
                  }
               }
            }
         }
      }
      this.mesh.flush(s, this.style != Style.LEAVES && this.style != Style.CONFETTI && this.style != Style.FROST);
   }
}
