package com.footdablit2310.footorganicprocessing.content.blocks.squeezer;

import com.footdablit2310.footorganicprocessing.registry.ModMenus;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

public class SqueezerMenu extends AbstractContainerMenu {

    private final SqueezerBlockEntity blockEntity;

    /**
     * Client constructor — receives block pos from FriendlyByteBuf.
     */
    public SqueezerMenu(int id, Inventory inv, FriendlyByteBuf buf) {
        this(id, inv, (SqueezerBlockEntity)
            inv.player.level().getBlockEntity(buf.readBlockPos())
        );
    }

    /**
     * Server constructor — receives the actual block entity.
     */
    public SqueezerMenu(int id, Inventory inv, SqueezerBlockEntity be) {
        super(ModMenus.SQUEEZER_MENU, id);
        this.blockEntity = be;
    }

    @Override
    public boolean stillValid(Player player) {
        return true; // You can add distance checks later
    }

    public SqueezerBlockEntity getBlockEntity() {
        return blockEntity;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY; // Implement shift-click logic later
    }
}
