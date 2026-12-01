package com.suparabbitboy.moreofdemores;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = Moreofdemores.MODID)
public class Config {

    private static final ModConfigSpec.Builder BUILDER =
            new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_WORLDGEN =
            BUILDER
                    .comment("Whether MoreOfDemOres should generate its ores in the world.")
                    .define("enableWorldgen", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}