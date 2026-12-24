package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.RotisserieBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class ButcheryRotisserie {
    private static final ResourceLocation ID = ResourceLocation.parse("butchery:wooden_spit_rotisserie");
    public static final RotisserieBlock BLOCK = ButcheryModBlocks.register(ID.getPath(), RotisserieBlock::new, 64);
    public static final net.minecraft.world.level.block.entity.BlockEntityType<RotisserieBlock.CookingData> ENTITY =
        Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ID,
            FabricBlockEntityTypeBuilder.create(RotisserieBlock.CookingData::new, BLOCK).build());

    private ButcheryRotisserie() {}

    public static void initialize() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (hand != InteractionHand.MAIN_HAND || player.isSpectator()) return InteractionResult.PASS;
            var pos = hit.getBlockPos();
            var clicked = level.getBlockState(pos);
            var held = player.getItemInHand(hand);
            if (clicked.is(BLOCK) && level.mayInteract(player, pos)) {
                var result = BLOCK.interact(clicked, level, pos, player, held);
                if (result != InteractionResult.PASS) return result;
            }
            if (!held.is(BLOCK.asItem())) return InteractionResult.PASS;
            var target = pos.above(clicked.is(Blocks.CAMPFIRE) ? 1 : 2);
            if (!level.isInWorldBounds(target) || !level.isEmptyBlock(target) || !level.mayInteract(player, target)
                    || !player.mayUseItemAt(target, hit.getDirection(), held)) return InteractionResult.FAIL;
            if (level instanceof ServerLevel server
                    && level.setBlock(target, BLOCK.defaultBlockState().setValue(RotisserieBlock.FACING, player.getDirection()), Block.UPDATE_ALL)) {
                held.consume(1, player);
                server.playSound(null, pos, SoundEvents.STONE_PLACE, SoundSource.BLOCKS);
            }
            return InteractionResult.SUCCESS;
        });
        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, entity) -> {
            if (level instanceof ServerLevel server && state.is(BLOCK) && state.getValue(RotisserieBlock.STAGE) != RotisserieBlock.EMPTY) {
                BLOCK.clearContents(server, pos, state, !player.isCreative());
                return false;
            }
            return true;
        });
    }

    public static void award(ServerPlayer player, String path) {
        var advancement = player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("butchery", path));
        if (advancement != null) {
            for (String criterion : player.getAdvancements().getOrStartProgress(advancement).getRemainingCriteria()) {
                player.getAdvancements().award(advancement, criterion);
            }
        }
    }
}
