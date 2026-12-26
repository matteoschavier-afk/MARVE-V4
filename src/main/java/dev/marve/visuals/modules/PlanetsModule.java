package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

public class PlanetsModule extends Module {
   private final Setting.Mode look = this.mode("Planet", "Violet", "Violet", "Earth", "Mars", "Ice", "Gold", "Custom");
   private final Setting.Color custom = this.color("Color", 0x8B5CF6);
   private final Setting.Num size = this.num("Size", 14, 4, 30, 1);
   private final Setting.Num direction = this.num("Direction", 40, 0, 359, 1);
   private final Setting.Num height = this.num("Height", 30, 5, 70, 1);
   private final Setting.Bool ring = this.bool("Ring", true);
   private final Setting.Bool moon = this.bool("Moon", true);
   private final Setting.Num spin = this.num("Spin", 1.0, 0.0, 4.0, 0.1);
   private final Mesh mesh = new Mesh();

   public PlanetsModule(Marve ctx) {
      super(ctx, "Planets", "Planeten mit Ringen am Himmel", Category.SKY, "Planets with rings");
      this.custom.vis = () -> this.look.is("Custom");
   }

   private int base() {
      return switch (this.look.get()) {
         case "Earth" -> 0x2F6FD6;
         case "Mars" -> 0xC2562F;
         case "Ice" -> 0x8FD3F4;
         case "Gold" -> 0xD9A441;
         case "Custom" -> this.custom.get();
         default -> 0x6D45C9;
      };
   }

   private void sphere(float cx, float cy, float cz, float r, int rgb, float turn) {
      int lat = 24, lon = 36;
      float len = (float) Math.sqrt(cx * cx + cy * cy + cz * cz);
      for (int i = 0; i < lat; i++) {
         for (int j = 0; j < lon; j++) {
            float[][] p = new float[4][];
            int[] col = new int[4];
            int[][] corner = {{i, j}, {i + 1, j}, {i + 1, j + 1}, {i, j + 1}};
            float front = 0;
            for (int k = 0; k < 4; k++) {
               double a = Math.PI * corner[k][0] / lat - Math.PI / 2, b = Math.PI * 2 * corner[k][1] / lon;
               float nx = (float) (Math.cos(a) * Math.cos(b)), ny = (float) Math.sin(a), nz = (float) (Math.cos(a) * Math.sin(b));
               p[k] = new float[]{cx + nx * r, cy + ny * r, cz + nz * r};
               front += -(nx * cx + ny * cy + nz * cz) / len;
               double land = Math.sin(3 * (b + turn) + 4 * a) + Math.sin(5 * a - 2 * (b + turn)) + Math.sin(7 * (b + turn)) * Math.cos(6 * a);
               int surface = land > 0.6 ? Colors.lerp(rgb, 0xFFFFFF, (float) Math.min(0.75, (land - 0.6) * 0.7)) : Colors.scale(rgb, 0.75F + (float) land * 0.08F);
               float light = Math.max(0.12F, nx * -0.5F + ny * 0.55F + nz * -0.65F);
               col[k] = 0xFF000000 | Colors.scale(surface, 0.2F + light);
            }
            if (front <= 0) continue;
            this.mesh.quad(p[0][0], p[0][1], p[0][2], col[0], p[1][0], p[1][1], p[1][2], col[1], p[2][0], p[2][1], p[2][2], col[2], p[3][0], p[3][1], p[3][2], col[3]);
         }
      }
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      double a = Math.toRadians(this.direction.get());
      float x = (float) Math.cos(a) * 90, y = this.height.f(), z = (float) Math.sin(a) * 90;
      float r = this.size.f(), turn = Colors.time() * 0.05F * this.spin.f();
      this.sphere(x, y, z, r, this.base(), turn);
      if (this.moon.get()) {
         float m = turn * 3;
         this.sphere(x + (float) Math.cos(m) * r * 2.6F, y + r * 0.4F, z + (float) Math.sin(m) * r * 2.6F, r * 0.18F, 0xB8B8C8, 0);
      }
      this.mesh.flush(s, false);
      if (this.ring.get()) {
         for (int i = 0; i < 72; i++) {
            float b0 = i * 0.087266F, b1 = (i + 1) * 0.087266F;
            for (int band = 0; band < 3; band++) {
               float in = r * (1.4F + band * 0.28F), out = in + r * 0.22F;
               int c = Colors.a(Colors.lerp(this.base(), 0xFFFFFF, 0.35F + band * 0.15F), 0.6F - band * 0.13F);
               this.mesh.quad(x + (float) Math.cos(b0) * in, y + (float) Math.cos(b0) * in * 0.3F, z + (float) Math.sin(b0) * in, c,
                  x + (float) Math.cos(b0) * out, y + (float) Math.cos(b0) * out * 0.3F, z + (float) Math.sin(b0) * out, c,
                  x + (float) Math.cos(b1) * out, y + (float) Math.cos(b1) * out * 0.3F, z + (float) Math.sin(b1) * out, c,
                  x + (float) Math.cos(b1) * in, y + (float) Math.cos(b1) * in * 0.3F, z + (float) Math.sin(b1) * in, c);
            }
         }
         this.mesh.flush(s, false);
      }
   }
}
