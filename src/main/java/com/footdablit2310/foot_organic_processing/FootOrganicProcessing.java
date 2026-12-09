package com.footdablit2310.foot_organic_processing;

import net.neoforged.api.distmarker.Dist;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(FootOrganicProcessing.MODID)
public class FootOrganicProcessing {
    public static final String MODID = "foot_organic_processing";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FootOrganicProcessing(IEventBus modEventBus, Dist dist) {
    }
}
