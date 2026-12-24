package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.mcreator.butchery.block.FishCarcassBlock.Squid.STAGE;
import static net.minecraft.world.level.block.Block.box;

/** Shape coordinates from the corresponding Butchery 4.9 blocks. */
final class CompanionShapes {
    private CompanionShapes() {}

    static VoxelShape cat(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.125, 0, 2.125, 16.125, 4, 8.125);
            case NORTH -> box(-0.125, 0, 7.875, 15.875, 4, 13.875);
            case EAST -> box(2.125, 0, -0.125, 8.125, 4, 15.875);
            case WEST -> box(7.875, 0, 0.125, 13.875, 4, 16.125);
        };
    }

    static VoxelShape drainedCat(BlockState state) {
        if (state.getValue(CAT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(CAT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.125, 0, 2.125, 16.125, 4, 8.125);
            case NORTH -> box(-0.125, 0, 7.875, 15.875, 4, 13.875);
            case EAST -> box(2.125, 0, -0.125, 8.125, 4, 15.875);
            case WEST -> box(7.875, 0, 0.125, 13.875, 4, 16.125);
        };
    }

    static VoxelShape catHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 10), box(6.5, 0.02, 9, 9.5, 2.02, 11), box(6, 4, 5, 7, 5, 7), box(9, 4, 5, 10, 5, 7));
            case NORTH -> Shapes.or(box(5.5, 0, 6, 10.5, 4, 11), box(6.5, 0.02, 5, 9.5, 2.02, 7), box(9, 4, 9, 10, 5, 11), box(6, 4, 9, 7, 5, 11));
            case EAST -> Shapes.or(box(5, 0, 5.5, 10, 4, 10.5), box(9, 0.02, 6.5, 11, 2.02, 9.5), box(5, 4, 9, 7, 5, 10), box(5, 4, 6, 7, 5, 7));
            case WEST -> Shapes.or(box(6, 0, 5.5, 11, 4, 10.5), box(5, 0.02, 6.5, 7, 2.02, 9.5), box(9, 4, 6, 11, 5, 7), box(9, 4, 9, 11, 5, 10));
        };
    }

    static VoxelShape catMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape catSkeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.125, 0, 2.125, 16.125, 4, 8.125);
            case NORTH -> box(-0.125, 0, 7.875, 15.875, 4, 13.875);
            case EAST -> box(2.125, 0, -0.125, 8.125, 4, 15.875);
            case WEST -> box(7.875, 0, 0.125, 13.875, 4, 16.125);
        };
    }

    static VoxelShape skinnedCat(BlockState state) {
        if (state.getValue(SKINNED_CAT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(SKINNED_CAT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(SKINNED_CAT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.125, 0, 2.125, 16.125, 4, 8.125);
            case NORTH -> box(-0.125, 0, 7.875, 15.875, 4, 13.875);
            case EAST -> box(2.125, 0, -0.125, 8.125, 4, 15.875);
            case WEST -> box(7.875, 0, 0.125, 13.875, 4, 16.125);
        };
    }

    static VoxelShape squid(BlockState state) {
        if (state.getValue(STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        if (state.getValue(STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        if (state.getValue(STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 6, 11, 6, 14);
            case NORTH -> box(5, 0, 2, 11, 6, 10);
            case EAST -> box(6, 0, 5, 14, 6, 11);
            case WEST -> box(2, 0, 5, 10, 6, 11);
        };
    }

    static VoxelShape glowSquid(BlockState state) {
        if (state.getValue(STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        if (state.getValue(STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        if (state.getValue(STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2, 3.1, 3.3, 14, 19.1, 15.3);
                case NORTH -> box(2, 3.1, 0.7, 14, 19.1, 12.7);
                case EAST -> box(3.3, 3.1, 2, 15.3, 19.1, 14);
                case WEST -> box(0.7, 3.1, 2, 12.7, 19.1, 14);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 6, 11, 6, 14);
            case NORTH -> box(5, 0, 2, 11, 6, 10);
            case EAST -> box(6, 0, 5, 14, 6, 11);
            case WEST -> box(2, 0, 5, 10, 6, 11);
        };
    }

    static VoxelShape squidHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(2, 0.1, 1.9, 14, 16.1, 13.9);
            case NORTH -> box(2, 0.1, 2.1, 14, 16.1, 14.1);
            case EAST -> box(1.9, 0.1, 2, 13.9, 16.1, 14);
            case WEST -> box(2.1, 0.1, 2, 14.1, 16.1, 14);
        };
    }

    static VoxelShape glowSquidHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(2, 0.1, 1.9, 14, 16.1, 13.9);
            case NORTH -> box(2, 0.1, 2.1, 14, 16.1, 14.1);
            case EAST -> box(1.9, 0.1, 2, 13.9, 16.1, 14);
            case WEST -> box(2.1, 0.1, 2, 14.1, 16.1, 14);
        };
    }
}

