package dev.marve.visuals.modules;

import dev.marve.visuals.api.*;
import dev.marve.visuals.core.*;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.util.*;

/** 3D-Huete, die sich mit dem Kopf drehen. Koordinaten: rechts, hoch, vorne. */
public class HatsModule extends Module {
   private final Setting.Mode hat = this.mode("Hat", "Crown", "Crown", "Top Hat", "Wizard", "Santa", "Party", "Cowboy", "Straw", "Propeller", "Graduation",
      "Cat Ears", "Bunny Ears", "Devil Horns", "Viking", "Flower Crown");
   private final Setting.Mode colors = this.mode("Colors", "Original", "Original", "Custom", "Rainbow");
   private final Setting.Color custom = this.color("Color", 0x8B5CF6);
   private final Setting.Num size = this.num("Size", 1.0, 0.5, 2.0, 0.05);
   private final Setting.Num offset = this.num("Y Offset", 0.0, -0.3, 0.4, 0.01);
   private final Setting.Bool others = this.bool("Other Players", false);
   private final Setting.Bool firstPerson = this.bool("First Person", false);
   private final Mesh mesh = new Mesh();
   private float ox, oy, oz, sin, cos, k;

   public HatsModule(Marve ctx) {
      super(ctx, "Hats", "3D-Hüte für deinen Kopf.", Category.COSMETICS, "14 hats");
      this.custom.vis = () -> this.colors.is("Custom");
   }

   /** Hauptfarbe des Huts, je nach Einstellung ersetzt. */
   private int main(int original) {
      return this.colors.is("Custom") ? this.custom.get() : this.colors.is("Rainbow") ? Colors.rainbow(0, 2) : original;
   }

   private float[] pt(float r, float u, float f) {
      return new float[]{this.ox + (-this.cos * r - this.sin * f) * this.k, this.oy + u * this.k, this.oz + (-this.sin * r + this.cos * f) * this.k};
   }

   private void face(float[] a, float[] b, float[] c, float[] d, int rgb, float light) {
      int col = 0xFF000000 | Colors.scale(rgb, light);
      this.mesh.quad(a[0], a[1], a[2], col, b[0], b[1], b[2], col, c[0], c[1], c[2], col, d[0], d[1], d[2], col);
   }

   /** Kegelstumpf (Radius 0 = Spitze), auch Scheibe wenn y0 == y1. */
   private void cone(float y0, float r0, float y1, float r1, int rgb, float lean) {
      for (int i = 0; i < 24; i++) {
         float a = i * 0.261799F, b = (i + 1) * 0.261799F;
         float ca = (float) Math.cos(a), sa = (float) Math.sin(a), cb = (float) Math.cos(b), sb = (float) Math.sin(b);
         this.face(this.pt(ca * r0, y0, sa * r0), this.pt(cb * r0, y0, sb * r0), this.pt(cb * r1 + lean, y1, sb * r1), this.pt(ca * r1 + lean, y1, sa * r1),
            rgb, 0.8F + 0.2F * (float) Math.cos(a - 2.2F));
      }
   }

   private void box(float r, float u, float f, float hr, float hu, float hf, int rgb) {
      float[][] p = new float[8][];
      for (int i = 0; i < 8; i++) {
         p[i] = this.pt(r + ((i & 1) == 0 ? -hr : hr), u + ((i & 2) == 0 ? -hu : hu), f + ((i & 4) == 0 ? -hf : hf));
      }
      this.face(p[0], p[1], p[3], p[2], rgb, 0.75F);
      this.face(p[4], p[5], p[7], p[6], rgb, 0.9F);
      this.face(p[0], p[4], p[6], p[2], rgb, 0.65F);
      this.face(p[1], p[5], p[7], p[3], rgb, 0.8F);
      this.face(p[2], p[3], p[7], p[6], rgb, 1.0F);
      this.face(p[0], p[1], p[5], p[4], rgb, 0.5F);
   }

