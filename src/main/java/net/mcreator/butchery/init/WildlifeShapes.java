package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.mcreator.butchery.block.AnimalSkeletonBlock;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.minecraft.world.level.block.Block.box;

/** Shape coordinates from the corresponding Butchery 4.9 blocks. */
final class WildlifeShapes {
    private WildlifeShapes() {}

    static VoxelShape goat_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(1.66066, 2.6, 4.16494, 16.48566, 12.4, 11.86494);
            case NORTH -> box(-0.48566, 2.6, 4.13506, 14.33934, 12.4, 11.83506);
            case EAST -> box(4.16494, 2.6, -0.48566, 11.86494, 12.4, 14.33934);
            case WEST -> box(4.13506, 2.6, 1.66066, 11.83506, 12.4, 16.48566);
        };
    }

    static VoxelShape drained_goat_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(1.66066, 2.6, 4.16494, 16.48566, 12.4, 11.86494);
            case NORTH -> box(-0.48566, 2.6, 4.13506, 14.33934, 12.4, 11.83506);
            case EAST -> box(4.16494, 2.6, -0.48566, 11.86494, 12.4, 14.33934);
            case WEST -> box(4.13506, 2.6, 1.66066, 11.83506, 12.4, 16.48566);
        };
    }

    static VoxelShape goat_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(8.02769, 2.73654, 6.4, 10.02769, 4.73654, 8.4), box(4.02531, -0.01346, 4.99067, 12.02531, 7.98654, 10.99067), box(3.02531, 5.98654, 7.99067, 4.02531, 8.98654, 8.99067),
                    box(12.02531, 5.98654, 7.99067, 13.02531, 8.98654, 8.99067));
            case NORTH -> Shapes.or(box(5.97231, 2.73654, 7.6, 7.97231, 4.73654, 9.6), box(3.97469, -0.01346, 5.00933, 11.97469, 7.98654, 11.00933), box(11.97469, 5.98654, 7.00933, 12.97469, 8.98654, 8.00933),
                    box(2.97469, 5.98654, 7.00933, 3.97469, 8.98654, 8.00933));
            case EAST -> Shapes.or(box(6.4, 2.73654, 5.97231, 8.4, 4.73654, 7.97231), box(4.99067, -0.01346, 3.97469, 10.99067, 7.98654, 11.97469), box(7.99067, 5.98654, 11.97469, 8.99067, 8.98654, 12.97469),
                    box(7.99067, 5.98654, 2.97469, 8.99067, 8.98654, 3.97469));
            case WEST -> Shapes.or(box(7.6, 2.73654, 8.02769, 9.6, 4.73654, 10.02769), box(5.00933, -0.01346, 4.02531, 11.00933, 7.98654, 12.02531), box(7.00933, 5.98654, 3.02531, 8.00933, 8.98654, 4.02531),
                    box(7.00933, 5.98654, 12.02531, 8.00933, 8.98654, 13.02531));
        };
    }

    static VoxelShape goat_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape camel_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape drained_camel_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape camel_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.5, 9, 9, 10.5, 14, 15), box(4.5, 0, 2, 11.5, 14, 9));
            case NORTH -> Shapes.or(box(5.5, 9, 1, 10.5, 14, 7), box(4.5, 0, 7, 11.5, 14, 14));
            case EAST -> Shapes.or(box(9, 9, 5.5, 15, 14, 10.5), box(2, 0, 4.5, 9, 14, 11.5));
            case WEST -> Shapes.or(box(1, 9, 5.5, 7, 14, 10.5), box(7, 0, 4.5, 14, 14, 11.5));
        };
    }

    static VoxelShape camel_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape donkey_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_donkey_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape donkey_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape donkey_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape mule_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_mule_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape mule_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape mule_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape red_mooshroom_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape drained_red_mooshroom_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape red_mooshroom_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(8.02769, 2.73654, 6.4, 10.02769, 4.73654, 8.4), box(4.02531, -0.01346, 4.99067, 12.02531, 7.98654, 10.99067), box(3.02531, 5.98654, 7.99067, 4.02531, 8.98654, 8.99067),
                    box(12.02531, 5.98654, 7.99067, 13.02531, 8.98654, 8.99067));
            case NORTH -> Shapes.or(box(5.97231, 2.73654, 7.6, 7.97231, 4.73654, 9.6), box(3.97469, -0.01346, 5.00933, 11.97469, 7.98654, 11.00933), box(11.97469, 5.98654, 7.00933, 12.97469, 8.98654, 8.00933),
                    box(2.97469, 5.98654, 7.00933, 3.97469, 8.98654, 8.00933));
            case EAST -> Shapes.or(box(6.4, 2.73654, 5.97231, 8.4, 4.73654, 7.97231), box(4.99067, -0.01346, 3.97469, 10.99067, 7.98654, 11.97469), box(7.99067, 5.98654, 11.97469, 8.99067, 8.98654, 12.97469),
                    box(7.99067, 5.98654, 2.97469, 8.99067, 8.98654, 3.97469));
            case WEST -> Shapes.or(box(7.6, 2.73654, 8.02769, 9.6, 4.73654, 10.02769), box(5.00933, -0.01346, 4.02531, 11.00933, 7.98654, 12.02531), box(7.00933, 5.98654, 3.02531, 8.00933, 8.98654, 4.02531),
                    box(7.00933, 5.98654, 12.02531, 8.00933, 8.98654, 13.02531));
        };
    }

    static VoxelShape red_mooshroom_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape brown_mooshroom_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape drained_brown_mooshroom_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape brown_mooshroom_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(8.02769, 2.73654, 6.4, 10.02769, 4.73654, 8.4), box(4.02531, -0.01346, 4.99067, 12.02531, 7.98654, 10.99067), box(3.02531, 5.98654, 7.99067, 4.02531, 8.98654, 8.99067),
                    box(12.02531, 5.98654, 7.99067, 13.02531, 8.98654, 8.99067));
            case NORTH -> Shapes.or(box(5.97231, 2.73654, 7.6, 7.97231, 4.73654, 9.6), box(3.97469, -0.01346, 5.00933, 11.97469, 7.98654, 11.00933), box(11.97469, 5.98654, 7.00933, 12.97469, 8.98654, 8.00933),
                    box(2.97469, 5.98654, 7.00933, 3.97469, 8.98654, 8.00933));
            case EAST -> Shapes.or(box(6.4, 2.73654, 5.97231, 8.4, 4.73654, 7.97231), box(4.99067, -0.01346, 3.97469, 10.99067, 7.98654, 11.97469), box(7.99067, 5.98654, 11.97469, 8.99067, 8.98654, 12.97469),
                    box(7.99067, 5.98654, 2.97469, 8.99067, 8.98654, 3.97469));
            case WEST -> Shapes.or(box(7.6, 2.73654, 8.02769, 9.6, 4.73654, 10.02769), box(5.00933, -0.01346, 4.02531, 11.00933, 7.98654, 12.02531), box(7.00933, 5.98654, 3.02531, 8.00933, 8.98654, 4.02531),
                    box(7.00933, 5.98654, 12.02531, 8.00933, 8.98654, 13.02531));
        };
    }

    static VoxelShape brown_mooshroom_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape creamy_llama_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 4, 2.25, 20.25, 14, 14.25);
            case NORTH -> box(-4.25, 4, 1.75, 13.75, 14, 13.75);
            case EAST -> box(2.25, 4, -4.25, 14.25, 14, 13.75);
            case WEST -> box(1.75, 4, 2.25, 13.75, 14, 20.25);
        };
    }

    static VoxelShape drained_creamy_llama_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape creamy_llama_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.96465, 4.26585, 5.44822, 9.96465, 8.26585, 14.44822), box(3.98465, 0.26585, 4.44822, 11.95965, 9.26585, 10.44822), box(8.96465, 9.26585, 6.44822, 11.96465, 12.26585, 8.44822),
                    box(3.96465, 9.26585, 6.44822, 6.96465, 12.26585, 8.44822));
            case NORTH -> Shapes.or(box(6.03535, 4.26585, 1.55178, 10.03535, 8.26585, 10.55178), box(4.04035, 0.26585, 5.55178, 12.01535, 9.26585, 11.55178), box(4.03535, 9.26585, 7.55178, 7.03535, 12.26585, 9.55178),
                    box(9.03535, 9.26585, 7.55178, 12.03535, 12.26585, 9.55178));
            case EAST -> Shapes.or(box(5.44822, 4.26585, 6.03535, 14.44822, 8.26585, 10.03535), box(4.44822, 0.26585, 4.04035, 10.44822, 9.26585, 12.01535), box(6.44822, 9.26585, 4.03535, 8.44822, 12.26585, 7.03535),
                    box(6.44822, 9.26585, 9.03535, 8.44822, 12.26585, 12.03535));
            case WEST -> Shapes.or(box(1.55178, 4.26585, 5.96465, 10.55178, 8.26585, 9.96465), box(5.55178, 0.26585, 3.98465, 11.55178, 9.26585, 11.95965), box(7.55178, 9.26585, 8.96465, 9.55178, 12.26585, 11.96465),
                    box(7.55178, 9.26585, 3.96465, 9.55178, 12.26585, 6.96465));
        };
    }

    static VoxelShape creamy_llama_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape white_llama_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 4, 2.25, 20.25, 14, 14.25);
            case NORTH -> box(-4.25, 4, 1.75, 13.75, 14, 13.75);
            case EAST -> box(2.25, 4, -4.25, 14.25, 14, 13.75);
            case WEST -> box(1.75, 4, 2.25, 13.75, 14, 20.25);
        };
    }

    static VoxelShape drained_white_llama_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape white_llama_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.96465, 4.26585, 5.44822, 9.96465, 8.26585, 14.44822), box(3.98465, 0.26585, 4.44822, 11.95965, 9.26585, 10.44822), box(8.96465, 9.26585, 6.44822, 11.96465, 12.26585, 8.44822),
                    box(3.96465, 9.26585, 6.44822, 6.96465, 12.26585, 8.44822));
            case NORTH -> Shapes.or(box(6.03535, 4.26585, 1.55178, 10.03535, 8.26585, 10.55178), box(4.04035, 0.26585, 5.55178, 12.01535, 9.26585, 11.55178), box(4.03535, 9.26585, 7.55178, 7.03535, 12.26585, 9.55178),
                    box(9.03535, 9.26585, 7.55178, 12.03535, 12.26585, 9.55178));
            case EAST -> Shapes.or(box(5.44822, 4.26585, 6.03535, 14.44822, 8.26585, 10.03535), box(4.44822, 0.26585, 4.04035, 10.44822, 9.26585, 12.01535), box(6.44822, 9.26585, 4.03535, 8.44822, 12.26585, 7.03535),
                    box(6.44822, 9.26585, 9.03535, 8.44822, 12.26585, 12.03535));
            case WEST -> Shapes.or(box(1.55178, 4.26585, 5.96465, 10.55178, 8.26585, 9.96465), box(5.55178, 0.26585, 3.98465, 11.55178, 9.26585, 11.95965), box(7.55178, 9.26585, 8.96465, 9.55178, 12.26585, 11.96465),
                    box(7.55178, 9.26585, 3.96465, 9.55178, 12.26585, 6.96465));
        };
    }

    static VoxelShape white_llama_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape brown_llama_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 4, 2.25, 20.25, 14, 14.25);
            case NORTH -> box(-4.25, 4, 1.75, 13.75, 14, 13.75);
            case EAST -> box(2.25, 4, -4.25, 14.25, 14, 13.75);
            case WEST -> box(1.75, 4, 2.25, 13.75, 14, 20.25);
        };
    }

    static VoxelShape drained_brown_llama_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape brown_llama_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.96465, 4.26585, 5.44822, 9.96465, 8.26585, 14.44822), box(3.98465, 0.26585, 4.44822, 11.95965, 9.26585, 10.44822), box(8.96465, 9.26585, 6.44822, 11.96465, 12.26585, 8.44822),
                    box(3.96465, 9.26585, 6.44822, 6.96465, 12.26585, 8.44822));
            case NORTH -> Shapes.or(box(6.03535, 4.26585, 1.55178, 10.03535, 8.26585, 10.55178), box(4.04035, 0.26585, 5.55178, 12.01535, 9.26585, 11.55178), box(4.03535, 9.26585, 7.55178, 7.03535, 12.26585, 9.55178),
                    box(9.03535, 9.26585, 7.55178, 12.03535, 12.26585, 9.55178));
            case EAST -> Shapes.or(box(5.44822, 4.26585, 6.03535, 14.44822, 8.26585, 10.03535), box(4.44822, 0.26585, 4.04035, 10.44822, 9.26585, 12.01535), box(6.44822, 9.26585, 4.03535, 8.44822, 12.26585, 7.03535),
                    box(6.44822, 9.26585, 9.03535, 8.44822, 12.26585, 12.03535));
            case WEST -> Shapes.or(box(1.55178, 4.26585, 5.96465, 10.55178, 8.26585, 9.96465), box(5.55178, 0.26585, 3.98465, 11.55178, 9.26585, 11.95965), box(7.55178, 9.26585, 8.96465, 9.55178, 12.26585, 11.96465),
                    box(7.55178, 9.26585, 3.96465, 9.55178, 12.26585, 6.96465));
        };
    }

    static VoxelShape brown_llama_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape gray_llama_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 4, 2.25, 20.25, 14, 14.25);
            case NORTH -> box(-4.25, 4, 1.75, 13.75, 14, 13.75);
            case EAST -> box(2.25, 4, -4.25, 14.25, 14, 13.75);
            case WEST -> box(1.75, 4, 2.25, 13.75, 14, 20.25);
        };
    }

    static VoxelShape drained_gray_llama_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape gray_llama_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.96465, 4.26585, 5.44822, 9.96465, 8.26585, 14.44822), box(3.98465, 0.26585, 4.44822, 11.95965, 9.26585, 10.44822), box(8.96465, 9.26585, 6.44822, 11.96465, 12.26585, 8.44822),
                    box(3.96465, 9.26585, 6.44822, 6.96465, 12.26585, 8.44822));
            case NORTH -> Shapes.or(box(6.03535, 4.26585, 1.55178, 10.03535, 8.26585, 10.55178), box(4.04035, 0.26585, 5.55178, 12.01535, 9.26585, 11.55178), box(4.03535, 9.26585, 7.55178, 7.03535, 12.26585, 9.55178),
                    box(9.03535, 9.26585, 7.55178, 12.03535, 12.26585, 9.55178));
            case EAST -> Shapes.or(box(5.44822, 4.26585, 6.03535, 14.44822, 8.26585, 10.03535), box(4.44822, 0.26585, 4.04035, 10.44822, 9.26585, 12.01535), box(6.44822, 9.26585, 4.03535, 8.44822, 12.26585, 7.03535),
                    box(6.44822, 9.26585, 9.03535, 8.44822, 12.26585, 12.03535));
            case WEST -> Shapes.or(box(1.55178, 4.26585, 5.96465, 10.55178, 8.26585, 9.96465), box(5.55178, 0.26585, 3.98465, 11.55178, 9.26585, 11.95965), box(7.55178, 9.26585, 8.96465, 9.55178, 12.26585, 11.96465),
                    box(7.55178, 9.26585, 3.96465, 9.55178, 12.26585, 6.96465));
        };
    }

    static VoxelShape gray_llama_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape goat_rug(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(-16, 0.05, -8, 32, 1.051, 24);
            case NORTH -> box(-16, 0.05, -8, 32, 1.051, 24);
            case EAST -> box(-8, 0.05, -16, 24, 1.051, 32);
            case WEST -> box(-8, 0.05, -16, 24, 1.051, 32);
        };
    }

    static VoxelShape regular_black_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_regular_black_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape black_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape black_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_brown_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_regular_brown_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape brown_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape brown_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_chestnut_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_regular_chestnut_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape chestnut_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape chestnut_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_creamy_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_regular_creamy_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape creamy_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape creamy_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_dark_brown_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_regular_dark_brown_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape dark_brown_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape dark_brown_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_gray_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_gray_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape gray_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape gray_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape regular_white_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_white_horse_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape white_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape white_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape fox_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.5, 2, 4, 14.5, 8, 10);
            case NORTH -> box(1.5, 2, 6, 12.5, 8, 12);
            case EAST -> box(4, 2, 1.5, 10, 8, 12.5);
            case WEST -> box(6, 2, 3.5, 12, 8, 14.5);
        };
    }

    static VoxelShape drained_fox_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.5, 2, 4, 14.5, 8, 10);
            case NORTH -> box(1.5, 2, 6, 12.5, 8, 12);
            case EAST -> box(4, 2, 1.5, 10, 8, 12.5);
            case WEST -> box(6, 2, 3.5, 12, 8, 14.5);
        };
    }

    static VoxelShape fox_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(3.75, 0, 4.05, 11.75, 6, 10.05), box(9.75254, 6.03477, 8, 11.75254, 8.03477, 9), box(3.75254, 6.03477, 8, 5.75254, 8.03477, 9), box(5.75, 0, 10.05, 9.75, 2, 13.05));
            case NORTH -> Shapes.or(box(4.25, 0, 5.95, 12.25, 6, 11.95), box(4.24746, 6.03477, 7, 6.24746, 8.03477, 8), box(10.24746, 6.03477, 7, 12.24746, 8.03477, 8), box(6.25, 0, 2.95, 10.25, 2, 5.95));
            case EAST -> Shapes.or(box(4.05, 0, 4.25, 10.05, 6, 12.25), box(8, 6.03477, 4.24746, 9, 8.03477, 6.24746), box(8, 6.03477, 10.24746, 9, 8.03477, 12.24746), box(10.05, 0, 6.25, 13.05, 2, 10.25));
            case WEST -> Shapes.or(box(5.95, 0, 3.75, 11.95, 6, 11.75), box(7, 6.03477, 9.75254, 8, 8.03477, 11.75254), box(7, 6.03477, 3.75254, 8, 8.03477, 5.75254), box(2.95, 0, 5.75, 5.95, 2, 9.75));
        };
    }

    static VoxelShape fox_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape snow_fox_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.5, 2, 4, 14.5, 8, 10);
            case NORTH -> box(1.5, 2, 6, 12.5, 8, 12);
            case EAST -> box(4, 2, 1.5, 10, 8, 12.5);
            case WEST -> box(6, 2, 3.5, 12, 8, 14.5);
        };
    }

    static VoxelShape drained_snowfox_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.5, 2, 4, 14.5, 8, 10);
            case NORTH -> box(1.5, 2, 6, 12.5, 8, 12);
            case EAST -> box(4, 2, 1.5, 10, 8, 12.5);
            case WEST -> box(6, 2, 3.5, 12, 8, 14.5);
        };
    }

    static VoxelShape snow_fox_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(3.75, 0, 4.05, 11.75, 6, 10.05), box(9.75254, 6.03477, 8, 11.75254, 8.03477, 9), box(3.75254, 6.03477, 8, 5.75254, 8.03477, 9), box(5.75, 0, 10.05, 9.75, 2, 13.05));
            case NORTH -> Shapes.or(box(4.25, 0, 5.95, 12.25, 6, 11.95), box(4.24746, 6.03477, 7, 6.24746, 8.03477, 8), box(10.24746, 6.03477, 7, 12.24746, 8.03477, 8), box(6.25, 0, 2.95, 10.25, 2, 5.95));
            case EAST -> Shapes.or(box(4.05, 0, 4.25, 10.05, 6, 12.25), box(8, 6.03477, 4.24746, 9, 8.03477, 6.24746), box(8, 6.03477, 10.24746, 9, 8.03477, 12.24746), box(10.05, 0, 6.25, 13.05, 2, 10.25));
            case WEST -> Shapes.or(box(5.95, 0, 3.75, 11.95, 6, 11.75), box(7, 6.03477, 9.75254, 8, 8.03477, 11.75254), box(7, 6.03477, 3.75254, 8, 8.03477, 5.75254), box(2.95, 0, 5.75, 5.95, 2, 9.75));
        };
    }

    static VoxelShape snowy_fox_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape taxidermy_table(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 16, 16);
            case NORTH -> box(0, 0, 0, 16, 16, 16);
            case EAST -> box(0, 0, 0, 16, 16, 16);
            case WEST -> box(0, 0, 0, 16, 16, 16);
        };
    }

    static VoxelShape empty_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape cow_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape pig_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.17723, -1.02911, 7.40745, 12.97723, 14.77089, 15.20745);
                case NORTH -> box(3.02277, -1.02911, 0.79255, 12.82277, 14.77089, 8.59255);
                case EAST -> box(7.40745, -1.02911, 3.02277, 15.20745, 14.77089, 12.82277);
                case WEST -> box(0.79255, -1.02911, 3.17723, 8.59255, 14.77089, 12.97723);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.0473, 0.10082, 3.19482, 15.8473, 9.90082, 10.99482);
            case NORTH -> box(0.1527, 0.10082, 5.00518, 15.9527, 9.90082, 12.80518);
            case EAST -> box(3.19482, 0.10082, 0.1527, 10.99482, 9.90082, 15.9527);
            case WEST -> box(5.00518, 0.10082, 0.0473, 12.80518, 9.90082, 15.8473);
        };
    }

    static VoxelShape sheep_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.17723, -1.02911, 7.40745, 12.97723, 14.77089, 15.20745);
                case NORTH -> box(3.02277, -1.02911, 0.79255, 12.82277, 14.77089, 8.59255);
                case EAST -> box(7.40745, -1.02911, 3.02277, 15.20745, 14.77089, 12.82277);
                case WEST -> box(0.79255, -1.02911, 3.17723, 8.59255, 14.77089, 12.97723);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.0473, 0.10082, 3.19482, 15.8473, 9.90082, 10.99482);
            case NORTH -> box(0.1527, 0.10082, 5.00518, 15.9527, 9.90082, 12.80518);
            case EAST -> box(3.19482, 0.10082, 0.1527, 10.99482, 9.90082, 15.9527);
            case WEST -> box(5.00518, 0.10082, 0.0473, 12.80518, 9.90082, 15.8473);
        };
    }

    static VoxelShape chicken_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5, 6.64605, 3.35395, 11, 14.64605, 9.35395);
                case NORTH -> box(5, 6.64605, 6.64605, 11, 14.64605, 12.64605);
                case EAST -> box(3.35395, 6.64605, 5, 9.35395, 14.64605, 11);
                case WEST -> box(6.64605, 6.64605, 5, 12.64605, 14.64605, 11);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 6, 11, 6, 14);
            case NORTH -> box(5, 0, 2, 11, 6, 10);
            case EAST -> box(6, 0, 5, 14, 6, 11);
            case WEST -> box(2, 0, 5, 10, 6, 11);
        };
    }

    static VoxelShape goat_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.175, -2.1175, 5.3681, 11.875, 12.7075, 15.1681);
                case NORTH -> box(4.125, -2.1175, 0.8319, 11.825, 12.7075, 10.6319);
                case EAST -> box(5.3681, -2.1175, 4.125, 15.1681, 12.7075, 11.825);
                case WEST -> box(0.8319, -2.1175, 4.175, 10.6319, 12.7075, 11.875);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(1.66066, 2.6, 4.16494, 16.48566, 12.4, 11.86494);
            case NORTH -> box(-0.48566, 2.6, 4.13506, 14.33934, 12.4, 11.83506);
            case EAST -> box(4.16494, 2.6, -0.48566, 11.86494, 12.4, 14.33934);
            case WEST -> box(4.13506, 2.6, 1.66066, 11.83506, 12.4, 16.48566);
        };
    }

    static VoxelShape camel_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2, -6, -1, 15, 3, 7), box(2, 3, 3, 15, 12, 11), box(2, 12, 5, 15, 17, 11));
                case NORTH -> Shapes.or(box(1, -6, 9, 14, 3, 17), box(1, 3, 5, 14, 12, 13), box(1, 12, 5, 14, 17, 11));
                case EAST -> Shapes.or(box(-1, -6, 1, 7, 3, 14), box(3, 3, 1, 11, 12, 14), box(5, 12, 1, 11, 17, 14));
                case WEST -> Shapes.or(box(9, -6, 2, 17, 3, 15), box(5, 3, 2, 13, 12, 15), box(5, 12, 2, 11, 17, 15));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape donkey_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape mule_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape mooshroom_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3, -8.79363, 4.59363, 13.9, 8.60637, 15.09363);
                case NORTH -> box(2.1, -8.79363, 0.90637, 13.7, 8.60637, 11.40637);
                case EAST -> box(4.59363, -8.79363, 2.1, 15.09363, 8.60637, 13.7);
                case WEST -> box(0.90637, -8.79363, 2.3, 11.40637, 8.60637, 13.9);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.04363, 0.2, 1.85637, 16.35637, 11.8, 12.35637);
            case NORTH -> box(-0.35637, 0.2, 3.64363, 17.04363, 11.8, 14.14363);
            case EAST -> box(1.85637, 0.2, -0.35637, 12.35637, 11.8, 17.04363);
            case WEST -> box(3.64363, 0.2, -1.04363, 14.14363, 11.8, 16.35637);
        };
    }

    static VoxelShape llama_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2.3675, -3.10669, -2.73919, 14.3675, 14.89331, 7.26081);
                case NORTH -> box(1.6325, -3.10669, 8.73919, 13.6325, 14.89331, 18.73919);
                case EAST -> box(-2.73919, -3.10669, 1.6325, 7.26081, 14.89331, 13.6325);
                case WEST -> box(8.73919, -3.10669, 2.3675, 18.73919, 14.89331, 14.3675);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 4, 2.25, 20.25, 14, 14.25);
            case NORTH -> box(-4.25, 4, 1.75, 13.75, 14, 13.75);
            case EAST -> box(2.25, 4, -4.25, 14.25, 14, 13.75);
            case WEST -> box(1.75, 4, 2.25, 13.75, 14, 20.25);
        };
    }

    static VoxelShape skeleton_horse_carcass(BlockState state) {
        if (state.getValue(AnimalSkeletonBlock.HORSE_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(AnimalSkeletonBlock.HORSE_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(AnimalSkeletonBlock.HORSE_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(AnimalSkeletonBlock.HORSE_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(AnimalSkeletonBlock.HORSE_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> box(-1.60866, -0.05, 4.00866, 20.49134, 10.05, 14.10866);
                case NORTH -> box(-4.49134, -0.05, 1.89134, 17.60866, 10.05, 11.99134);
                case EAST -> box(4.00866, -0.05, -4.49134, 14.10866, 10.05, 17.60866);
                case WEST -> box(1.89134, -0.05, -1.60866, 11.99134, 10.05, 20.49134);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.60866, 3.95, 4.00866, 20.49134, 14.05, 14.10866);
            case NORTH -> box(-4.49134, 3.95, 1.89134, 17.60866, 14.05, 11.99134);
            case EAST -> box(4.00866, 3.95, -4.49134, 14.10866, 14.05, 17.60866);
            case WEST -> box(1.89134, 3.95, -1.60866, 11.99134, 14.05, 20.49134);
        };
    }

    static VoxelShape fox_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.44955, 6.449, 0.89854, 11.44955, 17.449, 6.89854);
                case NORTH -> box(4.55045, 6.449, 9.10146, 10.55045, 17.449, 15.10146);
                case EAST -> box(0.89854, 6.449, 4.55045, 6.89854, 17.449, 10.55045);
                case WEST -> box(9.10146, 6.449, 5.44955, 15.10146, 17.449, 11.44955);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.5, 2, 4, 14.5, 8, 10);
            case NORTH -> box(1.5, 2, 6, 12.5, 8, 12);
            case EAST -> box(4, 2, 1.5, 10, 8, 12.5);
            case WEST -> box(6, 2, 3.5, 12, 8, 14.5);
        };
    }

    static VoxelShape dolphin_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 2, 13, 7, 10);
            case NORTH -> box(3, 0, 6, 16, 7, 14);
            case EAST -> box(2, 0, 3, 10, 7, 16);
            case WEST -> box(6, 0, 0, 14, 7, 13);
        };
    }

    static VoxelShape hoglin_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.70051, 5, 0.20051, 26.70051, 19, 16.20051);
            case NORTH -> box(-10.70051, 5, -0.20051, 15.29949, 19, 15.79949);
            case EAST -> box(0.20051, 5, -10.70051, 16.20051, 19, 15.29949);
            case WEST -> box(-0.20051, 5, 0.70051, 15.79949, 19, 26.70051);
        };
    }

    static VoxelShape ocelot_skeleton(BlockState state) {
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

    static VoxelShape panda_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-5.55475, 0.03068, 1.974, 20.44525, 19.03068, 14.974);
            case NORTH -> box(-4.44525, 0.03068, 1.026, 21.55475, 19.03068, 14.026);
            case EAST -> box(1.974, 0.03068, -4.44525, 14.974, 19.03068, 21.55475);
            case WEST -> box(1.026, 0.03068, -5.55475, 14.026, 19.03068, 20.44525);
        };
    }

    static VoxelShape polarbear_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.6, 0.3, 0.5, 14.6, 13.3, 10.5), box(2.6, 13.3, 3.5, 13.6, 21.3, 10.5));
            case NORTH -> Shapes.or(box(1.4, 0.3, 5.5, 14.4, 13.3, 15.5), box(2.4, 13.3, 5.5, 13.4, 21.3, 12.5));
            case EAST -> Shapes.or(box(0.5, 0.3, 1.4, 10.5, 13.3, 14.4), box(3.5, 13.3, 2.4, 10.5, 21.3, 13.4));
            case WEST -> Shapes.or(box(5.5, 0.3, 1.6, 15.5, 13.3, 14.6), box(5.5, 13.3, 2.6, 12.5, 21.3, 13.6));
        };
    }

    static VoxelShape wolf_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.2, 2.14749, 5.75251, 16.8, 7.74749, 11.35251);
            case NORTH -> box(-0.8, 2.14749, 4.64749, 13.8, 7.74749, 10.24749);
            case EAST -> box(5.75251, 2.14749, -0.8, 11.35251, 7.74749, 13.8);
            case WEST -> box(4.64749, 2.14749, 2.2, 10.24749, 7.74749, 16.8);
        };
    }

    static VoxelShape skeleton_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4.97763, -0.01827, 1.98366, 10.97763, 4.98173, 8.98366), box(5.97763, -0.01827, 8.98366, 9.97763, 4.98173, 13.98366));
            case NORTH -> Shapes.or(box(5.02237, -0.01827, 7.01634, 11.02237, 4.98173, 14.01634), box(6.02237, -0.01827, 2.01634, 10.02237, 4.98173, 7.01634));
            case EAST -> Shapes.or(box(1.98366, -0.01827, 5.02237, 8.98366, 4.98173, 11.02237), box(8.98366, -0.01827, 6.02237, 13.98366, 4.98173, 10.02237));
            case WEST -> Shapes.or(box(7.01634, -0.01827, 4.97763, 14.01634, 4.98173, 10.97763), box(2.01634, -0.01827, 5.97763, 7.01634, 4.98173, 9.97763));
        };
    }

    static VoxelShape skeleton_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape zombie_horse_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape drained_zombie_horse_carcass(BlockState state) {
        if (state.getValue(ZOMBIE_HORSE_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(ZOMBIE_HORSE_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(ZOMBIE_HORSE_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        if (state.getValue(ZOMBIE_HORSE_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(3, -2, 2, 11, 5, 8), box(3, 5, 5, 11, 11, 11), box(3, 11, 6, 11, 16, 14));
                case NORTH -> Shapes.or(box(5, -2, 8, 13, 5, 14), box(5, 5, 5, 13, 11, 11), box(5, 11, 2, 13, 16, 10));
                case EAST -> Shapes.or(box(2, -2, 5, 8, 5, 13), box(5, 5, 5, 11, 11, 13), box(6, 11, 5, 14, 16, 13));
                case WEST -> Shapes.or(box(8, -2, 3, 14, 5, 11), box(5, 5, 3, 11, 11, 11), box(2, 11, 3, 10, 16, 11));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-1.27335, 3.95, 2.72665, 20.82665, 14.05, 12.82665);
            case NORTH -> box(-4.82665, 3.95, 3.17335, 17.27335, 14.05, 13.27335);
            case EAST -> box(2.72665, 3.95, -4.82665, 12.82665, 14.05, 17.27335);
            case WEST -> box(3.17335, 3.95, -1.27335, 13.27335, 14.05, 20.82665);
        };
    }

    static VoxelShape zombie_horse_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5, -0.00768, 2.00288, 11, 4.99232, 9.00288), box(6, -0.00768, 9.00288, 10, 4.99232, 14.00288), box(5.45, 4.99232, 2.01288, 7.45, 7.99232, 3.01288), box(8.55, 4.99232, 2.01288, 10.55, 7.99232, 3.01288));
            case NORTH -> Shapes.or(box(5, -0.00768, 6.99712, 11, 4.99232, 13.99712), box(6, -0.00768, 1.99712, 10, 4.99232, 6.99712), box(8.55, 4.99232, 12.98712, 10.55, 7.99232, 13.98712), box(5.45, 4.99232, 12.98712, 7.45, 7.99232, 13.98712));
            case EAST -> Shapes.or(box(2.00288, -0.00768, 5, 9.00288, 4.99232, 11), box(9.00288, -0.00768, 6, 14.00288, 4.99232, 10), box(2.01288, 4.99232, 8.55, 3.01288, 7.99232, 10.55), box(2.01288, 4.99232, 5.45, 3.01288, 7.99232, 7.45));
            case WEST -> Shapes.or(box(6.99712, -0.00768, 5, 13.99712, 4.99232, 11), box(1.99712, -0.00768, 6, 6.99712, 4.99232, 10), box(12.98712, 4.99232, 5.45, 13.98712, 7.99232, 7.45), box(12.98712, 4.99232, 8.55, 13.98712, 7.99232, 10.55));
        };
    }

    static VoxelShape zombie_horse_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape bat_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(7.25, 11.45594, 7.36906, 8.75, 12.95594, 8.86906), box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906));
                case NORTH -> Shapes.or(box(7.25, 11.45594, 7.13094, 8.75, 12.95594, 8.63094), box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094));
                case EAST -> Shapes.or(box(7.36906, 11.45594, 7.25, 8.86906, 12.95594, 8.75), box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75));
                case WEST -> Shapes.or(box(7.13094, 11.45594, 7.25, 8.63094, 12.95594, 8.75), box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(7.25, -0.04994, 6.37494, 8.75, 1.45006, 9.37494);
            case NORTH -> box(7.25, -0.04994, 6.62506, 8.75, 1.45006, 9.62506);
            case EAST -> box(6.37494, -0.04994, 7.25, 9.37494, 1.45006, 8.75);
            case WEST -> box(6.62506, -0.04994, 7.25, 9.62506, 1.45006, 8.75);
        };
    }

    static VoxelShape drained_bat_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(7.25, 11.45594, 7.36906, 8.75, 12.95594, 8.86906), box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906));
                case NORTH -> Shapes.or(box(7.25, 11.45594, 7.13094, 8.75, 12.95594, 8.63094), box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094));
                case EAST -> Shapes.or(box(7.36906, 11.45594, 7.25, 8.86906, 12.95594, 8.75), box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75));
                case WEST -> Shapes.or(box(7.13094, 11.45594, 7.25, 8.63094, 12.95594, 8.75), box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906);
                case NORTH -> box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094);
                case EAST -> box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75);
                case WEST -> box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906);
                case NORTH -> box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094);
                case EAST -> box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75);
                case WEST -> box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906);
                case NORTH -> box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094);
                case EAST -> box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75);
                case WEST -> box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906);
                case NORTH -> box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094);
                case EAST -> box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75);
                case WEST -> box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(7.25, -0.04994, 6.37494, 8.75, 1.45006, 9.37494);
            case NORTH -> box(7.25, -0.04994, 6.62506, 8.75, 1.45006, 9.62506);
            case EAST -> box(6.37494, -0.04994, 7.25, 9.37494, 1.45006, 8.75);
            case WEST -> box(6.62506, -0.04994, 7.25, 9.62506, 1.45006, 8.75);
        };
    }

    static VoxelShape bat_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(7.25, -0.01244, 7.18744, 8.75, 1.48756, 8.68744), box(7, 1.23756, 8.18744, 7.75, 2.23756, 8.43744), box(8.25, 1.23756, 8.18744, 9, 2.23756, 8.43744));
            case NORTH -> Shapes.or(box(7.25, -0.01244, 7.31256, 8.75, 1.48756, 8.81256), box(8.25, 1.23756, 7.56256, 9, 2.23756, 7.81256), box(7, 1.23756, 7.56256, 7.75, 2.23756, 7.81256));
            case EAST -> Shapes.or(box(7.18744, -0.01244, 7.25, 8.68744, 1.48756, 8.75), box(8.18744, 1.23756, 8.25, 8.43744, 2.23756, 9), box(8.18744, 1.23756, 7, 8.43744, 2.23756, 7.75));
            case WEST -> Shapes.or(box(7.31256, -0.01244, 7.25, 8.81256, 1.48756, 8.75), box(7.56256, 1.23756, 7, 7.81256, 2.23756, 7.75), box(7.56256, 1.23756, 8.25, 7.81256, 2.23756, 9));
        };
    }

    static VoxelShape bat_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 5, 11, 7, 10.3);
            case NORTH -> box(5, 0, 5.7, 11, 7, 11);
            case EAST -> box(5, 0, 5, 10.3, 7, 11);
            case WEST -> box(5.7, 0, 5, 11, 7, 11);
        };
    }

    static VoxelShape bat_skeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(7.25, 11.45594, 7.36906, 8.75, 12.95594, 8.86906), box(7.25, 12.95594, 7.36906, 8.75, 15.95594, 8.86906));
                case NORTH -> Shapes.or(box(7.25, 11.45594, 7.13094, 8.75, 12.95594, 8.63094), box(7.25, 12.95594, 7.13094, 8.75, 15.95594, 8.63094));
                case EAST -> Shapes.or(box(7.36906, 11.45594, 7.25, 8.86906, 12.95594, 8.75), box(7.36906, 12.95594, 7.25, 8.86906, 15.95594, 8.75));
                case WEST -> Shapes.or(box(7.13094, 11.45594, 7.25, 8.63094, 12.95594, 8.75), box(7.13094, 12.95594, 7.25, 8.63094, 15.95594, 8.75));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(7.25, -0.04994, 6.37494, 8.75, 1.45006, 9.37494);
            case NORTH -> box(7.25, -0.04994, 6.62506, 8.75, 1.45006, 9.62506);
            case EAST -> box(6.37494, -0.04994, 7.25, 9.37494, 1.45006, 8.75);
            case WEST -> box(6.62506, -0.04994, 7.25, 9.62506, 1.45006, 8.75);
        };
    }

    static VoxelShape small_empty_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 5, 11, 7, 10.3);
            case NORTH -> box(5, 0, 5.7, 11, 7, 11);
            case EAST -> box(5, 0, 5, 10.3, 7, 11);
            case WEST -> box(5.7, 0, 5, 11, 7, 11);
        };
    }

    static VoxelShape dolphin_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 2, 13, 7, 10);
            case NORTH -> box(3, 0, 6, 16, 7, 14);
            case EAST -> box(2, 0, 3, 10, 7, 16);
            case WEST -> box(6, 0, 0, 14, 7, 13);
        };
    }

    static VoxelShape drained_dolphin_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4, -1.8, 5, 12, 11.2, 12), box(6, 8, 5, 10, 19, 10));
                case NORTH -> Shapes.or(box(4, -1.8, 4, 12, 11.2, 11), box(6, 8, 6, 10, 19, 11));
                case EAST -> Shapes.or(box(5, -1.8, 4, 12, 11.2, 12), box(5, 8, 6, 10, 19, 10));
                case WEST -> Shapes.or(box(4, -1.8, 4, 11, 11.2, 12), box(6, 8, 6, 11, 19, 10));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 2, 13, 7, 10);
            case NORTH -> box(3, 0, 6, 16, 7, 14);
            case EAST -> box(2, 0, 3, 10, 7, 16);
            case WEST -> box(6, 0, 0, 14, 7, 13);
        };
    }

    static VoxelShape dolphin_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(3.98865, 0.001, 3.03746, 11.98865, 7.001, 9.03746), box(6.98865, 2.001, 2.03746, 8.98865, 4.001, 3.03746), box(6.98865, 0.001, 9.03746, 8.98865, 2.001, 13.03746));
            case NORTH -> Shapes.or(box(4.01135, 0.001, 6.96254, 12.01135, 7.001, 12.96254), box(7.01135, 2.001, 12.96254, 9.01135, 4.001, 13.96254), box(7.01135, 0.001, 2.96254, 9.01135, 2.001, 6.96254));
            case EAST -> Shapes.or(box(3.03746, 0.001, 4.01135, 9.03746, 7.001, 12.01135), box(2.03746, 2.001, 7.01135, 3.03746, 4.001, 9.01135), box(9.03746, 0.001, 7.01135, 13.03746, 2.001, 9.01135));
            case WEST -> Shapes.or(box(6.96254, 0.001, 3.98865, 12.96254, 7.001, 11.98865), box(12.96254, 2.001, 6.98865, 13.96254, 4.001, 8.98865), box(2.96254, 0.001, 6.98865, 6.96254, 2.001, 8.98865));
        };
    }

    static VoxelShape dolphin_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape hoglin_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.70051, 5, 0.20051, 26.70051, 19, 16.20051);
            case NORTH -> box(-10.70051, 5, -0.20051, 15.29949, 19, 15.79949);
            case EAST -> box(0.20051, 5, -10.70051, 16.20051, 19, 15.29949);
            case WEST -> box(-0.20051, 5, 0.70051, 15.79949, 19, 26.70051);
        };
    }

    static VoxelShape drained_hoglin_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.70051, 5, 0.20051, 26.70051, 19, 16.20051);
            case NORTH -> box(-10.70051, 5, -0.20051, 15.29949, 19, 15.79949);
            case EAST -> box(0.20051, 5, -10.70051, 16.20051, 19, 15.29949);
            case WEST -> box(-0.20051, 5, 0.70051, 15.79949, 19, 26.70051);
        };
    }

    static VoxelShape hoglin_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.00687, 0.02963, -1.66911, 15.00687, 6.02963, 17.33089), box(0.00687, 0.62763, 9.46692, 2.00687, 11.62763, 11.46692), box(14.00687, 0.62763, 9.46692, 16.00687, 11.62763, 11.46692),
                    box(0.22615, 2.55075, -0.63761, 1.22615, 6.55075, 5.36239), box(14.78758, 2.42722, -0.94591, 15.78758, 6.42722, 5.05409));
            case NORTH -> Shapes.or(box(0.99313, 0.02963, -1.33089, 14.99313, 6.02963, 17.66911), box(13.99313, 0.62763, 4.53308, 15.99313, 11.62763, 6.53308), box(-0.00687, 0.62763, 4.53308, 1.99313, 11.62763, 6.53308),
                    box(14.77385, 2.55075, 10.63761, 15.77385, 6.55075, 16.63761), box(0.21242, 2.42722, 10.94591, 1.21242, 6.42722, 16.94591));
            case EAST -> Shapes.or(box(-1.66911, 0.02963, 0.99313, 17.33089, 6.02963, 14.99313), box(9.46692, 0.62763, 13.99313, 11.46692, 11.62763, 15.99313), box(9.46692, 0.62763, -0.00687, 11.46692, 11.62763, 1.99313),
                    box(-0.63761, 2.55075, 14.77385, 5.36239, 6.55075, 15.77385), box(-0.94591, 2.42722, 0.21242, 5.05409, 6.42722, 1.21242));
            case WEST -> Shapes.or(box(-1.33089, 0.02963, 1.00687, 17.66911, 6.02963, 15.00687), box(4.53308, 0.62763, 0.00687, 6.53308, 11.62763, 2.00687), box(4.53308, 0.62763, 14.00687, 6.53308, 11.62763, 16.00687),
                    box(10.63761, 2.55075, 0.22615, 16.63761, 6.55075, 1.22615), box(10.94591, 2.42722, 14.78758, 16.94591, 6.42722, 15.78758));
        };
    }

    static VoxelShape hoglin_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape ocelot_carcass(BlockState state) {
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

    static VoxelShape drained_ocelot_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(6.2, 5, 3, 9.7, 9, 7), box(6.2, 9, 5, 9.7, 13, 9), box(6.2, 13, 6, 9.7, 17, 10));
                case NORTH -> Shapes.or(box(6.3, 5, 9, 9.8, 9, 13), box(6.3, 9, 7, 9.8, 13, 11), box(6.3, 13, 6, 9.8, 17, 10));
                case EAST -> Shapes.or(box(3, 5, 6.3, 7, 9, 9.8), box(5, 9, 6.3, 9, 13, 9.8), box(6, 13, 6.3, 10, 17, 9.8));
                case WEST -> Shapes.or(box(9, 5, 6.2, 13, 9, 9.7), box(7, 9, 6.2, 11, 13, 9.7), box(6, 13, 6.2, 10, 17, 9.7));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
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

    static VoxelShape ocelot_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 10), box(6.5, 0.02, 9, 9.5, 2.02, 11), box(6, 4, 5, 7, 5, 7), box(9, 4, 5, 10, 5, 7));
            case NORTH -> Shapes.or(box(5.5, 0, 6, 10.5, 4, 11), box(6.5, 0.02, 5, 9.5, 2.02, 7), box(9, 4, 9, 10, 5, 11), box(6, 4, 9, 7, 5, 11));
            case EAST -> Shapes.or(box(5, 0, 5.5, 10, 4, 10.5), box(9, 0.02, 6.5, 11, 2.02, 9.5), box(5, 4, 9, 7, 5, 10), box(5, 4, 6, 7, 5, 7));
            case WEST -> Shapes.or(box(6, 0, 5.5, 11, 4, 10.5), box(5, 0.02, 6.5, 7, 2.02, 9.5), box(9, 4, 6, 11, 5, 7), box(9, 4, 9, 11, 5, 10));
        };
    }

    static VoxelShape ocelot_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape panda_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-5.55475, 0.03068, 1.974, 20.44525, 19.03068, 14.974);
            case NORTH -> box(-4.44525, 0.03068, 1.026, 21.55475, 19.03068, 14.026);
            case EAST -> box(1.974, 0.03068, -4.44525, 14.974, 19.03068, 21.55475);
            case WEST -> box(1.026, 0.03068, -5.55475, 14.026, 19.03068, 20.44525);
        };
    }

    static VoxelShape drained_panda_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1, -3, 2, 16, 8, 10), box(-1, 8, 6, 16, 18, 15));
                case NORTH -> Shapes.or(box(0, -3, 6, 17, 8, 14), box(0, 8, 1, 17, 18, 10));
                case EAST -> Shapes.or(box(2, -3, 0, 10, 8, 17), box(6, 8, 0, 15, 18, 17));
                case WEST -> Shapes.or(box(6, -3, -1, 14, 8, 16), box(1, 8, -1, 10, 18, 16));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(-5.55475, 0.03068, 1.974, 20.44525, 19.03068, 14.974);
            case NORTH -> box(-4.44525, 0.03068, 1.026, 21.55475, 19.03068, 14.026);
            case EAST -> box(1.974, 0.03068, -4.44525, 14.974, 19.03068, 21.55475);
            case WEST -> box(1.026, 0.03068, -5.55475, 14.026, 19.03068, 20.44525);
        };
    }

    static VoxelShape panda_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.5221, 0.04591, 2.56309, 14.5221, 10.04591, 11.56309), box(4.5221, 0.04591, 11.56309, 11.5221, 5.04591, 13.56309), box(-0.4779, 8.09311, 7.56309, 4.5221, 12.09311, 8.56309),
                    box(11.5221, 8.09311, 7.56309, 16.5221, 12.09311, 8.56309));
            case NORTH -> Shapes.or(box(1.4779, 0.04591, 4.43691, 14.4779, 10.04591, 13.43691), box(4.4779, 0.04591, 2.43691, 11.4779, 5.04591, 4.43691), box(11.4779, 8.09311, 7.43691, 16.4779, 12.09311, 8.43691),
                    box(-0.5221, 8.09311, 7.43691, 4.4779, 12.09311, 8.43691));
            case EAST -> Shapes.or(box(2.56309, 0.04591, 1.4779, 11.56309, 10.04591, 14.4779), box(11.56309, 0.04591, 4.4779, 13.56309, 5.04591, 11.4779), box(7.56309, 8.09311, 11.4779, 8.56309, 12.09311, 16.4779),
                    box(7.56309, 8.09311, -0.5221, 8.56309, 12.09311, 4.4779));
            case WEST -> Shapes.or(box(4.43691, 0.04591, 1.5221, 13.43691, 10.04591, 14.5221), box(2.43691, 0.04591, 4.5221, 4.43691, 5.04591, 11.5221), box(7.43691, 8.09311, -0.4779, 8.43691, 12.09311, 4.5221),
                    box(7.43691, 8.09311, 11.5221, 8.43691, 12.09311, 16.5221));
        };
    }

    static VoxelShape panda_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape polar_bear_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.6, 0.3, 0.5, 14.6, 13.3, 10.5), box(2.6, 13.3, 3.5, 13.6, 21.3, 10.5));
            case NORTH -> Shapes.or(box(1.4, 0.3, 5.5, 14.4, 13.3, 15.5), box(2.4, 13.3, 5.5, 13.4, 21.3, 12.5));
            case EAST -> Shapes.or(box(0.5, 0.3, 1.4, 10.5, 13.3, 14.4), box(3.5, 13.3, 2.4, 10.5, 21.3, 13.4));
            case WEST -> Shapes.or(box(5.5, 0.3, 1.6, 15.5, 13.3, 14.6), box(5.5, 13.3, 2.6, 12.5, 21.3, 13.6));
        };
    }

    static VoxelShape drained_polar_bear_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(1.5, -2.9, 3.6, 14.5, 10.1, 13.6), box(2.6, 13.07183, 7.24707, 13.6, 17.57183, 14.24707), box(2.6, 10.07183, 4.84707, 13.6, 13.17183, 13.24707));
                case NORTH -> Shapes.or(box(1.5, -2.9, 2.4, 14.5, 10.1, 12.4), box(2.4, 13.07183, 1.75293, 13.4, 17.57183, 8.75293), box(2.4, 10.07183, 2.75293, 13.4, 13.17183, 11.15293));
                case EAST -> Shapes.or(box(3.6, -2.9, 1.5, 13.6, 10.1, 14.5), box(7.24707, 13.07183, 2.4, 14.24707, 17.57183, 13.4), box(4.84707, 10.07183, 2.4, 13.24707, 13.17183, 13.4));
                case WEST -> Shapes.or(box(2.4, -2.9, 1.5, 12.4, 10.1, 14.5), box(1.75293, 13.07183, 2.6, 8.75293, 17.57183, 13.6), box(2.75293, 10.07183, 2.6, 11.15293, 13.17183, 13.6));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.6, 0.3, 0.5, 14.6, 13.3, 10.5), box(2.6, 13.3, 3.5, 13.6, 21.3, 10.5));
            case NORTH -> Shapes.or(box(1.4, 0.3, 5.5, 14.4, 13.3, 15.5), box(2.4, 13.3, 5.5, 13.4, 21.3, 12.5));
            case EAST -> Shapes.or(box(0.5, 0.3, 1.4, 10.5, 13.3, 14.4), box(3.5, 13.3, 2.4, 10.5, 21.3, 13.4));
            case WEST -> Shapes.or(box(5.5, 0.3, 1.6, 15.5, 13.3, 14.6), box(5.5, 13.3, 2.6, 12.5, 21.3, 13.6));
        };
    }

    static VoxelShape polar_bear_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4.5, -0.003, 3.00747, 11.5, 6.997, 10.00747), box(5.5, -0.003, 10.00747, 10.5, 2.997, 13.00747), box(10.5, 5.997, 7.00747, 12.5, 7.997, 8.00747), box(3.5, 5.997, 7.00747, 5.5, 7.997, 8.00747));
            case NORTH -> Shapes.or(box(4.5, -0.003, 5.99253, 11.5, 6.997, 12.99253), box(5.5, -0.003, 2.99253, 10.5, 2.997, 5.99253), box(3.5, 5.997, 7.99253, 5.5, 7.997, 8.99253), box(10.5, 5.997, 7.99253, 12.5, 7.997, 8.99253));
            case EAST -> Shapes.or(box(3.00747, -0.003, 4.5, 10.00747, 6.997, 11.5), box(10.00747, -0.003, 5.5, 13.00747, 2.997, 10.5), box(7.00747, 5.997, 3.5, 8.00747, 7.997, 5.5), box(7.00747, 5.997, 10.5, 8.00747, 7.997, 12.5));
            case WEST -> Shapes.or(box(5.99253, -0.003, 4.5, 12.99253, 6.997, 11.5), box(2.99253, -0.003, 5.5, 5.99253, 2.997, 10.5), box(7.99253, 5.997, 10.5, 8.99253, 7.997, 12.5), box(7.99253, 5.997, 3.5, 8.99253, 7.997, 5.5));
        };
    }

    static VoxelShape polarbear_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape wolf_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.2, 2.14749, 5.75251, 16.8, 7.74749, 11.35251);
            case NORTH -> box(-0.8, 2.14749, 4.64749, 13.8, 7.74749, 10.24749);
            case EAST -> box(5.75251, 2.14749, -0.8, 11.35251, 7.74749, 13.8);
            case WEST -> box(4.64749, 2.14749, 2.2, 10.24749, 7.74749, 16.8);
        };
    }

    static VoxelShape drained_wolf_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(5.19625, -1.24876, 7.75251, 10.79625, 13.35124, 13.35251);
                case NORTH -> box(5.20375, -1.24876, 2.64749, 10.80375, 13.35124, 8.24749);
                case EAST -> box(7.75251, -1.24876, 5.20375, 13.35251, 13.35124, 10.80375);
                case WEST -> box(2.64749, -1.24876, 5.19625, 8.24749, 13.35124, 10.79625);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.2, 2.14749, 5.75251, 16.8, 7.74749, 11.35251);
            case NORTH -> box(-0.8, 2.14749, 4.64749, 13.8, 7.74749, 10.24749);
            case EAST -> box(5.75251, 2.14749, -0.8, 11.35251, 7.74749, 13.8);
            case WEST -> box(4.64749, 2.14749, 2.2, 10.24749, 7.74749, 16.8);
        };
    }

    static VoxelShape wolf_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4.99513, -0.03291, 4.99257, 10.99513, 5.96709, 8.99257), box(8.97013, 5.96715, 4.98416, 10.97013, 7.96715, 5.98416), box(5.02013, 5.96715, 4.98416, 7.02013, 7.96715, 5.98416),
                    box(6.49513, -0.01291, 7.99257, 9.49513, 2.98709, 11.99257));
            case NORTH -> Shapes.or(box(5.00487, -0.03291, 7.00743, 11.00487, 5.96709, 11.00743), box(5.02987, 5.96715, 10.01584, 7.02987, 7.96715, 11.01584), box(8.97987, 5.96715, 10.01584, 10.97987, 7.96715, 11.01584),
                    box(6.50487, -0.01291, 4.00743, 9.50487, 2.98709, 8.00743));
            case EAST -> Shapes.or(box(4.99257, -0.03291, 5.00487, 8.99257, 5.96709, 11.00487), box(4.98416, 5.96715, 5.02987, 5.98416, 7.96715, 7.02987), box(4.98416, 5.96715, 8.97987, 5.98416, 7.96715, 10.97987),
                    box(7.99257, -0.01291, 6.50487, 11.99257, 2.98709, 9.50487));
            case WEST -> Shapes.or(box(7.00743, -0.03291, 4.99513, 11.00743, 5.96709, 10.99513), box(10.01584, 5.96715, 8.97013, 11.01584, 7.96715, 10.97013), box(10.01584, 5.96715, 5.02013, 11.01584, 7.96715, 7.02013),
                    box(4.00743, -0.01291, 6.49513, 8.00743, 2.98709, 9.49513));
        };
    }

    static VoxelShape wolf_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape zoglin_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.70051, 5, 0.20051, 26.70051, 19, 16.20051);
            case NORTH -> box(-10.70051, 5, -0.20051, 15.29949, 19, 15.79949);
            case EAST -> box(0.20051, 5, -10.70051, 16.20051, 19, 15.29949);
            case WEST -> box(-0.20051, 5, 0.70051, 15.79949, 19, 26.70051);
        };
    }

    static VoxelShape drained_zoglin_carcass(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(0.5, 10, 6, 14.5, 16, 17), box(0.5, 0, 3, 14.5, 10, 13));
                case NORTH -> Shapes.or(box(1.5, 10, -1, 15.5, 16, 10), box(1.5, 0, 3, 15.5, 10, 13));
                case EAST -> Shapes.or(box(6, 10, 1.5, 17, 16, 15.5), box(3, 0, 1.5, 13, 10, 15.5));
                case WEST -> Shapes.or(box(-1, 10, 0.5, 10, 16, 14.5), box(3, 0, 0.5, 13, 10, 14.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0.70051, 5, 0.20051, 26.70051, 19, 16.20051);
            case NORTH -> box(-10.70051, 5, -0.20051, 15.29949, 19, 15.79949);
            case EAST -> box(0.20051, 5, -10.70051, 16.20051, 19, 15.29949);
            case WEST -> box(-0.20051, 5, 0.70051, 15.79949, 19, 26.70051);
        };
    }

    static VoxelShape zoglin_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1.00687, 0.02963, -1.66911, 15.00687, 6.02963, 17.33089), box(0.00687, 0.62763, 9.46692, 2.00687, 11.62763, 11.46692), box(14.00687, 0.62763, 9.46692, 16.00687, 11.62763, 11.46692),
                    box(0.22615, 2.55075, -0.63761, 1.22615, 6.55075, 5.36239), box(14.78758, 2.42722, -0.94591, 15.78758, 6.42722, 5.05409));
            case NORTH -> Shapes.or(box(0.99313, 0.02963, -1.33089, 14.99313, 6.02963, 17.66911), box(13.99313, 0.62763, 4.53308, 15.99313, 11.62763, 6.53308), box(-0.00687, 0.62763, 4.53308, 1.99313, 11.62763, 6.53308),
                    box(14.77385, 2.55075, 10.63761, 15.77385, 6.55075, 16.63761), box(0.21242, 2.42722, 10.94591, 1.21242, 6.42722, 16.94591));
            case EAST -> Shapes.or(box(-1.66911, 0.02963, 0.99313, 17.33089, 6.02963, 14.99313), box(9.46692, 0.62763, 13.99313, 11.46692, 11.62763, 15.99313), box(9.46692, 0.62763, -0.00687, 11.46692, 11.62763, 1.99313),
                    box(-0.63761, 2.55075, 14.77385, 5.36239, 6.55075, 15.77385), box(-0.94591, 2.42722, 0.21242, 5.05409, 6.42722, 1.21242));
            case WEST -> Shapes.or(box(-1.33089, 0.02963, 1.00687, 17.66911, 6.02963, 15.00687), box(4.53308, 0.62763, 0.00687, 6.53308, 11.62763, 2.00687), box(4.53308, 0.62763, 14.00687, 6.53308, 11.62763, 16.00687),
                    box(10.63761, 2.55075, 0.22615, 16.63761, 6.55075, 1.22615), box(10.94591, 2.42722, 14.78758, 16.94591, 6.42722, 15.78758));
        };
    }

    static VoxelShape zoglin_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape panda_rug(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(-16, 0.05, -8, 32, 1.051, 24);
            case NORTH -> box(-16, 0.05, -8, 32, 1.051, 24);
            case EAST -> box(-8, 0.05, -16, 24, 1.051, 32);
            case WEST -> box(-8, 0.05, -16, 24, 1.051, 32);
        };
    }

    static VoxelShape polarbear_rug(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(-16, 0.05, -8, 32, 1.051, 24);
            case NORTH -> box(-16, 0.05, -8, 32, 1.051, 24);
            case EAST -> box(-8, 0.05, -16, 24, 1.051, 32);
            case WEST -> box(-8, 0.05, -16, 24, 1.051, 32);
        };
    }

    static VoxelShape large_empty_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }
}

