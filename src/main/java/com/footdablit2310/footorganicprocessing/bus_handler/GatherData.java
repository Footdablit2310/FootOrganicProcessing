package com.footdablit2310.footorganicprocessing.bus_handler;

import java.util.concurrent.CompletableFuture;

import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import com.footdablit2310.footlib.easy_register.datagen.models.FERItemModelProvider;
import com.footdablit2310.footlib.easy_register.datagen.recipes.FERRecipeProvider;
import com.footdablit2310.footlib.easy_register.datagen.tags.FERBlockTagsProvider;
import com.footdablit2310.footlib.easy_register.datagen.tags.FERItemTagsProvider;
import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class GatherData {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        var gen = event.getGenerator();
        var output = gen.getPackOutput();
        var lookup = event.getLookupProvider();
        var helper = event.getExistingFileHelper();

        FootEasyRegisterSystem reg = FootOrganicProcessing.FER;
        String modid = FootOrganicProcessing.MOD_ID;

        // BLOCK TAGS
        gen.addProvider(event.includeServer(), (PackOutput out) ->
            new FERBlockTagsProvider(out, lookup, modid, helper, reg)
        );

        // ITEM TAGS
        gen.addProvider(event.includeServer(), (PackOutput out) ->
            new FERItemTagsProvider(out, lookup, modid, helper, reg)
        );
    }

}
