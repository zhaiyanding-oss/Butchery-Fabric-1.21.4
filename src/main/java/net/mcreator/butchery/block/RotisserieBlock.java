package net.mcreator.butchery.block;

import net.mcreator.butchery.init.ButcheryModBlocks;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryRotisserie;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.util.StringRepresentable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class RotisserieBlock extends Block implements EntityBlock {
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 3);
    public static final EnumProperty<Meat> MEAT = EnumProperty.create("meat", Meat.class);
    public static final int EMPTY = 0;
    private static final int RAW = 1;
    private static final int COOKED = 2;
    private static final int BURNT = 3;
    private static final int COOK_TIME = 1800;

    public enum Meat implements StringRepresentable {
        PIG("pig"), COW("cow"), SHEEP("sheep");

        private final String id;
        Meat(String id) { this.id = id; }
        @Override public String getSerializedName() { return id; }

        private Block carcass(boolean drained) {
            return switch (this) {
                case PIG -> drained ? ButcheryModBlocks.DRAINED_PIG_CARCASS : ButcheryModBlocks.PIG_CARCASS;
                case COW -> drained ? ButcheryModBlocks.DRAINED_COW_CARCASS : ButcheryModBlocks.COW_CARCASS;
                case SHEEP -> drained ? ButcheryModBlocks.DRAINED_SHEEP_CARCASS : ButcheryModBlocks.SHEEP_CARCASS;
            };
        }
    }

    public RotisserieBlock(Properties properties) {
        super(properties.sound(SoundType.WOOD).strength(1, 10).noOcclusion().dynamicShape());
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(STAGE, EMPTY).setValue(MEAT, Meat.PIG));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, STAGE, MEAT);
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        VoxelShape support = switch (state.getValue(FACING)) {
            case NORTH -> Shapes.or(box(-15, -16, 0, -9, 14, 18), box(25, -16, 0, 31, 14, 18), box(-16, 8, 5.5, 32, 14, 11.5));
            case EAST -> Shapes.or(box(-2, -16, -15, 16, 14, -9), box(-2, -16, 25, 16, 14, 31), box(4.5, 8, -16, 10.5, 14, 32));
            case WEST -> Shapes.or(box(0, -16, 25, 18, 14, 31), box(0, -16, -15, 18, 14, -9), box(5.5, 8, -16, 11.5, 14, 32));
            default -> Shapes.or(box(25, -16, -2, 31, 14, 16), box(-15, -16, -2, -9, 14, 16), box(-16, 8, 4.5, 32, 14, 10.5));
        };
        if (state.getValue(STAGE) == EMPTY) return support;
        Meat meat = state.getValue(MEAT);
        if (meat != Meat.PIG) {
            boolean cow = meat == Meat.COW;
            int bottom = cow ? -3 : -1;
            int endPadding = cow ? 3 : 0;
            int side = cow ? 2 : 4;
            VoxelShape carcass = state.getValue(FACING).getAxis() == Direction.Axis.X
                ? box(side, bottom, -endPadding, 17 - side, 14, 16 + endPadding)
                : box(-endPadding, bottom, side, 16 + endPadding, 14, 17 - side);
            return Shapes.or(support, carcass);
        }
        VoxelShape pig = switch (state.getValue(FACING)) {
            case NORTH -> box(0.0527, 1.23717, 3.44153, 16.0527, 9.23717, 13.44153);
            case EAST -> box(2.55847, 1.23717, 0.0527, 12.55847, 9.23717, 16.0527);
            case WEST -> box(3.44153, 1.23717, -0.0527, 13.44153, 9.23717, 15.9473);
            default -> box(-0.0527, 1.23717, 2.55847, 15.9473, 9.23717, 12.55847);
        };
        return Shapes.or(support, pig);
    }

    public InteractionResult interact(BlockState state, Level level, BlockPos pos, Player player, ItemStack held) {
        int stage = state.getValue(STAGE);
        for (Meat meat : Meat.values()) {
            boolean drained = held.is(meat.carcass(true).asItem());
            if (!drained && !held.is(meat.carcass(false).asItem())) continue;
            if (level instanceof ServerLevel server) {
                if (stage != EMPTY) {
                    player.displayClientMessage(net.minecraft.network.chat.Component.translatableWithFallback(
                        "message.butchery.rotisserie.occupied", "There's already a carcass on the rotisserie.."), true);
                } else if (!drained) {
                    player.displayClientMessage(net.minecraft.network.chat.Component.translatableWithFallback(
                        "message.butchery.rotisserie.drain_first", "You need to drain the carcass first.."), true);
                } else if (changeStage(server, pos, state.setValue(MEAT, meat), RAW)) {
                    held.consume(1, player);
                    server.playSound(null, pos, SoundEvents.HONEY_BLOCK_PLACE, SoundSource.BLOCKS);
                    if (meat == Meat.PIG && player instanceof ServerPlayer serverPlayer) ButcheryRotisserie.award(serverPlayer, "pigging_out");
                }
            }
            return InteractionResult.SUCCESS;
        }
        if (stage >= COOKED && LivestockButchering.isCleaver(held)) {
            if (level instanceof ServerLevel server) clearContents(server, pos, state, true);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    public void clearContents(ServerLevel level, BlockPos pos, BlockState state, boolean drop) {
        int stage = state.getValue(STAGE);
        Meat meat = state.getValue(MEAT);
        if (stage == EMPTY || !changeStage(level, pos, state.setValue(MEAT, Meat.PIG), EMPTY)) return;
        level.playSound(null, pos, stage == BURNT ? SoundEvents.SAND_BREAK : SoundEvents.HONEY_BLOCK_BREAK, SoundSource.BLOCKS);
        if (!drop) return;
        if (stage == RAW) {
            popResource(level, pos, new ItemStack(meat.carcass(true)));
        } else if (stage == BURNT) {
            popResource(level, pos, new ItemStack(Items.CHARCOAL, 3));
        } else if (meat == Meat.COW) {
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_CHUCK_STEAK));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_RIBEYE_STEAK));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_RUMP_STEAK));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_SIRLOIN_STEAK));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_TBONE_STEAK));
            popResource(level, pos, new ItemStack(ButcheryModItems.HOOF, 2));
        } else if (meat == Meat.SHEEP) {
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_LAMB_LOIN));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_LAMB_RIB));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_LAMB_SHOULDER));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_LAMB_SIRLOIN));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_LEG_OF_LAMB, 3));
            popResource(level, pos, new ItemStack(ButcheryModItems.HOOF, 2));
        } else {
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_HAM));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_PORK_BELLY));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_PORK_LEG, 3));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_PORK_LOIN));
            popResource(level, pos, new ItemStack(ButcheryModItems.COOKED_PORK_SHOULDER));
            popResource(level, pos, new ItemStack(ButcheryModItems.HOOF, 2));
            popResource(level, pos, new ItemStack(ButcheryModItems.CRACKLING, 3));
        }
    }

    public static int roastColor(BlockState state) {
        return switch (state.getValue(STAGE)) {
            case COOKED -> 0xd17d48;
            case BURNT -> 0x493a32;
            default -> 0xffffff;
        };
    }

    private static boolean changeStage(ServerLevel level, BlockPos pos, BlockState state, int stage) {
        if (!level.setBlock(pos, state.setValue(STAGE, stage), Block.UPDATE_ALL)) return false;
        if (level.getBlockEntity(pos) instanceof CookingData data) {
            data.progress = 0;
            data.setChanged();
        }
        return true;
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CookingData(pos, state);
    }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide() || type != ButcheryRotisserie.ENTITY) return null;
        return (world, pos, current, entity) -> ((CookingData) entity).tick((ServerLevel) world, pos, current);
    }

    public static final class CookingData extends BlockEntity {
        private int progress;

        public CookingData(BlockPos pos, BlockState state) {
            super(ButcheryRotisserie.ENTITY, pos, state);
        }

        private void tick(ServerLevel level, BlockPos pos, BlockState state) {
            int stage = state.getValue(STAGE);
            if (stage != RAW && stage != COOKED) return;
            BlockState heat = level.getBlockState(pos.below());
            if (!heat.is(Blocks.CAMPFIRE) || !heat.getValue(CampfireBlock.LIT)) return;
            if (++progress >= COOK_TIME) changeStage(level, pos, state, stage + 1);
            setChanged();
        }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.loadAdditional(tag, lookup);
            progress = Math.clamp(tag.getInt("CookingTicks"), 0, COOK_TIME - 1);
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.saveAdditional(tag, lookup);
            tag.putInt("CookingTicks", progress);
        }
    }
}
