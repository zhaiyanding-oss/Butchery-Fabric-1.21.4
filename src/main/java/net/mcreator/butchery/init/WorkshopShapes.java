package net.mcreator.butchery.init;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.mcreator.butchery.block.AnimalPartsBlock.DRAINED_STAGE;
import static net.mcreator.butchery.block.AnimalPartsBlock.FACING;
import static net.mcreator.butchery.block.AnimalPartsBlock.RAW_STAGE;
import static net.mcreator.butchery.block.WorkshopFixtures.*;
import static net.minecraft.world.level.block.Block.box;

/** Selection boxes retained from the original workshop blocks. */
final class WorkshopShapes {
    private WorkshopShapes() {}

    static VoxelShape canopyBlack(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 8, 16);
            case NORTH -> box(0, 0, 0, 16, 8, 16);
            case EAST -> box(0, 0, 0, 16, 8, 16);
            case WEST -> box(0, 0, 0, 16, 8, 16);
        };
    }

    static VoxelShape basin(BlockState state) {
        if (state.getValue(BASIN_STAGE) == 1) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 2) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 3) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 4) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 5) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 6) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        if (state.getValue(BASIN_STAGE) == 7) {
            return switch (state.getValue(FACING)) {
                default -> Shapes.or(box(14, 3, 0, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 2, 12, 16), box(2, 3, 14, 14, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 0, 2, 14, 3, 14));
                case NORTH -> Shapes.or(box(0, 3, 0, 2, 12, 16), box(2, 3, 2, 14, 4, 14), box(14, 3, 0, 16, 12, 16), box(2, 3, 0, 14, 12, 2), box(2, 3, 14, 14, 12, 16), box(2, 0, 2, 14, 3, 14));
                case EAST -> Shapes.or(box(0, 3, 0, 16, 12, 2), box(2, 3, 2, 14, 4, 14), box(0, 3, 14, 16, 12, 16), box(14, 3, 2, 16, 12, 14), box(0, 3, 2, 2, 12, 14), box(2, 0, 2, 14, 3, 14));
                case WEST -> Shapes.or(box(0, 3, 14, 16, 12, 16), box(2, 3, 2, 14, 4, 14), box(0, 3, 0, 16, 12, 2), box(0, 3, 2, 2, 12, 14), box(14, 3, 2, 16, 12, 14), box(2, 0, 2, 14, 3, 14));
            };
        }
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 12, 16);
            case NORTH -> box(0, 0, 0, 16, 12, 16);
            case EAST -> box(0, 0, 0, 16, 12, 16);
            case WEST -> box(0, 0, 0, 16, 12, 16);
        };
    }

    static VoxelShape skinRack(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(-0.5004, 0, 1.4, 16.4998, 5, 14.9), box(-0.5004, 5, 3.4, 16.4998, 10, 12.9), box(-0.5004, 10, 5.4, 16.4998, 15, 10.9));
            case NORTH -> Shapes.or(box(-0.4998, 0, 1.1, 16.5004, 5, 14.6), box(-0.4998, 5, 3.1, 16.5004, 10, 12.6), box(-0.4998, 10, 5.1, 16.5004, 15, 10.6));
            case EAST -> Shapes.or(box(1.4, 0, -0.4998, 14.9, 5, 16.5004), box(3.4, 5, -0.4998, 12.9, 10, 16.5004), box(5.4, 10, -0.4998, 10.9, 15, 16.5004));
            case WEST -> Shapes.or(box(1.1, 0, -0.5004, 14.6, 5, 16.4998), box(3.1, 5, -0.5004, 12.6, 10, 16.4998), box(5.1, 10, -0.5004, 10.6, 15, 16.4998));
        };
    }

    static VoxelShape cashRegisterBlock(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(2, 0.00373, 2.98914, 14, 3.00373, 12.98914), box(2, 3.00373, 2.98914, 14, 7.00373, 8.98914), box(2, 7.00373, 2.98914, 14, 11.00373, 6.98914));
            case NORTH -> Shapes.or(box(2, 0.00373, 3.01086, 14, 3.00373, 13.01086), box(2, 3.00373, 7.01086, 14, 7.00373, 13.01086), box(2, 7.00373, 9.01086, 14, 11.00373, 13.01086));
            case EAST -> Shapes.or(box(2.98914, 0.00373, 2, 12.98914, 3.00373, 14), box(2.98914, 3.00373, 2, 8.98914, 7.00373, 14), box(2.98914, 7.00373, 2, 6.98914, 11.00373, 14));
            case WEST -> Shapes.or(box(3.01086, 0.00373, 2, 13.01086, 3.00373, 14), box(7.01086, 3.00373, 2, 13.01086, 7.00373, 14), box(9.01086, 7.00373, 2, 13.01086, 11.00373, 14));
        };
    }

    static VoxelShape jar(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(4, 0.1, 3.999, 12, 9.1, 12);
            case NORTH -> box(4, 0.1, 4, 12, 9.1, 12.001);
            case EAST -> box(3.999, 0.1, 4, 12, 9.1, 12);
            case WEST -> box(4, 0.1, 4, 12.001, 9.1, 12);
        };
    }

    static VoxelShape butcherStatue(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(4, 23, 3.8, 12, 31, 11.8), box(2, -1, 3, 14, 1, 13), box(4, 1, 5.8, 12, 23, 9.8));
            case NORTH -> Shapes.or(box(4, 23, 4.2, 12, 31, 12.2), box(2, -1, 3, 14, 1, 13), box(4, 1, 6.2, 12, 23, 10.2));
            case EAST -> Shapes.or(box(3.8, 23, 4, 11.8, 31, 12), box(3, -1, 2, 13, 1, 14), box(5.8, 1, 4, 9.8, 23, 12));
            case WEST -> Shapes.or(box(4.2, 23, 4, 12.2, 31, 12), box(3, -1, 2, 13, 1, 14), box(6.2, 1, 4, 10.2, 23, 12));
        };
    }

    static VoxelShape plasticSheet(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0.5, 16, 16, 1.5);
            case NORTH -> box(0, 0, 14.5, 16, 16, 15.5);
            case EAST -> box(0.5, 0, 0, 1.5, 16, 16);
            case WEST -> box(14.5, 0, 0, 15.5, 16, 16);
        };
    }

    static VoxelShape plasticSheetCorner(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> Shapes.or(box(1, 0, 0, 16, 16, 1), box(0, 0, 0, 1, 16, 16));
            case NORTH -> Shapes.or(box(0, 0, 15, 15, 16, 16), box(15, 0, 0, 16, 16, 16));
            case EAST -> Shapes.or(box(0, 0, 0, 1, 16, 15), box(0, 0, 15, 16, 16, 16));
            case WEST -> Shapes.or(box(15, 0, 1, 16, 16, 16), box(0, 0, 0, 16, 16, 1));
        };
    }

    static VoxelShape clingFilm(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 3, 16);
            case NORTH -> box(0, 0, 0, 16, 3, 16);
            case EAST -> box(0, 0, 0, 16, 3, 16);
            case WEST -> box(0, 0, 0, 16, 3, 16);
        };
    }

    static VoxelShape photos(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0, 0, 16, 1, 16);
            case NORTH -> box(0, 0, 0, 16, 1, 16);
            case EAST -> box(0, 0, 0, 16, 1, 16);
            case WEST -> box(0, 0, 0, 16, 1, 16);
        };
    }

    static VoxelShape saltFormationMiddle(BlockState state) {
        return box(6, 0, 6, 10, 8, 10);
    }

    static VoxelShape bloodSplatter(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> switch (state.getValue(FACE)) {
                case FLOOR -> box(0, 0, 0, 16, 0.2, 16);
                case WALL -> box(0, 0, 0, 16, 16, 0.2);
                case CEILING -> box(0, 15.8, 0, 16, 16, 16);
            };
            case NORTH -> switch (state.getValue(FACE)) {
                case FLOOR -> box(0, 0, 0, 16, 0.2, 16);
                case WALL -> box(0, 0, 15.8, 16, 16, 16);
                case CEILING -> box(0, 15.8, 0, 16, 16, 16);
            };
            case EAST -> switch (state.getValue(FACE)) {
                case FLOOR -> box(0, 0, 0, 16, 0.2, 16);
                case WALL -> box(0, 0, 0, 0.2, 16, 16);
                case CEILING -> box(0, 15.8, 0, 16, 16, 16);
            };
            case WEST -> switch (state.getValue(FACE)) {
                case FLOOR -> box(0, 0, 0, 16, 0.2, 16);
                case WALL -> box(15.8, 0, 0, 16, 16, 16);
                case CEILING -> box(0, 15.8, 0, 16, 16, 16);
            };
        };
    }

    static VoxelShape rawSausages(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(2, 0, 6, 14, 16, 10);
            case NORTH -> box(2, 0, 6, 14, 16, 10);
            case EAST -> box(6, 0, 2, 10, 16, 14);
            case WEST -> box(6, 0, 2, 10, 16, 14);
        };
    }

    static VoxelShape emptyDragonTrimmedHeadMount(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, -5, 0, 16, 15, 3);
            case NORTH -> box(0, -5, 13, 16, 15, 16);
            case EAST -> box(0, -5, 0, 3, 15, 16);
            case WEST -> box(13, -5, 0, 16, 15, 16);
        };
    }

    static VoxelShape wardenHead(BlockState state) {
        return switch (state.getValue(FACING)) {
            default -> box(0, 0.025, 3, 16, 16.025, 13);
            case NORTH -> box(0, 0.025, 3, 16, 16.025, 13);
            case EAST -> box(3, 0.025, 0, 13, 16.025, 16);
            case WEST -> box(3, 0.025, 0, 13, 16.025, 16);
        };
    }
}