   private void draw() {
      switch (this.hat.get()) {
         case "Top Hat" -> {
            this.cone(0.02F, 0.46F, 0.02F, 0, this.main(0x1F1F28), 0);
            this.cone(0.02F, 0.27F, 0.46F, 0.29F, this.main(0x1F1F28), 0);
            this.cone(0.46F, 0.29F, 0.46F, 0, this.main(0x2C2C38), 0);
            this.cone(0.06F, 0.28F, 0.14F, 0.283F, 0xB91C1C, 0);
         }
         case "Wizard" -> {
            int c = this.main(0x4C1D95);
            this.cone(0.02F, 0.52F, 0.02F, 0, c, 0);
            this.cone(0.02F, 0.31F, 0.4F, 0.17F, c, 0.03F);
            this.cone(0.4F, 0.17F, 0.75F, 0, c, 0.18F);
            this.cone(0.05F, 0.31F, 0.11F, 0.29F, 0xFACC15, 0);
         }
         case "Santa" -> {
            this.cone(-0.02F, 0.32F, 0.1F, 0.32F, 0xF8FAFC, 0);
            this.cone(0.1F, 0.3F, 0.36F, 0.14F, this.main(0xDC2626), 0.08F);
            this.cone(0.36F, 0.14F, 0.42F, 0, this.main(0xDC2626), 0.3F);
            this.box(0.32F, 0.38F, 0, 0.07F, 0.07F, 0.07F, 0xF8FAFC);
         }
         case "Party" -> {
            for (int i = 0; i < 6; i++) {
               this.cone(i * 0.08F, 0.22F * (1 - i / 6.0F), (i + 1) * 0.08F, 0.22F * (1 - (i + 1) / 6.0F), i % 2 == 0 ? this.main(0xEC4899) : 0x22D3EE, 0);
            }
            this.box(0, 0.5F, 0, 0.045F, 0.045F, 0.045F, 0xFACC15);
         }
         case "Cowboy", "Straw" -> {
            boolean straw = this.hat.is("Straw");
            int c = this.main(straw ? 0xE9C46A : 0x8B5A2B);
            this.cone(0.01F, 0.3F, straw ? 0 : 0.09F, straw ? 0.56F : 0.54F, c, 0);
            this.cone(0.01F, 0.29F, 0.24F, straw ? 0.22F : 0.24F, c, 0);
            this.cone(0.24F, straw ? 0.22F : 0.24F, straw ? 0.27F : 0.2F, 0, c, 0);
            this.cone(0.04F, 0.292F, 0.1F, 0.275F, straw ? 0xDC2626 : 0x3F2A14, 0);
         }
         case "Propeller" -> {
            this.cone(0, 0.3F, 0.12F, 0.25F, this.main(0x2563EB), 0);
            this.cone(0.12F, 0.25F, 0.18F, 0, 0xFACC15, 0);
            this.box(0, 0.23F, 0, 0.015F, 0.06F, 0.015F, 0x9CA3AF);
            float spin = Colors.time() * 9;
            for (int i = 0; i < 2; i++) {
               float a = spin + i * 3.14159F, ca = (float) Math.cos(a), sa = (float) Math.sin(a);
               this.face(this.pt(0, 0.29F, 0), this.pt(ca * 0.3F - sa * 0.07F, 0.29F, sa * 0.3F + ca * 0.07F),
                  this.pt(ca * 0.33F, 0.29F, sa * 0.33F), this.pt(ca * 0.3F + sa * 0.07F, 0.29F, sa * 0.3F - ca * 0.07F), i == 0 ? 0xEF4444 : 0x22C55E, 1);
            }
         }
         case "Graduation" -> {
            this.cone(0, 0.28F, 0.12F, 0.28F, this.main(0x111827), 0);
            this.box(0, 0.14F, 0, 0.36F, 0.02F, 0.36F, this.main(0x111827));
            this.box(0.17F, 0.17F, 0, 0.17F, 0.008F, 0.012F, 0xFACC15);
            this.box(0.35F, 0.06F, 0, 0.012F, 0.11F, 0.012F, 0xFACC15);
         }
         case "Cat Ears", "Bunny Ears" -> {
            boolean bunny = this.hat.is("Bunny Ears");
            int c = this.main(bunny ? 0xF8FAFC : 0x27272A);
            float tip = bunny ? 0.52F : 0.2F;
            for (int side = -1; side <= 1; side += 2) {
               float in = side * 0.06F, out = side * (bunny ? 0.2F : 0.27F), top = side * (bunny ? 0.19F : 0.22F);
               this.face(this.pt(in, -0.01F, 0.02F), this.pt(out, -0.01F, 0.02F), this.pt(top + side * 0.03F, tip, 0.02F), this.pt(top - side * 0.03F, tip, 0.02F), c, 1);
               this.face(this.pt(in + side * 0.04F, 0.02F, 0.026F), this.pt(out - side * 0.04F, 0.02F, 0.026F), this.pt(top + side * 0.008F, tip - 0.06F, 0.026F),
                  this.pt(top - side * 0.008F, tip - 0.06F, 0.026F), 0xF9A8D4, 1);
            }
         }
         case "Devil Horns", "Viking" -> {
            boolean viking = this.hat.is("Viking");
            if (viking) {
               this.cone(-0.04F, 0.32F, 0.12F, 0.27F, this.main(0x9CA3AF), 0);
               this.cone(0.12F, 0.27F, 0.2F, 0, this.main(0xB8BEC8), 0);
               this.cone(-0.04F, 0.33F, 0.02F, 0.33F, 0x92400E, 0);
            }
            int c = viking ? 0xF5E6C8 : this.main(0xDC2626);
            for (int side = -1; side <= 1; side += 2) {
               float base = side * (viking ? 0.3F : 0.16F), bend = side * (viking ? 0.42F : 0.2F), end = side * (viking ? 0.4F : 0.15F);
               float y = viking ? 0.05F : -0.01F;
               this.face(this.pt(base, y, -0.05F), this.pt(base, y, 0.05F), this.pt(bend, y + 0.14F, 0.025F), this.pt(bend, y + 0.14F, -0.025F), c, 0.9F);
               this.face(this.pt(base, y + 0.08F, 0), this.pt(base, y, 0), this.pt(bend, y + 0.14F, 0), this.pt(end, y + 0.3F, 0), c, 1);
            }
         }
         case "Flower Crown" -> {
            this.cone(-0.02F, 0.31F, 0.03F, 0.31F, 0x16A34A, 0);
            int[] petals = {0xF472B6, 0xFDE047, 0xA78BFA, 0xF8FAFC, 0xFB923C};
            for (int i = 0; i < 12; i++) {
               float a = i * 0.5236F;
               float r = (float) Math.cos(a) * 0.32F, fw = (float) Math.sin(a) * 0.32F;
               this.box(r, 0.02F, fw, 0.05F, 0.035F, 0.05F, this.main(petals[i % petals.length]));
               this.box(r, 0.065F, fw, 0.018F, 0.012F, 0.018F, 0xFACC15);
            }
         }
         default -> {
            int gold = this.main(0xFACC15);
            this.cone(-0.01F, 0.3F, 0.1F, 0.31F, gold, 0);
            for (int i = 0; i < 8; i++) {
               float a = i * 0.7854F, da = 0.33F;
               float[] tip = this.pt((float) Math.cos(a) * 0.33F, 0.25F, (float) Math.sin(a) * 0.33F);
               this.face(this.pt((float) Math.cos(a - da) * 0.31F, 0.1F, (float) Math.sin(a - da) * 0.31F),
                  this.pt((float) Math.cos(a + da) * 0.31F, 0.1F, (float) Math.sin(a + da) * 0.31F), tip, tip, gold, i % 2 == 0 ? 1 : 0.85F);
               this.box((float) Math.cos(a) * 0.315F, 0.045F, (float) Math.sin(a) * 0.315F, 0.025F, 0.025F, 0.025F, i % 2 == 0 ? 0xDC2626 : 0x2563EB);
            }
         }
      }
   }

   @Override
   public void onWorld(Scene3D s, Frame f) {
      for (PlayerView p : f.players()) {
         if (!p.hidden() && (p.self() ? f.thirdPerson() || this.firstPerson.get() : this.others.get())) {
            this.ox = (float) (p.x() - f.camX());
            this.oy = (float) (p.y() - f.camY()) + p.height() + 0.02F + this.offset.f();
            this.oz = (float) (p.z() - f.camZ());
            this.sin = (float) Math.sin(Math.toRadians(p.yaw()));
            this.cos = (float) Math.cos(Math.toRadians(p.yaw()));
            this.k = this.size.f();
            this.draw();
         }
      }
      this.mesh.flush(s, false);
   }
}
