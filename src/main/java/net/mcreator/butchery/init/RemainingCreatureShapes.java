package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.mcreator.butchery.block.FinalCarcassBlock.*;
import static net.minecraft.world.level.block.Block.box;

final class RemainingCreatureShapes {
    private RemainingCreatureShapes() {}

    static VoxelShape bee_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(3, 0, 4.5, 13, 7, 11.5);
            case NORTH -> box(3, 0, 4.5, 13, 7, 11.5);
            case EAST -> box(4.5, 0, 3, 11.5, 7, 13);
            case WEST -> box(4.5, 0, 3, 11.5, 7, 13);
        };
    }

    static VoxelShape bee_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4.5, 0, 6, 11.5, 7, 10);
            case NORTH -> box(4.5, 0, 6, 11.5, 7, 10);
            case EAST -> box(6, 0, 4.5, 10, 7, 11.5);
            case WEST -> box(6, 0, 4.5, 10, 7, 11.5);
        };
    }

    static VoxelShape drainedplayercorpse(BlockState state) {
        if (state.getValue(PLAYER_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 6) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 8) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 9) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 10) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 18) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 0, 1, 16, 4, 14);
                case NORTH -> box(0, 0, 2, 16, 4, 15);
                case EAST -> box(1, 0, 0, 14, 4, 16);
                case WEST -> box(2, 0, 0, 15, 4, 16);
            };
        }
        if (state.getValue(PLAYER_STAGE) == 20) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4, 4.09215, 1.60072, 12, 16.09215, 5.60072);
            case NORTH -> box(4, 4.09215, 10.39928, 12, 16.09215, 14.39928);
            case EAST -> box(1.60072, 4.09215, 4, 5.60072, 16.09215, 12);
            case WEST -> box(10.39928, 4.09215, 4, 14.39928, 16.09215, 12);
        };
    }

    static VoxelShape drained_strider_carcass(BlockState state) {
        if (state.getValue(FOUR_CUT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 6, 5, 16, 20, 21);
                case NORTH -> box(0, 6, -5, 16, 20, 11);
                case EAST -> box(5, 6, 0, 21, 20, 16);
                case WEST -> box(-5, 6, 0, 11, 20, 16);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 6, 5, 16, 20, 21);
                case NORTH -> box(0, 6, -5, 16, 20, 11);
                case EAST -> box(5, 6, 0, 21, 20, 16);
                case WEST -> box(-5, 6, 0, 11, 20, 16);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 6, 5, 16, 20, 21);
                case NORTH -> box(0, 6, -5, 16, 20, 11);
                case EAST -> box(5, 6, 0, 21, 20, 16);
                case WEST -> box(-5, 6, 0, 11, 20, 16);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(3.17723, -1.02911, 7.40745, 12.97723, 14.77089, 15.20745);
                case NORTH -> box(3.02277, -1.02911, 0.79255, 12.82277, 14.77089, 8.59255);
                case EAST -> box(7.40745, -1.02911, 3.02277, 15.20745, 14.77089, 12.82277);
                case WEST -> box(0.79255, -1.02911, 3.17723, 8.59255, 14.77089, 12.97723);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(3.17723, -1.02911, 7.40745, 12.97723, 14.77089, 15.20745);
                case NORTH -> box(3.02277, -1.02911, 0.79255, 12.82277, 14.77089, 8.59255);
                case EAST -> box(7.40745, -1.02911, 3.02277, 15.20745, 14.77089, 12.82277);
                case WEST -> box(0.79255, -1.02911, 3.17723, 8.59255, 14.77089, 12.97723);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 6, 5, 16, 20, 21);
                case NORTH -> box(0, 6, -5, 16, 20, 11);
                case EAST -> box(5, 6, 0, 21, 20, 16);
                case WEST -> box(-5, 6, 0, 11, 20, 16);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 4, 0, 16, 18, 16);
            case NORTH -> box(0, 4, 0, 16, 18, 16);
            case EAST -> box(0, 4, 0, 16, 18, 16);
            case WEST -> box(0, 4, 0, 16, 18, 16);
        };
    }

    static VoxelShape elder_guardian_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 16, 0, 16, 32, 16));
            case NORTH -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 16, 0, 16, 32, 16));
            case EAST -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 16, 0, 16, 32, 16));
            case WEST -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 16, 0, 16, 32, 16));
        };
    }

    static VoxelShape enderdragoncut_1(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_10(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_11(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_12(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_13(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_14(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_2(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_3(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_4(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_5(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_6(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_7(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_8(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape enderdragoncut_9(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape ender_dragon_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape ender_dragon_carcass_headless(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(16, 7, 0, 32, 23, 16), box(0, 7, 0, 16, 23, 16), box(-16, 7, 0, 0, 23, 16));
            case NORTH -> Shapes.or(box(-16, 7, 0, 0, 23, 16), box(0, 7, 0, 16, 23, 16), box(16, 7, 0, 32, 23, 16));
            case EAST -> Shapes.or(box(0, 7, -16, 16, 23, 0), box(0, 7, 0, 16, 23, 16), box(0, 7, 16, 16, 23, 32));
            case WEST -> Shapes.or(box(0, 7, 16, 16, 23, 32), box(0, 7, 0, 16, 23, 16), box(0, 7, -16, 16, 23, 0));
        };
    }

    static VoxelShape iron_golem(BlockState state) {
        if (state.getValue(STAGE_3) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(0.5, 0.2, 2.5, 15.5, 5.2, 18.5);
                case NORTH -> box(0.5, 0.2, -2.5, 15.5, 5.2, 13.5);
                case EAST -> box(2.5, 0.2, 0.5, 18.5, 5.2, 15.5);
                case WEST -> box(-2.5, 0.2, 0.5, 13.5, 5.2, 15.5);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1, 10, 0, 17, 22, 11), box(0.5, 0.2, 2.5, 15.5, 5.2, 18.5));
            case NORTH -> Shapes.or(box(-1, 10, 5, 17, 22, 16), box(0.5, 0.2, -2.5, 15.5, 5.2, 13.5));
            case EAST -> Shapes.or(box(0, 10, -1, 11, 22, 17), box(2.5, 0.2, 0.5, 18.5, 5.2, 15.5));
            case WEST -> Shapes.or(box(5, 10, -1, 16, 22, 17), box(-2.5, 0.2, 0.5, 13.5, 5.2, 15.5));
        };
    }

    static VoxelShape iron_golem_arms(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-7, 1.52862, 1.70189, 23, 5.52862, 7.70189), box(-7, 0.01239, 8.00853, 23, 4.01239, 14.00853));
            case NORTH -> Shapes.or(box(-7, 1.52862, 8.29811, 23, 5.52862, 14.29811), box(-7, 0.01239, 1.99147, 23, 4.01239, 7.99147));
            case EAST -> Shapes.or(box(1.70189, 1.52862, -7, 7.70189, 5.52862, 23), box(8.00853, 0.01239, -7, 14.00853, 4.01239, 23));
            case WEST -> Shapes.or(box(8.29811, 1.52862, -7, 14.29811, 5.52862, 23), box(1.99147, 0.01239, -7, 7.99147, 4.01239, 23));
        };
    }

    static VoxelShape iron_golem_body(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1, 4.825, 2.5, 17, 16.825, 13.5), box(3, 0.025, 4, 13, 6.025, 11));
            case NORTH -> Shapes.or(box(-1, 4.825, 2.5, 17, 16.825, 13.5), box(3, 0.025, 5, 13, 6.025, 12));
            case EAST -> Shapes.or(box(2.5, 4.825, -1, 13.5, 16.825, 17), box(4, 0.025, 3, 11, 6.025, 13));
            case WEST -> Shapes.or(box(2.5, 4.825, -1, 13.5, 16.825, 17), box(5, 0.025, 3, 12, 6.025, 13));
        };
    }

    static VoxelShape iron_golem_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4, -0.00448, 4.00573, 12, 9.99552, 12.00573), box(7, -1.00448, 12.00573, 9, 2.99552, 14.00573));
            case NORTH -> Shapes.or(box(4, -0.00448, 3.99427, 12, 9.99552, 11.99427), box(7, -1.00448, 1.99427, 9, 2.99552, 3.99427));
            case EAST -> Shapes.or(box(4.00573, -0.00448, 4, 12.00573, 9.99552, 12), box(12.00573, -1.00448, 7, 14.00573, 2.99552, 9));
            case WEST -> Shapes.or(box(3.99427, -0.00448, 4, 11.99427, 9.99552, 12), box(1.99427, -1.00448, 7, 3.99427, 2.99552, 9));
        };
    }

    static VoxelShape iron_golem_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape iron_golem_legs(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1, 0.2, 0, 7, 5.2, 16), box(10, 0.2, 0, 16, 5.2, 16));
            case NORTH -> Shapes.or(box(9, 0.2, 0, 15, 5.2, 16), box(0, 0.2, 0, 6, 5.2, 16));
            case EAST -> Shapes.or(box(0, 0.2, 9, 16, 5.2, 15), box(0, 0.2, 0, 16, 5.2, 6));
            case WEST -> Shapes.or(box(0, 0.2, 1, 16, 5.2, 7), box(0, 0.2, 10, 16, 5.2, 16));
        };
    }

    static VoxelShape magma_cube_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(3.999, 0, 4, 12, 8.001, 12);
            case NORTH -> box(4, 0, 4, 12.001, 8.001, 12);
            case EAST -> box(4, 0, 4, 12, 8.001, 12.001);
            case WEST -> box(4, 0, 3.999, 12, 8.001, 12);
        };
    }

    static VoxelShape medium_magma_cube_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(0, 0.05, 0, 16, 16.05, 16), box(2, 2.05, 2, 14, 14.05, 14));
            case NORTH -> Shapes.or(box(0, 0.05, 0, 16, 16.05, 16), box(2, 2.05, 2, 14, 14.05, 14));
            case EAST -> Shapes.or(box(0, 0.05, 0, 16, 16.05, 16), box(2, 2.05, 2, 14, 14.05, 14));
            case WEST -> Shapes.or(box(0, 0.05, 0, 16, 16.05, 16), box(2, 2.05, 2, 14, 14.05, 14));
        };
    }

    static VoxelShape playercorpse(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.09215, 5.60072, 12, 19.09215, 9.60072);
                case NORTH -> box(4, 7.09215, 6.39928, 12, 19.09215, 10.39928);
                case EAST -> box(5.60072, 7.09215, 4, 9.60072, 19.09215, 12);
                case WEST -> box(6.39928, 7.09215, 4, 10.39928, 19.09215, 12);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4, 4.09215, 1.60072, 12, 16.09215, 5.60072);
            case NORTH -> box(4, 4.09215, 10.39928, 12, 16.09215, 14.39928);
            case EAST -> box(1.60072, 4.09215, 4, 5.60072, 16.09215, 12);
            case WEST -> box(10.39928, 4.09215, 4, 14.39928, 16.09215, 12);
        };
    }

    static VoxelShape ravager(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(-16, 0, 0, 0, 16, 16), box(16, 0, 0, 32, 16, 16));
            case NORTH -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(16, 0, 0, 32, 16, 16), box(-16, 0, 0, 0, 16, 16));
            case EAST -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 0, 16, 16, 16, 32), box(0, 0, -16, 16, 16, 0));
            case WEST -> Shapes.or(box(0, 0, 0, 16, 16, 16), box(0, 0, -16, 16, 16, 0), box(0, 0, 16, 16, 16, 32));
        };
    }

    static VoxelShape ravager_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 21, 16);
            case NORTH -> box(0, 0, 0, 16, 21, 16);
            case EAST -> box(0, 0, 0, 16, 21, 16);
            case WEST -> box(0, 0, 0, 16, 21, 16);
        };
    }

    static VoxelShape ravager_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape repaired_irongolem(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1, 10, 0, 17, 22, 11), box(0.5, 0.2, 2.5, 15.5, 5.2, 18.5));
            case NORTH -> Shapes.or(box(-1, 10, 5, 17, 22, 16), box(0.5, 0.2, -2.5, 15.5, 5.2, 13.5));
            case EAST -> Shapes.or(box(0, 10, -1, 11, 22, 17), box(2.5, 0.2, 0.5, 18.5, 5.2, 15.5));
            case WEST -> Shapes.or(box(5, 10, -1, 16, 22, 17), box(-2.5, 0.2, 0.5, 13.5, 5.2, 15.5));
        };
    }

    static VoxelShape repaired_iron_golem_arms(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-7, 1.52862, 1.70189, 23, 5.52862, 7.70189), box(-7, 0.01239, 8.00853, 23, 4.01239, 14.00853));
            case NORTH -> Shapes.or(box(-7, 1.52862, 8.29811, 23, 5.52862, 14.29811), box(-7, 0.01239, 1.99147, 23, 4.01239, 7.99147));
            case EAST -> Shapes.or(box(1.70189, 1.52862, -7, 7.70189, 5.52862, 23), box(8.00853, 0.01239, -7, 14.00853, 4.01239, 23));
            case WEST -> Shapes.or(box(8.29811, 1.52862, -7, 14.29811, 5.52862, 23), box(1.99147, 0.01239, -7, 7.99147, 4.01239, 23));
        };
    }

    static VoxelShape repaired_iron_golem_body(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1, 4.825, 2.5, 17, 16.825, 13.5), box(3, 0.025, 4, 13, 6.025, 11));
            case NORTH -> Shapes.or(box(-1, 4.825, 2.5, 17, 16.825, 13.5), box(3, 0.025, 5, 13, 6.025, 12));
            case EAST -> Shapes.or(box(2.5, 4.825, -1, 13.5, 16.825, 17), box(4, 0.025, 3, 11, 6.025, 13));
            case WEST -> Shapes.or(box(2.5, 4.825, -1, 13.5, 16.825, 17), box(5, 0.025, 3, 12, 6.025, 13));
        };
    }

    static VoxelShape repaired_iron_golem_head(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4, -0.00448, 4.00573, 12, 9.99552, 12.00573), box(7, -1.00448, 12.00573, 9, 2.99552, 14.00573));
            case NORTH -> Shapes.or(box(4, -0.00448, 3.99427, 12, 9.99552, 11.99427), box(7, -1.00448, 1.99427, 9, 2.99552, 3.99427));
            case EAST -> Shapes.or(box(4.00573, -0.00448, 4, 12.00573, 9.99552, 12), box(12.00573, -1.00448, 7, 14.00573, 2.99552, 9));
            case WEST -> Shapes.or(box(3.99427, -0.00448, 4, 11.99427, 9.99552, 12), box(1.99427, -1.00448, 7, 3.99427, 2.99552, 9));
        };
    }

    static VoxelShape repaired_iron_golem_head_mount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape repaired_iron_golem_legs(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1, 0.2, 0, 7, 5.2, 16), box(10, 0.2, 0, 16, 5.2, 16));
            case NORTH -> Shapes.or(box(9, 0.2, 0, 15, 5.2, 16), box(0, 0.2, 0, 6, 5.2, 16));
            case EAST -> Shapes.or(box(0, 0.2, 9, 16, 5.2, 15), box(0, 0.2, 0, 16, 5.2, 6));
            case WEST -> Shapes.or(box(0, 0.2, 1, 16, 5.2, 7), box(0, 0.2, 10, 16, 5.2, 16));
        };
    }

    static VoxelShape shulker_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 16, 16);
            case NORTH -> box(0, 0, 0, 16, 16, 16);
            case EAST -> box(0, 0, 0, 16, 16, 16);
            case WEST -> box(0, 0, 0, 16, 16, 16);
        };
    }

    static VoxelShape small_slime_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(3.999, 0, 4, 12, 8.001, 12);
            case NORTH -> box(4, 0, 4, 12.001, 8.001, 12);
            case EAST -> box(4, 0, 4, 12, 8.001, 12.001);
            case WEST -> box(4, 0, 3.999, 12, 8.001, 12);
        };
    }

    static VoxelShape strider_carcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(0, 6, 5, 16, 20, 21);
                case NORTH -> box(0, 6, -5, 16, 20, 11);
                case EAST -> box(5, 6, 0, 21, 20, 16);
                case WEST -> box(-5, 6, 0, 11, 20, 16);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 4, 0, 16, 18, 16);
            case NORTH -> box(0, 4, 0, 16, 18, 16);
            case EAST -> box(0, 4, 0, 16, 18, 16);
            case WEST -> box(0, 4, 0, 16, 18, 16);
        };
    }

    static VoxelShape warden_carcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default ->
                Shapes.or(box(10.1, -0.03327, 2.99477, 16.1, 5.96673, 15.99477), box(0.1, 7.21942, 1.54797, 16.1, 19.21942, 10.54797), box(0.1, 19.21942, 2.54797, 16.1, 26.21942, 11.54797), box(-0.1, -0.03327, 2.99477, 5.9, 5.96673, 15.99477));
            case NORTH ->
                Shapes.or(box(-0.1, -0.03327, 0.00523, 5.9, 5.96673, 13.00523), box(-0.1, 7.21942, 5.45203, 15.9, 19.21942, 14.45203), box(-0.1, 19.21942, 4.45203, 15.9, 26.21942, 13.45203), box(10.1, -0.03327, 0.00523, 16.1, 5.96673, 13.00523));
            case EAST ->
                Shapes.or(box(2.99477, -0.03327, -0.1, 15.99477, 5.96673, 5.9), box(1.54797, 7.21942, -0.1, 10.54797, 19.21942, 15.9), box(2.54797, 19.21942, -0.1, 11.54797, 26.21942, 15.9), box(2.99477, -0.03327, 10.1, 15.99477, 5.96673, 16.1));
            case WEST ->
                Shapes.or(box(0.00523, -0.03327, 10.1, 13.00523, 5.96673, 16.1), box(5.45203, 7.21942, 0.1, 14.45203, 19.21942, 16.1), box(4.45203, 19.21942, 0.1, 13.45203, 26.21942, 16.1), box(0.00523, -0.03327, -0.1, 13.00523, 5.96673, 5.9));
        };
    }
}
