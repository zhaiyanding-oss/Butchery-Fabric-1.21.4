package net.mcreator.butchery.item;

import java.util.List;
import net.mcreator.butchery.ButcheryFabric;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.HitResult;

public final class SpecialBoneMealItem extends Item {
    public enum Kind { WITHER, ICE, SCULK }
    private final Kind kind;

    public SpecialBoneMealItem(Properties props, Kind kind) {
        super(props);
        this.kind = kind;
    }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(getDescriptionId() + ".description_0"));
    }

    @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (kind != Kind.ICE || hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        var eye = player.getEyePosition();
        var hit = level.clip(new ClipContext(eye, eye.add(player.getViewVector(1).scale(5)),
            ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));
        BlockPos pos = hit.getBlockPos();
        if (hit.getType() != HitResult.Type.BLOCK || !level.getBlockState(pos).is(Blocks.WATER)
                || !level.getFluidState(pos).isSource() || !level.mayInteract(player, pos)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server && level.setBlock(pos, Blocks.ICE.defaultBlockState(), Block.UPDATE_ALL)) {
            player.getItemInHand(hand).consume(1, player);
            server.sendParticles(ParticleTypes.SNOWFLAKE, pos.getX() + 0.5, pos.getY() + 1,
                pos.getZ() + 0.5, 15, 0.4, 0.1, 0.4, 0.02);
            var sound = BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("butchery:water_freezing"));
            if (sound != null) server.playSound(null, pos, sound, SoundSource.NEUTRAL, 0.3f, 1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        if (player == null || !level.mayInteract(player, pos)) return InteractionResult.PASS;
        var state = level.getBlockState(pos);
        if (kind == Kind.SCULK && state.is(Blocks.GRASS_BLOCK)) {
            if (level instanceof ServerLevel server) {
                if (server.random.nextFloat() < 0.2f) server.setBlockAndUpdate(pos, Blocks.SCULK.defaultBlockState());
                context.getItemInHand().consume(1, player);
                server.sendParticles(ParticleTypes.SCRAPE, pos.getX() + 0.5, pos.getY() + 1.5,
                    pos.getZ() + 0.5, 15, 0.4, 0.3, 0.4, 0.02);
                var sound = BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("minecraft:block.sculk.spread"));
                if (sound != null) server.playSound(null, pos, sound, SoundSource.NEUTRAL);
            }
            return InteractionResult.SUCCESS;
        }
        if (kind == Kind.WITHER && state.is(Blocks.ROSE_BUSH) && state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER
                && level.mayInteract(player, pos.below()) && level.getBlockState(pos.below()).is(Blocks.ROSE_BUSH)) {
            if (level instanceof ServerLevel server) {
                context.getItemInHand().consume(1, player);
                boolean succeeds = server.random.nextFloat() < 0.2f;
                server.removeBlock(pos, false);
                if (succeeds) server.setBlockAndUpdate(pos.below(), Blocks.WITHER_ROSE.defaultBlockState());
                else player.displayClientMessage(Component.translatableWithFallback(
                    "message.butchery.withered_rose", "The rose withered and died.."), true);
                server.sendParticles(ButcheryFabric.WITHERSMOKE, pos.getX() + 0.5, pos.getY() - 1,
                    pos.getZ() + 0.5, 15, 0.4, 1, 0.4, 0.02);
                server.playSound(null, pos, SoundEvents.GRASS_PLACE, SoundSource.NEUTRAL, 0.3f, 1);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
