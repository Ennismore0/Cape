package com.ennismore.cape.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class CapeSettings {
   private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("cape").resolve("cape-settings.properties");
   private static View view;
   private static Filter filter;
   private static String defaultCape;

   private CapeSettings() {
   }

   public static void load() {
      if (!Files.exists(FILE, new LinkOption[0])) {
         save();
      } else {
         Properties properties = new Properties();

         try {
            InputStream input = Files.newInputStream(FILE);

            try {
               properties.load(input);
               view = (View)parseEnum(View.class, properties.getProperty("view"), CapeSettings.View.GRID);
               filter = (Filter)parseEnum(Filter.class, properties.getProperty("filter"), CapeSettings.Filter.ALL);
               defaultCape = properties.getProperty("defaultCape", "default");
               if (defaultCape == null || defaultCape.isBlank()) {
                  defaultCape = "default";
               }
            } catch (Throwable var5) {
               if (input != null) {
                  try {
                     input.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (input != null) {
               input.close();
            }
         } catch (IOException exception) {
            exception.printStackTrace();
         }

      }
   }

   public static void save() {
      Properties properties = new Properties();
      properties.setProperty("view", view.name());
      properties.setProperty("filter", filter.name());
      properties.setProperty("defaultCape", defaultCape);

      try {
         Files.createDirectories(FILE.getParent());
         OutputStream output = Files.newOutputStream(FILE);

         try {
            properties.store(output, "Cape Settings");
         } catch (Throwable var5) {
            if (output != null) {
               try {
                  output.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (output != null) {
            output.close();
         }
      } catch (IOException exception) {
         exception.printStackTrace();
      }

   }

   private static <T extends Enum<T>> T parseEnum(Class<T> type, String value, T fallback) {
      if (value == null) {
         return fallback;
      } else {
         try {
            return (T)Enum.valueOf(type, value);
         } catch (IllegalArgumentException var4) {
            return fallback;
         }
      }
   }

   public static View getView() {
      return view;
   }

   public static void setView(View newView) {
      view = newView;
      save();
   }

   public static Filter getFilter() {
      return filter;
   }

   public static void setFilter(Filter newFilter) {
      filter = newFilter;
      save();
   }

   public static String getDefaultCape() {
      return defaultCape;
   }

   public static void setDefaultCape(String capeId) {
      if (capeId != null && !capeId.isBlank()) {
         defaultCape = capeId;
         save();
      }
   }

   static {
      view = CapeSettings.View.GRID;
      filter = CapeSettings.Filter.ALL;
      defaultCape = "default";
   }

   public static enum View {
      GRID,
      LIST;

      // $FF: synthetic method
      private static View[] $values() {
         return new View[]{GRID, LIST};
      }
   }

   public static enum Filter {
      ALL,
      UNOBTAINABLE,
      LIMITED_TIME,
      CUSTOM;

      // $FF: synthetic method
      private static Filter[] $values() {
         return new Filter[]{ALL, UNOBTAINABLE, LIMITED_TIME, CUSTOM};
      }
   }
}
