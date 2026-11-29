package com.ennismore.cape.client.gui;

import com.ennismore.cape.client.CapeSelection;
import com.ennismore.cape.client.CapeSettings;
import com.ennismore.cape.client.CustomCapeManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CapeScreen extends Screen {
   private static final int CAPE_BLUE = -11825666;
   private static final int FRAME_TEXTURE_SIZE = 88;
   private static final int BUTTON_TEXTURE_SIZE = 64;
   private static final int SETTINGS_TEXTURE_SIZE = 28;
   private static final int PREVIEW_TEXTURE_SIZE = 350;
   private static final int TILE_SIZE = 88;
   private static final int TILE_GAP = 12;
   private static final int TILE_STEP = 100;
   private static final int TILE_COLUMNS = 4;
   private static final int TILE_ROW_HEIGHT = 112;
   private static final int LIST_ROW_HEIGHT = 36;
   private static final int LIST_ROW_STEP = 40;
   private static final int PREVIEW_DISPLAY_SIZE = 48;
   private static final int GRID_BOTTOM_MARGIN = 48;
   private static final int SCROLLBAR_WIDTH = 6;
   private static final int UPLOAD_SIZE = 16;
   private static final Set<String> UNOBTAINABLE_CAPES = Set.of("migrator", "vanilla", "twisted", "founders", "mojang", "mojang_studios", "mojang_classic", "minecon_2011", "minecon_2012", "minecon_2013", "minecon_2015", "minecon_2016", "realms_mapmaker", "translator", "translator_chinese", "mojira_moderator", "scrolls", "cobalt", "millionth_customer", "db", "snowman", "spade", "prismarine", "turtle", "birthday", "valentine", "oxeye", "blueprint", "minecraft_experience", "moonlight_trail", "cherry_blossom", "purple_heart", "15th_anniversary", "followers", "mojang_office", "home", "menace", "yearn", "copper", "zombie_horse", "15th_year", "builder", "aurora");
   private static final Set<String> LIMITED_TIME_CAPES = Set.of("migrator", "vanilla", "twisted", "founders", "minecon_2011", "minecon_2012", "minecon_2013", "minecon_2015", "minecon_2016", "minecraft_experience", "moonlight_trail", "cherry_blossom", "purple_heart", "15th_anniversary", "followers", "mojang_office", "home", "menace", "yearn", "copper", "zombie_horse", "15th_year", "builder", "aurora", "hero", "snow_golem");
   private static final List<CapeEntry> CAPES = List.of(new CapeEntry("Default Cape", "default", "default", true), new CapeEntry("No Cape", "none", "none", true), new CapeEntry("Cape", "cape", "cape", false), new CapeEntry("Migrator", "migrator", "migrator", false), new CapeEntry("Cherry Blossom", "cherry_blossom", "cherry_blossom", false), new CapeEntry("Mojang Studios", "mojang_studios", "mojang_studios", false), new CapeEntry("Purple Heart", "purple_heart", "purple_heart", false), new CapeEntry("15th Anniversary", "15th_anniversary", "15th_anniversary", false), new CapeEntry("Vanilla", "vanilla", "vanilla", false), new CapeEntry("Twisted", "twisted", "twisted", false), new CapeEntry("Hero", "hero", "hero", false), new CapeEntry("Copper", "copper", "copper", false), new CapeEntry("Aurora", "aurora", "aurora", false), new CapeEntry("Pan", "pan", "pan", false), new CapeEntry("Common", "common", "common", false), new CapeEntry("Follower's", "followers", "followers", false), new CapeEntry("Menace", "menace", "menace", false), new CapeEntry("Home", "home", "home", false), new CapeEntry("Mojang Office", "mojang_office", "mojang_office", false), new CapeEntry("Yearn", "yearn", "yearn", false), new CapeEntry("Founder's", "founders", "founders", false), new CapeEntry("Builder", "builder", "builder", false), new CapeEntry("Zombie Horse", "zombie_horse", "zombie_horse", false), new CapeEntry("15th Year", "15th_year", "15th_year", false), new CapeEntry("Minecraft Experience", "minecraft_experience", "minecraft_experience", false), new CapeEntry("Moonlight Trail", "moonlight_trail", "moonlight_trail", false), new CapeEntry("MineCon 2016", "minecon_2016", "minecon_2016", false), new CapeEntry("MineCon 2015", "minecon_2015", "minecon_2015", false), new CapeEntry("MineCon 2013", "minecon_2013", "minecon_2013", false), new CapeEntry("MineCon 2012", "minecon_2012", "minecon_2012", false), new CapeEntry("MineCon 2011", "minecon_2011", "minecon_2011", false), new CapeEntry("Realms Mapmaker", "realms_mapmaker", "realms_mapmaker", false), new CapeEntry("Mojang", "mojang", "mojang", false), new CapeEntry("Translator", "translator", "translator", false), new CapeEntry("Mojira Moderator", "mojira_moderator", "mojira_moderator", false), new CapeEntry("Mojang Classic", "mojang_classic", "mojang_classic", false), new CapeEntry("Cobalt", "cobalt", "cobalt", false), new CapeEntry("Scrolls", "scrolls", "scrolls", false), new CapeEntry("Turtle", "turtle", "turtle", false), new CapeEntry("Translator (Chinese)", "translator_chinese", "translator_chinese", false), new CapeEntry("Test", "test", "test", false), new CapeEntry("Valentine", "valentine", "valentine", false), new CapeEntry("Blueprint", "blueprint", "blueprint", false), new CapeEntry("Oxeye", "oxeye", "oxeye", false), new CapeEntry("Birthday", "birthday", "birthday", false), new CapeEntry("Translator (Japanese)", "translator_japanese", "translator_japanese", false), new CapeEntry("Spade", "spade", "spade", false), new CapeEntry("Snowman", "snowman", "snowman", false), new CapeEntry("Millionth Customer", "millionth_customer", "millionth_customer", false), new CapeEntry("dB", "db", "db", false), new CapeEntry("Prismarine", "prismarine", "prismarine", false), new CapeEntry("Snow Golem", "snow_golem", "snow_golem", false));
   private final Screen parent;
   private final boolean defaultCapeSelectionMode;
   private String selectedCape;
   private String deleteCapeId;
   private boolean deleteMode;
   private EditBox searchBox;
   private int gridLeft;
   private int gridTop;
   private int gridBottom;
   private int scrollOffset;

   public CapeScreen() {
      this((Screen)null, false);
   }

   public CapeScreen(Screen parent, boolean defaultCapeSelectionMode) {
      super(Component.literal(defaultCapeSelectionMode ? "Select Default Cape" : "Cape"));
      this.selectedCape = "default";
      this.parent = parent;
      this.defaultCapeSelectionMode = defaultCapeSelectionMode;
   }

   protected void init() {
      this.selectedCape = this.defaultCapeSelectionMode ? CapeSettings.getDefaultCape() : CapeSelection.getSelectedCape();
      int searchWidth = Math.min(260, this.width - 100);
      this.searchBox = new EditBox(this.font, this.width / 2 - searchWidth / 2, 43, searchWidth, 20, Component.literal("Search Capes"));
      this.searchBox.setHint(Component.literal("Search Capes..."));
      this.addRenderableWidget(this.searchBox);
      this.gridLeft = this.width / 2 - 194;
      this.gridTop = 92;
      this.gridBottom = Math.max(this.gridTop, this.height - 48);
      this.scrollOffset = this.clampScrollOffset(this.scrollOffset);
   }

   private boolean isListView() {
      return CapeSettings.getView() == CapeSettings.View.LIST;
   }

   private int getContentWidth() {
      return 388;
   }

   private int getRowHeight() {
      return this.isListView() ? 36 : 106;
   }

   private int getRowStep() {
      return this.isListView() ? 40 : 112;
   }

   private int getColumns() {
      return this.isListView() ? 1 : 4;
   }

   private boolean isUnobtainable(CapeEntry cape) {
      return UNOBTAINABLE_CAPES.contains(cape.id());
   }

   private boolean isLimitedTime(CapeEntry cape) {
      return LIMITED_TIME_CAPES.contains(cape.id());
   }

   private boolean matchesFilter(CapeEntry cape) {
      boolean var10000;
      switch (CapeSettings.getFilter()) {
         case ALL -> var10000 = true;
         case UNOBTAINABLE -> var10000 = this.isUnobtainable(cape);
         case LIMITED_TIME -> var10000 = this.isLimitedTime(cape);
         case CUSTOM -> var10000 = CustomCapeManager.isCustomCape(cape.id());
         default -> throw new MatchException((String)null, (Throwable)null);
      }

      return var10000;
   }

   private List<CapeEntry> getVisibleCapes() {
      String query = this.searchBox == null ? "" : this.searchBox.getValue().toLowerCase(Locale.ROOT).trim();
      List<CapeEntry> entries = new ArrayList(CAPES);

      for(CustomCapeManager.CustomCape cape : CustomCapeManager.getCapes()) {
         entries.add(new CapeEntry(cape.name(), cape.id(), cape.id(), false));
      }

      return entries.stream().filter((capex) -> capex.name().toLowerCase(Locale.ROOT).contains(query)).filter(this::matchesFilter).toList();
   }

   private int getContentHeight() {
      int count = this.getVisibleCapes().size();
      int columns = this.getColumns();
      int rows = (count + columns - 1) / columns;
      return rows == 0 ? 0 : rows * this.getRowStep() - (this.isListView() ? 4 : 12);
   }

   private int getMaxScroll() {
      return Math.max(0, this.getContentHeight() - (this.gridBottom - this.gridTop));
   }

   private int clampScrollOffset(int offset) {
      return Math.max(0, Math.min(offset, this.getMaxScroll()));
   }

   private int getCapeX(int index) {
      if (this.isListView()) {
         return this.gridLeft;
      } else {
         int column = index % 4;
         return this.gridLeft + column * 100;
      }
   }

   private int getCapeY(int index) {
      int row = index / this.getColumns();
      return this.gridTop + row * this.getRowStep() - this.scrollOffset;
   }

   private CapeEntry getCapeAt(double mouseX, double mouseY) {
      List<CapeEntry> visibleCapes = this.getVisibleCapes();

      for(int i = 0; i < visibleCapes.size(); ++i) {
         int x = this.getCapeX(i);
         int y = this.getCapeY(i);
         int width = this.isListView() ? this.getContentWidth() : 88;
         int height = this.getRowHeight();
         if (y + height > this.gridTop && y < this.gridBottom && isInside(mouseX, mouseY, x, y, width, height)) {
            return (CapeEntry)visibleCapes.get(i);
         }
      }

      return null;
   }

   public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
      super.extractRenderState(graphics, mouseX, mouseY, delta);
      String title = this.defaultCapeSelectionMode ? "Select Default Cape" : "Cape";
      graphics.text(this.font, title, this.width / 2 - this.font.width(title) / 2, 15, -11825666, true);
      List<CapeEntry> visibleCapes = this.getVisibleCapes();
      this.scrollOffset = this.clampScrollOffset(this.scrollOffset);
      graphics.enableScissor(this.gridLeft, this.gridTop, Math.min(this.width, this.gridLeft + this.getContentWidth()), this.gridBottom);

      for(int i = 0; i < visibleCapes.size(); ++i) {
         CapeEntry cape = (CapeEntry)visibleCapes.get(i);
         int x = this.getCapeX(i);
         int y = this.getCapeY(i);
         if (y + this.getRowHeight() > this.gridTop && y < this.gridBottom) {
            if (this.isListView()) {
               this.drawListCape(graphics, cape, x, y);
            } else {
               this.drawGridCape(graphics, cape, x, y);
            }
         }
      }

      graphics.disableScissor();
      this.drawScrollbar(graphics, mouseX, mouseY);
      this.drawSettingsButton(graphics, mouseX, mouseY);
      this.drawBottomButtons(graphics, mouseX, mouseY);
   }

   private void drawGridCape(GuiGraphicsExtractor graphics, CapeEntry cape, int x, int y) {
      boolean selected = cape.id().equals(this.selectedCape);
      Identifier frameTexture = texture("textures/gui/cape_frame_" + (selected ? "highlighted" : "unhighlighted") + ".png");
      graphics.blit(RenderPipelines.GUI_TEXTURED, frameTexture, x, y, 0.0F, 0.0F, 88, 88, 88, 88);
      this.drawCapePreview(graphics, cape, x, y, false);
      int textColor = selected ? -11825666 : -1;
      graphics.text(this.font, cape.name(), x + (88 - this.font.width(cape.name())) / 2, y + 88 + 2, textColor, true);
   }

   private void drawListCape(GuiGraphicsExtractor graphics, CapeEntry cape, int x, int y) {
      boolean selected = cape.id().equals(this.selectedCape);
      int width = this.getContentWidth();
      graphics.fill(x, y, x + width, y + 36, selected ? -1439604824 : -2009910477);
      this.drawCapePreview(graphics, cape, x + 4, y + 2, true);
      int textColor = selected ? -11825666 : -1;
      Font var10001 = this.font;
      String var10002 = cape.name();
      int var10003 = x + 42;
      Objects.requireNonNull(this.font);
      graphics.text(var10001, var10002, var10003, y + (36 - 9) / 2, textColor, true);
      if (selected) {
         String selectedText = "Selected";
         var10001 = this.font;
         var10003 = x + width - this.font.width(selectedText) - 8;
         Objects.requireNonNull(this.font);
         graphics.text(var10001, selectedText, var10003, y + (36 - 9) / 2, -11825666, true);
      }

   }

   private void drawCapePreview(GuiGraphicsExtractor graphics, CapeEntry cape, int x, int y, boolean list) {
      boolean custom = CustomCapeManager.isCustomCape(cape.id());
      Identifier preview = custom ? CustomCapeManager.getTexture(cape.id()) : texture("textures/capes/previews/" + cape.previewId() + ".png");
      int previewWidth;
      int previewHeight;
      int previewX;
      int previewY;
      if (list) {
         previewWidth = custom ? 48 : 28;
         previewHeight = custom ? 24 : 28;
         previewX = x + (36 - previewWidth) / 2;
         previewY = y + (36 - previewHeight) / 2;
      } else {
         previewWidth = custom ? 64 : 48;
         previewHeight = custom ? 32 : 48;
         previewX = x + (88 - previewWidth) / 2;
         previewY = y + (88 - previewHeight) / 2;
      }

      boolean previewExists = preview != null && (custom || this.minecraft.getResourceManager().getResource(preview).isPresent());
      if (previewExists) {
         graphics.blit(RenderPipelines.GUI_TEXTURED, preview, previewX, previewY, 0.0F, 0.0F, previewWidth, previewHeight, custom ? 64 : 350, custom ? 32 : 350, custom ? 64 : 350, custom ? 32 : 350);
      } else {
         String missing = "?";
         Font var10001 = this.font;
         int var10003 = previewX + previewWidth / 2 - this.font.width(missing) / 2;
         int var10004 = previewY + previewHeight / 2;
         Objects.requireNonNull(this.font);
         graphics.text(var10001, missing, var10003, var10004 - 9 / 2, -1, true);
      }

   }

   private void drawSettingsButton(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
      int settingsX = this.width - 38;
      int settingsY = 10;
      boolean hovered = isInside((double)mouseX, (double)mouseY, settingsX, settingsY, 28, 28);
      String settingsTexture = "textures/gui/settings/cape_settings_button" + (hovered ? "_hovered" : "") + ".png";
      this.drawCustomButton(graphics, settingsX, settingsY, 28, 28, settingsTexture, 28);
   }

   private void drawBottomButtons(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
      int doneWidth = 100;
      int doneHeight = 24;
      int doneX = this.width / 2 - doneWidth / 2;
      int doneY = this.height - 38;
      boolean doneHovered = isInside((double)mouseX, (double)mouseY, doneX, doneY, doneWidth, doneHeight);
      this.drawCustomButton(graphics, doneX, doneY, doneWidth, doneHeight, "textures/gui/cape_button_" + (doneHovered ? "highlighted" : "unhighlighted") + ".png", 64);
      String doneText = "Done";
      Font var10001 = this.font;
      int var10003 = this.width / 2 - this.font.width(doneText) / 2;
      Objects.requireNonNull(this.font);
      graphics.text(var10001, doneText, var10003, doneY + (doneHeight - 9) / 2, -1, true);
      int uploadX = doneX + doneWidth + 8;
      int uploadY = doneY + (doneHeight - 16) / 2;
      boolean uploadHovered = isInside((double)mouseX, (double)mouseY, uploadX, uploadY, 16, 16);
      String buttonTexture = this.deleteMode ? "textures/gui/cape_delete_custom_" : "textures/gui/cape_upload_button_";
      this.drawCustomButton(graphics, uploadX, uploadY, 16, 16, buttonTexture + (uploadHovered ? "highlighted" : "unhighlighted") + ".png", 16);
      if (uploadHovered) {
         String tooltip = this.deleteMode ? "Delete Custom Cape" : "Upload Custom Cape";
         graphics.text(this.font, tooltip, mouseX + 8, mouseY - 12, -1, true);
      }

   }

   private void drawScrollbar(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
      int contentHeight = this.getContentHeight();
      int viewportHeight = this.gridBottom - this.gridTop;
      if (contentHeight > viewportHeight && viewportHeight > 0) {
         int barX = Math.min(this.width - 6 - 4, this.gridLeft + this.getContentWidth() + 6);
         graphics.fill(barX, this.gridTop, barX + 6, this.gridBottom, 1714631475);
         int thumbHeight = Math.max(18, viewportHeight * viewportHeight / contentHeight);
         int thumbTravel = viewportHeight - thumbHeight;
         int thumbY = this.gridTop + thumbTravel * this.scrollOffset / Math.max(1, this.getMaxScroll());
         boolean hovered = isInside((double)mouseX, (double)mouseY, barX, thumbY, 6, thumbHeight);
         graphics.fill(barX, thumbY, barX + 6, thumbY + thumbHeight, hovered ? -11825666 : -3355444);
      }
   }

   private void drawCustomButton(GuiGraphicsExtractor graphics, int x, int y, int width, int height, String path, int textureSize) {
      Identifier id = texture(path);
      if (this.minecraft.getResourceManager().getResource(id).isPresent()) {
         graphics.blit(RenderPipelines.GUI_TEXTURED, id, x, y, 0.0F, 0.0F, width, height, textureSize, textureSize);
      }

   }

   private static Identifier texture(String path) {
      return Identifier.fromNamespaceAndPath("cape", path);
   }

   private static boolean isInside(double mouseX, double mouseY, int x, int y, int width, int height) {
      return mouseX >= (double)x && mouseX < (double)(x + width) && mouseY >= (double)y && mouseY < (double)(y + height);
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
      if (isInside(mouseX, mouseY, this.gridLeft, this.gridTop, this.getContentWidth(), this.gridBottom - this.gridTop)) {
         this.scrollOffset = this.clampScrollOffset(this.scrollOffset - (int)Math.signum(scrollY) * this.getRowStep());
         return true;
      } else {
         return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
      }
   }

   public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
      double mouseX = event.x();
      double mouseY = event.y();
      int button = event.button();
      boolean insideGrid = isInside(mouseX, mouseY, this.gridLeft, this.gridTop, this.getContentWidth(), this.gridBottom - this.gridTop);
      if (button == 1 && insideGrid) {
         if (this.defaultCapeSelectionMode) {
            return true;
         } else {
            CapeEntry cape = this.getCapeAt(mouseX, mouseY);
            if (cape != null && CustomCapeManager.isCustomCape(cape.id())) {
               this.deleteMode = true;
               this.deleteCapeId = cape.id();
            }

            return true;
         }
      } else {
         if (button == 0) {
            int doneWidth = 100;
            int doneHeight = 24;
            int doneX = this.width / 2 - doneWidth / 2;
            int doneY = this.height - 38;
            if (isInside(mouseX, mouseY, doneX, doneY, doneWidth, doneHeight)) {
               this.onClose();
               return true;
            }

            int uploadX = doneX + doneWidth + 8;
            int uploadY = doneY + (doneHeight - 16) / 2;
            if (isInside(mouseX, mouseY, uploadX, uploadY, 16, 16)) {
               if (this.deleteMode) {
                  this.deleteSelectedCustomCape();
               } else {
                  this.openUploadPicker();
               }

               return true;
            }

            if (isInside(mouseX, mouseY, this.width - 38, 10, 28, 28)) {
               this.minecraft.setScreen(new CapeSettingsScreen(this));
               return true;
            }

            if (insideGrid) {
               CapeEntry cape = this.getCapeAt(mouseX, mouseY);
               if (cape != null) {
                  this.deleteMode = false;
                  this.deleteCapeId = null;
                  if (this.defaultCapeSelectionMode) {
                     CapeSettings.setDefaultCape(cape.id());
                     this.minecraft.setScreen(this.parent);
                  } else {
                     this.selectedCape = cape.id();
                     CapeSelection.setSelectedCape(this.selectedCape);
                  }

                  return true;
               }

               return true;
            }

            if (this.deleteMode && !isInside(mouseX, mouseY, uploadX, uploadY, 16, 16)) {
               this.deleteMode = false;
               this.deleteCapeId = null;
            }
         }

         return super.mouseClicked(event, doubleClick);
      }
   }

   private void deleteSelectedCustomCape() {
      if (this.deleteMode && this.deleteCapeId != null && CustomCapeManager.isCustomCape(this.deleteCapeId)) {
         if (this.deleteCapeId.equals(CapeSettings.getDefaultCape())) {
            if (this.minecraft.player != null) {
               this.minecraft.player.connection.sendChat("You cannot delete this cape because it is selected as the default!");
            }

            this.deleteMode = false;
            this.deleteCapeId = null;
         } else {
            try {
               boolean deleted = CustomCapeManager.deleteCape(this.deleteCapeId);
               if (deleted) {
                  if (this.selectedCape.equals(this.deleteCapeId)) {
                     this.selectedCape = CapeSettings.getDefaultCape();
                     CapeSelection.setSelectedCape(this.selectedCape);
                  }
               } else if (this.minecraft.player != null) {
                  this.minecraft.player.connection.sendChat("Could not delete that custom cape.");
               }
            } catch (RuntimeException | IOException exception) {
               ((Exception)exception).printStackTrace();
               if (this.minecraft.player != null) {
                  this.minecraft.player.connection.sendChat("Could not delete that custom cape. Check the game log.");
               }
            }

            this.deleteMode = false;
            this.deleteCapeId = null;
            this.scrollOffset = this.clampScrollOffset(this.scrollOffset);
         }
      } else {
         this.deleteMode = false;
         this.deleteCapeId = null;
      }
   }

   private void openUploadPicker() {
      if (CustomCapeManager.getCapeCount() >= 15) {
         if (this.minecraft.player != null) {
            this.minecraft.player.connection.sendChat("You have reached the maximum of 15 custom capes.");
         }

      } else {
         Thread pickerThread = new Thread(() -> {
            String script = "Add-Type -AssemblyName System.Windows.Forms; $dialog = New-Object System.Windows.Forms.OpenFileDialog; $dialog.Title = 'Upload Custom Cape'; $dialog.Filter = 'Custom Capes (*.png)|*.png'; $dialog.Multiselect = $false; if ($dialog.ShowDialog() -eq 'OK') { [Console]::WriteLine($dialog.FileName) }";

            try {
               Process process = (new ProcessBuilder(new String[]{"powershell.exe", "-NoProfile", "-STA", "-Command", script})).start();
               BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

               String selectedPath;
               try {
                  selectedPath = reader.readLine();
               } catch (Throwable var8) {
                  try {
                     reader.close();
                  } catch (Throwable x2) {
                     var8.addSuppressed(x2);
                  }

                  throw var8;
               }

               reader.close();
               int exitCode = process.waitFor();
               if (exitCode != 0 || selectedPath == null || selectedPath.isBlank()) {
                  return;
               }

               File file = new File(selectedPath);
               if (!file.isFile() || !file.getName().toLowerCase(Locale.ROOT).endsWith(".png")) {
                  return;
               }

               this.minecraft.execute(() -> {
                  if (this.minecraft.screen == this) {
                     this.minecraft.setScreen(new CustomCapeNameScreen(this, file.toPath()));
                  }

               });
            } catch (IOException exception) {
               exception.printStackTrace();
            } catch (InterruptedException var10) {
               Thread.currentThread().interrupt();
            }

         }, "Cape-File-Picker");
         pickerThread.setDaemon(true);
         pickerThread.start();
      }
   }

   public void onClose() {
      this.minecraft.setScreen(this.defaultCapeSelectionMode ? this.parent : null);
   }

   private static record CapeEntry(String name, String id, String previewId, boolean special) {
   }
}
