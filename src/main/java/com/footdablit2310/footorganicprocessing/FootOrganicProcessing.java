package com.footdablit2310.footorganicprocessing;

import com.footdablit2310.footorganicprocessing.registry.*;
import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(FootOrganicProcessing.MOD_ID)
public class FootOrganicProcessing {

    public static final String MOD_ID = "footorganicprocessing";

    public static FootEasyRegisterSystem FER;

    public FootOrganicProcessing(IEventBus modEventBus) {
        // 1. Create new instance
        FER = new FootEasyRegisterSystem(MOD_ID, modEventBus, "Foot: Organic Processing");
        FER.creativeTab("Foot: Organic Processing");
        // 2. Register DeferredRegisters
        // 3. Force-load Registrate registries AFTER intrusive holders exist
        ModBlocks.register();
        ModBlockEntities.register();
        ModItems.register();
        ModRecipeTypes.register();
        // 4. Capabilities AFTER registry is complete
        modEventBus.addListener(ModCapabilities::registerCapabilities);
    }
}
