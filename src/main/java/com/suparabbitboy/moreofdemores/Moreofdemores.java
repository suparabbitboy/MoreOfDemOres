package com.suparabbitboy.moreofdemores;

import com.suparabbitboy.moreofdemores.registry.ModBlocks;
import com.suparabbitboy.moreofdemores.registry.ModItems;
import com.suparabbitboy.moreofdemores.registry.ModCreativeTabs;
import com.suparabbitboy.moreofdemores.registry.ModResourcePacks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Moreofdemores.MODID)
public class Moreofdemores {

    public static final String MODID = "moreofdemores";

    public Moreofdemores(IEventBus modEventBus, ModContainer modContainer) {

        // Register our blocks and items with NeoForge
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        // Register built-in resource packs
        modEventBus.register(ModResourcePacks.class);
    }
}
