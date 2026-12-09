package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footorganicprocessing.content.blocks.ptf.PTFControllerBlockEntity;
import com.footdablit2310.footorganicprocessing.content.blocks.ptf.PTFCasingBlockEntity;
import com.footdablit2310.footorganicprocessing.content.blocks.squeezer.SqueezerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModBlockEntities {

    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<PTFControllerBlockEntity>> PTF_CONTROLLER;
    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<SqueezerBlockEntity>> SQUEEZER;
    public static DeferredHolder<BlockEntityType<?>, BlockEntityType<PTFCasingBlockEntity>> PTF_CASING;

    public static void register() {

        PTF_CONTROLLER = FootOrganicProcessing.FER
            .blockEntity("ptf_controller", PTFControllerBlockEntity::new)
            .validBlock(ModBlocks.PTF_CONTROLLER::get)
            .register();

        SQUEEZER = FootOrganicProcessing.FER
            .blockEntity("squeezer", SqueezerBlockEntity::new)
            .validBlock(ModBlocks.SQUEEZER::get)
            .register();

        PTF_CASING = FootOrganicProcessing.FER
            .blockEntity("ptf_casing", PTFCasingBlockEntity::new)
            .validBlock(ModBlocks.CASING_T1::get)
            .validBlock(ModBlocks.CASING_T2::get)
            .validBlock(ModBlocks.CASING_T3::get)
            .register();
    }
}
