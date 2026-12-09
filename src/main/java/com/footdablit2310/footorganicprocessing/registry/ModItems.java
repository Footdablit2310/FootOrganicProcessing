package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footorganicprocessing.content.items.CoilItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModItems {

    // Basic materials
    public static DeferredHolder<Item, Item> BIOMASS;
    public static DeferredHolder<Item, Item> RESIN;
    public static DeferredHolder<Item, Item> WAX;
    public static DeferredHolder<Item, Item> BOWL_OF_MASH;

    // Plastics
    public static DeferredHolder<Item, Item> PLASTIC;

    // Residues / glue
    public static DeferredHolder<Item, Item> STICKY_RESIDUE;
    public static DeferredHolder<Item, Item> SPIRIT_GLUE;

    // Sheets
    public static DeferredHolder<Item, Item> ULTRA_STURDY_SHEET;

    // Coils
    public static DeferredHolder<Item, CoilItem> COIL_T1_H;
    public static DeferredHolder<Item, CoilItem> COIL_T2_SH;
    public static DeferredHolder<Item, CoilItem> COIL_T3_UH;
    public static DeferredHolder<Item, CoilItem> COIL_T3R_UHR;

    public static void register() {

        // Simple items (64 stack)
        BIOMASS = simple("biomass");
        RESIN = simple("resin");
        WAX = simple("wax");
        BOWL_OF_MASH = simple("bowl_of_mash");

        PLASTIC = simple("plastic");

        STICKY_RESIDUE = simple("sticky_residue");
        SPIRIT_GLUE = simple("spirit_glue");

        ULTRA_STURDY_SHEET = simple("ultra_sturdy_sheet");

        // Coils
        COIL_T1_H = FootOrganicProcessing.FER
            .item("coil_t1_h", () ->
                new CoilItem(new Item.Properties().stacksTo(64),
                    1,      // tier
                    750,    // heat output
                    1500,   // heat resistance
                    0.0000015 // wear rate
                )
            )
            .register();

        COIL_T2_SH = FootOrganicProcessing.FER
            .item("coil_t2_sh", () ->
                new CoilItem(new Item.Properties().stacksTo(64),
                    2,
                    1500,
                    2250,
                    0.0000030
                )
            )
            .register();

        COIL_T3_UH = FootOrganicProcessing.FER
            .item("coil_t3_uh", () ->
                new CoilItem(new Item.Properties().stacksTo(64),
                    3,
                    3000,
                    3000,
                    0.0000060
                )
            )
            .register();

        COIL_T3R_UHR = FootOrganicProcessing.FER
            .item("coil_t3r_uhr", () ->
                new CoilItem(new Item.Properties().stacksTo(64),
                    4,
                    3000,
                    12000,
                    0.0000006
                )
            )
            .register();
    }

    private static DeferredHolder<Item, Item> simple(String id) {
        return FootOrganicProcessing.FER
            .item(id, () -> new Item(new Item.Properties().stacksTo(64)))
            .creativeTab()
            .datagen()
            .register();
    }
}
