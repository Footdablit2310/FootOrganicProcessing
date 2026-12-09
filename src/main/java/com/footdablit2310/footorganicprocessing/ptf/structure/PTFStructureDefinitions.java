package com.footdablit2310.footorganicprocessing.ptf.structure;

import net.minecraft.core.BlockPos;

import com.footdablit2310.footorganicprocessing.registry.ModBlocks;

public final class PTFStructureDefinitions {

    public static final PTFStructureDefinition PTF = new PTFStructureDefinition();

    static {
        // TODO: Replace with your real multiblock layout.
        // This is only here so the validator compiles and runs.

        PTF.add(BlockPos.ZERO, ModBlocks.CASING_T1);
    }

    private PTFStructureDefinitions() {}
}
