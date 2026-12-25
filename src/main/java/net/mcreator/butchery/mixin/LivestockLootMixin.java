package net.mcreator.butchery.mixin;

import java.util.function.Consumer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.mcreator.butchery.block.LivestockButchering;
import net.mcreator.butchery.init.ButcheryRemainingCreatures;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
abstract class LivestockLootMixin {
    @Inject(method = "dropFromLootTable", at = @At("HEAD"))
    private void butchery$dropWithoutLootTable(ServerLevel level, DamageSource source, boolean playerKill, CallbackInfo ci) {
        LivingEntity mob = (LivingEntity) (Object) this;
        if (mob.getLootTable().isEmpty()) LivestockButchering.dropCarcass(level, mob, source.getEntity());
    }

    @WrapOperation(
        method = "dropFromLootTable(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;Z)V",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/storage/loot/LootTable;getRandomItems(Lnet/minecraft/world/level/storage/loot/LootParams;JLjava/util/function/Consumer;)V"))
    private void butchery$replaceLivestockLoot(LootTable table, LootParams params, long seed,
            Consumer<ItemStack> consumer, Operation<Void> original,
            ServerLevel level, DamageSource source, boolean playerKill) {
        LivingEntity mob = (LivingEntity) (Object) this;
        if (ButcheryRemainingCreatures.suppressRavagerLoot(level, mob, source.getEntity())) return;
        if (!LivestockButchering.dropCarcass(level, mob, source.getEntity())) {
            original.call(table, params, seed, consumer);
        } else if (mob instanceof Sheep) {
            Consumer<ItemStack> withoutMutton = stack -> {
                if (!stack.is(Items.MUTTON)) consumer.accept(stack);
            };
            original.call(table, params, seed, withoutMutton);
        }
    }
}



