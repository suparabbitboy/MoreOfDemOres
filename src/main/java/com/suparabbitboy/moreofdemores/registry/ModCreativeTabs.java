package com.suparabbitboy.moreofdemores.registry;

import com.suparabbitboy.moreofdemores.Moreofdemores;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Moreofdemores.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ORES =
            CREATIVE_MODE_TABS.register("ores", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.moreofdemores.ores"))
                    .icon(() -> net.minecraft.world.item.Items.IRON_ORE.getDefaultInstance())
                    .displayItems((parameters, output) -> {

                        // Stone ores
                        output.accept(Items.COAL_ORE);
                        output.accept(Items.COPPER_ORE);
                        output.accept(Items.IRON_ORE);
                        output.accept(Items.GOLD_ORE);
                        output.accept(Items.REDSTONE_ORE);
                        output.accept(Items.LAPIS_ORE);
                        output.accept(Items.DIAMOND_ORE);
                        output.accept(Items.EMERALD_ORE);
                        output.accept(ModItems.QUARTZ_ORE);
                        // Deepslate Ores
                        output.accept(Items.DEEPSLATE_COAL_ORE);
                        output.accept(Items.DEEPSLATE_COPPER_ORE);
                        output.accept(Items.DEEPSLATE_IRON_ORE);
                        output.accept(Items.DEEPSLATE_GOLD_ORE);
                        output.accept(Items.DEEPSLATE_REDSTONE_ORE);
                        output.accept(Items.DEEPSLATE_LAPIS_ORE);
                        output.accept(Items.DEEPSLATE_DIAMOND_ORE);
                        output.accept(Items.DEEPSLATE_EMERALD_ORE);
                        output.accept(ModItems.DEEPSLATE_QUARTZ_ORE);
                        // Nether Ores
                        output.accept(ModItems.NETHER_COAL_ORE);
                        output.accept(ModItems.NETHER_COPPER_ORE);
                        //output.accept(ModItems.NETHER_IRON_ORE);
                        output.accept(Items.NETHER_GOLD_ORE);
                        //output.accept(ModItems.NETHER_REDSTONE_ORE);
                        //output.accept(ModItems.NETHER_LAPIS_ORE);
                        //output.accept(ModItems.NETHER_DIAMOND_ORE);
                        //output.accept(ModItems.NETHER_EMERALD_ORE);
                        output.accept(Items.NETHER_QUARTZ_ORE);
                        output.accept(Items.ANCIENT_DEBRIS);

                        // Tuff Ores
                        output.accept(ModItems.TUFF_COAL_ORE);
                        output.accept(ModItems.TUFF_COPPER_ORE);
                        output.accept(ModItems.TUFF_IRON_ORE);
                        output.accept(ModItems.TUFF_GOLD_ORE);
                        output.accept(ModItems.TUFF_REDSTONE_ORE);
                        output.accept(ModItems.TUFF_LAPIS_ORE);
                        output.accept(ModItems.TUFF_DIAMOND_ORE);
                        output.accept(ModItems.TUFF_EMERALD_ORE);
                        output.accept(ModItems.TUFF_QUARTZ_ORE);

                        // Andesite Ores
                        output.accept(ModItems.ANDESITE_COAL_ORE);
                        output.accept(ModItems.ANDESITE_COPPER_ORE);
                        output.accept(ModItems.ANDESITE_IRON_ORE);
                        output.accept(ModItems.ANDESITE_GOLD_ORE);
                        output.accept(ModItems.ANDESITE_REDSTONE_ORE);
                        output.accept(ModItems.ANDESITE_LAPIS_ORE);
                        output.accept(ModItems.ANDESITE_DIAMOND_ORE);
                        output.accept(ModItems.ANDESITE_EMERALD_ORE);
                        output.accept(ModItems.ANDESITE_QUARTZ_ORE);

                        // Granite Ores
                        output.accept(ModItems.GRANITE_COAL_ORE);
                        output.accept(ModItems.GRANITE_COPPER_ORE);
                        output.accept(ModItems.GRANITE_IRON_ORE);
                        output.accept(ModItems.GRANITE_GOLD_ORE);
                        output.accept(ModItems.GRANITE_REDSTONE_ORE);
                        output.accept(ModItems.GRANITE_LAPIS_ORE);
                        output.accept(ModItems.GRANITE_DIAMOND_ORE);
                        output.accept(ModItems.GRANITE_EMERALD_ORE);
                        output.accept(ModItems.GRANITE_QUARTZ_ORE);
                    })
                    .build());
}
