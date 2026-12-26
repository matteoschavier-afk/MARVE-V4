package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.util.*;

/** Ambiente rund um den Koerper. */
public class BodyFx extends FxBase {
   public enum Style { FAIRIES, SPARKS, CIRCLE, RIBBONS, BUTTERFLIES, SNOW, ORBS }
   private final Style style;

   public BodyFx(Marve ctx, String name, String sub, Style style, int rgb, int amount) {
      super(ctx, name, sub, Category.COSMETICS, rgb, amount);
      this.style = style;
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      // Feen sieht man auch in der Ich-Perspektive
      if (!f.thirdPerson() && this.style != Style.FAIRIES) return;
      float t = Colors.time() * this.speed.f();
      for (PlayerView p : f.players()) {
         if (!p.self() || p.hidden()) continue;
         float x = (float) (p.x() - f.camX()), y = (float) (p.y() - f.camY()), z = (float) (p.z() - f.camZ());
         this.draw(x, y, z, p.height(), t, this.size.f(), this.amount.i());
      }
      this.mesh.flush(s, this.style != Style.BUTTERFLIES);
   }

   private void draw(float x, float y, float z, float h, float t, float k, int n) {
      for (int i = 0; i < n; i++) {
         float phase = (float) i / n;
         switch (this.style) {
            case FAIRIES -> {
               // Spur: dieselbe Bahn ein paar Augenblicke frueher
               for (int j = 7; j >= 0; j--) {
                  float u = t - j * 0.07F;
                  float a = u * (0.7F + rnd(i, 1) * 0.6F) + i * 6.2831F / n;
                  float r = 1.05F + 0.35F * (float) Math.sin(u * 1.3F + i);
                  float fx = x + (float) Math.cos(a) * r, fz = z + (float) Math.sin(a) * r;
                  float fy = y + h * 0.65F + 0.55F * (float) Math.sin(u * 1.9F + i * 2);
                  if (j > 0) {
                     this.diamond(fx, fy - j * 0.025F, fz, 0.025F * k * (1 - j / 8.0F), this.argb(phase, 1 - j / 8.0F));
                     continue;
                  }
                  this.diamond(fx, fy, fz, 0.05F * k, Colors.a(0xFFFFFF, this.alpha.f()));
                  this.diamond(fx, fy, fz, 0.11F * k, this.argb(phase, 0.45F));
                  float flap = 0.6F + 0.4F * (float) Math.sin(t * 25 + i);
                  float sx = -(float) Math.sin(a) * 0.2F * k * flap, sz = (float) Math.cos(a) * 0.2F * k * flap;
                  int wing = this.argb(phase + 0.1F, 0.65F), edge = this.argb(phase + 0.1F, 0.15F);
                  for (int side = -1; side <= 1; side += 2) {
                     this.mesh.tri(fx, fy, fz, wing, fx + sx * side, fy + 0.17F * k, fz + sz * side, edge, fx + sx * side * 0.7F, fy + 0.02F, fz + sz * side * 0.7F, wing);
                     this.mesh.tri(fx, fy, fz, wing, fx + sx * side * 0.65F, fy - 0.03F, fz + sz * side * 0.65F, wing, fx + sx * side * 0.45F, fy - 0.11F * k, fz + sz * side * 0.45F, edge);
                  }
               }
            }
            case SPARKS -> {
               float q = frac(t * 0.25F + rnd(i, 1)), a = rnd(i, 2) * 6.2831F + t * 0.4F, r = 0.45F + rnd(i, 3) * 0.6F;
               float tw = (float) Math.abs(Math.sin(t * 4 + i));
               this.diamond(x + (float) Math.cos(a) * r, y + q * (h + 0.4F), z + (float) Math.sin(a) * r, 0.035F * k * tw, this.argb(phase, (float) Math.sin(q * Math.PI)));
            }
            case CIRCLE -> {
               float a = t * 0.6F + phase * 6.2831F;
               this.diamond(x + (float) Math.cos(a) * 1.15F * k, y + 0.12F, z + (float) Math.sin(a) * 1.15F * k, 0.09F * k, this.argb(phase, 0.9F));
               if (i == 0) {
                  this.ringAt(x, y + 0.03F, z, 1.3F * k, 0.05F);
                  this.ringAt(x, y + 0.03F, z, 0.85F * k, 0.04F);
                  for (int j = 0; j < 6; j++) {
                     float b0 = -t * 0.4F + j * 1.0472F, b1 = b0 + 2.0944F;
                     this.beam(x + (float) Math.cos(b0) * 0.85F * k, z + (float) Math.sin(b0) * 0.85F * k,
                        x + (float) Math.cos(b1) * 0.85F * k, z + (float) Math.sin(b1) * 0.85F * k, y + 0.03F, 0.015F);
                  }
               }
            }
            case RIBBONS -> {
               for (int j = 0; j < 36; j++) {
                  float u0 = j / 36.0F, u1 = (j + 1) / 36.0F;
                  float a0 = t * 2 + phase * 6.2831F + u0 * 5, a1 = t * 2 + phase * 6.2831F + u1 * 5;
                  float y0 = y + h * (0.5F + 0.45F * (float) Math.sin(t + i * 2 + u0 * 3)), y1 = y + h * (0.5F + 0.45F * (float) Math.sin(t + i * 2 + u1 * 3));
                  float w = 0.09F * k * u0;
                  this.mesh.quad(x + (float) Math.cos(a0) * 0.75F, y0 - w, z + (float) Math.sin(a0) * 0.75F, this.argb(phase, u0),
                     x + (float) Math.cos(a1) * 0.75F, y1 - w, z + (float) Math.sin(a1) * 0.75F, this.argb(phase, u1),
                     x + (float) Math.cos(a1) * 0.75F, y1 + w, z + (float) Math.sin(a1) * 0.75F, this.argb(phase + 0.2F, u1),
                     x + (float) Math.cos(a0) * 0.75F, y0 + w, z + (float) Math.sin(a0) * 0.75F, this.argb(phase + 0.2F, u0));
               }
            }
            case BUTTERFLIES -> {
               float a = t * 0.5F + phase * 6.2831F, r = 0.9F + 0.25F * (float) Math.sin(t + i);
               float bx = x + (float) Math.cos(a) * r, bz = z + (float) Math.sin(a) * r;
               float by = y + h * (0.2F + rnd(i, 1) * 0.9F) + 0.15F * (float) Math.sin(t * 3 + i);
               float flap = (float) Math.sin(t * 14 + i), w = 0.13F * k;
               float sx = (float) Math.cos(a) * w * (float) Math.cos(flap), sz = (float) Math.sin(a) * w * (float) Math.cos(flap), up = flap * w;
               float fx = -(float) Math.sin(a) * w, fz = (float) Math.cos(a) * w;
               for (int side = -1; side <= 1; side += 2) {
                  this.mesh.quad(bx, by, bz, this.argb(phase, 1), bx + sx * side + fx, by + up, bz + sz * side + fz, this.argb(phase + 0.15F, 1),
                     bx + sx * side * 1.2F, by + up, bz + sz * side * 1.2F, this.argb(phase, 0.9F), bx + sx * side - fx * 0.6F, by + up, bz + sz * side - fz * 0.6F, this.argb(phase + 0.3F, 0.9F));
               }
            }
            case SNOW -> {
               float q = frac(rnd(i, 1) - t * 0.18F), a = rnd(i, 2) * 6.2831F + t * (0.6F + rnd(i, 3)), r = 0.55F + rnd(i, 4) * 0.55F;
               this.diamond(x + (float) Math.cos(a) * r, y + q * (h + 0.6F), z + (float) Math.sin(a) * r, 0.03F * k, this.argb(phase, (float) Math.sin(q * Math.PI)));
            }
            case ORBS -> {
               float a = t * 0.9F + phase * 6.2831F;
               float ox = x + (float) Math.cos(a) * 1.0F, oz = z + (float) Math.sin(a) * 1.0F;
               float oy = y + h * 0.5F + (float) Math.sin(a * 2 + t) * 0.6F;
               this.diamond(ox, oy, oz, 0.06F * k, Colors.a(0xFFFFFF, this.alpha.f()));
               this.diamond(ox, oy, oz, 0.12F * k, this.argb(phase, 0.5F));
               this.diamond(ox, oy, oz, 0.2F * k, this.argb(phase, 0.18F));
            }
         }
      }
   }

   private void ringAt(float x, float y, float z, float r, float w) {
      for (int j = 0; j < 40; j++) {
         float a = j * 0.15708F, b = (j + 1) * 0.15708F;
         this.beam(x + (float) Math.cos(a) * r, z + (float) Math.sin(a) * r, x + (float) Math.cos(b) * r, z + (float) Math.sin(b) * r, y, w / 2);
      }
   }

   /** Flacher Streifen am Boden. */
   private void beam(float ax, float az, float bx, float bz, float y, float w) {
      float dx = bx - ax, dz = bz - az, len = (float) Math.sqrt(dx * dx + dz * dz);
      float sx = -dz / len * w, sz = dx / len * w;
      int c = this.argb(0, 0.7F);
      this.mesh.quad(ax + sx, y, az + sz, c, ax - sx, y, az - sz, c, bx - sx, y, bz - sz, c, bx + sx, y, bz + sz, c);
   }
}
