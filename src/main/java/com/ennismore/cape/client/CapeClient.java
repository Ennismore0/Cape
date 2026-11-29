package com.ennismore.cape.client;

import com.ennismore.cape.client.gui.CapeScreen;
import com.mojang.blaze3d.platform.InputConstants.Type;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class CapeClient implements ClientModInitializer {
   private static final KeyMapping.Category CAPE_CATEGORY = Category.register(Identifier.fromNamespaceAndPath("cape", "main"));
   public static final KeyMapping OPEN_CAPE_MENU;
   private static final List<String> BUILT_IN_CAPES;

   public void onInitializeClient() {
      CapeSettings.load();
      CustomCapeManager.load();
      ClientTickEvents.END_CLIENT_TICK.register((ClientTickEvents.EndTick)(client) -> {
         while(OPEN_CAPE_MENU.consumeClick()) {
            if (client.player != null) {
               client.setScreen(new CapeScreen());
            }
         }

      });
      ClientCommandRegistrationCallback.EVENT.register((ClientCommandRegistrationCallback)(dispatcher, registryAccess) -> dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommands.literal("cape").executes((context) -> {
            ((FabricClientCommandSource)context.getSource()).getClient().setScreen(new CapeScreen());
            return 1;
         })).then(ClientCommands.argument("cape", StringArgumentType.word()).suggests((context, builder) -> {
            for(String id : BUILT_IN_CAPES) {
               builder.suggest(id);
            }

            for(CustomCapeManager.CustomCape cape : CustomCapeManager.getCapes()) {
               builder.suggest(cape.id());
            }

            return builder.buildFuture();
         }).executes((context) -> {
            String id = StringArgumentType.getString(context, "cape").toLowerCase(Locale.ROOT);
            if (!BUILT_IN_CAPES.contains(id) && !CustomCapeManager.isCustomCape(id)) {
               ((FabricClientCommandSource)context.getSource()).sendError(Component.literal("Unknown cape ID: " + id).withStyle((style) -> style.withBold(true)));
               return 0;
            } else {
               CapeSelection.setSelectedCape(id);
               ((FabricClientCommandSource)context.getSource()).sendFeedback(Component.literal("Cape equipped: " + id).withStyle((style) -> style.withBold(true)));
               return 1;
            }
         }))));
   }

   static {
      OPEN_CAPE_MENU = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.cape.open_menu", Type.KEYSYM, 89, CAPE_CATEGORY));
      BUILT_IN_CAPES = List.of("default", "none", "cape", "migrator", "cherry_blossom", "mojang_studios", "purple_heart", "15th_anniversary", "vanilla", "twisted", "hero", "copper", "aurora", "pan", "common", "followers", "menace", "home", "mojang_office", "yearn", "founders", "builder", "zombie_horse", "15th_year", "minecraft_experience", "moonlight_trail", "minecon_2016", "minecon_2015", "minecon_2013", "minecon_2012", "minecon_2011", "realms_mapmaker", "mojang", "translator", "mojira_moderator", "mojang_classic", "cobalt", "scrolls", "trtle", "translator_chinese", "test", "valentine", "blueprint", "oxeye", "birthday", "translator_japanese", "spade", "snowman", "millionth_customer", "db", "prismarine");
   }
}
