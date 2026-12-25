package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.mcreator.butchery.entity.TurtleshellboatEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class ButcheryTurtleBoat {
    private static final ResourceLocation ID = ResourceLocation.parse("butchery:turtleshellboat");
    public static final EntityType<TurtleshellboatEntity> TYPE = Registry.register(BuiltInRegistries.ENTITY_TYPE, ID,
        EntityType.Builder.of(TurtleshellboatEntity::new, MobCategory.MONSTER).sized(0.5F, 1.2F)
            .clientTrackingRange(8).updateInterval(3).build(ResourceKey.create(Registries.ENTITY_TYPE, ID)));

    private ButcheryTurtleBoat() {}

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(TYPE, TurtleshellboatEntity.createAttributes());
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (player.isSpectator() || !stack.is(ButcheryAmphibious.EMPTY_TURTLE_SHELL.asItem())) return InteractionResult.PASS;
            BlockHitResult hit = level.clip(new ClipContext(player.getEyePosition(),
                player.getEyePosition().add(player.getViewVector(1).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));
            return hit.getType() == HitResult.Type.BLOCK ? launch(level, player, stack, hit.getBlockPos()) : InteractionResult.PASS;
        });
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (player.isSpectator() || !stack.is(ButcheryAmphibious.EMPTY_TURTLE_SHELL.asItem())) return InteractionResult.PASS;
            var pos = hit.getBlockPos();
            return launch(level, player, stack, level.getFluidState(pos).is(FluidTags.WATER) ? pos : pos.above());
        });
    }

    private static InteractionResult launch(Level level, Player player, ItemStack stack, net.minecraft.core.BlockPos pos) {
        var water = level.getFluidState(pos);
        if (!water.isSource() || !water.is(FluidTags.WATER) || !level.getBlockState(pos).canBeReplaced()) return InteractionResult.PASS;
        if (!level.mayInteract(player, pos)) return InteractionResult.FAIL;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        var boat = TYPE.create(server, EntitySpawnReason.MOB_SUMMONED);
        if (boat == null) return InteractionResult.FAIL;
        boat.moveTo(pos.getX() + 0.5, pos.getY() + 0.05, pos.getZ() + 0.5, player.getYRot(), 0);
        if (!server.noCollision(boat) || !server.addFreshEntity(boat)) return InteractionResult.FAIL;

        player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
        stack.consume(1, player);
        if (player instanceof ServerPlayer captain) {
            award(captain, "butcherssecrets");
            award(captain, "itsafloater");
        }
        return InteractionResult.SUCCESS;
    }

    private static void award(ServerPlayer player, String id) {
        var advancement = player.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("butchery", id));
        if (advancement == null) return;
        var tracker = player.getAdvancements();
        for (String criterion : tracker.getOrStartProgress(advancement).getRemainingCriteria()) tracker.award(advancement, criterion);
    }
}
