package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footorganicprocessing.content.blocks.squeezer.SqueezerMenu;

import net.minecraft.world.inventory.MenuType;

public class ModMenus {

    // Access the FER system from your main mod class
    private static final FootEasyRegisterSystem FER = FootOrganicProcessing.FER;

    public static final MenuType<SqueezerMenu> SQUEEZER_MENU =
        FER.<SqueezerMenu>menu("squeezer")
            .factory(SqueezerMenu::new)
            .register();
}
