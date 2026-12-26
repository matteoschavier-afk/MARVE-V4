package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

/** Mehrfarbiger Himmel: Farbverlauf-Kuppel mit Wirbeln und Sternen. */
public class SkyDomeModule extends Module {
   // Farben vom Horizont bis zum Zenit
   private static final String[] NAMES = {"Sunset Dream", "Aurora", "Galaxy", "Rainbow", "Synthwave", "Cotton Candy", "Fire", "Ocean", "Cyberpunk", "Toxic", "Ice", "Sakura"};
   private static final int[][] STOPS = {
      {0xFFB347, 0xFF5E7E, 0x9D4EDD, 0x240046},
      {0x0F766E, 0x34D399, 0x3B82F6, 0x4C1D95},
      {0x4C1D95, 0xC026D3, 0x1E3A8A, 0x050514},
      {0xF87171, 0xFACC15, 0x4ADE80, 0x818CF8},
      {0xFF9E00, 0xF72585, 0x7209B7, 0x10002B},
      {0xFFC8DD, 0xBDE0FE, 0xCDB4DB, 0xA2D2FF},
      {0xFDE047, 0xF97316, 0xDC2626, 0x450A0A},
      {0x67E8F9, 0x0EA5E9, 0x1D4ED8, 0x082F49},
      {0x00F5D4, 0xF15BB5, 0x7209B7, 0x03045E},
      {0xD9F99D, 0x84CC16, 0x166534, 0x052E16},
      {0xFFFFFF, 0xBAE6FD, 0x7DD3FC, 0x1E40AF},
      {0xFFE4EC, 0xFFB7D5, 0xF472B6, 0x831843}};

   private final Setting.Mode look = this.mode("Colors", "Sunset Dream", NAMES);
   private final Setting.Mode blend = this.mode("Blend", "Soft", "Soft", "Glow");
   private final Setting.Num opacity = this.num("Opacity", 0.65, 0.1, 1.0, 0.05);
   private final Setting.Num swirl = this.num("Swirl", 1.0, 0.0, 3.0, 0.1);
   private final Setting.Num stars = this.num("Stars", 150, 0, 500, 10);
   private final Mesh mesh = new Mesh();
   private static final int RINGS = 14, SEGMENTS = 40;
   private static final float R = 100.0F;

   public SkyDomeModule(Marve ctx) {
      super(ctx, "Sky Gradient", "Mehrfarbiger Himmel mit Sternen", Category.SKY, "Multicolor sky");
   }

   private int color(int ring, int seg, float t) {
      int[] c = STOPS[Math.max(0, this.look.options.indexOf(this.look.get()))];
      float a = seg * 6.2831853F / SEGMENTS;
      float h = (float) ring / RINGS;
      float wave = this.swirl.f() * (0.11F * (float) Math.sin(a * 3 + t * 0.3F + h * 5) + 0.07F * (float) Math.sin(a * 5 - t * 0.2F));
      float p = Anim.clamp01(h + wave) * (c.length - 1);
      int i = Math.min((int) p, c.length - 2);
      // Unten ausblenden, damit die Landschaft sichtbar bleibt
      return Colors.a(Colors.lerp(c[i], c[i + 1], p - i), this.opacity.f() * Anim.clamp01(h * 5));
   }

   private static float[] point(int ring, int seg) {
      double el = -0.03 + (Math.PI / 2 + 0.03) * ring / RINGS, a = Math.PI * 2 * seg / SEGMENTS;
      return new float[]{(float) (Math.cos(el) * Math.cos(a)) * R, (float) Math.sin(el) * R, (float) (Math.cos(el) * Math.sin(a)) * R};
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      float t = Colors.time();
      for (int i = 0; i < RINGS; i++) {
         for (int j = 0; j < SEGMENTS; j++) {
            float[] a = point(i, j), b = point(i, j + 1), c = point(i + 1, j + 1), d = point(i + 1, j);
            this.mesh.quad(a[0], a[1], a[2], this.color(i, j, t), b[0], b[1], b[2], this.color(i, j + 1, t),
               c[0], c[1], c[2], this.color(i + 1, j + 1, t), d[0], d[1], d[2], this.color(i + 1, j, t));
         }
      }
      this.mesh.flush(s, this.blend.is("Glow"));
      for (int i = 0; i < this.stars.i(); i++) {
         float a = FxBase.rnd(i, 1) * 6.2831853F, y = 0.15F + 0.83F * FxBase.rnd(i, 2);
         float flat = (float) Math.sqrt(1 - y * y);
         float x = (float) Math.cos(a) * flat * 95, z = (float) Math.sin(a) * flat * 95;
         y *= 95;
         float r = 0.15F + 0.25F * FxBase.rnd(i, 3);
         int col = Colors.a(0xFFFFFF, 0.55F + 0.45F * (float) Math.sin(t * 2 + i));
         this.mesh.quad(x - r, y, z, col, x, y - r, z, col, x + r, y, z, col, x, y + r, z, col);
         this.mesh.quad(x, y, z - r, col, x, y - r, z, col, x, y, z + r, col, x, y + r, z, col);
      }
      this.mesh.flush(s, true);
   }
}
