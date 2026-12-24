package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.minecraft.world.level.block.Block.box;

/** Shape coordinates from the corresponding Butchery 4.9 blocks. */
final class AmphibiousShapes {
    private AmphibiousShapes() {}

    static VoxelShape axolotl(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 0.1, 3.25, 12.25, 4.1, 11.25);
            case NORTH -> box(3.75, 0.1, 4.75, 13.75, 4.1, 12.75);
            case EAST -> box(3.25, 0.1, 3.75, 11.25, 4.1, 13.75);
            case WEST -> box(4.75, 0.1, 2.25, 12.75, 4.1, 12.25);
        };
    }

    static VoxelShape drainedAxolotl(BlockState state) {
        if (state.getValue(AXOLOTL_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        if (state.getValue(AXOLOTL_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        if (state.getValue(AXOLOTL_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        if (state.getValue(AXOLOTL_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 0.1, 3.25, 12.25, 4.1, 11.25);
            case NORTH -> box(3.75, 0.1, 4.75, 13.75, 4.1, 12.75);
            case EAST -> box(3.25, 0.1, 3.75, 11.25, 4.1, 13.75);
            case WEST -> box(4.75, 0.1, 2.25, 12.75, 4.1, 12.25);
        };
    }

    static VoxelShape axolotlHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 5.5, 12, 5, 10.5);
            case NORTH -> box(4, 0, 5.5, 12, 5, 10.5);
            case EAST -> box(5.5, 0, 4, 10.5, 5, 12);
            case WEST -> box(5.5, 0, 4, 10.5, 5, 12);
        };
    }

    static VoxelShape axolotlMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape axolotlSkeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(5.75, -3.5, 2.95, 9.75, 6.5, 10.95);
                case NORTH -> box(6.25, -3.5, 5.05, 10.25, 6.5, 13.05);
                case EAST -> box(2.95, -3.5, 6.25, 10.95, 6.5, 10.25);
                case WEST -> box(5.05, -3.5, 5.75, 13.05, 6.5, 9.75);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2.25, 0.1, 3.25, 12.25, 4.1, 11.25);
            case NORTH -> box(3.75, 0.1, 4.75, 13.75, 4.1, 12.75);
            case EAST -> box(3.25, 0.1, 3.75, 11.25, 4.1, 13.75);
            case WEST -> box(4.75, 0.1, 2.25, 12.75, 4.1, 12.25);
        };
    }

    static VoxelShape frog(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.425, 2.69795, 8.08295, 11.425, 11.69795, 13.08295);
                case NORTH -> box(4.575, 2.69795, 2.91705, 11.575, 11.69795, 7.91705);
                case EAST -> box(8.08295, 2.69795, 4.575, 13.08295, 11.69795, 11.575);
                case WEST -> box(2.91705, 2.69795, 4.425, 7.91705, 11.69795, 11.425);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.5, 0.125, 4, 11.5, 5.125, 13);
            case NORTH -> box(4.5, 0.125, 3, 11.5, 5.125, 12);
            case EAST -> box(4, 0.125, 4.5, 13, 5.125, 11.5);
            case WEST -> box(3, 0.125, 4.5, 12, 5.125, 11.5);
        };
    }

    static VoxelShape drainedFrog(BlockState state) {
        if (state.getValue(FROG_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.425, 2.69795, 8.08295, 11.425, 11.69795, 13.08295);
                case NORTH -> box(4.575, 2.69795, 2.91705, 11.575, 11.69795, 7.91705);
                case EAST -> box(8.08295, 2.69795, 4.575, 13.08295, 11.69795, 11.575);
                case WEST -> box(2.91705, 2.69795, 4.425, 7.91705, 11.69795, 11.425);
            };
        }
        if (state.getValue(FROG_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1.6, 0, 0, 17.4, 2, 16), box(4.4, 2.05, 4, 11.4, 6.05, 13));
                case NORTH -> Shapes.or(box(-1.4, 0, 0, 17.6, 2, 16), box(4.6, 2.05, 3, 11.6, 6.05, 12));
                case EAST -> Shapes.or(box(0, 0, -1.4, 16, 2, 17.6), box(4, 2.05, 4.6, 13, 6.05, 11.6));
                case WEST -> Shapes.or(box(0, 0, -1.6, 16, 2, 17.4), box(3, 2.05, 4.4, 12, 6.05, 11.4));
            };
        }
        if (state.getValue(FROG_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1.6, 0, 0, 17.4, 2, 16), box(4.4, 2.05, 4, 11.4, 6.05, 13));
                case NORTH -> Shapes.or(box(-1.4, 0, 0, 17.6, 2, 16), box(4.6, 2.05, 3, 11.6, 6.05, 12));
                case EAST -> Shapes.or(box(0, 0, -1.4, 16, 2, 17.6), box(4, 2.05, 4.6, 13, 6.05, 11.6));
                case WEST -> Shapes.or(box(0, 0, -1.6, 16, 2, 17.4), box(3, 2.05, 4.4, 12, 6.05, 11.4));
            };
        }
        if (state.getValue(FROG_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1.6, 0, 0, 17.4, 2, 16), box(4.4, 2.05, 4, 11.4, 6.05, 13));
                case NORTH -> Shapes.or(box(-1.4, 0, 0, 17.6, 2, 16), box(4.6, 2.05, 3, 11.6, 6.05, 12));
                case EAST -> Shapes.or(box(0, 0, -1.4, 16, 2, 17.6), box(4, 2.05, 4.6, 13, 6.05, 11.6));
                case WEST -> Shapes.or(box(0, 0, -1.6, 16, 2, 17.4), box(3, 2.05, 4.4, 12, 6.05, 11.4));
            };
        }
        if (state.getValue(FROG_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1.6, 0, 0, 17.4, 2, 16), box(4.4, 2.05, 4, 11.4, 6.05, 13));
                case NORTH -> Shapes.or(box(-1.4, 0, 0, 17.6, 2, 16), box(4.6, 2.05, 3, 11.6, 6.05, 12));
                case EAST -> Shapes.or(box(0, 0, -1.4, 16, 2, 17.6), box(4, 2.05, 4.6, 13, 6.05, 11.6));
                case WEST -> Shapes.or(box(0, 0, -1.6, 16, 2, 17.4), box(3, 2.05, 4.4, 12, 6.05, 11.4));
            };
        }
        if (state.getValue(FROG_STAGE) == 6) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(-1.6, 0, 0, 17.4, 2, 16), box(4.4, 2.05, 4, 11.4, 6.05, 13));
                case NORTH -> Shapes.or(box(-1.4, 0, 0, 17.6, 2, 16), box(4.6, 2.05, 3, 11.6, 6.05, 12));
                case EAST -> Shapes.or(box(0, 0, -1.4, 16, 2, 17.6), box(4, 2.05, 4.6, 13, 6.05, 11.6));
                case WEST -> Shapes.or(box(0, 0, -1.6, 16, 2, 17.4), box(3, 2.05, 4.4, 12, 6.05, 11.4));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.5, 0.125, 4, 11.5, 5.125, 13);
            case NORTH -> box(4.5, 0.125, 3, 11.5, 5.125, 12);
            case EAST -> box(4, 0.125, 4.5, 13, 5.125, 11.5);
            case WEST -> box(3, 0.125, 4.5, 12, 5.125, 11.5);
        };
    }

    static VoxelShape metalTray(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(-1.6, 0, 0, 17.4, 2, 16);
            case NORTH -> box(-1.4, 0, 0, 17.6, 2, 16);
            case EAST -> box(0, 0, -1.4, 16, 2, 17.6);
            case WEST -> box(0, 0, -1.6, 16, 2, 17.4);
        };
    }

    static VoxelShape turtle(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1.99925, 3.07843, -2.05017, 18.00075, 9.07843, 16.94983), box(-0.99925, 0.07843, 1.94983, 17.00075, 4.07843, 12.94983));
            case NORTH -> Shapes.or(box(-2.00075, 3.07843, -0.94983, 17.99925, 9.07843, 18.05017), box(-1.00075, 0.07843, 3.05017, 16.99925, 4.07843, 14.05017));
            case EAST -> Shapes.or(box(-2.05017, 3.07843, -2.00075, 16.94983, 9.07843, 17.99925), box(1.94983, 0.07843, -1.00075, 12.94983, 4.07843, 16.99925));
            case WEST -> Shapes.or(box(-0.94983, 3.07843, -1.99925, 18.05017, 9.07843, 18.00075), box(3.05017, 0.07843, -0.99925, 14.05017, 4.07843, 17.00075));
        };
    }

    static VoxelShape drainedTurtle(BlockState state) {
        if (state.getValue(TURTLE_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 6) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 8) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        if (state.getValue(TURTLE_STAGE) == 17) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(2.475, -0.38925, 6.14408, 13.475, 17.61075, 10.14408), box(-1.525, -1.38925, 9.14408, 17.475, 18.61075, 15.14408));
                case NORTH -> Shapes.or(box(2.525, -0.38925, 5.85592, 13.525, 17.61075, 9.85592), box(-1.475, -1.38925, 0.85592, 17.525, 18.61075, 6.85592));
                case EAST -> Shapes.or(box(6.14408, -0.38925, 2.525, 10.14408, 17.61075, 13.525), box(9.14408, -1.38925, -1.475, 15.14408, 18.61075, 17.525));
                case WEST -> Shapes.or(box(5.85592, -0.38925, 2.475, 9.85592, 17.61075, 13.475), box(0.85592, -1.38925, -1.525, 6.85592, 18.61075, 17.475));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1.99925, 3.07843, -2.05017, 18.00075, 9.07843, 16.94983), box(-0.99925, 0.07843, 1.94983, 17.00075, 4.07843, 12.94983));
            case NORTH -> Shapes.or(box(-2.00075, 3.07843, -0.94983, 17.99925, 9.07843, 18.05017), box(-1.00075, 0.07843, 3.05017, 16.99925, 4.07843, 14.05017));
            case EAST -> Shapes.or(box(-2.05017, 3.07843, -2.00075, 16.94983, 9.07843, 17.99925), box(1.94983, 0.07843, -1.00075, 12.94983, 4.07843, 16.99925));
            case WEST -> Shapes.or(box(-0.94983, 3.07843, -1.99925, 18.05017, 9.07843, 18.00075), box(3.05017, 0.07843, -0.99925, 14.05017, 4.07843, 17.00075));
        };
    }

    static VoxelShape turtleHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4.73077, 0.22284, 4.64983, 10.73077, 5.22284, 10.64983);
            case NORTH -> box(5.26923, 0.22284, 5.35017, 11.26923, 5.22284, 11.35017);
            case EAST -> box(4.64983, 0.22284, 5.26923, 10.64983, 5.22284, 11.26923);
            case WEST -> box(5.35017, 0.22284, 4.73077, 11.35017, 5.22284, 10.73077);
        };
    }

    static VoxelShape turtleMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape emptyShell(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-1.99925, 3.07843, -2.05017, 18.00075, 9.07843, 16.94983), box(-0.99925, 0.07843, 1.94983, 17.00075, 4.07843, 12.94983));
            case NORTH -> Shapes.or(box(-2.00075, 3.07843, -0.94983, 17.99925, 9.07843, 18.05017), box(-1.00075, 0.07843, 3.05017, 16.99925, 4.07843, 14.05017));
            case EAST -> Shapes.or(box(-2.05017, 3.07843, -2.00075, 16.94983, 9.07843, 17.99925), box(1.94983, 0.07843, -1.00075, 12.94983, 4.07843, 16.99925));
            case WEST -> Shapes.or(box(-0.94983, 3.07843, -1.99925, 18.05017, 9.07843, 18.00075), box(3.05017, 0.07843, -0.99925, 14.05017, 4.07843, 17.00075));
        };
    }
}

