package net.mcreator.butchery.init;

import net.mcreator.butchery.block.ArthropodCarcassBlock;
import net.mcreator.butchery.block.ArthropodCarcassBlock.Spider;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.*;
import static net.minecraft.world.level.block.Block.box;

/** Shape coordinates from the corresponding Butchery 4.9 blocks. */
final class HostileShapes {
    private HostileShapes() {}

    static VoxelShape spider(BlockState state) {
        if (state.getValue(Spider.STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(5.62724, 0.075, 5.92724, 10.12724, 4.575, 10.42724);
            case NORTH -> box(5.87276, 0.075, 5.57276, 10.37276, 4.575, 10.07276);
            case EAST -> box(5.92724, 0.075, 5.87276, 10.42724, 4.575, 10.37276);
            case WEST -> box(5.57276, 0.075, 5.62724, 10.07276, 4.575, 10.12724);
        };
    }

    static VoxelShape spiderHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0, 4, 12, 8, 12);
            case NORTH -> box(4, 0, 4, 12, 8, 12);
            case EAST -> box(4, 0, 4, 12, 8, 12);
            case WEST -> box(4, 0, 4, 12, 8, 12);
        };
    }

    static VoxelShape spiderMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape caveSpider(BlockState state) {
        if (state.getValue(Spider.STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        if (state.getValue(Spider.STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.2, 20, 8, 10.7, 24.5, 12), box(5.8, 12.5, 6.8, 10.3, 19.3, 10.8), box(4.2, 5.3, 6, 11.7, 14.3, 14.8));
                case NORTH -> Shapes.or(box(5.3, 20, 4, 10.8, 24.5, 8), box(5.7, 12.5, 5.2, 10.2, 19.3, 9.2), box(4.3, 5.3, 1.2, 11.8, 14.3, 10));
                case EAST -> Shapes.or(box(8, 20, 5.3, 12, 24.5, 10.8), box(6.8, 12.5, 5.7, 10.8, 19.3, 10.2), box(6, 5.3, 4.3, 14.8, 14.3, 11.8));
                case WEST -> Shapes.or(box(4, 20, 5.2, 8, 24.5, 10.7), box(5.2, 12.5, 5.8, 9.2, 19.3, 10.3), box(1.2, 5.3, 4.2, 10, 14.3, 11.7));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(5.62724, 0.075, 5.92724, 10.12724, 4.575, 10.42724);
            case NORTH -> box(5.87276, 0.075, 5.57276, 10.37276, 4.575, 10.07276);
            case EAST -> box(5.92724, 0.075, 5.87276, 10.42724, 4.575, 10.37276);
            case WEST -> box(5.57276, 0.075, 5.62724, 10.07276, 4.575, 10.12724);
        };
    }

    static VoxelShape caveSpiderHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 4, 11, 6, 12);
            case NORTH -> box(5, 0, 4, 11, 6, 12);
            case EAST -> box(4, 0, 5, 12, 6, 11);
            case WEST -> box(4, 0, 5, 12, 6, 11);
        };
    }

    static VoxelShape caveSpiderMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }

    static VoxelShape silverfish(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(-0.5, 0, 5, 16.5, 5, 12);
            case NORTH -> box(-0.5, 0, 4, 16.5, 5, 11);
            case EAST -> box(5, 0, -0.5, 12, 5, 16.5);
            case WEST -> box(4, 0, -0.5, 11, 5, 16.5);
        };
    }

    static VoxelShape silverfishHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(6.45, 0, 7, 9.45, 2, 9);
            case NORTH -> box(6.55, 0, 7, 9.55, 2, 9);
            case EAST -> box(7, 0, 6.55, 9, 2, 9.55);
            case WEST -> box(7, 0, 6.45, 9, 2, 9.45);
        };
    }

    static VoxelShape silverfishMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 5, 11, 7, 10.3);
            case NORTH -> box(5, 0, 5.7, 11, 7, 11);
            case EAST -> box(5, 0, 5, 10.3, 7, 11);
            case WEST -> box(5.7, 0, 5, 11, 7, 11);
        };
    }

    static VoxelShape endermite(BlockState state) {
        if (state.getValue(ArthropodCarcassBlock.STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 11), box(10.5, 0, 6.5, 11.5, 3, 9.5), box(11.5, 0, 7.5, 12.5, 2, 8.5));
                case NORTH -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 11), box(4.5, 0, 6.5, 5.5, 3, 9.5), box(3.5, 0, 7.5, 4.5, 2, 8.5));
                case EAST -> Shapes.or(box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 4.5, 9.5, 3, 5.5), box(7.5, 0, 3.5, 8.5, 2, 4.5));
                case WEST -> Shapes.or(box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 10.5, 9.5, 3, 11.5), box(7.5, 0, 11.5, 8.5, 2, 12.5));
            };
        }
        if (state.getValue(ArthropodCarcassBlock.STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 11), box(10.5, 0, 6.5, 11.5, 3, 9.5));
                case NORTH -> Shapes.or(box(5.5, 0, 5, 10.5, 4, 11), box(4.5, 0, 6.5, 5.5, 3, 9.5));
                case EAST -> Shapes.or(box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 4.5, 9.5, 3, 5.5));
                case WEST -> Shapes.or(box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 10.5, 9.5, 3, 11.5));
            };
        }
        if (state.getValue(ArthropodCarcassBlock.STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(5.5, 0, 5, 10.5, 4, 11);
                case NORTH -> box(5.5, 0, 5, 10.5, 4, 11);
                case EAST -> box(5, 0, 5.5, 11, 4, 10.5);
                case WEST -> box(5, 0, 5.5, 11, 4, 10.5);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(3.5, 0, 6, 5.5, 3, 10), box(5.5, 0, 5, 10.5, 4, 11), box(10.5, 0, 6.5, 11.5, 3, 9.5), box(11.5, 0, 7.5, 12.5, 2, 8.5));
            case NORTH -> Shapes.or(box(10.5, 0, 6, 12.5, 3, 10), box(5.5, 0, 5, 10.5, 4, 11), box(4.5, 0, 6.5, 5.5, 3, 9.5), box(3.5, 0, 7.5, 4.5, 2, 8.5));
            case EAST -> Shapes.or(box(6, 0, 10.5, 10, 3, 12.5), box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 4.5, 9.5, 3, 5.5), box(7.5, 0, 3.5, 8.5, 2, 4.5));
            case WEST -> Shapes.or(box(6, 0, 3.5, 10, 3, 5.5), box(5, 0, 5.5, 11, 4, 10.5), box(6.5, 0, 10.5, 9.5, 3, 11.5), box(7.5, 0, 11.5, 8.5, 2, 12.5));
        };
    }

    static VoxelShape endermiteHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(6, 0, 7, 10, 3, 9);
            case NORTH -> box(6, 0, 7, 10, 3, 9);
            case EAST -> box(7, 0, 6, 9, 3, 10);
            case WEST -> box(7, 0, 6, 9, 3, 10);
        };
    }

    static VoxelShape endermiteMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(5, 0, 5, 11, 7, 10.3);
            case NORTH -> box(5, 0, 5.7, 11, 7, 11);
            case EAST -> box(5, 0, 5, 10.3, 7, 11);
            case WEST -> box(5.7, 0, 5, 11, 7, 11);
        };
    }

    static VoxelShape creeper(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(1.7, 0.25961, 4.04039, 13.7, 4.25961, 12.04039);
            case NORTH -> box(2.3, 0.25961, 3.95961, 14.3, 4.25961, 11.95961);
            case EAST -> box(4.04039, 0.25961, 2.3, 12.04039, 4.25961, 14.3);
            case WEST -> box(3.95961, 0.25961, 1.7, 11.95961, 4.25961, 13.7);
        };
    }

    static VoxelShape drainedCreeper(BlockState state) {
        if (state.getValue(DRAINED_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        if (state.getValue(DRAINED_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 2, 13, 7, 10);
            case NORTH -> box(3, 0, 6, 16, 7, 14);
            case EAST -> box(2, 0, 3, 10, 7, 16);
            case WEST -> box(6, 0, 0, 14, 7, 13);
        };
    }

    static VoxelShape creeperSkeleton(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> box(3.26442, 7.43269, 6.30289, 11.26442, 19.43269, 10.30289);
                case NORTH -> box(4.73558, 7.43269, 5.69711, 12.73558, 19.43269, 9.69711);
                case EAST -> box(6.30289, 7.43269, 4.73558, 10.30289, 19.43269, 12.73558);
                case WEST -> box(5.69711, 7.43269, 3.26442, 9.69711, 19.43269, 11.26442);
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(1.7, 0.25961, 4.04039, 13.7, 4.25961, 12.04039);
            case NORTH -> box(2.3, 0.25961, 3.95961, 14.3, 4.25961, 11.95961);
            case EAST -> box(4.04039, 0.25961, 2.3, 12.04039, 4.25961, 14.3);
            case WEST -> box(3.95961, 0.25961, 1.7, 11.95961, 4.25961, 13.7);
        };
    }

    static VoxelShape creeperMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(1, 0, 0, 15, 16, 4);
            case NORTH -> box(1, 0, 12, 15, 16, 16);
            case EAST -> box(0, 0, 1, 4, 16, 15);
            case WEST -> box(12, 0, 1, 16, 16, 15);
        };
    }
}

