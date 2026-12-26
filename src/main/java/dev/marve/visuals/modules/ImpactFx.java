package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

public class ImpactFx extends FxBase {
   public enum Style { LIGHTNING, SHOCKWAVE, HEARTS, FIREWORK, SLASH, WORDS, CROSS, VORTEX, SPIKES, SPHERE }
   private final Style style;
   private double x, y, z;
   private float height, start = -10;
   private int seed;

   public ImpactFx(Marve ctx, String name, String sub, Style style, int rgb, int amount) {
      super(ctx, name, sub, Category.COMBAT, rgb, amount);
      this.style = style;
   }

   @Override
   public void onHit(double x, double y, double z, float height) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.height = height;
      this.start = Colors.time();
      this.seed++;
      if (this.style == Style.HEARTS || this.style == Style.FIREWORK) {
         for (int i = 0; i < this.amount.i(); i++) {
            double a = rnd(i, this.seed) * 6.2831, up = rnd(i, this.seed + 1) * 2 - 1;
            boolean hearts = this.style == Style.HEARTS;
            double v = (hearts ? 0.07 : 0.22) * this.speed.f();
            int rgb = this.rainbow.get() ? Colors.hsb(rnd(i, 9), 0.8F, 1) : this.color.get();
            this.ctx.fx.add(x, y + height * 0.6, z, Math.cos(a) * v, hearts ? 0.08 : up * v, Math.sin(a) * v, rgb, 0.12F * this.size.f(), 24, hearts ? 0.0F : 0.012F, 0.91F, !hearts);
         }
      }
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      float p = (Colors.time() - this.start) * this.speed.f() * 2.0F;
      if (p < 0 || p > 1) return;
      float cx = (float) (this.x - f.camX()), cy = (float) (this.y - f.camY()), cz = (float) (this.z - f.camZ());
      float k = this.size.f(), a = 1 - p;
      if (this.style == Style.LIGHTNING) {
         float px = cx, pz = cz;
         for (int i = 0; i < 10; i++) {
            float y0 = cy + i * 0.9F, nx = cx + (rnd(i, this.seed) - 0.5F) * 0.9F, nz = cz + (rnd(i, this.seed + 3) - 0.5F) * 0.9F;
            float w = 0.05F * k;
            this.mesh.quad(px - w, y0, pz, argb(0, a), px + w, y0, pz, argb(0, a), nx + w, y0 + 0.9F, nz, argb(0, a), nx - w, y0 + 0.9F, nz, argb(0, a));
            px = nx;
            pz = nz;
         }
      } else if (this.style == Style.SHOCKWAVE) {
         float r = (0.3F + p * 3.0F) * k;
         for (int i = 0; i < 40; i++) {
            float a0 = i * 0.15708F, a1 = (i + 1) * 0.15708F;
            this.mesh.quad(cx + (float) Math.cos(a0) * r, cy + 0.05F, cz + (float) Math.sin(a0) * r, argb(i / 40.0F, a),
               cx + (float) Math.cos(a0) * r * 0.75F, cy + 0.05F, cz + (float) Math.sin(a0) * r * 0.75F, argb(i / 40.0F, 0),
               cx + (float) Math.cos(a1) * r * 0.75F, cy + 0.05F, cz + (float) Math.sin(a1) * r * 0.75F, argb(i / 40.0F, 0),
               cx + (float) Math.cos(a1) * r, cy + 0.05F, cz + (float) Math.sin(a1) * r, argb(i / 40.0F, a));
         }
      } else if (this.style == Style.SLASH) {
         float[] r = Cam.right(f.yaw());
         float len = 1.1F * k * Math.min(1, p * 3), mid = cy + this.height * 0.6F;
         for (int dir = -1; dir <= 1; dir += 2) {
            this.mesh.tri(cx - r[0] * len, mid - dir * len * 0.7F, cz - r[2] * len, argb(0, 0), cx, mid + 0.09F * k, cz, argb(0, a), cx + r[0] * len, mid + dir * len * 0.7F, cz + r[2] * len, argb(0, 0));
         }
      } else if (this.style == Style.WORDS) {
         String[] words = {"POW!", "BAM!", "BOOM!", "WHAM!", "ZAP!", "KAPOW!"};
         float grow = Anim.outBack(Math.min(1, p * 3));
         s.text(new TextCmd(words[this.seed % words.length], 0, cx + (rnd(this.seed, 1) - 0.5F), cy + this.height + p * 0.5F, cz + (rnd(this.seed, 2) - 0.5F),
            f.yaw(), f.pitch(), 0.028F * k * grow, 0, 0, 0, 0, 1, argb(this.seed * 0.17F, Math.min(1, a * 2)), true, true));
      } else if (this.style == Style.CROSS) {
         float[] r = Cam.right(f.yaw());
         float len = 0.9F * k * Math.min(1, p * 4), mid = cy + this.height * 0.6F, w = 0.08F * k * a;
         for (int dir = -1; dir <= 1; dir += 2) {
            float ax = r[0] * len, az = r[2] * len, ay = dir * len;
            this.mesh.quad(cx - ax, mid - ay, cz - az, argb(0, 0), cx, mid + w, cz, argb(0, a), cx + ax, mid + ay, cz + az, argb(0, 0), cx, mid - w, cz, argb(0, a));
         }
      } else if (this.style == Style.VORTEX) {
         for (int arm = 0; arm < 3; arm++) {
            for (int i = 0; i < 30; i++) {
               float u = i / 30.0F, q = arm * 2.0944F + u * 7 + p * 9;
               float rad = (0.25F + u * 1.1F) * k * (1 - p * 0.5F);
               this.diamond(cx + (float) Math.cos(q) * rad, cy + u * this.height * 1.2F, cz + (float) Math.sin(q) * rad, 0.09F * k * a, argb(u, a));
            }
         }
      } else if (this.style == Style.SPIKES) {
         float grow = Math.min(1, p * 4) * k;
         for (int i = 0; i < this.amount.i(); i++) {
            float q = rnd(i, this.seed) * 6.2831F, len = (0.6F + rnd(i, this.seed + 1) * 0.9F) * grow;
            float dx = (float) Math.cos(q), dz = (float) Math.sin(q);
            float bx = cx + dx * 0.3F, bz = cz + dz * 0.3F;
            this.mesh.tri(bx - dz * 0.1F, cy, bz + dx * 0.1F, argb(0, a), bx + dz * 0.1F, cy, bz - dx * 0.1F, argb(0, a),
               bx + dx * len * 0.5F, cy + len, bz + dz * len * 0.5F, argb(0.2F, a * 0.3F));
         }
      } else if (this.style == Style.SPHERE) {
         float rad = (0.3F + p * 1.8F) * k, mid = cy + this.height * 0.5F;
         for (int i = 0; i < 10; i++) {
            double e0 = Math.PI * i / 10 - Math.PI / 2, e1 = Math.PI * (i + 1) / 10 - Math.PI / 2;
            for (int j = 0; j < 20; j++) {
               double q0 = j * Math.PI / 10, q1 = (j + 1) * Math.PI / 10;
               int c = argb(i / 20.0F, a * 0.22F);
               this.mesh.quad(cx + (float) (Math.cos(e0) * Math.cos(q0)) * rad, mid + (float) Math.sin(e0) * rad, cz + (float) (Math.cos(e0) * Math.sin(q0)) * rad, c,
                  cx + (float) (Math.cos(e0) * Math.cos(q1)) * rad, mid + (float) Math.sin(e0) * rad, cz + (float) (Math.cos(e0) * Math.sin(q1)) * rad, c,
                  cx + (float) (Math.cos(e1) * Math.cos(q1)) * rad, mid + (float) Math.sin(e1) * rad, cz + (float) (Math.cos(e1) * Math.sin(q1)) * rad, c,
                  cx + (float) (Math.cos(e1) * Math.cos(q0)) * rad, mid + (float) Math.sin(e1) * rad, cz + (float) (Math.cos(e1) * Math.sin(q0)) * rad, c);
            }
         }
      }
      this.mesh.flush(s, true);
   }
}
