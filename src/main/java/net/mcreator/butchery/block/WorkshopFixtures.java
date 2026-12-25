package net.mcreator.butchery.block;

import java.util.List;
import java.util.function.Function;
import net.mcreator.butchery.init.ButcheryWorkshop;
import net.mcreator.butchery.init.ButcheryProgress;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.item.WetCleaningItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class WorkshopFixtures {
    public static final IntegerProperty BASIN_STAGE = IntegerProperty.create("blockstate", 0, 7);
    public static final IntegerProperty SKIN_STAGE = IntegerProperty.create("blockstate", 0, 31);
    public static final IntegerProperty JAR_STAGE = IntegerProperty.create("blockstate", 0, 19);
    public static final IntegerProperty SAUSAGE_STAGE = IntegerProperty.create("blockstate", 0, 2);
    public static final EnumProperty<AttachFace> FACE = BlockStateProperties.ATTACH_FACE;

    private WorkshopFixtures() {}

    public static class StageBlock extends AnimalPartsBlock {
        public StageBlock(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        protected IntegerProperty stage() { return RAW_STAGE; }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(stage());
        }
    }

    public abstract static class Display extends StageBlock {
        protected Display(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        protected abstract List<String> items();

        @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                Player player, InteractionHand hand, BlockHitResult hit) {
            ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
            if (!id.getNamespace().equals("butchery")) return InteractionResult.PASS;
            int display = items().indexOf(id.getPath());
            if (display <= 0) return InteractionResult.PASS;
            if (state.getValue(stage()) != 0) return InteractionResult.FAIL;
            if (!level.isClientSide() && level.setBlockAndUpdate(pos, state.setValue(stage(), display))) stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
    }

    public static final class Rack extends Display {
        private static final net.minecraft.tags.TagKey<net.minecraft.world.item.Item> SALT =
            net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM, ResourceLocation.parse("c:salt"));
        private static final List<String> SKINS = List.of(
            "", "bat_skin", "black_horse_skin", "brown_mooshroom_skin",
            "chestnut_horse_skin", "creamy_horse_skin", "creeper_skin", "dark_brown_horse_skin",
            "dolphin_skin", "donkey_skin", "fox_skin", "gray_horse_skin",
            "hoglin_skin", "mule_skin", "ocelot_skin", "panda_skin",
            "pig_skin", "red_mooshroom_skin", "sheep_skin", "snow_fox_skin",
            "white_horse_skin", "polar_bear_skin", "brown_llama_skin", "creamy_llama_skin",
            "gray_llama_skin", "white_llama_skin", "", "",
            "cow_skin", "zoglin_skin", "", "camel_skin"
        );
        public Rack(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty stage() { return SKIN_STAGE; }
        @Override protected List<String> items() { return SKINS; }

        @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                Player player, InteractionHand hand, BlockHitResult hit) {
            int stage = state.getValue(SKIN_STAGE);
            if (stage > 0 && !SKINS.get(stage).isEmpty() && (stack.is(SALT) || stack.is(ButcheryModItems.SALT))) {
                if (level instanceof ServerLevel server && server.mayInteract(player, pos)
                        && server.setBlockAndUpdate(pos, state.setValue(SKIN_STAGE, 26))) {
                    stack.consume(1, player);
                    ButcheryProgress.award(player, "seasonedtoperfection");
                }
                return InteractionResult.SUCCESS;
            }
            if (stage == 26 && WetCleaningItem.wet(stack)) {
                if (level instanceof ServerLevel server && server.mayInteract(player, pos)
                        && server.setBlockAndUpdate(pos, state.setValue(SKIN_STAGE, 27))) {
                    WetCleaningItem.spend(stack, player);
                    server.scheduleTick(pos, this, 1800);
                    server.playSound(null, pos, SoundEvents.FISHING_BOBBER_SPLASH, SoundSource.BLOCKS, 0.3F, 1);
                    ButcheryProgress.award(player, "splish_splash");
                }
                return InteractionResult.SUCCESS;
            }
            var result = super.useItemOn(stack, state, level, pos, player, hand, hit);
            if (result == InteractionResult.SUCCESS && stage == 0 && level instanceof ServerLevel) {
                ButcheryProgress.award(player, "step_toward_leather");
            }
            return result;
        }

        @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            int stage = state.getValue(SKIN_STAGE);
            if (stage == 0 || stage == 26 || stage == 27 || !player.getMainHandItem().isEmpty()) return InteractionResult.PASS;
            ItemStack hide = stage == 30 ? new ItemStack(Items.LEATHER) : BuiltInRegistries.ITEM
                .getOptional(ResourceLocation.fromNamespaceAndPath("butchery", SKINS.get(stage)))
                .map(ItemStack::new).orElse(ItemStack.EMPTY);
            if (hide.isEmpty()) return InteractionResult.PASS;
            if (level instanceof ServerLevel server && server.mayInteract(player, pos)
                    && server.setBlockAndUpdate(pos, state.setValue(SKIN_STAGE, 0))) {
                Block.popResource(server, pos, hide);
                if (stage == 30) ButcheryProgress.award(player, "leather_late_than_never");
            }
            return InteractionResult.SUCCESS;
        }

        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
            if (state.getValue(SKIN_STAGE) == 27) level.setBlockAndUpdate(pos, state.setValue(SKIN_STAGE, 30));
        }
    }

    public static final class Jar extends Display {
        private static final List<String> ORGANS = List.of(
            "", "heart", "intestines", "kidney",
            "liver", "stomach", "lungs", "rotten_heart",
            "rotten_intestines", "rotten_kidney", "rotten_liver", "rotten_stomach",
            "rotten_lungs", "enderman_heart", "enderman_intestines", "enderman_kidney",
            "enderman_liver", "enderman_stomach", "enderman_lungs", ""
        );
        public Jar(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty stage() { return JAR_STAGE; }
        @Override protected List<String> items() { return ORGANS; }
    }

    public static final class Plastic extends StageBlock {
        public Plastic(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            return super.getStateForPlacement(context).setValue(RAW_STAGE,
                context.getLevel().getBlockState(context.getClickedPos().above()).is(this) ? 0 : 1);
        }

        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, net.minecraft.util.RandomSource random) {
            return direction == Direction.UP ? state.setValue(RAW_STAGE, neighbor.is(this) ? 0 : 1) : state;
        }
    }

    public static final class BloodSplatter extends StageBlock {
        public BloodSplatter(Properties props, Function<BlockState, VoxelShape> shape) {
            super(props.noCollission(), shape);
            registerDefaultState(defaultBlockState().setValue(FACE, AttachFace.WALL));
        }

        @Override protected IntegerProperty stage() { return DRAINED_STAGE; }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(FACE);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            AttachFace face = switch (context.getNearestLookingDirection()) {
                case UP -> AttachFace.CEILING;
                case DOWN -> AttachFace.FLOOR;
                default -> AttachFace.WALL;
            };
            return super.getStateForPlacement(context).setValue(FACE, face);
        }

        @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            if (!level.isClientSide()) level.setBlockAndUpdate(pos, state.cycle(DRAINED_STAGE));
            return InteractionResult.SUCCESS;
        }
    }

    public static final class FacingCube extends Block {
        public FacingCube(Properties props) {
            super(props);
            registerDefaultState(defaultBlockState().setValue(AnimalPartsBlock.FACING, Direction.NORTH));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(AnimalPartsBlock.FACING);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            return defaultBlockState().setValue(AnimalPartsBlock.FACING, context.getHorizontalDirection().getOpposite());
        }

        @Override protected BlockState rotate(BlockState state, Rotation rotation) {
            return state.setValue(AnimalPartsBlock.FACING, rotation.rotate(state.getValue(AnimalPartsBlock.FACING)));
        }

        @Override protected BlockState mirror(BlockState state, Mirror mirror) {
            return rotate(state, mirror.getRotation(state.getValue(AnimalPartsBlock.FACING)));
        }
    }

    public static final class DragonTrophy extends StageBlock {
        public DragonTrophy(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            return toggle(state, level, pos);
        }

        @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                Player player, InteractionHand hand, BlockHitResult hit) {
            return hand == InteractionHand.MAIN_HAND ? toggle(state, level, pos) : InteractionResult.PASS;
        }

        private InteractionResult toggle(BlockState state, Level level, BlockPos pos) {
            if (!level.isClientSide()) {
                level.setBlockAndUpdate(pos, state.cycle(RAW_STAGE));
                level.playSound(null, pos, SoundEvents.WOOL_STEP, SoundSource.NEUTRAL, 1, 1);
            }
            return InteractionResult.SUCCESS;
        }
    }

    public static final class SpikeTrap extends AnimalPartsBlock {
        public SpikeTrap(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
            super.stepOn(level, pos, state, entity);
            if (level instanceof ServerLevel server) {
                entity.hurtServer(server, level.damageSources().generic(), 1);
                if (entity instanceof LivingEntity living) {
                    living.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 60, 1, false, false));
                }
            }
        }
    }

    public static final class Sausage extends StageBlock {
        public Sausage(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty stage() { return SAUSAGE_STAGE; }
    }

    public static final class SaltFormation extends Block implements SimpleWaterloggedBlock {
        private final VoxelShape shape;

        public SaltFormation(Properties props, VoxelShape shape) {
            super(props.noOcclusion());
            this.shape = shape;
            registerDefaultState(defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, false));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(BlockStateProperties.WATERLOGGED);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
            return defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                ctx.getLevel().getFluidState(ctx.getClickedPos()).is(Fluids.WATER));
        }

        @Override protected FluidState getFluidState(BlockState state) {
            return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
        }

        @Override protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
                Direction direction, BlockPos neighborPos, BlockState neighbor, net.minecraft.util.RandomSource random) {
            if (state.getValue(BlockStateProperties.WATERLOGGED)) ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
            if (direction.getAxis() == Direction.Axis.Y) ticks.scheduleTick(pos, this, 1);
            return state;
        }

        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
            if (level.getBlockState(pos.below()).isAir() && level.getBlockState(pos.above()).isAir()) {
                level.destroyBlock(pos, true);
                return;
            }
            boolean upper = level.getBlockState(pos.above()).getBlock() instanceof SaltFormation;
            boolean lower = level.getBlockState(pos.below()).getBlock() instanceof SaltFormation;
            if (upper && level.getBlockState(pos.below()).isAir()) {
                level.destroyBlock(pos, true);
                return;
            }
            boolean nextIsTip = upper && !(level.getBlockState(pos.above(2)).getBlock() instanceof SaltFormation);
            Block target = !upper ? ButcheryWorkshop.SALT_FORMATION_TIP
                : nextIsTip ? ButcheryWorkshop.SALT_FORMATION_FRUSTUM
                : lower ? ButcheryWorkshop.SALT_FORMATION_MIDDLE : ButcheryWorkshop.SALT_FORMATION_BASE;
            if (!state.is(target)) level.setBlockAndUpdate(pos,
                target.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, state.getValue(BlockStateProperties.WATERLOGGED)));
        }

        @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return shape;
        }
    }
}
