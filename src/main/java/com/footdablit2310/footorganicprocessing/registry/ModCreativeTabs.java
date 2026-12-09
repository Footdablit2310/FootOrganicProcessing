package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModCreativeTabs {

    private static final FootEasyRegisterSystem FER = FootOrganicProcessing.FER;

    // ============================================================
    // MAIN CREATIVE TAB
    // ============================================================
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN =
        FER.creativeTab("Foot: Organic Processing")
            .title(Component.translatable("itemGroup." + FootOrganicProcessing.MOD_ID + ".main"))
            .icon(() -> new ItemStack(ModItems.PLASTIC)) // replace with your icon
            .register();

    private ModCreativeTabs() {}
}
