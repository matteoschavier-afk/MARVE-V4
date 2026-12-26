package dev.marve.visuals.fabric;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

final class BackgroundImage {
   private static final Identifier ID = Identifier.fromNamespaceAndPath("marve", "custom_background");
   private static long checked, stamp;
   private static int width, height;

   static Path file() { return FabricLoader.getInstance().getConfigDir().resolve("marve-background.png"); }

   static void install(Path source) {
      try {
         if (source.toString().toLowerCase().endsWith(".png")) {
            Files.copy(source, file(), StandardCopyOption.REPLACE_EXISTING);
            checked = 0;
            stamp = 0;
         }
      } catch (Exception e) {
         System.out.println("[Marve] Bild: " + e);
      }
   }

   private static void reload() {
      if (System.currentTimeMillis() - checked < 1000) return;
      checked = System.currentTimeMillis();
      try {
         if (!Files.exists(file())) {
            width = 0;
            return;
         }
         long modified = Files.getLastModifiedTime(file()).toMillis();
         if (modified == stamp) return;
         stamp = modified;
         try (InputStream in = Files.newInputStream(file())) {
            NativeImage image = NativeImage.read(in);
            width = image.getWidth();
            height = image.getHeight();
            Minecraft.getInstance().getTextureManager().register(ID, new DynamicTexture(() -> "marve background", image));
         }
      } catch (Exception e) {
         width = 0;
         System.out.println("[Marve] Bild: " + e);
      }
   }

   static boolean draw(GuiGraphicsExtractor g, float alpha) {
      reload();
      if (width <= 0) return false;
      int color = Math.round(alpha * 255) << 24 | 0xFFFFFF;
      g.blit(RenderPipelines.GUI_TEXTURED, ID, 0, 0, 0, 0, g.guiWidth(), g.guiHeight(), g.guiWidth(), g.guiHeight(), color);
      return true;
   }
}
