package com.syndicatemc.treadlightly.core.other;

import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;

public class TLUtils {
    public static Direction randomHorizontal(RandomSource random) {
        Direction direction;
        switch (random.nextInt(3)) {
            case 1 -> direction = Direction.SOUTH;
            case 2 -> direction = Direction.EAST;
            case 3 -> direction = Direction.WEST;
            default -> direction = Direction.NORTH;
        }
        return direction;
    }
}
