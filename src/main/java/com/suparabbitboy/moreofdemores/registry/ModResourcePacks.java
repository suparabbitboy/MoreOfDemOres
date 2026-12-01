package com.suparabbitboy.moreofdemores.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;

public class ModResourcePacks {

    @SubscribeEvent
    public static void registerResourcePacks(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) {
            return;
        }

        event.addPackFinders(
                Identifier.fromNamespaceAndPath(
                        "moreofdemores",
                        "resourcepacks/standard-nether-gold"
                ),
                PackType.CLIENT_RESOURCES,
                Component.literal("Standard Nether Gold"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP
        );
    }
}
