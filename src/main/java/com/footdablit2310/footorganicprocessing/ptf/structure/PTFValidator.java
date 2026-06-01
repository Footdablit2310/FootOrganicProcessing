package com.footdablit2310.footorganicprocessing.ptf.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.function.Supplier;

public final class PTFValidator {

    private PTFValidator() {}

    public static boolean validate(Level level, BlockPos origin, PTFStructureCache cache) {

        for (var dir : cache.getAllDirections()) {

            if (matches(level, origin, cache.get(dir))) return true;
            if (matches(level, origin, cache.getMirrorX(dir))) return true;
            if (matches(level, origin, cache.getMirrorZ(dir))) return true;
        }

        return false;
    }

    private static boolean matches(Level level,
                                   BlockPos origin,
                                   Map<BlockPos, Supplier<? extends Block>> layout) {

        for (var entry : layout.entrySet()) {

            BlockPos offset = entry.getKey();
            Supplier<? extends Block> supplier = entry.getValue();

            Block expected = supplier.get(); // SAFE: called at validation time, not class load
            BlockPos worldPos = origin.offset(offset);

            if (!level.getBlockState(worldPos).is(expected)) {
                return false;
            }
        }

        return true;
    }
}
