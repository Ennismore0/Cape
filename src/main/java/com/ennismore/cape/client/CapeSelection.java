package com.ennismore.cape.client;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CapeSelection {
   private static final Logger LOGGER = LoggerFactory.getLogger("Cape");
   private static final Path CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("cape").resolve("cape-selection.json");
   private static String selectedCape = load();

   private CapeSelection() {
   }

   public static String getSelectedCape() {
      return selectedCape;
   }

   public static void setSelectedCape(String cape) {
      if (cape != null && !cape.equals(selectedCape)) {
         selectedCape = cape;
         save();
         LOGGER.info("{} cape selected!", cape);
      }
   }

   private static String load() {
      try {
         if (Files.exists(CONFIG_FILE, new LinkOption[0])) {
            String value = Files.readString(CONFIG_FILE).trim();
            if (value.matches("default|none|cape|migrator|cherry_blossom|mojang_studios|purple_heart|15th_anniversary|vanilla|minecon_2012|twisted|hero|copper|aurora|pan|common|followers|menace|home|mojang_office|yearn|founders|builder|zombie_horse|15th_year|minecraft_experience|moonlight_trail|minecon_2016|minecon_2015|minecon_2013|minecon_2011|realms_mapmaker|mojang|translator|mojira_moderator|mojang_classic|cobalt|scrolls|turtle|translator_chinese|test|valentine|blueprint|oxeye|birthday|translator_japanese|spade|snowman|millionth_customer|db|prismarine|snow_golem|custom_[1-9][0-9]*")) {
               return value;
            }
         }
      } catch (IOException var1) {
      }

      return "default";
   }

   private static void save() {
      try {
         Files.createDirectories(CONFIG_FILE.getParent());
         Files.writeString(CONFIG_FILE, selectedCape);
      } catch (IOException var1) {
      }

   }
}
