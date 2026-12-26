package dev.marve.visuals.modules;

import dev.marve.visuals.api.TickCtx;
import dev.marve.visuals.core.Category;
import dev.marve.visuals.core.Marve;
import dev.marve.visuals.core.Module;
import dev.marve.visuals.core.Setting;
import dev.marve.visuals.util.Colors;

public class ThemeModule extends Module {
   private final Setting.Mode theme = this.mode("Theme", "Violet", new String[]{"Violet", "Ultraviolet", "Orchid", "Ice", "Custom"});
   private final Setting.Color accent = this.color("Accent", 9133302);
   private final Setting.Bool rainbow = this.bool("Rainbow Accent", false);
   private final Setting.Num opacity = this.num("Panel Opacity", 0.62, 0.3, 1.0, 0.02);
   private final Setting.Num radius = this.num("Corner Radius", 4.0, 0.0, 8.0, 1.0);
   public final Setting.Mode background = this.mode("Menu Background", "Planet", "Planet", "Nebula", "Aurora", "Game", "Custom");
   public final Setting.Num darken = this.num("Darken Background", 0.25, 0.0, 0.9, 0.05);
   public final Setting.Mode menuSize = this.mode("Menu Size", "Medium", "Small", "Medium", "Large");
   public final Setting.Num window = this.num("Window Opacity", 0.82, 0.3, 1.0, 0.02);
   public final Setting.Num anim = this.num("Animation Speed", 1.0, 0.4, 2.5, 0.1);
   public final Setting.Mode language = this.mode("Language", "Auto", "Auto", "Deutsch", "English", "Español", "Italiano");
   private String applied;

   public ThemeModule(Marve ctx) {
      super(ctx, "Theme", "Farben und Stil der Oberfläche.", Category.CLIENT, "Appearance");
      this.lock();
      this.accent.vis = () -> !(Boolean)this.rainbow.get();
   }

   public int accent() {
      return this.rainbow.get() ? Colors.hsb(Colors.time() * 0.1F, 0.6F, 1.0F) : (Integer)this.accent.get();
   }

   public float panelAlpha() {
      return this.opacity.f();
   }

   public int radius() {
      return this.radius.i();
   }

   @Override
   public void onTick(TickCtx t) {
      String p = (String)this.theme.get();
      if (this.applied == null) {
         this.applied = p;
      } else if (!p.equals(this.applied)) {
         this.applied = p;
         switch (p) {
            case "Violet":
               this.accent.set(9133302);
               break;
            case "Ultraviolet":
               this.accent.set(7153881);
               break;
            case "Orchid":
               this.accent.set(14239471);
               break;
            case "Ice":
               this.accent.set(3718648);
         }
      }
   }
}
