package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Items {

        public static final TagKey<Item> BIOMASS_T1 = tag("biomass_t1");
        public static final TagKey<Item> BIOMASS_T2 = tag("biomass_t2");
        public static final TagKey<Item> BIOMASS_T3 = tag("biomass_t3");
        public static final TagKey<Item> BIOMASS_T4 = tag("biomass_t4");

        public static final TagKey<Item> RESIN = tag("resin");
        public static final TagKey<Item> WAX = tag("wax");
        public static final TagKey<Item> STICKY_RESIDUE = tag("sticky_residue");
        public static final TagKey<Item> SPIRIT_GLUE = tag("spirit_glue");
        public static final TagKey<Item> ULTRA_STURDY_SHEET = tag("ultra_sturdy_sheet");

        private static TagKey<Item> tag(String name) {
            return TagKey.create(
                    Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath(FootOrganicProcessing.MOD_ID, name)
            );
        }
    }

    public static class Blocks {

        public static final TagKey<Block> ULTRA_STURDY = tag("ultra_sturdy");
        public static final TagKey<Block> PTF_CONTROLLER = tag("ptf_controller");
        public static final TagKey<Block> PTF_CASING = tag("ptf_casing");
        public static final TagKey<Block> CENTRIFUGE = tag("centrifuge");

        private static TagKey<Block> tag(String name) {
            return TagKey.create(
                    Registries.BLOCK,
                    ResourceLocation.fromNamespaceAndPath(FootOrganicProcessing.MOD_ID, name)
            );
        }
    }
}
