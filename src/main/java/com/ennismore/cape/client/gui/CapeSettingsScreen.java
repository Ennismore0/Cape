package com.ennismore.cape.client.gui;

import com.ennismore.cape.client.CapeClient;
import com.ennismore.cape.client.CapeSettings;
import com.mojang.blaze3d.platform.InputConstants;
import java.util.Objects;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CapeSettingsScreen extends Screen {
   private static final int CAPE_BLUE = -11825666;
   private static final int BUTTON_WIDTH = 220;
   private static final int BUTTON_HEIGHT = 24;
   private final Screen parent;
   private boolean awaitingKeybind;

   public CapeSettingsScreen(Screen parent) {
      super(Component.literal("Cape Settings"));
      this.parent = parent;
   }

   protected void init() {
   }

   private int buttonLeft() {
      return this.width / 2 - 110;
   }

   private int buttonY(int index) {
      return 58 + index * 30;
   }

   private boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
      return mouseX >= (double)x && mouseX < (double)(x + width) && mouseY >= (double)y && mouseY < (double)(y + height);
   }

   private void drawButton(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int x, int y, String label, boolean enabled) {
      boolean hovered = enabled && this.isInside((double)mouseX, (double)mouseY, x, y, 220, 24);
      Identifier texture = Identifier.fromNamespaceAndPath("cape", "textures/gui/cape_button_" + (hovered ? "highlighted" : "unhighlighted") + ".png");
      if (this.minecraft.getResourceManager().getResource(texture).isPresent()) {
         graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, 0.0F, 0.0F, 220, 24, 64, 64);
      }

      Font var10001 = this.font;
      int var10003 = this.width / 2 - this.font.width(label) / 2;
      Objects.requireNonNull(this.font);
      graphics.text(var10001, label, var10003, y + (24 - 9) / 2, enabled ? -1 : -5592406, true);
   }

   private String getViewLabel() {
      CapeSettings.View var10000 = CapeSettings.getView();
      return "View: " + (var10000 == CapeSettings.View.GRID ? "Grid" : "List");
   }

   private String getFilterLabel() {
      String var10000;
      switch (CapeSettings.getFilter()) {
         case ALL -> var10000 = "All";
         case UNOBTAINABLE -> var10000 = "Unobtainable";
         case LIMITED_TIME -> var10000 = "Limited Time Only";
         case CUSTOM -> var10000 = "Custom Capes";
         default -> throw new MatchException((String)null, (Throwable)null);
      }

      String filter = var10000;
      return "Filter: " + filter;
   }

   private String getDefaultCapeLabel() {
      return "Default Cape: " + CapeSettings.getDefaultCape();
   }

   private String getKeybindLabel() {
      return this.awaitingKeybind ? "Press a key... (Esc to cancel)" : "Edit Keybind: " + CapeClient.OPEN_CAPE_MENU.saveString();
   }

   public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
      super.extractRenderState(graphics, mouseX, mouseY, delta);
      String title = "Cape Settings";
      graphics.text(this.font, title, this.width / 2 - this.font.width(title) / 2, 25, -11825666, true);
      int left = this.buttonLeft();
      this.drawButton(graphics, mouseX, mouseY, left, this.buttonY(0), this.getViewLabel(), true);
      this.drawButton(graphics, mouseX, mouseY, left, this.buttonY(1), this.getFilterLabel(), true);
      this.drawButton(graphics, mouseX, mouseY, left, this.buttonY(2), this.getDefaultCapeLabel(), true);
      this.drawButton(graphics, mouseX, mouseY, left, this.buttonY(3), this.getKeybindLabel(), true);
      this.drawButton(graphics, mouseX, mouseY, left, this.height - 70, "Reset To Default", true);
      this.drawButton(graphics, mouseX, mouseY, left, this.height - 40, "Back", true);
   }

   public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
      if (event.button() != 0) {
         return super.mouseClicked(event, doubleClick);
      } else {
         double mouseX = event.x();
         double mouseY = event.y();
         int left = this.buttonLeft();
         if (this.isInside(mouseX, mouseY, left, this.buttonY(0), 220, 24)) {
            CapeSettings.setView(CapeSettings.getView() == CapeSettings.View.GRID ? CapeSettings.View.LIST : CapeSettings.View.GRID);
            return true;
         } else if (this.isInside(mouseX, mouseY, left, this.buttonY(1), 220, 24)) {
            CapeSettings.Filter[] filters = CapeSettings.Filter.values();
            int next = (CapeSettings.getFilter().ordinal() + 1) % filters.length;
            CapeSettings.setFilter(filters[next]);
            return true;
         } else if (this.isInside(mouseX, mouseY, left, this.buttonY(2), 220, 24)) {
            this.minecraft.setScreen(new CapeScreen(this, true));
            return true;
         } else if (this.isInside(mouseX, mouseY, left, this.buttonY(3), 220, 24)) {
            this.awaitingKeybind = true;
            return true;
         } else if (this.isInside(mouseX, mouseY, left, this.height - 70, 220, 24)) {
            CapeSettings.setView(CapeSettings.View.GRID);
            CapeSettings.setFilter(CapeSettings.Filter.ALL);
            CapeSettings.setDefaultCape("default");
            return true;
         } else if (this.isInside(mouseX, mouseY, left, this.height - 40, 220, 24)) {
            this.onClose();
            return true;
         } else {
            return super.mouseClicked(event, doubleClick);
         }
      }
   }

   public boolean keyPressed(KeyEvent event) {
      if (this.awaitingKeybind) {
         if (event.key() == 256) {
            this.awaitingKeybind = false;
            return true;
         } else {
            CapeClient.OPEN_CAPE_MENU.setKey(InputConstants.getKey(event));
            KeyMapping.resetMapping();
            this.minecraft.options.save();
            this.awaitingKeybind = false;
            return true;
         }
      } else {
         return super.keyPressed(event);
      }
   }

   public void onClose() {
      this.minecraft.setScreen(this.parent);
   }
}
