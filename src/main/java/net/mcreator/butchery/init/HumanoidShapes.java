package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.minecraft.world.level.block.Block.box;

/** Shapes read from the corresponding 4.9 blocks. */
final class HumanoidShapes {
    private HumanoidShapes() {}

    static VoxelShape villagerCorpse(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 4, 2, 11.999, 16, 8);
            case NORTH -> box(4.001, 4, 8, 11.999, 16, 14);
            case EAST -> box(2, 4, 4.001, 8, 16, 11.999);
            case WEST -> box(8, 4, 4.001, 14, 16, 11.999);
        };
    }

    static VoxelShape drainedVillager(BlockState state) {
        if (state.getValue(FOUR_CUT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 4, 2, 11.999, 16, 8);
            case NORTH -> box(4.001, 4, 8, 11.999, 16, 14);
            case EAST -> box(2, 4, 4.001, 8, 16, 11.999);
            case WEST -> box(8, 4, 4.001, 14, 16, 11.999);
        };
    }

    static VoxelShape villagerHeadMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape villagerHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4, 0.02292, 3.00919, 12, 10.02292, 11.00919), box(7, -0.95698, 10.58492, 9, 3.04302, 12.58492));
            case NORTH -> Shapes.or(box(4, 0.02292, 4.99081, 12, 10.02292, 12.99081), box(7, -0.95698, 3.41508, 9, 3.04302, 5.41508));
            case EAST -> Shapes.or(box(3.00919, 0.02292, 4, 11.00919, 10.02292, 12), box(10.58492, -0.95698, 7, 12.58492, 3.04302, 9));
            case WEST -> Shapes.or(box(4.99081, 0.02292, 4, 12.99081, 10.02292, 12), box(3.41508, -0.95698, 7, 5.41508, 3.04302, 9));
        };
    }

    static VoxelShape zombieVillagerHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4, 0.01152, 3.00343, 12, 10.01152, 11.00343), box(7, -0.96838, 11.00343, 9, 3.03162, 13.00343));
            case NORTH -> Shapes.or(box(4, 0.01152, 4.99657, 12, 10.01152, 12.99657), box(7, -0.96838, 2.99657, 9, 3.03162, 4.99657));
            case EAST -> Shapes.or(box(3.00343, 0.01152, 4, 11.00343, 10.01152, 12), box(11.00343, -0.96838, 7, 13.00343, 3.03162, 9));
            case WEST -> Shapes.or(box(4.99657, 0.01152, 4, 12.99657, 10.01152, 12), box(2.99657, -0.96838, 7, 4.99657, 3.03162, 9));
        };
    }

    static VoxelShape piglinCorpse(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4.1, 8, 7, 12.1, 20, 11), box(12.09316, 7.90942, 7.06368, 16.09316, 19.90942, 11.06368), box(0.09316, 8.09058, 6.93632, 4.09316, 20.09058, 10.93632), box(8.09433, -4, 7.00794, 12.09433, 8, 11.00794),
                        box(4.09068, -3.99464, 7, 8.09068, 8.00536, 11));
                case NORTH -> Shapes.or(box(3.9, 8, 5, 11.9, 20, 9), box(-0.09316, 7.90942, 4.93632, 3.90684, 19.90942, 8.93632), box(11.90684, 8.09058, 5.06368, 15.90684, 20.09058, 9.06368), box(3.90567, -4, 4.99206, 7.90567, 8, 8.99206),
                        box(7.90932, -3.99464, 5, 11.90932, 8.00536, 9));
                case EAST -> Shapes.or(box(7, 8, 3.9, 11, 20, 11.9), box(7.06368, 7.90942, -0.09316, 11.06368, 19.90942, 3.90684), box(6.93632, 8.09058, 11.90684, 10.93632, 20.09058, 15.90684), box(7.00794, -4, 3.90567, 11.00794, 8, 7.90567),
                        box(7, -3.99464, 7.90932, 11, 8.00536, 11.90932));
                case WEST -> Shapes.or(box(5, 8, 4.1, 9, 20, 12.1), box(4.93632, 7.90942, 12.09316, 8.93632, 19.90942, 16.09316), box(5.06368, 8.09058, 0.09316, 9.06368, 20.09058, 4.09316), box(4.99206, -4, 8.09433, 8.99206, 8, 12.09433),
                        box(5, -3.99464, 4.09068, 9, 8.00536, 8.09068));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.1, 4, 2, 12.1, 16, 6);
            case NORTH -> box(3.9, 4, 10, 11.9, 16, 14);
            case EAST -> box(2, 4, 3.9, 6, 16, 11.9);
            case WEST -> box(10, 4, 4.1, 14, 16, 12.1);
        };
    }

    static VoxelShape drainedPiglinCorpse(BlockState state) {
        if (state.getValue(FOUR_CUT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4.1, 8, 7, 12.1, 20, 11), box(12.09316, 7.90942, 7.06368, 16.09316, 19.90942, 11.06368), box(0.09316, 8.09058, 6.93632, 4.09316, 20.09058, 10.93632), box(8.09433, -4, 7.00794, 12.09433, 8, 11.00794),
                        box(4.09068, -3.99464, 7, 8.09068, 8.00536, 11));
                case NORTH -> Shapes.or(box(3.9, 8, 5, 11.9, 20, 9), box(-0.09316, 7.90942, 4.93632, 3.90684, 19.90942, 8.93632), box(11.90684, 8.09058, 5.06368, 15.90684, 20.09058, 9.06368), box(3.90567, -4, 4.99206, 7.90567, 8, 8.99206),
                        box(7.90932, -3.99464, 5, 11.90932, 8.00536, 9));
                case EAST -> Shapes.or(box(7, 8, 3.9, 11, 20, 11.9), box(7.06368, 7.90942, -0.09316, 11.06368, 19.90942, 3.90684), box(6.93632, 8.09058, 11.90684, 10.93632, 20.09058, 15.90684), box(7.00794, -4, 3.90567, 11.00794, 8, 7.90567),
                        box(7, -3.99464, 7.90932, 11, 8.00536, 11.90932));
                case WEST -> Shapes.or(box(5, 8, 4.1, 9, 20, 12.1), box(4.93632, 7.90942, 12.09316, 8.93632, 19.90942, 16.09316), box(5.06368, 8.09058, 0.09316, 9.06368, 20.09058, 4.09316), box(4.99206, -4, 8.09433, 8.99206, 8, 12.09433),
                        box(5, -3.99464, 4.09068, 9, 8.00536, 8.09068));
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4.1, 8, 7, 12.1, 20, 11), box(12.09316, 7.90942, 7.06368, 16.09316, 19.90942, 11.06368), box(0.09316, 8.09058, 6.93632, 4.09316, 20.09058, 10.93632), box(8.09433, -4, 7.00794, 12.09433, 8, 11.00794),
                        box(4.09068, -3.99464, 7, 8.09068, 8.00536, 11));
                case NORTH -> Shapes.or(box(3.9, 8, 5, 11.9, 20, 9), box(-0.09316, 7.90942, 4.93632, 3.90684, 19.90942, 8.93632), box(11.90684, 8.09058, 5.06368, 15.90684, 20.09058, 9.06368), box(3.90567, -4, 4.99206, 7.90567, 8, 8.99206),
                        box(7.90932, -3.99464, 5, 11.90932, 8.00536, 9));
                case EAST -> Shapes.or(box(7, 8, 3.9, 11, 20, 11.9), box(7.06368, 7.90942, -0.09316, 11.06368, 19.90942, 3.90684), box(6.93632, 8.09058, 11.90684, 10.93632, 20.09058, 15.90684), box(7.00794, -4, 3.90567, 11.00794, 8, 7.90567),
                        box(7, -3.99464, 7.90932, 11, 8.00536, 11.90932));
                case WEST -> Shapes.or(box(5, 8, 4.1, 9, 20, 12.1), box(4.93632, 7.90942, 12.09316, 8.93632, 19.90942, 16.09316), box(5.06368, 8.09058, 0.09316, 9.06368, 20.09058, 4.09316), box(4.99206, -4, 8.09433, 8.99206, 8, 12.09433),
                        box(5, -3.99464, 4.09068, 9, 8.00536, 8.09068));
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4.1, 8, 7, 12.1, 20, 11), box(12.09316, 7.90942, 7.06368, 16.09316, 19.90942, 11.06368), box(0.09316, 8.09058, 6.93632, 4.09316, 20.09058, 10.93632), box(8.09433, -4, 7.00794, 12.09433, 8, 11.00794),
                        box(4.09068, -3.99464, 7, 8.09068, 8.00536, 11));
                case NORTH -> Shapes.or(box(3.9, 8, 5, 11.9, 20, 9), box(-0.09316, 7.90942, 4.93632, 3.90684, 19.90942, 8.93632), box(11.90684, 8.09058, 5.06368, 15.90684, 20.09058, 9.06368), box(3.90567, -4, 4.99206, 7.90567, 8, 8.99206),
                        box(7.90932, -3.99464, 5, 11.90932, 8.00536, 9));
                case EAST -> Shapes.or(box(7, 8, 3.9, 11, 20, 11.9), box(7.06368, 7.90942, -0.09316, 11.06368, 19.90942, 3.90684), box(6.93632, 8.09058, 11.90684, 10.93632, 20.09058, 15.90684), box(7.00794, -4, 3.90567, 11.00794, 8, 7.90567),
                        box(7, -3.99464, 7.90932, 11, 8.00536, 11.90932));
                case WEST -> Shapes.or(box(5, 8, 4.1, 9, 20, 12.1), box(4.93632, 7.90942, 12.09316, 8.93632, 19.90942, 16.09316), box(5.06368, 8.09058, 0.09316, 9.06368, 20.09058, 4.09316), box(4.99206, -4, 8.09433, 8.99206, 8, 12.09433),
                        box(5, -3.99464, 4.09068, 9, 8.00536, 8.09068));
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(4.1, 8, 7, 12.1, 20, 11), box(12.09316, 7.90942, 7.06368, 16.09316, 19.90942, 11.06368), box(0.09316, 8.09058, 6.93632, 4.09316, 20.09058, 10.93632), box(8.09433, -4, 7.00794, 12.09433, 8, 11.00794),
                        box(4.09068, -3.99464, 7, 8.09068, 8.00536, 11));
                case NORTH -> Shapes.or(box(3.9, 8, 5, 11.9, 20, 9), box(-0.09316, 7.90942, 4.93632, 3.90684, 19.90942, 8.93632), box(11.90684, 8.09058, 5.06368, 15.90684, 20.09058, 9.06368), box(3.90567, -4, 4.99206, 7.90567, 8, 8.99206),
                        box(7.90932, -3.99464, 5, 11.90932, 8.00536, 9));
                case EAST -> Shapes.or(box(7, 8, 3.9, 11, 20, 11.9), box(7.06368, 7.90942, -0.09316, 11.06368, 19.90942, 3.90684), box(6.93632, 8.09058, 11.90684, 10.93632, 20.09058, 15.90684), box(7.00794, -4, 3.90567, 11.00794, 8, 7.90567),
                        box(7, -3.99464, 7.90932, 11, 8.00536, 11.90932));
                case WEST -> Shapes.or(box(5, 8, 4.1, 9, 20, 12.1), box(4.93632, 7.90942, 12.09316, 8.93632, 19.90942, 16.09316), box(5.06368, 8.09058, 0.09316, 9.06368, 20.09058, 4.09316), box(4.99206, -4, 8.09433, 8.99206, 8, 12.09433),
                        box(5, -3.99464, 4.09068, 9, 8.00536, 8.09068));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.1, 4, 2, 12.1, 16, 6);
            case NORTH -> box(3.9, 4, 10, 11.9, 16, 14);
            case EAST -> box(2, 4, 3.9, 6, 16, 11.9);
            case WEST -> box(10, 4, 4.1, 14, 16, 12.1);
        };
    }

    static VoxelShape piglinBruteCorpse(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.75, 3.75, 1.75, 12.25, 16.25, 6.25);
            case NORTH -> box(3.75, 3.75, 9.75, 12.25, 16.25, 14.25);
            case EAST -> box(1.75, 3.75, 3.75, 6.25, 16.25, 12.25);
            case WEST -> box(9.75, 3.75, 3.75, 14.25, 16.25, 12.25);
        };
    }

    static VoxelShape drainedPiglinBruteCorpse(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(3.75, 7.75, 6.75, 12.25, 20.25, 11.25);
                case NORTH -> box(3.75, 7.75, 4.75, 12.25, 20.25, 9.25);
                case EAST -> box(6.75, 7.75, 3.75, 11.25, 20.25, 12.25);
                case WEST -> box(4.75, 7.75, 3.75, 9.25, 20.25, 12.25);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(3.75, 3.75, 1.75, 12.25, 16.25, 6.25);
            case NORTH -> box(3.75, 3.75, 9.75, 12.25, 16.25, 14.25);
            case EAST -> box(1.75, 3.75, 3.75, 6.25, 16.25, 12.25);
            case WEST -> box(9.75, 3.75, 3.75, 14.25, 16.25, 12.25);
        };
    }

    static VoxelShape piglinBruteHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(3, 0.00923, 4.01576, 13, 8.00923, 12.01576);
            case NORTH -> box(3, 0.00923, 3.98424, 13, 8.00923, 11.98424);
            case EAST -> box(4.01576, 0.00923, 3, 12.01576, 8.00923, 13);
            case WEST -> box(3.98424, 0.00923, 3, 11.98424, 8.00923, 13);
        };
    }

    static VoxelShape zombifiedPiglinHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(3, 0.00923, 3.01576, 13, 8.00923, 11.01576);
            case NORTH -> box(3, 0.00923, 4.98424, 13, 8.00923, 12.98424);
            case EAST -> box(3.01576, 0.00923, 3, 11.01576, 8.00923, 13);
            case WEST -> box(4.98424, 0.00923, 3, 12.98424, 8.00923, 13);
        };
    }

    static VoxelShape drainedEvokerCorpse(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 8, 6, 11.999, 20, 12);
                case NORTH -> box(4.001, 8, 4, 11.999, 20, 10);
                case EAST -> box(6, 8, 4.001, 12, 20, 11.999);
                case WEST -> box(4, 8, 4.001, 10, 20, 11.999);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 4, 2, 11.999, 16, 8);
            case NORTH -> box(4.001, 4, 8, 11.999, 16, 14);
            case EAST -> box(2, 4, 4.001, 8, 16, 11.999);
            case WEST -> box(8, 4, 4.001, 14, 16, 11.999);
        };
    }
}
