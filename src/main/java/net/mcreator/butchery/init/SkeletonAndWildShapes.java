package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.minecraft.world.level.block.Block.box;

final class SkeletonAndWildShapes {
    private SkeletonAndWildShapes() {}

    static VoxelShape skeleton(BlockState state) {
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

    static VoxelShape piglinSkeleton(BlockState state) {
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

    static VoxelShape skeletonCorpse(BlockState state) {
        if (state.getValue(FOUR_CUT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4, 2.025, 1.825, 12, 14.025, 5.825);
            case NORTH -> box(4, 2.025, 10.175, 12, 14.025, 14.175);
            case EAST -> box(1.825, 2.025, 4, 5.825, 14.025, 12);
            case WEST -> box(10.175, 2.025, 4, 14.175, 14.025, 12);
        };
    }

    static VoxelShape skeletonHeadMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape strayCorpse(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4, 7.025, 6.825, 12, 19.025, 10.825);
                case NORTH -> box(4, 7.025, 5.175, 12, 19.025, 9.175);
                case EAST -> box(6.825, 7.025, 4, 10.825, 19.025, 12);
                case WEST -> box(5.175, 7.025, 4, 9.175, 19.025, 12);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4, 2.025, 1.825, 12, 14.025, 5.825);
            case NORTH -> box(4, 2.025, 10.175, 12, 14.025, 14.175);
            case EAST -> box(1.825, 2.025, 4, 5.825, 14.025, 12);
            case WEST -> box(10.175, 2.025, 4, 14.175, 14.025, 12);
        };
    }

    static VoxelShape strayHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 4, 12, 8, 12);
            case NORTH -> box(4, 0, 4, 12, 8, 12);
            case EAST -> box(4, 0, 4, 12, 8, 12);
            case WEST -> box(4, 0, 4, 12, 8, 12);
        };
    }

    static VoxelShape witchCorpse(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 4, 2, 11.999, 16, 8);
            case NORTH -> box(4.001, 4, 8, 11.999, 16, 14);
            case EAST -> box(2, 4, 4.001, 8, 16, 11.999);
            case WEST -> box(8, 4, 4.001, 14, 16, 11.999);
        };
    }

    static VoxelShape drainedWitchCorpse(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(4.001, 7.1, 6, 11.999, 19.1, 12);
                case NORTH -> box(4.001, 7.1, 4, 11.999, 19.1, 10);
                case EAST -> box(6, 7.1, 4.001, 12, 19.1, 11.999);
                case WEST -> box(4, 7.1, 4.001, 10, 19.1, 11.999);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 4, 2, 11.999, 16, 8);
            case NORTH -> box(4.001, 4, 8, 11.999, 16, 14);
            case EAST -> box(2, 4, 4.001, 8, 16, 11.999);
            case WEST -> box(8, 4, 4.001, 14, 16, 11.999);
        };
    }

    static VoxelShape witchHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4.001, 0, 4.025, 12.001, 10, 12.025);
            case NORTH -> box(3.999, 0, 3.975, 11.999, 10, 11.975);
            case EAST -> box(4.025, 0, 3.999, 12.025, 10, 11.999);
            case WEST -> box(3.975, 0, 4.001, 11.975, 10, 12.001);
        };
    }

    static VoxelShape guardianCarcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2, -7.4, 0, 14, 4.6, 12);
                case NORTH -> box(2, -7.4, 4, 14, 4.6, 16);
                case EAST -> box(0, -7.4, 2, 12, 4.6, 14);
                case WEST -> box(4, -7.4, 2, 16, 4.6, 14);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2, 2, 2, 14, 14, 14);
            case NORTH -> box(2, 2, 2, 14, 14, 14);
            case EAST -> box(2, 2, 2, 14, 14, 14);
            case WEST -> box(2, 2, 2, 14, 14, 14);
        };
    }

    static VoxelShape drainedGuardianCarcass(BlockState state) {
        if (state.getValue(FOUR_CUT_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(2, -7.4, 0, 14, 4.6, 12);
                case NORTH -> box(2, -7.4, 4, 14, 4.6, 16);
                case EAST -> box(0, -7.4, 2, 12, 4.6, 14);
                case WEST -> box(4, -7.4, 2, 16, 4.6, 14);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(2, -7.4, 0, 14, 4.6, 12);
                case NORTH -> box(2, -7.4, 4, 14, 4.6, 16);
                case EAST -> box(0, -7.4, 2, 12, 4.6, 14);
                case WEST -> box(4, -7.4, 2, 16, 4.6, 14);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(2, -7.4, 0, 14, 4.6, 12);
                case NORTH -> box(2, -7.4, 4, 14, 4.6, 16);
                case EAST -> box(0, -7.4, 2, 12, 4.6, 14);
                case WEST -> box(4, -7.4, 2, 16, 4.6, 14);
            };
        }
        if (state.getValue(FOUR_CUT_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(2, -7.4, 0, 14, 4.6, 12);
                case NORTH -> box(2, -7.4, 4, 14, 4.6, 16);
                case EAST -> box(0, -7.4, 2, 12, 4.6, 14);
                case WEST -> box(4, -7.4, 2, 16, 4.6, 14);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(2, 2, 2, 14, 14, 14);
            case NORTH -> box(2, 2, 2, 14, 14, 14);
            case EAST -> box(2, 2, 2, 14, 14, 14);
            case WEST -> box(2, 2, 2, 14, 14, 14);
        };
    }

    static VoxelShape phantomCarcass(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(10.5, 3.48171, 6.29153, 16.5, 12.48171, 8.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH ->
                    Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(-0.5, 3.48171, 7.70847, 5.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST ->
                    Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, -0.5, 8.29153, 12.48171, 5.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST ->
                    Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, 10.5, 9.70847, 12.48171, 16.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.5, 0.05, 4, 10.5, 3.05, 13), box(10.5, 0.05, 4, 16.5, 2.05, 13), box(-0.5, 0.05, 4, 5.5, 2.05, 13));
            case NORTH -> Shapes.or(box(5.5, 0.05, 3, 10.5, 3.05, 12), box(-0.5, 0.05, 3, 5.5, 2.05, 12), box(10.5, 0.05, 3, 16.5, 2.05, 12));
            case EAST -> Shapes.or(box(4, 0.05, 5.5, 13, 3.05, 10.5), box(4, 0.05, -0.5, 13, 2.05, 5.5), box(4, 0.05, 10.5, 13, 2.05, 16.5));
            case WEST -> Shapes.or(box(3, 0.05, 5.5, 12, 3.05, 10.5), box(3, 0.05, 10.5, 12, 2.05, 16.5), box(3, 0.05, -0.5, 12, 2.05, 5.5));
        };
    }

    static VoxelShape drainedPhantomCarcass(BlockState state) {
        if (state.getValue(PHANTOM_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(10.5, 3.48171, 6.29153, 16.5, 12.48171, 8.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH ->
                    Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(-0.5, 3.48171, 7.70847, 5.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST ->
                    Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, -0.5, 8.29153, 12.48171, 5.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST ->
                    Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, 10.5, 9.70847, 12.48171, 16.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(10.5, 3.48171, 6.29153, 16.5, 12.48171, 8.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH ->
                    Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(-0.5, 3.48171, 7.70847, 5.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST ->
                    Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, -0.5, 8.29153, 12.48171, 5.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST ->
                    Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, 10.5, 9.70847, 12.48171, 16.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(10.5, 3.48171, 6.29153, 16.5, 12.48171, 8.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH ->
                    Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(-0.5, 3.48171, 7.70847, 5.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST ->
                    Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, -0.5, 8.29153, 12.48171, 5.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST ->
                    Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, 10.5, 9.70847, 12.48171, 16.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(10.5, 3.48171, 6.29153, 16.5, 12.48171, 8.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH ->
                    Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(-0.5, 3.48171, 7.70847, 5.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST ->
                    Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, -0.5, 8.29153, 12.48171, 5.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST ->
                    Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, 10.5, 9.70847, 12.48171, 16.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(-0.5, 3.48171, 6.29153, 5.5, 12.48171, 8.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH -> Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(10.5, 3.48171, 7.70847, 16.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST -> Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.29153, 3.48171, 10.5, 8.29153, 12.48171, 16.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST -> Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.70847, 3.48171, -0.5, 9.70847, 12.48171, 5.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 6) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 3.48171, 6.29153, 10.5, 12.48171, 9.29153), box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945));
                case NORTH -> Shapes.or(box(5.5, 3.48171, 6.70847, 10.5, 12.48171, 9.70847), box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055));
                case EAST -> Shapes.or(box(6.29153, 3.48171, 5.5, 9.29153, 12.48171, 10.5), box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5));
                case WEST -> Shapes.or(box(6.70847, 3.48171, 5.5, 9.70847, 12.48171, 10.5), box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5));
            };
        }
        if (state.getValue(PHANTOM_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> box(6.5, 12.46765, 6.28945, 9.5, 18.46765, 8.28945);
                case NORTH -> box(6.5, 12.46765, 7.71055, 9.5, 18.46765, 9.71055);
                case EAST -> box(6.28945, 12.46765, 6.5, 8.28945, 18.46765, 9.5);
                case WEST -> box(7.71055, 12.46765, 6.5, 9.71055, 18.46765, 9.5);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(5.5, 0.05, 4, 10.5, 3.05, 13), box(10.5, 0.05, 4, 16.5, 2.05, 13), box(-0.5, 0.05, 4, 5.5, 2.05, 13));
            case NORTH -> Shapes.or(box(5.5, 0.05, 3, 10.5, 3.05, 12), box(-0.5, 0.05, 3, 5.5, 2.05, 12), box(10.5, 0.05, 3, 16.5, 2.05, 12));
            case EAST -> Shapes.or(box(4, 0.05, 5.5, 13, 3.05, 10.5), box(4, 0.05, -0.5, 13, 2.05, 5.5), box(4, 0.05, 10.5, 13, 2.05, 16.5));
            case WEST -> Shapes.or(box(3, 0.05, 5.5, 12, 3.05, 10.5), box(3, 0.05, 10.5, 12, 2.05, 16.5), box(3, 0.05, -0.5, 12, 2.05, 5.5));
        };
    }

    static VoxelShape phantomHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4.5, 0.00502, 5.50209, 11.5, 3.00502, 10.50209);
            case NORTH -> box(4.5, 0.00502, 5.49791, 11.5, 3.00502, 10.49791);
            case EAST -> box(5.50209, 0.00502, 4.5, 10.50209, 3.00502, 11.5);
            case WEST -> box(5.49791, 0.00502, 4.5, 10.49791, 3.00502, 11.5);
        };
    }

    static VoxelShape endermanCarcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 2, 2, 12, 14, 6);
            case NORTH -> box(4, 2, 10, 12, 14, 14);
            case EAST -> box(2, 2, 4, 6, 14, 12);
            case WEST -> box(10, 2, 4, 14, 14, 12);
        };
    }

    static VoxelShape drainedEndermanCarcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 2, 2, 12, 14, 6);
            case NORTH -> box(4, 2, 10, 12, 14, 14);
            case EAST -> box(2, 2, 4, 6, 14, 12);
            case WEST -> box(10, 2, 4, 14, 14, 12);
        };
    }

    static VoxelShape hangingEndermanCarcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 6, 12, 12, 10);
            case NORTH -> box(4, 0, 6, 12, 12, 10);
            case EAST -> box(6, 0, 4, 10, 12, 12);
            case WEST -> box(6, 0, 4, 10, 12, 12);
        };
    }

    static VoxelShape hangingDrainedEndermanCarcass(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 6, 12, 12, 10);
            case NORTH -> box(4, 0, 6, 12, 12, 10);
            case EAST -> box(6, 0, 4, 10, 12, 12);
            case WEST -> box(6, 0, 4, 10, 12, 12);
        };
    }

    static VoxelShape endermanHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 4, 12, 8, 12);
            case NORTH -> box(4, 0, 4, 12, 8, 12);
            case EAST -> box(4, 0, 4, 12, 8, 12);
            case WEST -> box(4, 0, 4, 12, 8, 12);
        };
    }

    static VoxelShape cowMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape pigMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape sheepMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape chickenMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape rabbitMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }
}
