package com.footdablit2310.footorganicprocessing.ptf.structure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PTFStructureCache {

    private final Map<Direction, Map<BlockPos, Supplier<? extends Block>>> rotated =
            new EnumMap<>(Direction.class);

    private final Map<Direction, Map<BlockPos, Supplier<? extends Block>>> mirroredX =
            new EnumMap<>(Direction.class);

    private final Map<Direction, Map<BlockPos, Supplier<? extends Block>>> mirroredZ =
            new EnumMap<>(Direction.class);

    public PTFStructureCache(PTFStructureDefinition def) {

        for (Direction dir : new Direction[]{Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST}) {

            Map<BlockPos, Supplier<? extends Block>> baseRot = new HashMap<>();
            Map<BlockPos, Supplier<? extends Block>> baseMirrorX = new HashMap<>();
            Map<BlockPos, Supplier<? extends Block>> baseMirrorZ = new HashMap<>();

            for (var entry : def.getLayout().entrySet()) {

                BlockPos pos = entry.getKey();
                Supplier<? extends Block> block = entry.getValue(); 
                // BlockEntry<?> implements Supplier<? extends Block>

                // Rotate
                BlockPos r = PTFStructureTransform.rotate(pos, dir);
                baseRot.put(r, block);

                // Mirror X
                BlockPos mx = PTFStructureTransform.mirrorX(r);
                baseMirrorX.put(mx, block);

                // Mirror Z
                BlockPos mz = PTFStructureTransform.mirrorZ(r);
                baseMirrorZ.put(mz, block);
            }

            rotated.put(dir, baseRot);
            mirroredX.put(dir, baseMirrorX);
            mirroredZ.put(dir, baseMirrorZ);
        }
    }

    public Map<BlockPos, Supplier<? extends Block>> get(Direction dir) {
        return rotated.get(dir);
    }

    public Map<BlockPos, Supplier<? extends Block>> getMirrorX(Direction dir) {
        return mirroredX.get(dir);
    }

    public Map<BlockPos, Supplier<? extends Block>> getMirrorZ(Direction dir) {
        return mirroredZ.get(dir);
    }

    public Iterable<Direction> getAllDirections() {
        return rotated.keySet();
    }
}
