package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footorganicprocessing.content.blocks.ptf.PTFControllerBlock;
import com.footdablit2310.footorganicprocessing.content.blocks.squeezer.SqueezerBlock;
import com.footdablit2310.footorganicprocessing.content.blocks.ultra_sturdy_block.UltraSturdyBlock;
import com.footdablit2310.footorganicprocessing.content.blocks.ptf.PTFCasingBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.tags.BlockTags;

public final class ModBlocks {

    public static DeferredHolder<Block, UltraSturdyBlock> ULTRA_STURDY_BLOCK;
    public static DeferredHolder<Block, PTFControllerBlock> PTF_CONTROLLER;
    public static DeferredHolder<Block, SqueezerBlock> SQUEEZER;
    public static DeferredHolder<Block, PTFCasingBlock> CASING_T1;
    public static DeferredHolder<Block, PTFCasingBlock> CASING_T2;
    public static DeferredHolder<Block, PTFCasingBlock> CASING_T3;

    public static void register() {

        ULTRA_STURDY_BLOCK = FootOrganicProcessing.FER
            .block("ultra_sturdy_block", () ->
                new UltraSturdyBlock(Block.Properties.of()
                    .destroyTime(28000f)
                    .explosionResistance(3600000f)
                    .mapColor(MapColor.METAL)
                )
            )
            .blockTag(BlockTags.MINEABLE_WITH_PICKAXE)
            .blockTag(BlockTags.NEEDS_DIAMOND_TOOL)
            .simpleItem()
            .datagen()
            .register();

        PTF_CONTROLLER = FootOrganicProcessing.FER
            .block("ptf_controller", () ->
                new PTFControllerBlock(Block.Properties.of()
                    .destroyTime(5f)
                    .mapColor(MapColor.COLOR_RED)
                )
            )
            .simpleItem()
            .datagen()
            .register();

        SQUEEZER = FootOrganicProcessing.FER
            .block("squeezer", () ->
                new SqueezerBlock(Block.Properties.of()
                    .destroyTime(5f)
                    .mapColor(MapColor.METAL)
                )
            )
            .simpleItem()
            .datagen()
            .register();

        CASING_T1 = FootOrganicProcessing.FER
            .block("casing_t1", () ->
                new PTFCasingBlock(Block.Properties.of()
                    .destroyTime(3f)
                    .mapColor(MapColor.METAL),
                    1
                )
            )
            .simpleItem()
            .datagen()
            .register();

        CASING_T2 = FootOrganicProcessing.FER
            .block("casing_t2", () ->
                new PTFCasingBlock(Block.Properties.of()
                    .destroyTime(4f)
                    .mapColor(MapColor.METAL),
                    2
                )
            )
            .simpleItem()
            .datagen()
            .register();

        CASING_T3 = FootOrganicProcessing.FER
            .block("casing_t3", () ->
                new PTFCasingBlock(Block.Properties.of()
                    .destroyTime(5f)
                    .mapColor(MapColor.METAL),
                    3
                )
            )
            .simpleItem()
            .datagen()
            .register();
    }
}
