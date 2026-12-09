package com.footdablit2310.footorganicprocessing.bus_handler;

import java.util.concurrent.CompletableFuture;

import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import com.footdablit2310.footlib.easy_register.datagen.tags.FERBlockTagsProvider;
import com.footdablit2310.footlib.easy_register.datagen.tags.FERItemTagsProvider;
import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;

import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class GatherData {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {

        var gen = event.getGenerator();
        @SuppressWarnings("unused")
        var output = gen.getPackOutput();
        var lookup = event.getLookupProvider();
        var helper = event.getExistingFileHelper();

        FootEasyRegisterSystem reg = FootOrganicProcessing.FER;
        String modid = FootOrganicProcessing.MOD_ID;

        // -----------------------------------------
        // BLOCK TAGS
        // -----------------------------------------
        gen.addProvider(event.includeServer(), (DataProvider.Factory<FERBlockTagsProvider>) (PackOutput out) ->
            new FERBlockTagsProvider(out, lookup, modid, helper, reg)
        );

        // -----------------------------------------
        // ITEM TAGS (requires blockTags future)
        // -----------------------------------------
        CompletableFuture<TagsProvider.TagLookup<Block>> blockTagsFuture =
            CompletableFuture.supplyAsync(() -> null);

        gen.addProvider(event.includeServer(), (DataProvider.Factory<FERItemTagsProvider>) (PackOutput out) ->
            new FERItemTagsProvider(out, lookup, blockTagsFuture, modid, helper, reg)
        );
    }
}
