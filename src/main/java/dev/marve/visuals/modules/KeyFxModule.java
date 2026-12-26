package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;
import java.util.ArrayList;
import java.util.List;

/** Effekte auf Tastendruck (V und N). */
public class KeyFxModule extends Module {
   private static final String[] NAMES = {"Fireworks", "Nova", "Heart Burst", "Shockwave", "Lightning", "Fairy Dance", "Flower Burst", "Rainbow Pillar"};
   private final Setting.Mode first = this.mode("Key V", "Fireworks", NAMES);
   private final Setting.Mode second = this.mode("Key N", "Fairy Dance", NAMES);
   private final Setting.Num size = this.num("Size", 1.0, 0.5, 2.5, 0.1);
   private final Mesh mesh = new Mesh();
   private final List<Shot> shots = new ArrayList<>();
   private String pending;

   public KeyFxModule(Marve ctx) {
      super(ctx, "Key Effects", "Effekte auf Tastendruck.", Category.COSMETICS, "Press V or N");
      this.defaultOn();
      this.action("Test V", () -> this.trigger(0));
      this.action("Test N", () -> this.trigger(1));
   }

   public void trigger(int slot) {
      if (this.isEnabled()) this.pending = (slot == 0 ? this.first : this.second).get();
   }

   @Override
   public void onDisable() {
      this.shots.clear();
      this.pending = null;
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      float now = Colors.time();
      if (this.pending != null) {
         for (PlayerView p : f.players()) {
            if (p.self()) this.shots.add(new Shot(this.pending, p.x(), p.y(), p.z(), now));
         }
         this.pending = null;
         if (this.shots.size() > 6) this.shots.remove(0);
      }
      this.shots.removeIf(o -> now - o.start > 2.5F);
      for (Shot o : this.shots) {
         this.draw((float) (o.x - f.camX()), (float) (o.y - f.camY()), (float) (o.z - f.camZ()), o.type, (now - o.start) / 2.5F);
      }
      this.mesh.flush(s, true);
   }

   private static int hue(float h, float a) {
      return Colors.a(Colors.hsb(h, 0.75F, 1), a);
   }

   private void gem(float x, float y, float z, float r, int c) {
      this.mesh.quad(x - r, y, z, c, x, y - r, z, c, x + r, y, z, c, x, y + r, z, c);
      this.mesh.quad(x, y, z - r, c, x, y - r, z, c, x, y, z + r, c, x, y + r, z, c);
   }

