package com.footdablit2310.footorganicprocessing.ptf.structure;

import net.minecraft.core.BlockPos;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.world.level.block.Block;

public class PTFStructureDefinition {

    private final Map<BlockPos, Supplier<? extends Block>> layout = new HashMap<>();

    public void add(BlockPos pos, Supplier<? extends Block> block) {
        layout.put(pos, block);
    }

    public Map<BlockPos, Supplier<? extends Block>> getLayout() {
        return layout;
    }
}
