package net.mcreator.butchery.init;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

final class FrogBalloonRewards {
    private record Change(ServerPlayer player, Item source, Item output, int due, boolean inflating) {}
    private static final List<Change> PENDING = new ArrayList<>();
    private static final Map<Item, Item> BALLOONS = Map.of(
        ButcheryAmphibious.GRAY_FROG.raw().asItem(), balloon("gray"),
        ButcheryAmphibious.GREEN_FROG.raw().asItem(), balloon("green"),
        ButcheryAmphibious.ORANGE_FROG.raw().asItem(), balloon("orange"));

    private FrogBalloonRewards() {}

    static void initialize() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            if (hand != InteractionHand.MAIN_HAND || player.isSpectator()) return InteractionResult.PASS;
            Item source = player.getMainHandItem().getItem();
            Item output = player.getOffhandItem().is(Items.BAMBOO) ? BALLOONS.get(source) : null;
            boolean inflate = output != null;
            if (!inflate && player.isShiftKeyDown()) {
                for (var entry : BALLOONS.entrySet()) {
                    if (entry.getValue() == source) output = entry.getKey();
                }
            }
            if (output == null) return InteractionResult.PASS;
            if (player instanceof ServerPlayer serverPlayer && PENDING.stream().noneMatch(change -> change.player() == player)) {
                PENDING.add(new Change(serverPlayer, source, output, serverPlayer.server.getTickCount() + 40, inflate));
                level.playSound(null, player.blockPosition(), BuiltInRegistries.SOUND_EVENT.getValue(id(inflate ? "inflate" : "deflate")),
                    SoundSource.PLAYERS, 1, 1);
            }
            return InteractionResult.SUCCESS;
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (var iter = PENDING.iterator(); iter.hasNext();) {
                var change = iter.next();
                var player = change.player();
                if (player.server != server || server.getTickCount() < change.due()) continue;
                iter.remove();
                ItemStack stack = player.getMainHandItem();
                if (player.isRemoved() || !player.isAlive() || !stack.is(change.source())) continue;
                if (change.inflating() && !player.getOffhandItem().is(Items.BAMBOO)) continue;
                stack.shrink(1);
                if (stack.isEmpty()) player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(change.output()));
                else player.getInventory().placeItemBackInInventory(new ItemStack(change.output()));
                if (change.inflating()) {
                    grant(player, "butcherssecrets");
                    grant(player, "breathless");
                }
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PENDING.removeIf(change -> change.player().server == server));
    }

    private static void grant(ServerPlayer player, String name) {
        var advancement = player.server.getAdvancements().get(id(name));
        if (advancement != null) player.getAdvancements().award(advancement, name + "_0");
    }

    private static ResourceLocation id(String path) { return ResourceLocation.fromNamespaceAndPath("butchery", path); }

    private static Item balloon(String color) {
        return Items.registerItem(ResourceKey.create(Registries.ITEM, id(color + "_frog_balloon")),
            props -> new Item(props.stacksTo(1)) {
                @Override public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
                    if (selected && !level.isClientSide() && entity instanceof LivingEntity living) {
                        living.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 1, 2, false, false));
                    }
                }
            });
    }
}