   private void draw(float x, float y, float z, String type, float p) {
      float k = this.size.f(), fade = 1 - p, out = 1 - (1 - p) * (1 - p);
      switch (type) {
         case "Fireworks" -> {
            for (int b = 0; b < 3; b++) {
               float q = Anim.clamp01(p * 1.6F - b * 0.25F);
               if (q <= 0 || q >= 1) continue;
               float cx = x + (b - 1) * 2.2F, cy = y + 4 + b % 2, r = 2.2F * k * (1 - (1 - q) * (1 - q));
               for (int i = 0; i < 60; i++) {
                  float up = FxBase.rnd(i, b) * 2 - 1, a = FxBase.rnd(i, b + 7) * 6.2831F, flat = (float) Math.sqrt(1 - up * up);
                  this.gem(cx + (float) Math.cos(a) * flat * r, cy + up * r - q * q, z + (float) Math.sin(a) * flat * r, 0.08F * k * (1 - q), hue(b * 0.33F + i * 0.002F, 1 - q));
               }
            }
         }
         case "Nova" -> {
            for (int i = 0; i < 160; i++) {
               float up = FxBase.rnd(i, 1) * 2 - 1, a = FxBase.rnd(i, 2) * 6.2831F, flat = (float) Math.sqrt(1 - up * up), r = out * 3.5F * k;
               this.gem(x + (float) Math.cos(a) * flat * r, y + 1 + up * r, z + (float) Math.sin(a) * flat * r, 0.09F * k * fade, hue(i / 160.0F, fade));
            }
         }
         case "Heart Burst" -> {
            for (int i = 0; i < 14; i++) {
               float a = i * 0.4488F, r = 0.4F + out * 2.2F * k, q = 0.014F * k * fade;
               float cx = x + (float) Math.cos(a) * r, cz = z + (float) Math.sin(a) * r, cy = y + 1 + out * (0.5F + FxBase.rnd(i, 1));
               int c = Colors.a(0xFB7185, fade);
               for (int j = 0; j < 24; j++) {
                  double u = j * Math.PI / 12, v = (j + 1) * Math.PI / 12;
                  this.mesh.tri(cx, cy, cz, c, cx - (float) Math.sin(a) * heartX(u) * q, cy + heartY(u) * q, cz + (float) Math.cos(a) * heartX(u) * q, c,
                     cx - (float) Math.sin(a) * heartX(v) * q, cy + heartY(v) * q, cz + (float) Math.cos(a) * heartX(v) * q, c);
               }
            }
         }
         case "Shockwave" -> {
            for (int w = 0; w < 3; w++) {
               float q = Anim.clamp01(p * 1.5F - w * 0.2F);
               if (q <= 0 || q >= 1) continue;
               float r = q * 6 * k;
               for (int i = 0; i < 48; i++) {
                  float a = i * 0.1309F, b = (i + 1) * 0.1309F;
                  int c = hue(i / 48.0F, 1 - q), c0 = c & 0xFFFFFF;
                  this.mesh.quad(x + (float) Math.cos(a) * r, y + 0.05F, z + (float) Math.sin(a) * r, c, x + (float) Math.cos(b) * r, y + 0.05F, z + (float) Math.sin(b) * r, c,
                     x + (float) Math.cos(b) * r * 0.8F, y + 0.05F, z + (float) Math.sin(b) * r * 0.8F, c0, x + (float) Math.cos(a) * r * 0.8F, y + 0.05F, z + (float) Math.sin(a) * r * 0.8F, c0);
               }
            }
         }
         case "Lightning" -> {
            if (p > 0.5F) return;
            int c = Colors.a(0xBFDBFE, 1 - p * 2);
            for (int bolt = 0; bolt < 5; bolt++) {
               float a = bolt * 1.2566F;
               float px = x + (float) Math.cos(a) * 2 * k, pz = z + (float) Math.sin(a) * 2 * k;
               for (int i = 0; i < 9; i++) {
                  float nx = x + (float) Math.cos(a) * 2 * k + (FxBase.rnd(i, bolt + (int) (p * 30)) - 0.5F), nz = z + (float) Math.sin(a) * 2 * k + (FxBase.rnd(i, bolt + 9) - 0.5F);
                  this.mesh.quad(px - 0.04F, y + i, pz, c, px + 0.04F, y + i, pz, c, nx + 0.04F, y + i + 1, nz, c, nx - 0.04F, y + i + 1, nz, c);
                  px = nx;
                  pz = nz;
               }
            }
         }
         case "Fairy Dance" -> {
            for (int i = 0; i < 10; i++) {
               for (int j = 0; j < 12; j++) {
                  float q = p - j * 0.012F;
                  if (q < 0) continue;
                  float a = i * 0.6283F + q * 11, r = (0.5F + (float) Math.sin(q * Math.PI) * 1.4F) * k;
                  this.gem(x + (float) Math.cos(a) * r, y + q * 3.5F + (i % 3) * 0.25F, z + (float) Math.sin(a) * r, 0.08F * k * (1 - j / 12.0F), hue(i / 10.0F, fade * (1 - j / 12.0F)));
               }
            }
         }
         case "Flower Burst" -> {
            for (int i = 0; i < 24; i++) {
               float a = FxBase.rnd(i, 1) * 6.2831F, r = 0.5F + out * (1 + FxBase.rnd(i, 2) * 2) * k;
               float cx = x + (float) Math.cos(a) * r, cz = z + (float) Math.sin(a) * r, cy = y + 0.3F + (float) Math.sin(p * Math.PI) * (0.5F + FxBase.rnd(i, 3) * 2);
               for (int j = 0; j < 5; j++) {
                  float b = j * 1.2566F + p * 6;
                  this.gem(cx + (float) Math.cos(b) * 0.12F * k, cy + (float) Math.sin(b) * 0.12F * k, cz, 0.08F * k, hue(i / 24.0F, fade));
               }
               this.gem(cx, cy, cz, 0.05F * k, Colors.a(0xFDE047, fade));
            }
         }
         default -> {
            float h = Math.min(1, p * 4) * 12, w = 0.9F * k * fade;
            for (int i = 0; i < 16; i++) {
               float a = i * 0.3927F + p * 4, b = a + 0.3927F;
               int c = hue(i / 16.0F, fade * 0.45F);
               this.mesh.quad(x + (float) Math.cos(a) * w, y, z + (float) Math.sin(a) * w, c, x + (float) Math.cos(b) * w, y, z + (float) Math.sin(b) * w, c,
                  x + (float) Math.cos(b) * w, y + h, z + (float) Math.sin(b) * w, c & 0xFFFFFF, x + (float) Math.cos(a) * w, y + h, z + (float) Math.sin(a) * w, c & 0xFFFFFF);
            }
         }
      }
   }

   private static float heartX(double u) {
      return (float) (16 * Math.pow(Math.sin(u), 3));
   }

   private static float heartY(double u) {
      return (float) (13 * Math.cos(u) - 5 * Math.cos(2 * u) - 2 * Math.cos(3 * u) - Math.cos(4 * u));
   }

   private record Shot(String type, double x, double y, double z, float start) {
   }
}
