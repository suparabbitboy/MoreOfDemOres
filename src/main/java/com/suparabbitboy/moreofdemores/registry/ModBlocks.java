package com.suparabbitboy.moreofdemores.registry;

import com.suparabbitboy.moreofdemores.Moreofdemores;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.RedStoneOreBlock;


public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Moreofdemores.MODID);

    // Tuff
    public static final DeferredBlock<Block> TUFF_IRON_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_iron_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_DIAMOND_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_diamond_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_EMERALD_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_emerald_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_LAPIS_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_lapis_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_QUARTZ_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_quartz_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<CustomRedstoneOreBlock> TUFF_REDSTONE_ORE =
            BLOCKS.registerBlock(
                    "tuff_redstone_ore",
                    CustomRedstoneOreBlock::new,
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
                            .lightLevel(state -> state.getValue(RedStoneOreBlock.LIT) ? 9 : 0)
            );

    public static final DeferredBlock<Block> TUFF_COAL_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_coal_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_GOLD_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_gold_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    public static final DeferredBlock<Block> TUFF_COPPER_ORE =
            BLOCKS.registerSimpleBlock(
                    "tuff_copper_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.TUFF)
            );

    // Deepslate
    public static final DeferredBlock<Block> DEEPSLATE_QUARTZ_ORE =
            BLOCKS.registerSimpleBlock(
                    "deepslate_quartz_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.DEEPSLATE)
            );

    // Stone
    public static final DeferredBlock<Block> QUARTZ_ORE =
            BLOCKS.registerSimpleBlock(
                    "quartz_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    // Andesite
    public static final DeferredBlock<Block> ANDESITE_COAL_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_coal_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_COPPER_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_copper_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_IRON_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_iron_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_GOLD_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_gold_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<CustomRedstoneOreBlock> ANDESITE_REDSTONE_ORE =
            BLOCKS.registerBlock(
                    "andesite_redstone_ore",
                    CustomRedstoneOreBlock::new,
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
                            .lightLevel(state -> state.getValue(RedStoneOreBlock.LIT) ? 9 : 0)
            );

    public static final DeferredBlock<Block> ANDESITE_EMERALD_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_emerald_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_LAPIS_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_lapis_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_DIAMOND_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_diamond_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> ANDESITE_QUARTZ_ORE =
            BLOCKS.registerSimpleBlock(
                    "andesite_quartz_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
            );

    public static final DeferredBlock<Block> NETHER_COAL_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_coal_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> NETHER_COPPER_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_copper_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_COAL_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_coal_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_COPPER_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_copper_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_IRON_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_iron_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_GOLD_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_gold_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_DIAMOND_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_diamond_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_EMERALD_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_emerald_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_LAPIS_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_lapis_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> GRANITE_QUARTZ_ORE =
            BLOCKS.registerSimpleBlock(
                    "granite_quartz_ore",
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<CustomRedstoneOreBlock> GRANITE_REDSTONE_ORE =
            BLOCKS.registerBlock(
                    "granite_redstone_ore",
                    CustomRedstoneOreBlock::new,
                    properties -> properties
                            .destroyTime(1.5F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.STONE)
                            .lightLevel(state -> state.getValue(RedStoneOreBlock.LIT) ? 9 : 0)
            );

    // Nether
    public static final DeferredBlock<Block> NETHER_IRON_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_iron_ore",
                    properties -> properties
                            .destroyTime(0.4F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<CustomRedstoneOreBlock> NETHER_REDSTONE_ORE =
            BLOCKS.registerBlock(
                    "nether_redstone_ore",
                    CustomRedstoneOreBlock::new,
                    properties -> properties
                            .destroyTime(0.4F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
                            .lightLevel(state -> state.getValue(RedStoneOreBlock.LIT) ? 9 : 0)
            );

    public static final DeferredBlock<Block> NETHER_EMERALD_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_emerald_ore",
                    properties -> properties
                            .destroyTime(0.4F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> NETHER_LAPIS_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_lapis_ore",
                    properties -> properties
                            .destroyTime(0.4F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );

    public static final DeferredBlock<Block> NETHER_DIAMOND_ORE =
            BLOCKS.registerSimpleBlock(
                    "nether_diamond_ore",
                    properties -> properties
                            .destroyTime(0.4F)
                            .explosionResistance(6.0F)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.NETHERRACK)
            );
}